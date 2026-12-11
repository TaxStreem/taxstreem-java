// Written by scripts/generate.py from the TaxStreem API's OpenAPI description (version 1.ec6659a4). Do not edit by hand.
package com.taxstreem.api;

import com.taxstreem.RequestOptions;
import com.taxstreem.client.TaxStreemRuntime;

import java.util.Map;

/** Numen: the tax treatment of transactions, CIT computations and PIT filing packs. */
public class NumenApi {
    protected final TaxStreemRuntime runtime;

    public NumenApi(TaxStreemRuntime runtime) {
        this.runtime = runtime;
    }

    /**
     * Work out a company's CIT. <code>POST /v1/numen/cit/compute</code>
     *
     * One company's companies income tax for a year, from its accounts: disallowed and allowed items, capital
     * allowances, losses, CIT, minimum tax, the development levy, credits and what is payable, with every line of
     * the computation. Answered in the response. Charged cit.annual once per company and year, by the transactions
     * it recorded in the year; working the same year out again, and filing it with Flux, are included. Test keys are
     * never charged.
     *
     * Priced as: cit.annual.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> citCompute(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/numen/cit/compute", null, body, "none", false, options);
    }

    /**
     * Work out a company's CIT. <code>POST /v1/numen/cit/compute</code>
     *
     * One company's companies income tax for a year, from its accounts: disallowed and allowed items, capital
     * allowances, losses, CIT, minimum tax, the development levy, credits and what is payable, with every line of
     * the computation. Answered in the response. Charged cit.annual once per company and year, by the transactions
     * it recorded in the year; working the same year out again, and filing it with Flux, are included. Test keys are
     * never charged.
     *
     * Priced as: cit.annual.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> citCompute(Object body) {
        return citCompute(body, null);
    }

    /**
     * Work out CIT for several companies. <code>POST /v1/numen/cit/compute/batch</code>
     *
     * Up to 20 companies in one call. Each one is worked out, charged and answered on its own, so one refused
     * company never stops the rest.
     *
     * Priced as: cit.annual.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> citComputeBatch(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/numen/cit/compute/batch", null, body, "none", false, options);
    }

    /**
     * Work out CIT for several companies. <code>POST /v1/numen/cit/compute/batch</code>
     *
     * Up to 20 companies in one call. Each one is worked out, charged and answered on its own, so one refused
     * company never stops the rest.
     *
     * Priced as: cit.annual.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> citComputeBatch(Object body) {
        return citComputeBatch(body, null);
    }

    /**
     * Get a CIT computation. <code>GET /v1/numen/cit/compute/{computationId}</code>
     *
     * A computation made earlier with a key of the same environment, as it was answered. Free.
     *
     * @param computationId The computationId you were given.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> citGet(String computationId, RequestOptions options) {
        return runtime.call("GET", "/v1/numen/cit/compute/" + TaxStreemRuntime.encode(computationId), null, null, "none", true, options);
    }

    /**
     * Get a CIT computation. <code>GET /v1/numen/cit/compute/{computationId}</code>
     *
     * A computation made earlier with a key of the same environment, as it was answered. Free.
     *
     * @param computationId The computationId you were given.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> citGet(String computationId) {
        return citGet(computationId, (RequestOptions) null);
    }

    /**
     * Work out a person's PIT. <code>POST /v1/numen/pit/filing-pack</code>
     *
     * From the person's details, statements and transactions, a PIT filing pack: income sorted into categories,
     * reliefs applied, the tax due, a computation document and what the state portal needs. Charged
     * numen.pit.filing_pack once per person and tax year; it includes filing with Flux. For a page that does all of
     * this with the person, see PIT sessions.
     *
     * Priced as: numen.pit.filing_pack.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> pitPack(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/numen/pit/filing-pack", null, body, "required", true, options);
    }

    /**
     * Work out a person's PIT. <code>POST /v1/numen/pit/filing-pack</code>
     *
     * From the person's details, statements and transactions, a PIT filing pack: income sorted into categories,
     * reliefs applied, the tax due, a computation document and what the state portal needs. Charged
     * numen.pit.filing_pack once per person and tax year; it includes filing with Flux. For a page that does all of
     * this with the person, see PIT sessions.
     *
     * Priced as: numen.pit.filing_pack.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> pitPack(Object body) {
        return pitPack(body, null);
    }

    /**
     * Get a PIT filing pack. <code>GET /v1/numen/pit/filing-pack/{packId}</code>
     *
     * The latest version, or the one you ask for, with fresh links to the documents.
     *
     * @param packId The pack_id.
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getPitPack(String packId, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/numen/pit/filing-pack/" + TaxStreemRuntime.encode(packId), query, null, "none", true, options);
    }

    /**
     * Get a PIT filing pack. <code>GET /v1/numen/pit/filing-pack/{packId}</code>
     *
     * The latest version, or the one you ask for, with fresh links to the documents.
     *
     * @param packId The pack_id.
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getPitPack(String packId, Map<String, ?> query) {
        return getPitPack(packId, query, null);
    }

    /**
     * Get a PIT filing pack. <code>GET /v1/numen/pit/filing-pack/{packId}</code>
     *
     * The latest version, or the one you ask for, with fresh links to the documents.
     *
     * @param packId The pack_id.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getPitPack(String packId) {
        return getPitPack(packId, (Map<String, ?>) null, null);
    }

    /**
     * Confirm categories in a PIT pack. <code>PATCH /v1/numen/pit/filing-pack/{packId}/categories</code>
     *
     * Confirm or change what some payments were. The pack is worked out again as a new version. Free.
     *
     * @param packId The pack_id.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> pitCategories(String packId, Object body, RequestOptions options) {
        return runtime.call("PATCH", "/v1/numen/pit/filing-pack/" + TaxStreemRuntime.encode(packId) + "/categories", null, body, "none", false, options);
    }

    /**
     * Confirm categories in a PIT pack. <code>PATCH /v1/numen/pit/filing-pack/{packId}/categories</code>
     *
     * Confirm or change what some payments were. The pack is worked out again as a new version. Free.
     *
     * @param packId The pack_id.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> pitCategories(String packId, Object body) {
        return pitCategories(packId, body, null);
    }

    /**
     * Tax treatment of many transactions. <code>POST /v1/numen/transaction-tax-treatment/batch</code>
     *
     * Send transactions as one flat list (up to 500) or grouped by business. Charged numens.transaction for each.
     * Results come to your webhook in parts, then a completed event.
     *
     * Priced as: numens.transaction.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> treatBatch(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/numen/transaction-tax-treatment/batch", null, body, "required", true, options);
    }

    /**
     * Tax treatment of many transactions. <code>POST /v1/numen/transaction-tax-treatment/batch</code>
     *
     * Send transactions as one flat list (up to 500) or grouped by business. Charged numens.transaction for each.
     * Results come to your webhook in parts, then a completed event.
     *
     * Priced as: numens.transaction.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> treatBatch(Object body) {
        return treatBatch(body, null);
    }

    /**
     * Whether a job is still running. <code>GET /v1/numen/transaction-tax-treatment/batch/{job_id}/status</code>
     *
     * The results themselves come to your webhook.
     *
     * @param jobId The jobId you were given.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> batchStatus(String jobId, RequestOptions options) {
        return runtime.call("GET", "/v1/numen/transaction-tax-treatment/batch/" + TaxStreemRuntime.encode(jobId) + "/status", null, null, "none", true, options);
    }

    /**
     * Whether a job is still running. <code>GET /v1/numen/transaction-tax-treatment/batch/{job_id}/status</code>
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
     * Tax treatment of a transaction. <code>POST /v1/numen/transaction-tax-treatment/single</code>
     *
     * How one business transaction is treated for tax: its category, VAT and WHT, and whether it is deductible.
     * Charged numens.transaction once it is treated. The result comes to your webhook.
     *
     * Priced as: numens.transaction.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> treatSingle(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/numen/transaction-tax-treatment/single", null, body, "required", true, options);
    }

    /**
     * Tax treatment of a transaction. <code>POST /v1/numen/transaction-tax-treatment/single</code>
     *
     * How one business transaction is treated for tax: its category, VAT and WHT, and whether it is deductible.
     * Charged numens.transaction once it is treated. The result comes to your webhook.
     *
     * Priced as: numens.transaction.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> treatSingle(Object body) {
        return treatSingle(body, null);
    }
}
