package com.taxstreem;

import com.taxstreem.api.AtlasApi;
import com.taxstreem.api.ConnectApi;
import com.taxstreem.api.CountevApi;
import com.taxstreem.api.EinvoicingApi;
import com.taxstreem.api.NumenApi;
import com.taxstreem.api.PitApi;
import com.taxstreem.api.PrismApi;
import com.taxstreem.client.APIClient;
import com.taxstreem.client.TaxStreemRuntime;
import com.taxstreem.dto.TaxStreemConfig;
import com.taxstreem.services.Encryption;
import com.taxstreem.services.Flux;

import java.time.Duration;

/**
 * The TaxStreem API. One client covers every product:
 *
 * <pre>{@code
 * Taxstreem taxstreem = new Taxstreem(System.getenv("TAXSTREEM_API_KEY"), System.getenv("TAXSTREEM_SHARED_SECRET"));
 * Map<String, Object> company = taxstreem.flux().validateRc("RC38931");
 * }</pre>
 *
 * Products: flux, numen, prism, einvoicing, pit (hosted PIT), countev, atlas and connect. Method names follow the API
 * reference; arguments are the path values, then the body (or the query for a GET), then {@link RequestOptions}.
 */
public class Taxstreem {
    private final String sharedSecret;
    private final TaxStreemRuntime runtime;
    private final Flux flux;
    private final NumenApi numen;
    private final PrismApi prism;
    private final EinvoicingApi einvoicing;
    private final PitApi pit;
    private final CountevApi countev;
    private final AtlasApi atlas;
    private final ConnectApi connect;
    private final Encryption encryption;

    /** A client with your API key and shared secret (from the developer portal). */
    public Taxstreem(String apiKey, String sharedSecret) {
        this(new TaxStreemConfig(apiKey, sharedSecret));
    }

    /** A client sending calls to another address, with its own retries and timeout. */
    public Taxstreem(String apiKey, String sharedSecret, String baseUrl, int maxRetries, Duration timeout) {
        this(new TaxStreemConfig(apiKey, sharedSecret), new TaxStreemRuntime(apiKey, baseUrl, maxRetries, timeout));
    }

    public Taxstreem(TaxStreemConfig config) {
        this(config, new TaxStreemRuntime(config.apiKey()));
    }

    /** A client over a runtime you made (for tests or another address). */
    public Taxstreem(TaxStreemConfig config, TaxStreemRuntime runtime) {
        this.sharedSecret = config.sharedSecret();
        this.runtime = runtime;
        this.encryption = new Encryption();
        APIClient apiClient = new APIClient(config.apiKey(), config.sharedSecret(), Boolean.TRUE.equals(config.debug()));
        this.flux = new Flux(apiClient, runtime);
        this.numen = new NumenApi(runtime);
        this.prism = new PrismApi(runtime);
        this.einvoicing = new EinvoicingApi(runtime);
        this.pit = new PitApi(runtime);
        this.countev = new CountevApi(runtime);
        this.atlas = new AtlasApi(runtime);
        this.connect = new ConnectApi(runtime);
    }

    /** VAT, WHT and CIT with the NRS; PIT, PAYE, WHT and annual returns with LIRS. */
    public Flux flux() { return flux; }

    /** Tax treatment of transactions, CIT computations and PIT filing packs. */
    public NumenApi numen() { return numen; }

    /** Supplier invoices read and checked. */
    public PrismApi prism() { return prism; }

    /** Invoices validated, signed and cleared with the NRS. */
    public EinvoicingApi einvoicing() { return einvoicing; }

    /** Hosted PIT sessions. */
    public PitApi pit() { return pit; }

    /** Inventory for your merchants. */
    public CountevApi countev() { return countev; }

    /** Books for your merchants. */
    public AtlasApi atlas() { return atlas; }

    /** Businesses that connected your app. */
    public ConnectApi connect() { return connect; }

    public TaxStreemRuntime runtime() { return runtime; }

    /** The same as {@link #flux()}, kept for version 1.0 code. */
    public Flux getFlux() { return flux; }

    public Encryption getEncryption() { return encryption; }

    /** Seals an NRS login {"email", "password"} or a LIRS login {"payerId", "password"} for a filing request. */
    public String sealLogin(Object login) { return Seal.login(sharedSecret, login); }

    /** Checks a webhook delivery's X-Webhook-Signature against the raw body and your webhook secret. */
    public static boolean verifyWebhook(byte[] rawBody, String signature, String secret) {
        return Webhooks.verify(rawBody, signature, secret);
    }

    public static void main(String[] args) {
        System.out.println("TaxStreem Java SDK " + TaxStreemRuntime.VERSION);
    }
}
