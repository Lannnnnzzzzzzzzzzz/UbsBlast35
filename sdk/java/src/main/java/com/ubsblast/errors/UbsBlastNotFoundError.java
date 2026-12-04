package com.ubsblast.errors;

import java.util.List;
import java.util.Map;

/** 404 Not Found. */
public class UbsBlastNotFoundError extends UbsBlastApiError {
    public UbsBlastNotFoundError(String message, int status, Object body, String errorKind) {
        super(message, status, body, errorKind);
    }

    public UbsBlastNotFoundError(
            String message, int status, Object body, String errorKind, Map<String, List<String>> headers) {
        super(message, status, body, errorKind, headers);
    }
}
