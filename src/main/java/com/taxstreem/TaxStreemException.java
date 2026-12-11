package com.taxstreem;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/** An error answer from the TaxStreem API, or a call that could not be completed (status 0). */
public class TaxStreemException extends RuntimeException {
    private final int status;
    private final String code;
    private final List<Map<String, Object>> errors;
    private final String body;

    public TaxStreemException(String message, int status, String code, List<Map<String, Object>> errors, String body, Throwable cause) {
        super(message, cause);
        this.status = status;
        this.code = code;
        this.errors = errors == null ? Collections.emptyList() : Collections.unmodifiableList(errors);
        this.body = body;
    }

    /** HTTP status, or 0 when no answer came back. */
    public int getStatus() { return status; }

    /** A machine-readable code when the API gives one, e.g. DAILY_CAP_EXCEEDED; otherwise null. */
    public String getCode() { return code; }

    /** Field-level problems, each with "field" and "message". */
    public List<Map<String, Object>> getErrors() { return errors; }

    /** The answer as sent, or null. */
    public String getBody() { return body; }
}
