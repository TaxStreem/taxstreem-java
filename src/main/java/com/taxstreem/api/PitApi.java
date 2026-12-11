// Written by scripts/generate.py from the TaxStreem API's OpenAPI description (version 1.ec6659a4). Do not edit by hand.
package com.taxstreem.api;

import com.taxstreem.RequestOptions;
import com.taxstreem.client.TaxStreemRuntime;

import java.util.Map;

/** Hosted PIT: sessions on the page where a person files their personal income tax. */
public class PitApi {
    protected final TaxStreemRuntime runtime;

    public PitApi(TaxStreemRuntime runtime) {
        this.runtime = runtime;
    }

    /**
     * List your PIT sessions. <code>GET /v1/pit/sessions</code>
     *
     * Newest first.
     *
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listSessions(Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/pit/sessions", query, null, "none", true, options);
    }

    /**
     * List your PIT sessions. <code>GET /v1/pit/sessions</code>
     *
     * Newest first.
     *
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listSessions(Map<String, ?> query) {
        return listSessions(query, null);
    }

    /**
     * List your PIT sessions. <code>GET /v1/pit/sessions</code>
     *
     * Newest first.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listSessions() {
        return listSessions((Map<String, ?>) null, null);
    }

    /**
     * Open a hosted PIT session. <code>POST /v1/pit/sessions</code>
     *
     * Gives you a link to send the person. On that page, in your colours, they check their details, confirm their
     * income, see their tax and file. The page works out the tax as a PIT filing pack (charged numen.pit.filing_pack
     * when it is worked out) and files with the person's own tax portal login, which is never stored. Every change
     * of status is sent to your webhook as pit.session.updated. The link is shown once; ask for a fresh one with
     * POST /v1/pit/sessions/{id}/link.
     *
     * Priced as: numen.pit.filing_pack, flux.pit.filing.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createSession(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/pit/sessions", null, body, "none", false, options);
    }

    /**
     * Open a hosted PIT session. <code>POST /v1/pit/sessions</code>
     *
     * Gives you a link to send the person. On that page, in your colours, they check their details, confirm their
     * income, see their tax and file. The page works out the tax as a PIT filing pack (charged numen.pit.filing_pack
     * when it is worked out) and files with the person's own tax portal login, which is never stored. Every change
     * of status is sent to your webhook as pit.session.updated. The link is shown once; ask for a fresh one with
     * POST /v1/pit/sessions/{id}/link.
     *
     * Priced as: numen.pit.filing_pack, flux.pit.filing.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createSession(Object body) {
        return createSession(body, null);
    }

    /**
     * Get a PIT session. <code>GET /v1/pit/sessions/{id}</code>
     *
     * @param id The session id (pits_…).
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getSession(String id, RequestOptions options) {
        return runtime.call("GET", "/v1/pit/sessions/" + TaxStreemRuntime.encode(id), null, null, "none", true, options);
    }

    /**
     * Get a PIT session. <code>GET /v1/pit/sessions/{id}</code>
     *
     * @param id The session id (pits_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getSession(String id) {
        return getSession(id, (RequestOptions) null);
    }

    /**
     * Cancel a PIT session. <code>POST /v1/pit/sessions/{id}/cancel</code>
     *
     * The link stops working. Not once filing has started.
     *
     * @param id The session id (pits_…).
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> cancelSession(String id, RequestOptions options) {
        return runtime.call("POST", "/v1/pit/sessions/" + TaxStreemRuntime.encode(id) + "/cancel", null, null, "none", false, options);
    }

    /**
     * Cancel a PIT session. <code>POST /v1/pit/sessions/{id}/cancel</code>
     *
     * The link stops working. Not once filing has started.
     *
     * @param id The session id (pits_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> cancelSession(String id) {
        return cancelSession(id, (RequestOptions) null);
    }

    /**
     * Send a fresh link. <code>POST /v1/pit/sessions/{id}/link</code>
     *
     * The old link stops working. Also brings an expired session back. Not for a filed or cancelled session.
     *
     * @param id The session id (pits_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> sessionLink(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/pit/sessions/" + TaxStreemRuntime.encode(id) + "/link", null, body, "none", false, options);
    }

    /**
     * Send a fresh link. <code>POST /v1/pit/sessions/{id}/link</code>
     *
     * The old link stops working. Also brings an expired session back. Not for a filed or cancelled session.
     *
     * @param id The session id (pits_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> sessionLink(String id, Object body) {
        return sessionLink(id, body, null);
    }
}
