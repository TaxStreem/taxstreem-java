// Written by scripts/generate.py from the TaxStreem API's OpenAPI description (version 1.ec6659a4). Do not edit by hand.
package com.taxstreem.api;

import com.taxstreem.RequestOptions;
import com.taxstreem.client.TaxStreemRuntime;

import java.util.Map;

/** Connect with TaxStreem: act for businesses that connected your app. */
public class ConnectApi {
    protected final TaxStreemRuntime runtime;

    public ConnectApi(TaxStreemRuntime runtime) {
        this.runtime = runtime;
    }

    /**
     * List your connections. <code>GET /v1/connect/connections</code>
     *
     * The businesses connected to your apps, the active ones unless all=true. Free.
     *
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listConnections(Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/connect/connections", query, null, "none", true, options);
    }

    /**
     * List your connections. <code>GET /v1/connect/connections</code>
     *
     * The businesses connected to your apps, the active ones unless all=true. Free.
     *
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listConnections(Map<String, ?> query) {
        return listConnections(query, null);
    }

    /**
     * List your connections. <code>GET /v1/connect/connections</code>
     *
     * The businesses connected to your apps, the active ones unless all=true. Free.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listConnections() {
        return listConnections((Map<String, ?>) null, null);
    }

    /**
     * Disconnect. <code>DELETE /v1/connect/connections/{id}</code>
     *
     * Ends the connection from your side. The owner can also end it in TaxStreem, under Settings, Connected apps.
     * Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> disconnect(String id, RequestOptions options) {
        return runtime.call("DELETE", "/v1/connect/connections/" + TaxStreemRuntime.encode(id), null, null, "none", false, options);
    }

    /**
     * Disconnect. <code>DELETE /v1/connect/connections/{id}</code>
     *
     * Ends the connection from your side. The owner can also end it in TaxStreem, under Settings, Connected apps.
     * Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> disconnect(String id) {
        return disconnect(id, (RequestOptions) null);
    }

    /**
     * Get a connection. <code>GET /v1/connect/connections/{id}</code>
     *
     * Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getConnection(String id, RequestOptions options) {
        return runtime.call("GET", "/v1/connect/connections/" + TaxStreemRuntime.encode(id), null, null, "none", true, options);
    }

    /**
     * Get a connection. <code>GET /v1/connect/connections/{id}</code>
     *
     * Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getConnection(String id) {
        return getConnection(id, (RequestOptions) null);
    }

    /**
     * List bills. <code>GET /v1/connect/connections/{id}/bills</code>
     *
     * Newest first. Needs books.read. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listBills(String id, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/bills", query, null, "none", true, options);
    }

    /**
     * List bills. <code>GET /v1/connect/connections/{id}/bills</code>
     *
     * Newest first. Needs books.read. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listBills(String id, Map<String, ?> query) {
        return listBills(id, query, null);
    }

    /**
     * List bills. <code>GET /v1/connect/connections/{id}/bills</code>
     *
     * Newest first. Needs books.read. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listBills(String id) {
        return listBills(id, (Map<String, ?>) null, null);
    }

    /**
     * Enter a bill. <code>POST /v1/connect/connections/{id}/bills</code>
     *
     * A supplier's bill in the business's books. Needs records.write. Charged atlas.transaction once; a repeat with
     * the same Idempotency-Key is not charged again.
     *
     * Priced as: atlas.transaction.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createBill(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/bills", null, body, "optional", true, options);
    }

    /**
     * Enter a bill. <code>POST /v1/connect/connections/{id}/bills</code>
     *
     * A supplier's bill in the business's books. Needs records.write. Charged atlas.transaction once; a repeat with
     * the same Idempotency-Key is not charged again.
     *
     * Priced as: atlas.transaction.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createBill(String id, Object body) {
        return createBill(id, body, null);
    }

    /**
     * Get a bill. <code>GET /v1/connect/connections/{id}/bills/{billId}</code>
     *
     * Needs books.read. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param billId The bill id.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getBill(String id, String billId, RequestOptions options) {
        return runtime.call("GET", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/bills/" + TaxStreemRuntime.encode(billId), null, null, "none", true, options);
    }

    /**
     * Get a bill. <code>GET /v1/connect/connections/{id}/bills/{billId}</code>
     *
     * Needs books.read. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param billId The bill id.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getBill(String id, String billId) {
        return getBill(id, billId, (RequestOptions) null);
    }

    /**
     * Pay a bill. <code>POST /v1/connect/connections/{id}/bills/{billId}/payments</code>
     *
     * From the business's wallet (the default) or a record of a bank payment. Needs money.move. When the business
     * approves payments, the payment waits for that approval.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param billId The bill id.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> payBill(String id, String billId, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/bills/" + TaxStreemRuntime.encode(billId) + "/payments", null, body, "optional", true, options);
    }

    /**
     * Pay a bill. <code>POST /v1/connect/connections/{id}/bills/{billId}/payments</code>
     *
     * From the business's wallet (the default) or a record of a bank payment. Needs money.move. When the business
     * approves payments, the payment waits for that approval.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param billId The bill id.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> payBill(String id, String billId, Object body) {
        return payBill(id, billId, body, null);
    }

    /**
     * The business. <code>GET /v1/connect/connections/{id}/business</code>
     *
     * Its name, Tax ID, contacts and VAT settings. Any permission. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> business(String id, RequestOptions options) {
        return runtime.call("GET", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/business", null, null, "none", true, options);
    }

    /**
     * The business. <code>GET /v1/connect/connections/{id}/business</code>
     *
     * Its name, Tax ID, contacts and VAT settings. Any permission. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> business(String id) {
        return business(id, (RequestOptions) null);
    }

    /**
     * Financial statements. <code>POST /v1/connect/connections/{id}/financial-statements</code>
     *
     * The full set for the period: financial position, profit or loss, changes in equity, cash flows and notes, with
     * the tax computation. Needs books.read. Charged atlas.financial_statements.
     *
     * Priced as: atlas.financial_statements.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> financialStatements(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/financial-statements", null, body, "none", false, options);
    }

    /**
     * Financial statements. <code>POST /v1/connect/connections/{id}/financial-statements</code>
     *
     * The full set for the period: financial position, profit or loss, changes in equity, cash flows and notes, with
     * the tax computation. Needs books.read. Charged atlas.financial_statements.
     *
     * Priced as: atlas.financial_statements.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> financialStatements(String id, Object body) {
        return financialStatements(id, body, null);
    }

    /**
     * List invoices. <code>GET /v1/connect/connections/{id}/invoices</code>
     *
     * Newest first. Needs books.read. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listInvoices(String id, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/invoices", query, null, "none", true, options);
    }

    /**
     * List invoices. <code>GET /v1/connect/connections/{id}/invoices</code>
     *
     * Newest first. Needs books.read. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listInvoices(String id, Map<String, ?> query) {
        return listInvoices(id, query, null);
    }

    /**
     * List invoices. <code>GET /v1/connect/connections/{id}/invoices</code>
     *
     * Newest first. Needs books.read. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listInvoices(String id) {
        return listInvoices(id, (Map<String, ?>) null, null);
    }

    /**
     * Raise an invoice. <code>POST /v1/connect/connections/{id}/invoices</code>
     *
     * Issued in the business's books, with VAT worked out line by line. Needs records.write. Charged
     * atlas.transaction once; a repeat with the same Idempotency-Key is not charged again.
     *
     * Priced as: atlas.transaction.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createInvoice(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/invoices", null, body, "optional", true, options);
    }

    /**
     * Raise an invoice. <code>POST /v1/connect/connections/{id}/invoices</code>
     *
     * Issued in the business's books, with VAT worked out line by line. Needs records.write. Charged
     * atlas.transaction once; a repeat with the same Idempotency-Key is not charged again.
     *
     * Priced as: atlas.transaction.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createInvoice(String id, Object body) {
        return createInvoice(id, body, null);
    }

    /**
     * Get an invoice. <code>GET /v1/connect/connections/{id}/invoices/{invoiceId}</code>
     *
     * Needs books.read. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param invoiceId The invoice id.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getInvoice(String id, String invoiceId, RequestOptions options) {
        return runtime.call("GET", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/invoices/" + TaxStreemRuntime.encode(invoiceId), null, null, "none", true, options);
    }

    /**
     * Get an invoice. <code>GET /v1/connect/connections/{id}/invoices/{invoiceId}</code>
     *
     * Needs books.read. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param invoiceId The invoice id.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getInvoice(String id, String invoiceId) {
        return getInvoice(id, invoiceId, (RequestOptions) null);
    }

    /**
     * Send a payout. <code>POST /v1/connect/connections/{id}/payouts</code>
     *
     * Money out of the business's wallet: a withdrawal to its own bank account, an expense paid to someone, or a
     * refund to a customer. Needs money.move. When the business approves payments, it waits for that approval.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createPayout(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/payouts", null, body, "optional", true, options);
    }

    /**
     * Send a payout. <code>POST /v1/connect/connections/{id}/payouts</code>
     *
     * Money out of the business's wallet: a withdrawal to its own bank account, an expense paid to someone, or a
     * refund to a customer. Needs money.move. When the business approves payments, it waits for that approval.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createPayout(String id, Object body) {
        return createPayout(id, body, null);
    }

    /**
     * Get a payout. <code>GET /v1/connect/connections/{id}/payouts/{payoutId}</code>
     *
     * Needs money.move. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param payoutId The payout id.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getPayout(String id, String payoutId, RequestOptions options) {
        return runtime.call("GET", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/payouts/" + TaxStreemRuntime.encode(payoutId), null, null, "none", true, options);
    }

    /**
     * Get a payout. <code>GET /v1/connect/connections/{id}/payouts/{payoutId}</code>
     *
     * Needs money.move. Free.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param payoutId The payout id.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getPayout(String id, String payoutId) {
        return getPayout(id, payoutId, (RequestOptions) null);
    }

    /**
     * A ledger report. <code>GET /v1/connect/connections/{id}/reports/{report}</code>
     *
     * Needs books.read. The ledger reports are free; management (the management accounts, month by month) is charged
     * atlas.management_report.
     *
     * Priced as: atlas.management_report.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param report chart-of-accounts, trial-balance, general-ledger, account-ledger, journals, receivables-ledger, payables-ledger, receiv…
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> report(String id, String report, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/reports/" + TaxStreemRuntime.encode(report), query, null, "none", true, options);
    }

    /**
     * A ledger report. <code>GET /v1/connect/connections/{id}/reports/{report}</code>
     *
     * Needs books.read. The ledger reports are free; management (the management accounts, month by month) is charged
     * atlas.management_report.
     *
     * Priced as: atlas.management_report.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param report chart-of-accounts, trial-balance, general-ledger, account-ledger, journals, receivables-ledger, payables-ledger, receiv…
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> report(String id, String report, Map<String, ?> query) {
        return report(id, report, query, null);
    }

    /**
     * A ledger report. <code>GET /v1/connect/connections/{id}/reports/{report}</code>
     *
     * Needs books.read. The ledger reports are free; management (the management accounts, month by month) is charged
     * atlas.management_report.
     *
     * Priced as: atlas.management_report.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param report chart-of-accounts, trial-balance, general-ledger, account-ledger, journals, receivables-ledger, payables-ledger, receiv…
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> report(String id, String report) {
        return report(id, report, (Map<String, ?>) null, null);
    }

    /**
     * Ask to file a VAT or WHT return. <code>POST /v1/connect/connections/{id}/returns</code>
     *
     * The return for a month waits in the owner's approvals in TaxStreem. Once the owner approves it, Flux files it
     * on the NRS portal. Needs tax.file. flux.return is held from your wallet now, taken once the return is filed,
     * and released if it is refused or fails. Read the return to see where it stands.
     *
     * Priced as: flux.return.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> requestReturn(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/returns", null, body, "optional", true, options);
    }

    /**
     * Ask to file a VAT or WHT return. <code>POST /v1/connect/connections/{id}/returns</code>
     *
     * The return for a month waits in the owner's approvals in TaxStreem. Once the owner approves it, Flux files it
     * on the NRS portal. Needs tax.file. flux.return is held from your wallet now, taken once the return is filed,
     * and released if it is refused or fails. Read the return to see where it stands.
     *
     * Priced as: flux.return.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> requestReturn(String id, Object body) {
        return requestReturn(id, body, null);
    }

    /**
     * Where a return stands. <code>GET /v1/connect/connections/{id}/returns/{returnId}</code>
     *
     * waiting_for_approval, refused, cancelled, filing, filed or failed. The read that first sees it filed takes the
     * held price, and shows charged.
     *
     * Priced as: flux.return.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param returnId The return id.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getReturn(String id, String returnId, RequestOptions options) {
        return runtime.call("GET", "/v1/connect/connections/" + TaxStreemRuntime.encode(id) + "/returns/" + TaxStreemRuntime.encode(returnId), null, null, "none", true, options);
    }

    /**
     * Where a return stands. <code>GET /v1/connect/connections/{id}/returns/{returnId}</code>
     *
     * waiting_for_approval, refused, cancelled, filing, filed or failed. The read that first sees it filed takes the
     * held price, and shows charged.
     *
     * Priced as: flux.return.
     *
     * @param id The connection id (conn_…), from POST /v1/connect/token.
     * @param returnId The return id.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getReturn(String id, String returnId) {
        return getReturn(id, returnId, (RequestOptions) null);
    }

    /**
     * Exchange the code for a connection. <code>POST /v1/connect/token</code>
     *
     * When the owner approves your app, TaxStreem sends them back to your redirect address with ?code=…&amp;state=….
     * Send that code here, with the same redirectUri, within 10 minutes. A code works once. Check state against the
     * one you sent before you use the code. Free.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> token(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/connect/token", null, body, "none", false, options);
    }

    /**
     * Exchange the code for a connection. <code>POST /v1/connect/token</code>
     *
     * When the owner approves your app, TaxStreem sends them back to your redirect address with ?code=…&amp;state=….
     * Send that code here, with the same redirectUri, within 10 minutes. A code works once. Check state against the
     * one you sent before you use the code. Free.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> token(Object body) {
        return token(body, null);
    }
}
