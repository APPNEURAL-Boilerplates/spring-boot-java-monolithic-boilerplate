package com.example.monolith.common.web;

import jakarta.servlet.http.HttpServletRequest;

public final class RequestIds {

    private RequestIds() {
    }

    public static String from(HttpServletRequest request) {
        Object value = request.getAttribute(RequestIdFilter.REQUEST_ID_ATTRIBUTE);
        return value == null ? null : value.toString();
    }
}
