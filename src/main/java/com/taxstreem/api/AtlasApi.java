// Written by scripts/generate.py from the TaxStreem API's OpenAPI description (version 1.ec6659a4). Do not edit by hand.
package com.taxstreem.api;

import com.taxstreem.RequestOptions;
import com.taxstreem.client.TaxStreemRuntime;

import java.util.Map;

/** Atlas: double-entry books, reports and financial statements for each merchant. */
public class AtlasApi {
    protected final TaxStreemRuntime runtime;

    public AtlasApi(TaxStreemRuntime runtime) {
        this.runtime = runtime;
    }

    /**
     * List your merchants. <code>GET /v1/atlas/merchants</code>
     *
     * Newest first.
     *
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listMerchants(Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/atlas/merchants", query, null, "none", true, options);
    }

    /**
     * List your merchants. <code>GET /v1/atlas/merchants</code>
     *
     * Newest first.
     *
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listMerchants(Map<String, ?> query) {
        return listMerchants(query, null);
    }

    /**
     * List your merchants. <code>GET /v1/atlas/merchants</code>
     *
     * Newest first.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listMerchants() {
        return listMerchants((Map<String, ?>) null, null);
    }

    /**
     * Create a merchant. <code>POST /v1/atlas/merchants</code>
     *
     * A merchant is one business you serve. A merchant made under Countev or Atlas is the same merchant under both.
     * Free.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createMerchant(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/atlas/merchants", null, body, "optional", true, options);
    }

    /**
     * Create a merchant. <code>POST /v1/atlas/merchants</code>
     *
     * A merchant is one business you serve. A merchant made under Countev or Atlas is the same merchant under both.
     * Free.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createMerchant(Object body) {
        return createMerchant(body, null);
    }

    /**
     * Get a merchant. <code>GET /v1/atlas/merchants/{id}</code>
     *
     * @param id The merchant id (biz_…).
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getMerchant(String id, RequestOptions options) {
        return runtime.call("GET", "/v1/atlas/merchants/" + TaxStreemRuntime.encode(id), null, null, "none", true, options);
    }

    /**
     * Get a merchant. <code>GET /v1/atlas/merchants/{id}</code>
     *
     * @param id The merchant id (biz_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getMerchant(String id) {
        return getMerchant(id, (RequestOptions) null);
    }

    /**
     * Update a merchant. <code>PATCH /v1/atlas/merchants/{id}</code>
     *
     * Only what you send changes.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updateMerchant(String id, Object body, RequestOptions options) {
        return runtime.call("PATCH", "/v1/atlas/merchants/" + TaxStreemRuntime.encode(id), null, body, "optional", true, options);
    }

    /**
     * Update a merchant. <code>PATCH /v1/atlas/merchants/{id}</code>
     *
     * Only what you send changes.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updateMerchant(String id, Object body) {
        return updateMerchant(id, body, null);
    }

    /**
     * Chart of accounts. <code>GET /v1/atlas/merchants/{id}/accounts</code>
     *
     * Every account and heading, with its balance. Free.
     *
     * @param id The merchant id (biz_…).
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> accounts(String id, RequestOptions options) {
        return runtime.call("GET", "/v1/atlas/merchants/" + TaxStreemRuntime.encode(id) + "/accounts", null, null, "none", true, options);
    }

    /**
     * Chart of accounts. <code>GET /v1/atlas/merchants/{id}/accounts</code>
     *
     * Every account and heading, with its balance. Free.
     *
     * @param id The merchant id (biz_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> accounts(String id) {
        return accounts(id, (RequestOptions) null);
    }

    /**
     * Add an account. <code>POST /v1/atlas/merchants/{id}/accounts</code>
     *
     * Under a heading below the top level (for example 6200). It takes the next free code in that heading's block.
     * Free.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createAccount(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/atlas/merchants/" + TaxStreemRuntime.encode(id) + "/accounts", null, body, "optional", true, options);
    }

    /**
     * Add an account. <code>POST /v1/atlas/merchants/{id}/accounts</code>
     *
     * Under a heading below the top level (for example 6200). It takes the next free code in that heading's block.
     * Free.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createAccount(String id, Object body) {
        return createAccount(id, body, null);
    }

    /**
     * Financial statements. <code>POST /v1/atlas/merchants/{id}/reports/financial-statements</code>
     *
     * The full set for the period: financial position, profit or loss, changes in equity, cash flows and notes, with
     * the tax computation. Charged atlas.financial_statements when it is produced.
     *
     * Priced as: atlas.financial_statements.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> financialStatements(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/atlas/merchants/" + TaxStreemRuntime.encode(id) + "/reports/financial-statements", null, body, "none", false, options);
    }

    /**
     * Financial statements. <code>POST /v1/atlas/merchants/{id}/reports/financial-statements</code>
     *
     * The full set for the period: financial position, profit or loss, changes in equity, cash flows and notes, with
     * the tax computation. Charged atlas.financial_statements when it is produced.
     *
     * Priced as: atlas.financial_statements.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> financialStatements(String id, Object body) {
        return financialStatements(id, body, null);
    }

    /**
     * Management accounts. <code>POST /v1/atlas/merchants/{id}/reports/management</code>
     *
     * Income and costs for the period, month by month. Charged atlas.management_report when it is produced.
     *
     * Priced as: atlas.management_report.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> managementReport(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/atlas/merchants/" + TaxStreemRuntime.encode(id) + "/reports/management", null, body, "none", false, options);
    }

    /**
     * Management accounts. <code>POST /v1/atlas/merchants/{id}/reports/management</code>
     *
     * Income and costs for the period, month by month. Charged atlas.management_report when it is produced.
     *
     * Priced as: atlas.management_report.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> managementReport(String id, Object body) {
        return managementReport(id, body, null);
    }

    /**
     * A ledger report. <code>GET /v1/atlas/merchants/{id}/reports/{report}</code>
     *
     * Free. account narrows general-ledger and account-ledger to one account.
     *
     * @param id The merchant id (biz_…).
     * @param report chart-of-accounts, trial-balance, general-ledger, account-ledger, journals, receivables, payables, receivables-aging or…
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> report(String id, String report, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/atlas/merchants/" + TaxStreemRuntime.encode(id) + "/reports/" + TaxStreemRuntime.encode(report), query, null, "none", true, options);
    }

    /**
     * A ledger report. <code>GET /v1/atlas/merchants/{id}/reports/{report}</code>
     *
     * Free. account narrows general-ledger and account-ledger to one account.
     *
     * @param id The merchant id (biz_…).
     * @param report chart-of-accounts, trial-balance, general-ledger, account-ledger, journals, receivables, payables, receivables-aging or…
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> report(String id, String report, Map<String, ?> query) {
        return report(id, report, query, null);
    }

    /**
     * A ledger report. <code>GET /v1/atlas/merchants/{id}/reports/{report}</code>
     *
     * Free. account narrows general-ledger and account-ledger to one account.
     *
     * @param id The merchant id (biz_…).
     * @param report chart-of-accounts, trial-balance, general-ledger, account-ledger, journals, receivables, payables, receivables-aging or…
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> report(String id, String report) {
        return report(id, report, (Map<String, ?>) null, null);
    }

    /**
     * Post a transaction. <code>POST /v1/atlas/merchants/{id}/transactions</code>
     *
     * A balanced double-entry journal in the merchant's ledger. Charged atlas.transaction once it is posted; a
     * repeat with the same Idempotency-Key is not charged again.
     *
     * Priced as: atlas.transaction.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> postTransaction(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/atlas/merchants/" + TaxStreemRuntime.encode(id) + "/transactions", null, body, "optional", true, options);
    }

    /**
     * Post a transaction. <code>POST /v1/atlas/merchants/{id}/transactions</code>
     *
     * A balanced double-entry journal in the merchant's ledger. Charged atlas.transaction once it is posted; a
     * repeat with the same Idempotency-Key is not charged again.
     *
     * Priced as: atlas.transaction.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> postTransaction(String id, Object body) {
        return postTransaction(id, body, null);
    }

    /**
     * Get a transaction. <code>GET /v1/atlas/merchants/{id}/transactions/{ref}</code>
     *
     * @param id The merchant id (biz_…).
     * @param ref The transaction reference (JE-…).
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getTransaction(String id, String ref, RequestOptions options) {
        return runtime.call("GET", "/v1/atlas/merchants/" + TaxStreemRuntime.encode(id) + "/transactions/" + TaxStreemRuntime.encode(ref), null, null, "none", true, options);
    }

    /**
     * Get a transaction. <code>GET /v1/atlas/merchants/{id}/transactions/{ref}</code>
     *
     * @param id The merchant id (biz_…).
     * @param ref The transaction reference (JE-…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getTransaction(String id, String ref) {
        return getTransaction(id, ref, (RequestOptions) null);
    }

    /**
     * Reverse a transaction. <code>POST /v1/atlas/merchants/{id}/transactions/{ref}/reverse</code>
     *
     * Posts the opposite entry. Only transactions you posted can be reversed here; sales and stock are reversed
     * where they were made. Free.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param ref The transaction reference (JE-…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> reverseTransaction(String id, String ref, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/atlas/merchants/" + TaxStreemRuntime.encode(id) + "/transactions/" + TaxStreemRuntime.encode(ref) + "/reverse", null, body, "optional", true, options);
    }

    /**
     * Reverse a transaction. <code>POST /v1/atlas/merchants/{id}/transactions/{ref}/reverse</code>
     *
     * Posts the opposite entry. Only transactions you posted can be reversed here; sales and stock are reversed
     * where they were made. Free.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param ref The transaction reference (JE-…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> reverseTransaction(String id, String ref, Object body) {
        return reverseTransaction(id, ref, body, null);
    }
}
