package com.nsdl.esign.dto;

public record GenerateUnsignedXmlRequest(
		 String ekycId,
		 String pdfReadServerPath,
		 String aspId,
		 String authMode,
		 String responseUrl,
		 String tickImagePath,
		 int serverTime,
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