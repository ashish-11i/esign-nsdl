package com.nsdl.esign.dto;

import java.util.Map;

public record PrepareUnsignedHashXmlDto(
        String aadhaar,
        String aspId,
        String authMode,
        String responseUrl,
        String txn,
        Map<String, String> docHashMap,
        String respSigType
) {}