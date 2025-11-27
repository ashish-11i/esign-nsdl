package com.nsdl.esign.dto;

import java.util.Map;

public record GenrateDocXmlRequestDto(
        String aadhaar,
        String aspId,
        String authMode,
        String responseUrl,
        String txn,
        String p12CertificatePath,
        String p12CertiPwd,
        Map<String, String> docHashMap,
        String alias,
        String respSignatureType
) {}
