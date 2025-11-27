package com.nsdl.esign.dto;

public record SignOnDocumentRequest(
	    String eSignResp,                // response XML from NSDL
	    String pdfReadServerPath,        // server path to original pdf (jar expects path)
	    String tickImagePath,
	    int serverTime,
	    String nameToShowOnSignatureStamp,
	    String locationToShowOnSignatureStamp,
	    String reasonForSign,
	    String pdfPassword,
	    String outputFinalPdfPath,
	    java.util.List<Integer> listOfPageNumbers,
	    java.util.List<Integer> listOfxCoordinates,
	    java.util.List<Integer> listOfyCoordinates,
	    java.util.List<Integer> listOfSignatureHeights,
	    java.util.List<Integer> listOfSignatureWidths
	) {}