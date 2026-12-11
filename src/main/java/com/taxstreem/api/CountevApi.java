// Written by scripts/generate.py from the TaxStreem API's OpenAPI description (version 1.ec6659a4). Do not edit by hand.
package com.taxstreem.api;

import com.taxstreem.RequestOptions;
import com.taxstreem.client.TaxStreemRuntime;

import java.util.Map;

/** Countev: items, stock and sales for each merchant. */
public class CountevApi {
    protected final TaxStreemRuntime runtime;

    public CountevApi(TaxStreemRuntime runtime) {
        this.runtime = runtime;
    }

    /**
     * List your merchants. <code>GET /v1/countev/merchants</code>
     *
     * Newest first.
     *
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listMerchants(Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants", query, null, "none", true, options);
    }

    /**
     * List your merchants. <code>GET /v1/countev/merchants</code>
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
     * List your merchants. <code>GET /v1/countev/merchants</code>
     *
     * Newest first.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listMerchants() {
        return listMerchants((Map<String, ?>) null, null);
    }

    /**
     * Create a merchant. <code>POST /v1/countev/merchants</code>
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
        return runtime.call("POST", "/v1/countev/merchants", null, body, "optional", true, options);
    }

    /**
     * Create a merchant. <code>POST /v1/countev/merchants</code>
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
     * Get a merchant. <code>GET /v1/countev/merchants/{id}</code>
     *
     * @param id The merchant id (biz_…).
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getMerchant(String id, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id), null, null, "none", true, options);
    }

    /**
     * Get a merchant. <code>GET /v1/countev/merchants/{id}</code>
     *
     * @param id The merchant id (biz_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getMerchant(String id) {
        return getMerchant(id, (RequestOptions) null);
    }

    /**
     * Update a merchant. <code>PATCH /v1/countev/merchants/{id}</code>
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
        return runtime.call("PATCH", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id), null, body, "optional", true, options);
    }

    /**
     * Update a merchant. <code>PATCH /v1/countev/merchants/{id}</code>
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
     * List items. <code>GET /v1/countev/merchants/{id}/items</code>
     *
     * Oldest first, a page at a time. Free.
     *
     * @param id The merchant id (biz_…).
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listItems(String id, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/items", query, null, "none", true, options);
    }

    /**
     * List items. <code>GET /v1/countev/merchants/{id}/items</code>
     *
     * Oldest first, a page at a time. Free.
     *
     * @param id The merchant id (biz_…).
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listItems(String id, Map<String, ?> query) {
        return listItems(id, query, null);
    }

    /**
     * List items. <code>GET /v1/countev/merchants/{id}/items</code>
     *
     * Oldest first, a page at a time. Free.
     *
     * @param id The merchant id (biz_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listItems(String id) {
        return listItems(id, (Map<String, ?>) null, null);
    }

    /**
     * Create an item. <code>POST /v1/countev/merchants/{id}/items</code>
     *
     * Create a product, and record the stock already on hand with openingStock. The first stock or sale call of a
     * calendar month for a merchant charges countev.merchant_month; it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createItem(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/items", null, body, "optional", true, options);
    }

    /**
     * Create an item. <code>POST /v1/countev/merchants/{id}/items</code>
     *
     * Create a product, and record the stock already on hand with openingStock. The first stock or sale call of a
     * calendar month for a merchant charges countev.merchant_month; it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createItem(String id, Object body) {
        return createItem(id, body, null);
    }

    /**
     * Get an item. <code>GET /v1/countev/merchants/{id}/items/{itemId}</code>
     *
     * @param id The merchant id (biz_…).
     * @param itemId The item id.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getItem(String id, String itemId, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/items/" + TaxStreemRuntime.encode(itemId), null, null, "none", true, options);
    }

    /**
     * Get an item. <code>GET /v1/countev/merchants/{id}/items/{itemId}</code>
     *
     * @param id The merchant id (biz_…).
     * @param itemId The item id.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getItem(String id, String itemId) {
        return getItem(id, itemId, (RequestOptions) null);
    }

    /**
     * Update an item. <code>PATCH /v1/countev/merchants/{id}/items/{itemId}</code>
     *
     * The first stock or sale call of a calendar month for a merchant charges countev.merchant_month; it shows as
     * `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param itemId The item id.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updateItem(String id, String itemId, Object body, RequestOptions options) {
        return runtime.call("PATCH", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/items/" + TaxStreemRuntime.encode(itemId), null, body, "optional", true, options);
    }

    /**
     * Update an item. <code>PATCH /v1/countev/merchants/{id}/items/{itemId}</code>
     *
     * The first stock or sale call of a calendar month for a merchant charges countev.merchant_month; it shows as
     * `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param itemId The item id.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updateItem(String id, String itemId, Object body) {
        return updateItem(id, itemId, body, null);
    }

    /**
     * Record stock on hand. <code>POST /v1/countev/merchants/{id}/items/{itemId}/opening-stock</code>
     *
     * For an item with no stock yet: what is on the shelf when you start. After that, use stock receipts and
     * adjustments. The first stock or sale call of a calendar month for a merchant charges countev.merchant_month;
     * it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param itemId The item id.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> openingStock(String id, String itemId, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/items/" + TaxStreemRuntime.encode(itemId) + "/opening-stock", null, body, "optional", true, options);
    }

    /**
     * Record stock on hand. <code>POST /v1/countev/merchants/{id}/items/{itemId}/opening-stock</code>
     *
     * For an item with no stock yet: what is on the shelf when you start. After that, use stock receipts and
     * adjustments. The first stock or sale call of a calendar month for a merchant charges countev.merchant_month;
     * it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param itemId The item id.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> openingStock(String id, String itemId, Object body) {
        return openingStock(id, itemId, body, null);
    }

    /**
     * List locations. <code>GET /v1/countev/merchants/{id}/locations</code>
     *
     * @param id The merchant id (biz_…).
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listLocations(String id, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/locations", null, null, "none", true, options);
    }

    /**
     * List locations. <code>GET /v1/countev/merchants/{id}/locations</code>
     *
     * @param id The merchant id (biz_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listLocations(String id) {
        return listLocations(id, (RequestOptions) null);
    }

    /**
     * Add a location. <code>POST /v1/countev/merchants/{id}/locations</code>
     *
     * A merchant can have up to 2 locations. Free.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createLocation(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/locations", null, body, "optional", true, options);
    }

    /**
     * Add a location. <code>POST /v1/countev/merchants/{id}/locations</code>
     *
     * A merchant can have up to 2 locations. Free.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createLocation(String id, Object body) {
        return createLocation(id, body, null);
    }

    /**
     * Update a location. <code>PATCH /v1/countev/merchants/{id}/locations/{locationId}</code>
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param locationId The location id.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updateLocation(String id, String locationId, Object body, RequestOptions options) {
        return runtime.call("PATCH", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/locations/" + TaxStreemRuntime.encode(locationId), null, body, "optional", true, options);
    }

    /**
     * Update a location. <code>PATCH /v1/countev/merchants/{id}/locations/{locationId}</code>
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param locationId The location id.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updateLocation(String id, String locationId, Object body) {
        return updateLocation(id, locationId, body, null);
    }

    /**
     * An inventory report. <code>GET /v1/countev/merchants/{id}/reports/{report}</code>
     *
     * stock-card needs itemId. Free.
     *
     * @param id The merchant id (biz_…).
     * @param report valuation, movement-summary, stock-card, sales-by-item, sales-by-day, adjustments, transfers, price-changes or batches.
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> report(String id, String report, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/reports/" + TaxStreemRuntime.encode(report), query, null, "none", true, options);
    }

    /**
     * An inventory report. <code>GET /v1/countev/merchants/{id}/reports/{report}</code>
     *
     * stock-card needs itemId. Free.
     *
     * @param id The merchant id (biz_…).
     * @param report valuation, movement-summary, stock-card, sales-by-item, sales-by-day, adjustments, transfers, price-changes or batches.
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> report(String id, String report, Map<String, ?> query) {
        return report(id, report, query, null);
    }

    /**
     * An inventory report. <code>GET /v1/countev/merchants/{id}/reports/{report}</code>
     *
     * stock-card needs itemId. Free.
     *
     * @param id The merchant id (biz_…).
     * @param report valuation, movement-summary, stock-card, sales-by-item, sales-by-day, adjustments, transfers, price-changes or batches.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> report(String id, String report) {
        return report(id, report, (Map<String, ?>) null, null);
    }

    /**
     * List sales and returns. <code>GET /v1/countev/merchants/{id}/sales</code>
     *
     * Newest first. Free.
     *
     * @param id The merchant id (biz_…).
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listSales(String id, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/sales", query, null, "none", true, options);
    }

    /**
     * List sales and returns. <code>GET /v1/countev/merchants/{id}/sales</code>
     *
     * Newest first. Free.
     *
     * @param id The merchant id (biz_…).
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listSales(String id, Map<String, ?> query) {
        return listSales(id, query, null);
    }

    /**
     * List sales and returns. <code>GET /v1/countev/merchants/{id}/sales</code>
     *
     * Newest first. Free.
     *
     * @param id The merchant id (biz_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listSales(String id) {
        return listSales(id, (Map<String, ?>) null, null);
    }

    /**
     * Record a sale. <code>POST /v1/countev/merchants/{id}/sales</code>
     *
     * A sale at a till or location: takes the stock, records the payment and posts it to the merchant's books. The
     * first stock or sale call of a calendar month for a merchant charges countev.merchant_month; it shows as
     * `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createSale(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/sales", null, body, "optional", true, options);
    }

    /**
     * Record a sale. <code>POST /v1/countev/merchants/{id}/sales</code>
     *
     * A sale at a till or location: takes the stock, records the payment and posts it to the merchant's books. The
     * first stock or sale call of a calendar month for a merchant charges countev.merchant_month; it shows as
     * `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createSale(String id, Object body) {
        return createSale(id, body, null);
    }

    /**
     * Get a sale. <code>GET /v1/countev/merchants/{id}/sales/{saleId}</code>
     *
     * @param id The merchant id (biz_…).
     * @param saleId The sale id.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getSale(String id, String saleId, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/sales/" + TaxStreemRuntime.encode(saleId), null, null, "none", true, options);
    }

    /**
     * Get a sale. <code>GET /v1/countev/merchants/{id}/sales/{saleId}</code>
     *
     * @param id The merchant id (biz_…).
     * @param saleId The sale id.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getSale(String id, String saleId) {
        return getSale(id, saleId, (RequestOptions) null);
    }

    /**
     * Take a return. <code>POST /v1/countev/merchants/{id}/sales/{saleId}/returns</code>
     *
     * Some or all of a sale comes back. The first stock or sale call of a calendar month for a merchant charges
     * countev.merchant_month; it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param saleId The sale id.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> returnSale(String id, String saleId, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/sales/" + TaxStreemRuntime.encode(saleId) + "/returns", null, body, "optional", true, options);
    }

    /**
     * Take a return. <code>POST /v1/countev/merchants/{id}/sales/{saleId}/returns</code>
     *
     * Some or all of a sale comes back. The first stock or sale call of a calendar month for a merchant charges
     * countev.merchant_month; it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param saleId The sale id.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> returnSale(String id, String saleId, Object body) {
        return returnSale(id, saleId, body, null);
    }

    /**
     * Void a sale. <code>POST /v1/countev/merchants/{id}/sales/{saleId}/void</code>
     *
     * For a sale made in error: the stock comes back and the books are reversed. The first stock or sale call of a
     * calendar month for a merchant charges countev.merchant_month; it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param saleId The sale id.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> voidSale(String id, String saleId, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/sales/" + TaxStreemRuntime.encode(saleId) + "/void", null, body, "optional", true, options);
    }

    /**
     * Void a sale. <code>POST /v1/countev/merchants/{id}/sales/{saleId}/void</code>
     *
     * For a sale made in error: the stock comes back and the books are reversed. The first stock or sale call of a
     * calendar month for a merchant charges countev.merchant_month; it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param saleId The sale id.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> voidSale(String id, String saleId, Object body) {
        return voidSale(id, saleId, body, null);
    }

    /**
     * Stock on hand. <code>GET /v1/countev/merchants/{id}/stock</code>
     *
     * By item and location. Free.
     *
     * @param id The merchant id (biz_…).
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> stockLevels(String id, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/stock", query, null, "none", true, options);
    }

    /**
     * Stock on hand. <code>GET /v1/countev/merchants/{id}/stock</code>
     *
     * By item and location. Free.
     *
     * @param id The merchant id (biz_…).
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> stockLevels(String id, Map<String, ?> query) {
        return stockLevels(id, query, null);
    }

    /**
     * Stock on hand. <code>GET /v1/countev/merchants/{id}/stock</code>
     *
     * By item and location. Free.
     *
     * @param id The merchant id (biz_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> stockLevels(String id) {
        return stockLevels(id, (Map<String, ?>) null, null);
    }

    /**
     * Adjust stock to a count. <code>POST /v1/countev/merchants/{id}/stock/adjustments</code>
     *
     * Set what is on the shelf at a location, item by item, with a reason for each difference (breakage, expired,
     * theft, miscount, unrecorded_sale, other). The first stock or sale call of a calendar month for a merchant
     * charges countev.merchant_month; it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> adjustStock(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/stock/adjustments", null, body, "optional", true, options);
    }

    /**
     * Adjust stock to a count. <code>POST /v1/countev/merchants/{id}/stock/adjustments</code>
     *
     * Set what is on the shelf at a location, item by item, with a reason for each difference (breakage, expired,
     * theft, miscount, unrecorded_sale, other). The first stock or sale call of a calendar month for a merchant
     * charges countev.merchant_month; it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> adjustStock(String id, Object body) {
        return adjustStock(id, body, null);
    }

    /**
     * Stock movements. <code>GET /v1/countev/merchants/{id}/stock/movements</code>
     *
     * Every change to stock, newest first. Free.
     *
     * @param id The merchant id (biz_…).
     * @param query the query parameters, or null
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> stockMovements(String id, Map<String, ?> query, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/stock/movements", query, null, "none", true, options);
    }

    /**
     * Stock movements. <code>GET /v1/countev/merchants/{id}/stock/movements</code>
     *
     * Every change to stock, newest first. Free.
     *
     * @param id The merchant id (biz_…).
     * @param query the query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> stockMovements(String id, Map<String, ?> query) {
        return stockMovements(id, query, null);
    }

    /**
     * Stock movements. <code>GET /v1/countev/merchants/{id}/stock/movements</code>
     *
     * Every change to stock, newest first. Free.
     *
     * @param id The merchant id (biz_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> stockMovements(String id) {
        return stockMovements(id, (Map<String, ?>) null, null);
    }

    /**
     * Receive stock. <code>POST /v1/countev/merchants/{id}/stock/receipts</code>
     *
     * Stock bought from a supplier, received at a location. Updates the average cost and records what is owed to the
     * supplier. The first stock or sale call of a calendar month for a merchant charges countev.merchant_month; it
     * shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> receiveStock(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/stock/receipts", null, body, "optional", true, options);
    }

    /**
     * Receive stock. <code>POST /v1/countev/merchants/{id}/stock/receipts</code>
     *
     * Stock bought from a supplier, received at a location. Updates the average cost and records what is owed to the
     * supplier. The first stock or sale call of a calendar month for a merchant charges countev.merchant_month; it
     * shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> receiveStock(String id, Object body) {
        return receiveStock(id, body, null);
    }

    /**
     * Move stock between locations. <code>POST /v1/countev/merchants/{id}/stock/transfers</code>
     *
     * Stock leaves at once and is in transit until received (or receive it at once with receive: true). The first
     * stock or sale call of a calendar month for a merchant charges countev.merchant_month; it shows as `charged` in
     * that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> transferStock(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/stock/transfers", null, body, "optional", true, options);
    }

    /**
     * Move stock between locations. <code>POST /v1/countev/merchants/{id}/stock/transfers</code>
     *
     * Stock leaves at once and is in transit until received (or receive it at once with receive: true). The first
     * stock or sale call of a calendar month for a merchant charges countev.merchant_month; it shows as `charged` in
     * that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> transferStock(String id, Object body) {
        return transferStock(id, body, null);
    }

    /**
     * Get a transfer. <code>GET /v1/countev/merchants/{id}/stock/transfers/{transferId}</code>
     *
     * @param id The merchant id (biz_…).
     * @param transferId The transfer id.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getTransfer(String id, String transferId, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/stock/transfers/" + TaxStreemRuntime.encode(transferId), null, null, "none", true, options);
    }

    /**
     * Get a transfer. <code>GET /v1/countev/merchants/{id}/stock/transfers/{transferId}</code>
     *
     * @param id The merchant id (biz_…).
     * @param transferId The transfer id.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> getTransfer(String id, String transferId) {
        return getTransfer(id, transferId, (RequestOptions) null);
    }

    /**
     * Receive a transfer. <code>POST /v1/countev/merchants/{id}/stock/transfers/{transferId}/receive</code>
     *
     * Receiving one already received changes nothing. The first stock or sale call of a calendar month for a
     * merchant charges countev.merchant_month; it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param transferId The transfer id.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> receiveTransfer(String id, String transferId, RequestOptions options) {
        return runtime.call("POST", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/stock/transfers/" + TaxStreemRuntime.encode(transferId) + "/receive", null, null, "optional", true, options);
    }

    /**
     * Receive a transfer. <code>POST /v1/countev/merchants/{id}/stock/transfers/{transferId}/receive</code>
     *
     * Receiving one already received changes nothing. The first stock or sale call of a calendar month for a
     * merchant charges countev.merchant_month; it shows as `charged` in that answer.
     *
     * Priced as: countev.merchant_month.
     *
     * Sends an Idempotency-Key: yours from RequestOptions, or a new one made for this call.
     *
     * @param id The merchant id (biz_…).
     * @param transferId The transfer id.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> receiveTransfer(String id, String transferId) {
        return receiveTransfer(id, transferId, (RequestOptions) null);
    }

    /**
     * List tills. <code>GET /v1/countev/merchants/{id}/tills</code>
     *
     * @param id The merchant id (biz_…).
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listTills(String id, RequestOptions options) {
        return runtime.call("GET", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/tills", null, null, "none", true, options);
    }

    /**
     * List tills. <code>GET /v1/countev/merchants/{id}/tills</code>
     *
     * @param id The merchant id (biz_…).
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> listTills(String id) {
        return listTills(id, (RequestOptions) null);
    }

    /**
     * Add a till. <code>POST /v1/countev/merchants/{id}/tills</code>
     *
     * A till is a checkout point at a location. Up to 2 per merchant; names are unique in the merchant. Free.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createTill(String id, Object body, RequestOptions options) {
        return runtime.call("POST", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/tills", null, body, "none", false, options);
    }

    /**
     * Add a till. <code>POST /v1/countev/merchants/{id}/tills</code>
     *
     * A till is a checkout point at a location. Up to 2 per merchant; names are unique in the merchant. Free.
     *
     * @param id The merchant id (biz_…).
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> createTill(String id, Object body) {
        return createTill(id, body, null);
    }

    /**
     * Remove a till. <code>DELETE /v1/countev/merchants/{id}/tills/{tillId}</code>
     *
     * Sales made at it keep its id.
     *
     * @param id The merchant id (biz_…).
     * @param tillId The till id.
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> removeTill(String id, String tillId, RequestOptions options) {
        return runtime.call("DELETE", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/tills/" + TaxStreemRuntime.encode(tillId), null, null, "none", false, options);
    }

    /**
     * Remove a till. <code>DELETE /v1/countev/merchants/{id}/tills/{tillId}</code>
     *
     * Sales made at it keep its id.
     *
     * @param id The merchant id (biz_…).
     * @param tillId The till id.
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> removeTill(String id, String tillId) {
        return removeTill(id, tillId, (RequestOptions) null);
    }

    /**
     * Rename or move a till. <code>PATCH /v1/countev/merchants/{id}/tills/{tillId}</code>
     *
     * @param id The merchant id (biz_…).
     * @param tillId The till id.
     * @param body the request body (a Map or any object Jackson can write), as the API reference describes it
     * @param options your idempotency key or extra query parameters, or null
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updateTill(String id, String tillId, Object body, RequestOptions options) {
        return runtime.call("PATCH", "/v1/countev/merchants/" + TaxStreemRuntime.encode(id) + "/tills/" + TaxStreemRuntime.encode(tillId), null, body, "none", false, options);
    }

    /**
     * Rename or move a till. <code>PATCH /v1/countev/merchants/{id}/tills/{tillId}</code>
     *
     * @param id The merchant id (biz_…).
     * @param tillId The till id.
     * @param body the request body (a Map or any object Jackson can write)
     * @return the API's answer: "status", "data" and, for some calls, more
     */
    public Map<String, Object> updateTill(String id, String tillId, Object body) {
        return updateTill(id, tillId, body, null);
    }
}
