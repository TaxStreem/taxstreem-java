#!/usr/bin/env python3
"""
Writes src/main/java/com/taxstreem/api/*Api.java and Operations.java from the TaxStreem API's OpenAPI description:
one class per product with one method per endpoint, and the method list in README.md.

    python3 scripts/generate.py                       # from https://api.taxstreem.com/v1/openapi.json
    python3 scripts/generate.py path/to/openapi.json  # from a saved copy

Names follow the operationId without its product: fluxValidateRc -> taxstreem.flux().validateRc(rc).
Arguments: the path values in path order, then the body (or the query for a GET), then RequestOptions.
Every method also has a form without RequestOptions (and, for a GET with a query, one without the query).
"""
from __future__ import annotations

import json
import os
import sys
import textwrap

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from taxstreem_spec import DEFAULT_SPEC, PRODUCTS, Operation, camel, load_operations, one_line, pascal  # noqa: E402

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
PKG_DIR = os.path.join(ROOT, "src", "main", "java", "com", "taxstreem", "api")
README = os.path.join(ROOT, "README.md")
START, END = "<!-- methods:start -->", "<!-- methods:end -->"

JAVA_RESERVED = {"abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const", "continue", "default",
                 "do", "double", "else", "enum", "extends", "final", "finally", "float", "for", "goto", "if", "implements",
                 "import", "instanceof", "int", "interface", "long", "native", "new", "package", "private", "protected",
                 "public", "return", "short", "static", "strictfp", "super", "switch", "synchronized", "this", "throw",
                 "throws", "transient", "try", "void", "volatile", "while", "var", "record", "yield",
                 "body", "query", "options", "runtime"}


def ident(name: str) -> str:
    n = camel(name)
    return f"{n}Value" if n in JAVA_RESERVED else n


def javadoc(o: Operation, params: list[str]) -> list[str]:
    parts = [f"{one_line(o.summary)}. <code>{o.http_method} {o.path}</code>"]
    desc = one_line(o.description, 600).replace("&", "&amp;").replace("*/", "* /").replace("<", "&lt;").replace(">", "&gt;").replace("@", "&#64;")
    if desc:
        parts.append(desc)
    if o.prices:
        parts.append(f"Priced as: {', '.join(o.prices)}.")
    if o.idempotency != "none":
        parts.append("Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.")
    lines = ["    /**"]
    for i, p in enumerate(parts):
        if i:
            lines.append("     *")
        lines += ["     * " + l for l in textwrap.wrap(p, 110)]
    if params:
        lines.append("     *")
        lines += [f"     * @param {p}" for p in params]
    lines.append("     * @return the API's answer: \"status\", \"data\" and, for some calls, more")
    if o.deprecated:
        lines.append("     * @deprecated an older name; the API reference names its replacement")
    lines.append("     */")
    if o.deprecated:
        lines.append("    @Deprecated")
    return lines


def methods(o: Operation) -> list[str]:
    name = camel(o.method_name)
    path_args = [(ident(p.name), p) for p in o.path_params]
    path_expr = json.dumps(o.path)
    for n, p in path_args:
        path_expr = path_expr.replace("{" + p.name + "}", f'" + TaxStreemRuntime.encode({n}) + "')
    path_expr = path_expr.replace(' + ""', "")
    sig = [f"String {n}" for n, _ in path_args]
    pdoc = [f"{n} {one_line(p.description, 120) or 'the ' + p.name + ' in the path'}" for n, p in path_args]
    names = [n for n, _ in path_args]
    out: list[str] = []
    call = lambda query, body: (  # noqa: E731
        f"        return runtime.call({json.dumps(o.http_method)}, {path_expr}, {query}, {body}, "
        f"{json.dumps(o.idempotency)}, {'true' if o.retry_safe else 'false'}, options);"
    )
    if o.has_body:
        full = sig + ["Object body", "RequestOptions options"]
        out += javadoc(o, pdoc + ["body the request body (a Map or any object Jackson can write), as the API reference describes it",
                                  "options your idempotency key or extra query parameters, or null"])
        out += [f"    public Map<String, Object> {name}({', '.join(full)}) {{", call("null", "body"), "    }", ""]
        out += javadoc(o, pdoc + ["body the request body (a Map or any object Jackson can write)"])
        out += [f"    public Map<String, Object> {name}({', '.join(sig + ['Object body'])}) {{",
                f"        return {name}({', '.join(names + ['body', 'null'])});", "    }"]
    elif o.query_params:
        full = sig + ["Map<String, ?> query", "RequestOptions options"]
        out += javadoc(o, pdoc + ["query the query parameters, or null", "options your idempotency key or extra query parameters, or null"])
        out += [f"    public Map<String, Object> {name}({', '.join(full)}) {{", call("query", "null"), "    }", ""]
        out += javadoc(o, pdoc + ["query the query parameters, or null"])
        out += [f"    public Map<String, Object> {name}({', '.join(sig + ['Map<String, ?> query'])}) {{",
                f"        return {name}({', '.join(names + ['query', 'null'])});", "    }", ""]
        out += javadoc(o, pdoc)
        out += [f"    public Map<String, Object> {name}({', '.join(sig)}) {{",
                f"        return {name}({', '.join(names + ['(Map<String, ?>) null', 'null'])});", "    }"]
    else:
        full = sig + ["RequestOptions options"]
        out += javadoc(o, pdoc + ["options your idempotency key or extra query parameters, or null"])
        out += [f"    public Map<String, Object> {name}({', '.join(full)}) {{", call("null", "null"), "    }", ""]
        out += javadoc(o, pdoc)
        out += [f"    public Map<String, Object> {name}({', '.join(sig)}) {{",
                f"        return {name}({', '.join(names + ['(RequestOptions) null'])});", "    }"]
    return out


def product_class(product: str, ops: list[Operation], version: str) -> str:
    cls = f"{pascal(product)}Api"
    out = [
        f"// Written by scripts/generate.py from the TaxStreem API's OpenAPI description (version {version}). Do not edit by hand.",
        "package com.taxstreem.api;",
        "",
        "import com.taxstreem.RequestOptions;",
        "import com.taxstreem.client.TaxStreemRuntime;",
        "",
        "import java.util.Map;",
        "",
        f"/** {PRODUCTS[product]} */",
        f"public class {cls} {{",
        "    protected final TaxStreemRuntime runtime;",
        "",
        f"    public {cls}(TaxStreemRuntime runtime) {{",
        "        this.runtime = runtime;",
        "    }",
    ]
    for o in ops:
        out.append("")
        out += methods(o)
    out.append("}")
    out.append("")
    return "\n".join(out)


def operations_class(ops: list[Operation], version: str) -> str:
    rows = ",\n".join(
        f"            new Operation({json.dumps(o.operation_id)}, {json.dumps(o.product)}, {json.dumps(camel(o.method_name))}, {json.dumps(o.http_method)}, {json.dumps(o.path)})"
        for o in ops
    )
    return "\n".join([
        f"// Written by scripts/generate.py from the TaxStreem API's OpenAPI description (version {version}). Do not edit by hand.",
        "package com.taxstreem.api;",
        "",
        "import java.util.List;",
        "",
        "/** Every endpoint the SDK has a method for: product, method name, HTTP method and path. */",
        "public final class Operations {",
        "    private Operations() {}",
        "",
        "    /** One endpoint. */",
        "    public record Operation(String operationId, String product, String method, String httpMethod, String path) {}",
        "",
        "    public static final List<Operation> ALL = List.of(",
        rows,
        "    );",
        "}",
        "",
    ])


def methods_table(ops: list[Operation]) -> str:
    out = [START, ""]
    for product, blurb in PRODUCTS.items():
        mine = [o for o in ops if o.product == product]
        if not mine:
            continue
        out += [f"### `taxstreem.{product}()`", "", blurb, "", "| Method | Endpoint | What it does |", "| --- | --- | --- |"]
        for o in mine:
            args = [ident(p.name) for p in o.path_params] + (["body"] if o.has_body else (["query"] if o.query_params else []))
            note = " (older name)" if o.deprecated else ""
            out.append(f"| `{camel(o.method_name)}({', '.join(args)})` | `{o.http_method} {o.path}` | {one_line(o.summary)}{note} |")
        out.append("")
    out.append(END)
    return "\n".join(out)


if __name__ == "__main__":
    source = sys.argv[1] if len(sys.argv) > 1 else DEFAULT_SPEC
    spec, ops = load_operations(source)
    version = spec.get("info", {}).get("version", "?")
    os.makedirs(PKG_DIR, exist_ok=True)
    for product in PRODUCTS:
        mine = [o for o in ops if o.product == product]
        if mine:
            with open(os.path.join(PKG_DIR, f"{pascal(product)}Api.java"), "w", encoding="utf-8") as f:
                f.write(product_class(product, mine, version))
    with open(os.path.join(PKG_DIR, "Operations.java"), "w", encoding="utf-8") as f:
        f.write(operations_class(ops, version))
    with open(README, encoding="utf-8") as f:
        text = f.read()
    if START not in text or END not in text:
        raise SystemExit(f"README.md needs {START} and {END} where the method list goes")
    head, rest = text.split(START, 1)
    _, tail = rest.split(END, 1)
    with open(README, "w", encoding="utf-8") as f:
        f.write(head + methods_table(ops) + tail)
    print(f"wrote {len([p for p in PRODUCTS if any(o.product == p for o in ops)])} product classes, Operations.java and the method list in README.md")
