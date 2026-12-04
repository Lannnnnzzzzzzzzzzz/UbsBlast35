package com.ubsblast.errors;

import java.util.List;
import java.util.Map;

/** 401 Unauthorized — missing or invalid API key. */
public class UbsBlastAuthError extends UbsBlastApiError {
    public UbsBlastAuthError(String message, int status, Object body, String errorKind) {
        super(message, status, body, errorKind);
    }

    public UbsBlastAuthError(
            String message, int status, Object body, String errorKind, Map<String, List<String>> headers) {
        super(message, status, body, errorKind, headers);
    }
}
