package com.nsdl.esign.dto;

public record GenerateEsignRequestUsingHashRequest(
	    String ekycId,
	    String documentHash,
	    String aspId,
	    String authMode,
	    String responseUrl,
	    String p12CertificatePath,
	    String p12CertiPwd,
	    String alias,
	    String txn,
	    String respSignatureType
	) {}
