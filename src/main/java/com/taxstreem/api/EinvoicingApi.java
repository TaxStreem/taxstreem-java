// Written by scripts/generate.py from the TaxStreem API's OpenAPI description (version 1.ec6659a4). Do not edit by hand.
package com.taxstreem.api;

import com.taxstreem.RequestOptions;
import com.taxstreem.client.TaxStreemRuntime;

import java.util.Map;

/** E-invoicing: invoices validated, signed and cleared with the NRS. */
public class EinvoicingApi {
    protected final TaxStreemRuntime runtime;

    public EinvoicingApi(TaxStreemRuntime runtime) {
        this.runtime = runtime;
    }

    /**
     * Search NRS entities. <code>GET /v1/einvoicing/entities</code>
     *
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> entities(Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/einvoicing/entities", query, null, "none", true, options);
    }

    /**
     * Search NRS entities. <code>GET /v1/einvoicing/entities</code>
     *
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> entities(Map<String, ?> query) {
        return entities(query, null);
    }

    /**
     * Search NRS entities. <code>GET /v1/einvoicing/entities</code>
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> entities() {
        return entities((Map<String, ?>) null, null);
    }

    /**
     * An NRS entity. <code>GET /v1/einvoicing/entities/{id}</code>
     *
     * @param id The entity's id at NRS.
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> entity(String id, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/einvoicing/entities/" + TaxStreemRuntime.encode(id), query, null, "none", true, options);
    }

    /**
     * An NRS entity. <code>GET /v1/einvoicing/entities/{id}</code>
     *
     * @param id The entity's id at NRS.
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> entity(String id, Map<String, ?> query) {
        return entity(id, query, null);
    }

    /**
     * An NRS entity. <code>GET /v1/einvoicing/entities/{id}</code>
     *
     * @param id The entity's id at NRS.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> entity(String id) {
        return entity(id, (Map<String, ?>) null, null);
    }

    /**
     * Search a merchant's invoices. <code>GET /v1/einvoicing/invoices</code>
     *
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> searchInvoices(Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/einvoicing/invoices", query, null, "none", true, options);
    }

    /**
     * Search a merchant's invoices. <code>GET /v1/einvoicing/invoices</code>
     *
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> searchInvoices(Map<String, ?> query) {
        return searchInvoices(query, null);
    }

    /**
     * Search a merchant's invoices. <code>GET /v1/einvoicing/invoices</code>
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> searchInvoices() {
        return searchInvoices((Map<String, ?>) null, null);
    }

    /**
     * Sign an invoice. <code>POST /v1/einvoicing/invoices/sign</code>
     *
     * NRS signs (clears) the invoice. Charged einvoicing.invoice once per IRN, only when NRS signs it; sending the
     * same IRN again is not charged again. With the merchant's crypto keys, the QR code comes back too. If NRS does
     * not answer, ask /invoices/{irn}/confirm before sending it again.
     *
     * Priced as: einvoicing.invoice.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> signInvoice(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/einvoicing/invoices/sign", null, body, "none", false, options);
    }

    /**
     * Sign an invoice. <code>POST /v1/einvoicing/invoices/sign</code>
     *
     * NRS signs (clears) the invoice. Charged einvoicing.invoice once per IRN, only when NRS signs it; sending the
     * same IRN again is not charged again. With the merchant's crypto keys, the QR code comes back too. If NRS does
     * not answer, ask /invoices/{irn}/confirm before sending it again.
     *
     * Priced as: einvoicing.invoice.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> signInvoice(Object body) {
        return signInvoice(body, null);
    }

    /**
     * Validate an invoice with NRS. <code>POST /v1/einvoicing/invoices/validate</code>
     *
     * NRS checks the invoice without signing it. Free.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> validateInvoice(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/einvoicing/invoices/validate", null, body, "none", false, options);
    }

    /**
     * Validate an invoice with NRS. <code>POST /v1/einvoicing/invoices/validate</code>
     *
     * NRS checks the invoice without signing it. Free.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> validateInvoice(Object body) {
        return validateInvoice(body, null);
    }

    /**
     * Confirm an invoice at NRS. <code>GET /v1/einvoicing/invoices/{irn}/confirm</code>
     *
     * Whether NRS has the invoice signed.
     *
     * @param irn The invoice's IRN.
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> confirmInvoice(String irn, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/einvoicing/invoices/" + TaxStreemRuntime.encode(irn) + "/confirm", query, null, "none", true, options);
    }

    /**
     * Confirm an invoice at NRS. <code>GET /v1/einvoicing/invoices/{irn}/confirm</code>
     *
     * Whether NRS has the invoice signed.
     *
     * @param irn The invoice's IRN.
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> confirmInvoice(String irn, Map<String, ?> query) {
        return confirmInvoice(irn, query, null);
    }

    /**
     * Confirm an invoice at NRS. <code>GET /v1/einvoicing/invoices/{irn}/confirm</code>
     *
     * Whether NRS has the invoice signed.
     *
     * @param irn The invoice's IRN.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> confirmInvoice(String irn) {
        return confirmInvoice(irn, (Map<String, ?>) null, null);
    }

    /**
     * Download a signed invoice. <code>GET /v1/einvoicing/invoices/{irn}/download</code>
     *
     * @param irn The invoice's IRN.
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> downloadInvoice(String irn, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/einvoicing/invoices/" + TaxStreemRuntime.encode(irn) + "/download", query, null, "none", true, options);
    }

    /**
     * Download a signed invoice. <code>GET /v1/einvoicing/invoices/{irn}/download</code>
     *
     * @param irn The invoice's IRN.
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> downloadInvoice(String irn, Map<String, ?> query) {
        return downloadInvoice(irn, query, null);
    }

    /**
     * Download a signed invoice. <code>GET /v1/einvoicing/invoices/{irn}/download</code>
     *
     * @param irn The invoice's IRN.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> downloadInvoice(String irn) {
        return downloadInvoice(irn, (Map<String, ?>) null, null);
    }

    /**
     * Update an invoice's payment status. <code>PATCH /v1/einvoicing/invoices/{irn}/payment</code>
     *
     * @param irn The invoice's IRN.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updatePayment(String irn, Object body, RequestOptions options) {
        return runtime.call("PATCH", "/v1/einvoicing/invoices/" + TaxStreemRuntime.encode(irn) + "/payment", null, body, "none", false, options);
    }

    /**
     * Update an invoice's payment status. <code>PATCH /v1/einvoicing/invoices/{irn}/payment</code>
     *
     * @param irn The invoice's IRN.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updatePayment(String irn, Object body) {
        return updatePayment(irn, body, null);
    }

    /**
     * A QR code to pay an invoice. <code>POST /v1/einvoicing/invoices/{irn}/payment-qr</code>
     *
     * A dynamic EMVCo (NIBSS NQR) code for the amount, carrying the IRN, from the merchant's NQR registration.
     * Nothing is sent to NRS. Free.
     *
     * @param irn The invoice's IRN.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> paymentQr(String irn, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/einvoicing/invoices/" + TaxStreemRuntime.encode(irn) + "/payment-qr", null, body, "none", false, options);
    }

    /**
     * A QR code to pay an invoice. <code>POST /v1/einvoicing/invoices/{irn}/payment-qr</code>
     *
     * A dynamic EMVCo (NIBSS NQR) code for the amount, carrying the IRN, from the merchant's NQR registration.
     * Nothing is sent to NRS. Free.
     *
     * @param irn The invoice's IRN.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> paymentQr(String irn, Object body) {
        return paymentQr(irn, body, null);
    }

    /**
     * NRS's QR code for an invoice. <code>POST /v1/einvoicing/invoices/{irn}/qr</code>
     *
     * Needs the merchant's crypto keys. Free.
     *
     * @param irn The invoice's IRN.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> qr(String irn, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/einvoicing/invoices/" + TaxStreemRuntime.encode(irn) + "/qr", null, body, "none", false, options);
    }

    /**
     * NRS's QR code for an invoice. <code>POST /v1/einvoicing/invoices/{irn}/qr</code>
     *
     * Needs the merchant's crypto keys. Free.
     *
     * @param irn The invoice's IRN.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> qr(String irn, Object body) {
        return qr(irn, body, null);
    }

    /**
     * Confirm receipt of a sent invoice. <code>PATCH /v1/einvoicing/invoices/{irn}/transmit</code>
     *
     * For the buyer's side.
     *
     * @param irn The invoice's IRN.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> confirmTransmission(String irn, Object body, RequestOptions options) {
        return runtime.call("PATCH", "/v1/einvoicing/invoices/" + TaxStreemRuntime.encode(irn) + "/transmit", null, body, "none", false, options);
    }

    /**
     * Confirm receipt of a sent invoice. <code>PATCH /v1/einvoicing/invoices/{irn}/transmit</code>
     *
     * For the buyer's side.
     *
     * @param irn The invoice's IRN.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> confirmTransmission(String irn, Object body) {
        return confirmTransmission(irn, body, null);
    }

    /**
     * Send a signed invoice to the buyer. <code>POST /v1/einvoicing/invoices/{irn}/transmit</code>
     *
     * @param irn The invoice's IRN.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> transmit(String irn, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/einvoicing/invoices/" + TaxStreemRuntime.encode(irn) + "/transmit", null, body, "none", false, options);
    }

    /**
     * Send a signed invoice to the buyer. <code>POST /v1/einvoicing/invoices/{irn}/transmit</code>
     *
     * @param irn The invoice's IRN.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> transmit(String irn, Object body) {
        return transmit(irn, body, null);
    }

    /**
     * Make an IRN. <code>POST /v1/einvoicing/irn</code>
     *
     * From the invoice number, the merchant's Service ID and the issue date, as NRS's template has it. Nothing is
     * sent to NRS. Free.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> makeIrn(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/einvoicing/irn", null, body, "none", false, options);
    }

    /**
     * Make an IRN. <code>POST /v1/einvoicing/irn</code>
     *
     * From the invoice number, the merchant's Service ID and the issue date, as NRS's template has it. Nothing is
     * sent to NRS. Free.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> makeIrn(Object body) {
        return makeIrn(body, null);
    }

    /**
     * Check an IRN with NRS. <code>POST /v1/einvoicing/irn/validate</code>
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> validateIrn(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/einvoicing/irn/validate", null, body, "none", false, options);
    }

    /**
     * Check an IRN with NRS. <code>POST /v1/einvoicing/irn/validate</code>
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> validateIrn(Object body) {
        return validateIrn(body, null);
    }

    /**
     * List your merchants. <code>GET /v1/einvoicing/merchants</code>
     *
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listMerchants(RequestOptions options) {
        return runtime.call("GET", "/v1/einvoicing/merchants", null, null, "none", true, options);
    }

    /**
     * List your merchants. <code>GET /v1/einvoicing/merchants</code>
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listMerchants() {
        return listMerchants((RequestOptions) null);
    }

    /**
     * Register a merchant. <code>POST /v1/einvoicing/merchants</code>
     *
     * A business whose invoices you sign, with its own NRS keys. The keys are checked with NRS straight away. Test
     * keys register the merchant on NRS's sandbox. Free.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createMerchant(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/einvoicing/merchants", null, body, "none", false, options);
    }

    /**
     * Register a merchant. <code>POST /v1/einvoicing/merchants</code>
     *
     * A business whose invoices you sign, with its own NRS keys. The keys are checked with NRS straight away. Test
     * keys register the merchant on NRS's sandbox. Free.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createMerchant(Object body) {
        return createMerchant(body, null);
    }

    /**
     * Remove a merchant. <code>DELETE /v1/einvoicing/merchants/{id}</code>
     *
     * Its keys are deleted. Invoices already signed stay with NRS.
     *
     * @param id The merchant (mer_…).
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> removeMerchant(String id, RequestOptions options) {
        return runtime.call("DELETE", "/v1/einvoicing/merchants/" + TaxStreemRuntime.encode(id), null, null, "none", false, options);
    }

    /**
     * Remove a merchant. <code>DELETE /v1/einvoicing/merchants/{id}</code>
     *
     * Its keys are deleted. Invoices already signed stay with NRS.
     *
     * @param id The merchant (mer_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> removeMerchant(String id) {
        return removeMerchant(id, (RequestOptions) null);
    }

    /**
     * Get a merchant. <code>GET /v1/einvoicing/merchants/{id}</code>
     *
     * @param id The merchant (mer_…).
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getMerchant(String id, RequestOptions options) {
        return runtime.call("GET", "/v1/einvoicing/merchants/" + TaxStreemRuntime.encode(id), null, null, "none", true, options);
    }

    /**
     * Get a merchant. <code>GET /v1/einvoicing/merchants/{id}</code>
     *
     * @param id The merchant (mer_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getMerchant(String id) {
        return getMerchant(id, (RequestOptions) null);
    }

    /**
     * Change a merchant. <code>PATCH /v1/einvoicing/merchants/{id}</code>
     *
     * Change the name or reference, or replace the NRS keys (checked with NRS again).
     *
     * @param id The merchant (mer_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updateMerchant(String id, Object body, RequestOptions options) {
        return runtime.call("PATCH", "/v1/einvoicing/merchants/" + TaxStreemRuntime.encode(id), null, body, "none", false, options);
    }

    /**
     * Change a merchant. <code>PATCH /v1/einvoicing/merchants/{id}</code>
     *
     * Change the name or reference, or replace the NRS keys (checked with NRS again).
     *
     * @param id The merchant (mer_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updateMerchant(String id, Object body) {
        return updateMerchant(id, body, null);
    }

    /**
     * Report VAT after payment. <code>POST /v1/einvoicing/reports/vat-postpayment</code>
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> vatPostPayment(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/einvoicing/reports/vat-postpayment", null, body, "none", false, options);
    }

    /**
     * Report VAT after payment. <code>POST /v1/einvoicing/reports/vat-postpayment</code>
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> vatPostPayment(Object body) {
        return vatPostPayment(body, null);
    }

    /**
     * An NRS code list. <code>GET /v1/einvoicing/resources/{list}</code>
     *
     * The codes NRS accepts in an invoice. Free; kept for a while, so repeat calls are quick.
     *
     * @param list One of countries, currencies, tax-categories, payment-means, invoice-types, services-codes, vat-exemptions, hs-codes, s…
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> resources(String list, RequestOptions options) {
        return runtime.call("GET", "/v1/einvoicing/resources/" + TaxStreemRuntime.encode(list), null, null, "none", true, options);
    }

    /**
     * An NRS code list. <code>GET /v1/einvoicing/resources/{list}</code>
     *
     * The codes NRS accepts in an invoice. Free; kept for a while, so repeat calls are quick.
     *
     * @param list One of countries, currencies, tax-categories, payment-means, invoice-types, services-codes, vat-exemptions, hs-codes, s…
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> resources(String list) {
        return resources(list, (RequestOptions) null);
    }

    /**
     * Look up sent invoices by TIN. <code>GET /v1/einvoicing/transmit/lookup/tin/{tin}</code>
     *
     * @param tin The other party's TIN.
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> lookupTin(String tin, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/einvoicing/transmit/lookup/tin/" + TaxStreemRuntime.encode(tin), query, null, "none", true, options);
    }

    /**
     * Look up sent invoices by TIN. <code>GET /v1/einvoicing/transmit/lookup/tin/{tin}</code>
     *
     * @param tin The other party's TIN.
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> lookupTin(String tin, Map<String, ?> query) {
        return lookupTin(tin, query, null);
    }

    /**
     * Look up sent invoices by TIN. <code>GET /v1/einvoicing/transmit/lookup/tin/{tin}</code>
     *
     * @param tin The other party's TIN.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> lookupTin(String tin) {
        return lookupTin(tin, (Map<String, ?>) null, null);
    }

    /**
     * Look up a sent invoice by IRN. <code>GET /v1/einvoicing/transmit/lookup/{irn}</code>
     *
     * @param irn The invoice's IRN.
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> lookupIrn(String irn, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/einvoicing/transmit/lookup/" + TaxStreemRuntime.encode(irn), query, null, "none", true, options);
    }

    /**
     * Look up a sent invoice by IRN. <code>GET /v1/einvoicing/transmit/lookup/{irn}</code>
     *
     * @param irn The invoice's IRN.
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> lookupIrn(String irn, Map<String, ?> query) {
        return lookupIrn(irn, query, null);
    }

    /**
     * Look up a sent invoice by IRN. <code>GET /v1/einvoicing/transmit/lookup/{irn}</code>
     *
     * @param irn The invoice's IRN.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> lookupIrn(String irn) {
        return lookupIrn(irn, (Map<String, ?>) null, null);
    }
}
