package com.nsdl.esign.dto;

public record SignRequestXmlUsingP12Request(
		 String unsignedReqXml,
		 String p12CertificatePath,
		 String p12CertiPwd,
		 String alias
		) {}
