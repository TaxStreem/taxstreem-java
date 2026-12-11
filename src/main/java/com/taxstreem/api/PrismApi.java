// Written by scripts/generate.py from the TaxStreem API's OpenAPI description (version 1.ec6659a4). Do not edit by hand.
package com.taxstreem.api;

import com.taxstreem.RequestOptions;
import com.taxstreem.client.TaxStreemRuntime;

import java.util.Map;

/** Prism: supplier invoices read and checked, with the VAT and WHT on each line. */
public class PrismApi {
    protected final TaxStreemRuntime runtime;

    public PrismApi(TaxStreemRuntime runtime) {
        this.runtime = runtime;
    }

    /**
     * Analyse many invoices. <code>POST /v1/prism/invoice-analyze/batch</code>
     *
     * Many invoices at once, as one list or grouped by business. Charged prism.invoice for each.
     *
     * Priced as: prism.invoice.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> analyzeBatch(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/prism/invoice-analyze/batch", null, body, "required", true, options);
    }

    /**
     * Analyse many invoices. <code>POST /v1/prism/invoice-analyze/batch</code>
     *
     * Many invoices at once, as one list or grouped by business. Charged prism.invoice for each.
     *
     * Priced as: prism.invoice.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> analyzeBatch(Object body) {
        return analyzeBatch(body, null);
    }

    /**
     * Whether a job is still running. <code>GET /v1/prism/invoice-analyze/batch/{job_id}/status</code>
     *
     * The results themselves come to your webhook.
     *
     * @param jobId The jobId you were given.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> batchStatus(String jobId, RequestOptions options) {
        return runtime.call("GET", "/v1/prism/invoice-analyze/batch/" + TaxStreemRuntime.encode(jobId) + "/status", null, null, "none", true, options);
    }

    /**
     * Whether a job is still running. <code>GET /v1/prism/invoice-analyze/batch/{job_id}/status</code>
     *
     * The results themselves come to your webhook.
     *
     * @param jobId The jobId you were given.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> batchStatus(String jobId) {
        return batchStatus(jobId, (RequestOptions) null);
    }

    /**
     * Analyse an invoice. <code>POST /v1/prism/invoice-analyze/single</code>
     *
     * Reads an invoice (from its link or its lines) and says how it is treated for tax: VAT, WHT, and what in it
     * looks wrong. Charged prism.invoice for each invoice. The result comes to your webhook.
     *
     * Priced as: prism.invoice.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> analyzeSingle(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/prism/invoice-analyze/single", null, body, "required", true, options);
    }

    /**
     * Analyse an invoice. <code>POST /v1/prism/invoice-analyze/single</code>
     *
     * Reads an invoice (from its link or its lines) and says how it is treated for tax: VAT, WHT, and what in it
     * looks wrong. Charged prism.invoice for each invoice. The result comes to your webhook.
     *
     * Priced as: prism.invoice.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> analyzeSingle(Object body) {
        return analyzeSingle(body, null);
    }

    /**
     * Analyse many invoices (older name). <code>POST /v1/prism/invoice-treatment/batch</code>
     *
     * The same as the invoice-analyze endpoint, under its older name.
     *
     * Priced as: prism.invoice.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     * @deprecated an older name; the API reference names its replacement
     */
    @Deprecated
    public Map<String, Object> treatmentBatch(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/prism/invoice-treatment/batch", null, body, "required", true, options);
    }

    /**
     * Analyse many invoices (older name). <code>POST /v1/prism/invoice-treatment/batch</code>
     *
     * The same as the invoice-analyze endpoint, under its older name.
     *
     * Priced as: prism.invoice.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     * @deprecated an older name; the API reference names its replacement
     */
    @Deprecated
    public Map<String, Object> treatmentBatch(Object body) {
        return treatmentBatch(body, null);
    }

    /**
     * Analyse an invoice (older name). <code>POST /v1/prism/invoice-treatment/single</code>
     *
     * The same as the invoice-analyze endpoint, under its older name.
     *
     * Priced as: prism.invoice.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     * @deprecated an older name; the API reference names its replacement
     */
    @Deprecated
    public Map<String, Object> treatmentSingle(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/prism/invoice-treatment/single", null, body, "required", true, options);
    }

    /**
     * Analyse an invoice (older name). <code>POST /v1/prism/invoice-treatment/single</code>
     *
     * The same as the invoice-analyze endpoint, under its older name.
     *
     * Priced as: prism.invoice.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     * @deprecated an older name; the API reference names its replacement
     */
    @Deprecated
    public Map<String, Object> treatmentSingle(Object body) {
        return treatmentSingle(body, null);
    }

    /**
     * Whether a job is still running (older name). <code>GET /v1/prism/invoice-treatment/{job_id}/status</code>
     *
     * The same as the invoice-analyze endpoint, under its older name.
     *
     * @param jobId The jobId you were given.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     * @deprecated an older name; the API reference names its replacement
     */
    @Deprecated
    public Map<String, Object> treatmentStatus(String jobId, RequestOptions options) {
        return runtime.call("GET", "/v1/prism/invoice-treatment/" + TaxStreemRuntime.encode(jobId) + "/status", null, null, "none", true, options);
    }

    /**
     * Whether a job is still running (older name). <code>GET /v1/prism/invoice-treatment/{job_id}/status</code>
     *
     * The same as the invoice-analyze endpoint, under its older name.
     *
     * @param jobId The jobId you were given.
     * @return the API's answer: "status", "data" and, for some calls, more
     * @deprecated an older name; the API reference names its replacement
     */
    @Deprecated
    public Map<String, Object> treatmentStatus(String jobId) {
        return treatmentStatus(jobId, (RequestOptions) null);
    }
}
