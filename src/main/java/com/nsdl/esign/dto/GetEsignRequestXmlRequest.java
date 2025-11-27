package com.nsdl.esign.dto;

//package com.example.esign.dto;


public record GetEsignRequestXmlRequest(
	    String ekycId,
	    String pdfReadServerPath,
	    String aspId,
	    String authMode,
	    String responseUrl,
	    String p12CertificatePath,
	    String p12CertiPwd,
	    String tickImagePath,
	    int serverTime,
	    String alias,
	    String nameToShowOnSignatureStamp,
	    String locationToShowOnSignatureStamp,
	    String reasonForSign,
	    String pdfPassword,
	    String txn,
	    String respSignatureType,
	    java.util.List<Integer> listOfPageNumbers,
	    java.util.List<Integer> listOfxCoordinates,
	    java.util.List<Integer> listOfyCoordinates,
	    java.util.List<Integer> listOfSignatureHeights,
	    java.util.List<Integer> listOfSignatureWidths
	) {}