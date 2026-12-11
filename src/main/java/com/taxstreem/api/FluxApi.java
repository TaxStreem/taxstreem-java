// Written by scripts/generate.py from the TaxStreem API's OpenAPI description (version 1.ec6659a4). Do not edit by hand.
package com.taxstreem.api;

import com.taxstreem.RequestOptions;
import com.taxstreem.client.TaxStreemRuntime;

import java.util.Map;

/** Flux: VAT, WHT and CIT returns with the NRS; PIT, PAYE, WHT and annual returns with LIRS. */
public class FluxApi {
    protected final TaxStreemRuntime runtime;

    public FluxApi(TaxStreemRuntime runtime) {
        this.runtime = runtime;
    }

    /**
     * File a CIT return. <code>POST /v1/flux/cit-filing/single</code>
     *
     * Files a company's annual CIT return with the NRS from a computation you made with POST /v1/numen/cit/compute.
     * Flux is connected to the NRS portal: it fills the NRS CIT workbook from your schedule, files it and reports
     * back. Included in the annual CIT price. The result comes to your webhook as developer.filing.completion or
     * developer.filing.failed with taxType CIT. Sending the same filingId again returns the first answer.
     *
     * Priced as: flux.cit.filing.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> citSingle(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/cit-filing/single", null, body, "none", true, options);
    }

    /**
     * File a CIT return. <code>POST /v1/flux/cit-filing/single</code>
     *
     * Files a company's annual CIT return with the NRS from a computation you made with POST /v1/numen/cit/compute.
     * Flux is connected to the NRS portal: it fills the NRS CIT workbook from your schedule, files it and reports
     * back. Included in the annual CIT price. The result comes to your webhook as developer.filing.completion or
     * developer.filing.failed with taxType CIT. Sending the same filingId again returns the first answer.
     *
     * Priced as: flux.cit.filing.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> citSingle(Object body) {
        return citSingle(body, null);
    }

    /**
     * File a company's annual returns. <code>POST /v1/flux/company-filing/annual-returns</code>
     *
     * Uploads the annual, projection, WHT and schedule returns for a year (due 31 January for the year before). The
     * year is filed only with confirm: true, which makes the declaration and cannot be taken back; send the returns
     * first, then confirm on its own filingId if you want a look in between. The state keeps the returns it refuses
     * with its own error report, which comes back as a link. Charged flux.state.annual_returns when the declaration
     * files the year. Seal the company's state portal login ({ payerId: "C-…", password }) with your shared secret
     * (AES-256-GCM). It is used for this call, held seal…
     *
     * Priced as: flux.state.annual_returns.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> companyAnnualReturns(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/company-filing/annual-returns", null, body, "none", true, options);
    }

    /**
     * File a company's annual returns. <code>POST /v1/flux/company-filing/annual-returns</code>
     *
     * Uploads the annual, projection, WHT and schedule returns for a year (due 31 January for the year before). The
     * year is filed only with confirm: true, which makes the declaration and cannot be taken back; send the returns
     * first, then confirm on its own filingId if you want a look in between. The state keeps the returns it refuses
     * with its own error report, which comes back as a link. Charged flux.state.annual_returns when the declaration
     * files the year. Seal the company's state portal login ({ payerId: "C-…", password }) with your shared secret
     * (AES-256-GCM). It is used for this call, held seal…
     *
     * Priced as: flux.state.annual_returns.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> companyAnnualReturns(Object body) {
        return companyAnnualReturns(body, null);
    }

    /**
     * After a company filing. <code>POST /v1/flux/company-filing/operations</code>
     *
     * check: test a company's portal login (needs encryptedPayload). pay_account: the account to pay a bill into,
     * from TechPay or else Remita; TaxStreem never pays. status: whether the bill is paid. receipt: the official
     * LIRS receipt for a bill paid through the account pay_account gave. pay_account, status and receipt need the
     * filingId and the billReference. The answer comes to your webhook. Free.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> companyOperation(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/company-filing/operations", null, body, "none", false, options);
    }

    /**
     * After a company filing. <code>POST /v1/flux/company-filing/operations</code>
     *
     * check: test a company's portal login (needs encryptedPayload). pay_account: the account to pay a bill into,
     * from TechPay or else Remita; TaxStreem never pays. status: whether the bill is paid. receipt: the official
     * LIRS receipt for a bill paid through the account pay_account gave. pay_account, status and receipt need the
     * filingId and the billReference. The answer comes to your webhook. Free.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> companyOperation(Object body) {
        return companyOperation(body, null);
    }

    /**
     * File a company's PAYE. <code>POST /v1/flux/company-filing/paye</code>
     *
     * Uploads the company's payroll for the month (the state needs it with every PAYE filing), waits for the state
     * to process it, raises the PAYE bill and puts back any director the upload turned into an employer. States:
     * lagos. Progress and the result come to your webhook as developer.state.filing.update, with LIRS's schedule for
     * the bill and the bill itself as links. After it succeeds the company's tax profile is read again, free
     * (developer.tax_profile.updated). Charged flux.state.paye when the bill is raised. Seal the company's state
     * portal login ({ payerId: "C-…", password }) with your shared s…
     *
     * Priced as: flux.state.paye.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> companyPaye(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/company-filing/paye", null, body, "none", true, options);
    }

    /**
     * File a company's PAYE. <code>POST /v1/flux/company-filing/paye</code>
     *
     * Uploads the company's payroll for the month (the state needs it with every PAYE filing), waits for the state
     * to process it, raises the PAYE bill and puts back any director the upload turned into an employer. States:
     * lagos. Progress and the result come to your webhook as developer.state.filing.update, with LIRS's schedule for
     * the bill and the bill itself as links. After it succeeds the company's tax profile is read again, free
     * (developer.tax_profile.updated). Charged flux.state.paye when the bill is raised. Seal the company's state
     * portal login ({ payerId: "C-…", password }) with your shared s…
     *
     * Priced as: flux.state.paye.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> companyPaye(Object body) {
        return companyPaye(body, null);
    }

    /**
     * Raise a company's WHT bills. <code>POST /v1/flux/company-filing/wht</code>
     *
     * One bill per WHT head and period, with its beneficiaries (rows or an https CSV in the state's template) or,
     * for the four heads that take one, an amount. Send rate (from Numen) and every row's tax must match its gross
     * at that rate. Charged flux.state.wht for each bill raised. Results and documents come as
     * developer.state.filing.update. Seal the company's state portal login ({ payerId: "C-…", password }) with your
     * shared secret (AES-256-GCM). It is used for this call, held sealed until the filing finishes for the profile
     * read that follows it, and never stored otherwise.
     *
     * Priced as: flux.state.wht.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> companyWht(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/company-filing/wht", null, body, "none", true, options);
    }

    /**
     * Raise a company's WHT bills. <code>POST /v1/flux/company-filing/wht</code>
     *
     * One bill per WHT head and period, with its beneficiaries (rows or an https CSV in the state's template) or,
     * for the four heads that take one, an amount. Send rate (from Numen) and every row's tax must match its gross
     * at that rate. Charged flux.state.wht for each bill raised. Results and documents come as
     * developer.state.filing.update. Seal the company's state portal login ({ payerId: "C-…", password }) with your
     * shared secret (AES-256-GCM). It is used for this call, held sealed until the filing finishes for the profile
     * read that follows it, and never stored otherwise.
     *
     * Priced as: flux.state.wht.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> companyWht(Object body) {
        return companyWht(body, null);
    }

    /**
     * File many PIT returns. <code>POST /v1/flux/pit-filing/batch</code>
     *
     * Up to 100; each is checked before any is started and filed on its own.
     *
     * Priced as: flux.pit.filing.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> pitBatch(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/pit-filing/batch", null, body, "none", true, options);
    }

    /**
     * File many PIT returns. <code>POST /v1/flux/pit-filing/batch</code>
     *
     * Up to 100; each is checked before any is started and filed on its own.
     *
     * Priced as: flux.pit.filing.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> pitBatch(Object body) {
        return pitBatch(body, null);
    }

    /**
     * After a PIT filing. <code>POST /v1/flux/pit-filing/operations</code>
     *
     * check: test a portal login. bill: raise the bill for a filed return. pay_account: the account to pay the bill
     * into. status: whether the bill is paid. tcc_check and tcc_apply: the tax clearance certificate. Every
     * operation except check needs the filingId of a filed return. pay_account needs the taxpayer's email and
     * Nigerian mobile number, which the payment gateway asks for: the taxpayer given at filing, or contact { email,
     * phone } here. The answer comes to your webhook. Seal the login with your shared secret (AES-256-GCM, as the
     * integration guide shows). It is used for this call and never stor…
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> pitOperation(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/pit-filing/operations", null, body, "none", false, options);
    }

    /**
     * After a PIT filing. <code>POST /v1/flux/pit-filing/operations</code>
     *
     * check: test a portal login. bill: raise the bill for a filed return. pay_account: the account to pay the bill
     * into. status: whether the bill is paid. tcc_check and tcc_apply: the tax clearance certificate. Every
     * operation except check needs the filingId of a filed return. pay_account needs the taxpayer's email and
     * Nigerian mobile number, which the payment gateway asks for: the taxpayer given at filing, or contact { email,
     * phone } here. The answer comes to your webhook. Seal the login with your shared secret (AES-256-GCM, as the
     * integration guide shows). It is used for this call and never stor…
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> pitOperation(Object body) {
        return pitOperation(body, null);
    }

    /**
     * File a PIT return. <code>POST /v1/flux/pit-filing/single</code>
     *
     * Files one person's PIT return on their state tax portal from a ready PIT filing pack (Numen). States: lagos.
     * Included in numen.pit.filing_pack. Progress comes to your webhook as developer.pit.filing.update. Seal the
     * login with your shared secret (AES-256-GCM, as the integration guide shows). It is used for this call and
     * never stored. The filingId is your idempotency key.
     *
     * Priced as: flux.pit.filing.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> pitSingle(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/pit-filing/single", null, body, "none", true, options);
    }

    /**
     * File a PIT return. <code>POST /v1/flux/pit-filing/single</code>
     *
     * Files one person's PIT return on their state tax portal from a ready PIT filing pack (Numen). States: lagos.
     * Included in numen.pit.filing_pack. Progress comes to your webhook as developer.pit.filing.update. Seal the
     * login with your shared secret (AES-256-GCM, as the integration guide shows). It is used for this call and
     * never stored. The filingId is your idempotency key.
     *
     * Priced as: flux.pit.filing.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> pitSingle(Object body) {
        return pitSingle(body, null);
    }

    /**
     * Read a tax profile. <code>POST /v1/flux/tax-profile</code>
     *
     * Reads a company's or a person's tax profile from the state portal, changing nothing there: registration and
     * tax station, directors and payroll (company), returns filed by year, bills and what is unpaid, periods due
     * with their due dates, what still stops a tax clearance certificate, and copies of the certificates issued. The
     * result comes to your webhook as developer.tax_profile.updated and stays readable with GET. A section the state
     * would not show is named in failedSections and keeps its last value. Charged flux.state.profile when it is
     * read; the read after each company filing is free. Seal t…
     *
     * Priced as: flux.state.profile.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> taxProfileRead(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/tax-profile", null, body, "none", false, options);
    }

    /**
     * Read a tax profile. <code>POST /v1/flux/tax-profile</code>
     *
     * Reads a company's or a person's tax profile from the state portal, changing nothing there: registration and
     * tax station, directors and payroll (company), returns filed by year, bills and what is unpaid, periods due
     * with their due dates, what still stops a tax clearance certificate, and copies of the certificates issued. The
     * result comes to your webhook as developer.tax_profile.updated and stays readable with GET. A section the state
     * would not show is named in failedSections and keeps its last value. Charged flux.state.profile when it is
     * read; the read after each company filing is free. Seal t…
     *
     * Priced as: flux.state.profile.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> taxProfileRead(Object body) {
        return taxProfileRead(body, null);
    }

    /**
     * Get a tax profile. <code>GET /v1/flux/tax-profile/{filerRef}</code>
     *
     * The taxpayer's tax profile as last read, with its TCC copies as links valid for 24 hours. Free.
     *
     * @param filerRef Your ID for the taxpayer.
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> taxProfileGet(String filerRef, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/flux/tax-profile/" + TaxStreemRuntime.encode(filerRef), query, null, "none", true, options);
    }

    /**
     * Get a tax profile. <code>GET /v1/flux/tax-profile/{filerRef}</code>
     *
     * The taxpayer's tax profile as last read, with its TCC copies as links valid for 24 hours. Free.
     *
     * @param filerRef Your ID for the taxpayer.
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> taxProfileGet(String filerRef, Map<String, ?> query) {
        return taxProfileGet(filerRef, query, null);
    }

    /**
     * Get a tax profile. <code>GET /v1/flux/tax-profile/{filerRef}</code>
     *
     * The taxpayer's tax profile as last read, with its TCC copies as links valid for 24 hours. Free.
     *
     * @param filerRef Your ID for the taxpayer.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> taxProfileGet(String filerRef) {
        return taxProfileGet(filerRef, (Map<String, ?>) null, null);
    }

    /**
     * Look up a company by RC number. <code>GET /v1/flux/validate/rc/{rc}</code>
     *
     * The business as the CAC register has it. Charged flux.validation for each completed lookup, found or not.
     * X-Credits-Used and X-Credits-Remaining headers say what it cost. On the sandbox, RC 1234567 finds a test
     * company and anything else finds nothing.
     *
     * Priced as: flux.validation.
     *
     * @param rc The CAC registration number.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> validateRc(String rc, RequestOptions options) {
        return runtime.call("GET", "/v1/flux/validate/rc/" + TaxStreemRuntime.encode(rc), null, null, "none", true, options);
    }

    /**
     * Look up a company by RC number. <code>GET /v1/flux/validate/rc/{rc}</code>
     *
     * The business as the CAC register has it. Charged flux.validation for each completed lookup, found or not.
     * X-Credits-Used and X-Credits-Remaining headers say what it cost. On the sandbox, RC 1234567 finds a test
     * company and anything else finds nothing.
     *
     * Priced as: flux.validation.
     *
     * @param rc The CAC registration number.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> validateRc(String rc) {
        return validateRc(rc, (RequestOptions) null);
    }

    /**
     * Look up a business by Tax ID. <code>GET /v1/flux/validate/taxid/{taxId}</code>
     *
     * The business as the CAC register has it. Charged flux.validation for each completed lookup, found or not.
     * X-Credits-Used and X-Credits-Remaining headers say what it cost. On the sandbox, Tax ID 1234567890123 finds a
     * test company and anything else finds nothing.
     *
     * Priced as: flux.validation.
     *
     * @param taxId The Tax ID.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> validateTaxId(String taxId, RequestOptions options) {
        return runtime.call("GET", "/v1/flux/validate/taxid/" + TaxStreemRuntime.encode(taxId), null, null, "none", true, options);
    }

    /**
     * Look up a business by Tax ID. <code>GET /v1/flux/validate/taxid/{taxId}</code>
     *
     * The business as the CAC register has it. Charged flux.validation for each completed lookup, found or not.
     * X-Credits-Used and X-Credits-Remaining headers say what it cost. On the sandbox, Tax ID 1234567890123 finds a
     * test company and anything else finds nothing.
     *
     * Priced as: flux.validation.
     *
     * @param taxId The Tax ID.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> validateTaxId(String taxId) {
        return validateTaxId(taxId, (RequestOptions) null);
    }

    /**
     * File many VAT returns. <code>POST /v1/flux/vat-filing/batch</code>
     *
     * The same as a single filing for each item; each is filed on its own.
     *
     * Priced as: flux.return, flux.line_item.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> vatBatch(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/vat-filing/batch", null, body, "none", true, options);
    }

    /**
     * File many VAT returns. <code>POST /v1/flux/vat-filing/batch</code>
     *
     * The same as a single filing for each item; each is filed on its own.
     *
     * Priced as: flux.return, flux.line_item.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> vatBatch(Object body) {
        return vatBatch(body, null);
    }

    /**
     * File a VAT return. <code>POST /v1/flux/vat-filing/single</code>
     *
     * Files the month's VAT return on the business's tax portal. Send the sales and purchases (the schedule is built
     * from them) or a scheduleUrl to a workbook you made, not both. Charged flux.return for the return and
     * flux.line_item for each schedule row. Seal the login with your shared secret (AES-256-GCM, as the integration
     * guide shows). It is used for this call and never stored. The filingId is your idempotency key.
     *
     * Priced as: flux.return, flux.line_item.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> vatSingle(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/vat-filing/single", null, body, "none", true, options);
    }

    /**
     * File a VAT return. <code>POST /v1/flux/vat-filing/single</code>
     *
     * Files the month's VAT return on the business's tax portal. Send the sales and purchases (the schedule is built
     * from them) or a scheduleUrl to a workbook you made, not both. Charged flux.return for the return and
     * flux.line_item for each schedule row. Seal the login with your shared secret (AES-256-GCM, as the integration
     * guide shows). It is used for this call and never stored. The filingId is your idempotency key.
     *
     * Priced as: flux.return, flux.line_item.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> vatSingle(Object body) {
        return vatSingle(body, null);
    }

    /**
     * File many WHT returns. <code>POST /v1/flux/wht-filing/batch</code>
     *
     * Priced as: flux.return, flux.line_item.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> whtBatch(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/wht-filing/batch", null, body, "none", true, options);
    }

    /**
     * File many WHT returns. <code>POST /v1/flux/wht-filing/batch</code>
     *
     * Priced as: flux.return, flux.line_item.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> whtBatch(Object body) {
        return whtBatch(body, null);
    }

    /**
     * File a WHT return. <code>POST /v1/flux/wht-filing/single</code>
     *
     * Files the month's withholding tax return. Charged flux.return for the return and flux.line_item for each
     * schedule row. Seal the login with your shared secret (AES-256-GCM, as the integration guide shows). It is used
     * for this call and never stored.
     *
     * Priced as: flux.return, flux.line_item.
     *
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> whtSingle(Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/flux/wht-filing/single", null, body, "none", true, options);
    }

    /**
     * File a WHT return. <code>POST /v1/flux/wht-filing/single</code>
     *
     * Files the month's withholding tax return. Charged flux.return for the return and flux.line_item for each
     * schedule row. Seal the login with your shared secret (AES-256-GCM, as the integration guide shows). It is used
     * for this call and never stored.
     *
     * Priced as: flux.return, flux.line_item.
     *
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> whtSingle(Object body) {
        return whtSingle(body, null);
    }
}
