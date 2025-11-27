package com.nsdl.esign.services;

//package com.example.esign.service;

import org.springframework.stereotype.Service;
import com.nsdl.esign.preverifiedNo.controller.EsignApplication;
import com.nsdl.esign.preverifiedNo.controller.GenrateXMLController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EsignFacadeService {
 private static final Logger log = LoggerFactory.getLogger(EsignFacadeService.class);
 private  EsignApplication esignApp;
 private  GenrateXMLController genXmlCtrl;

 public EsignFacadeService() {
     // these are plain classes from your jar — instantiate them here.
     // Later, when jar has DI-friendly beans, convert these to @Autowired beans.
     try {
		this.esignApp = new EsignApplication();
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
     this.genXmlCtrl = new GenrateXMLController();
 }

 public String getEsignRequestXml(/* all params */ String ekycId, String pdfReadServerPath, String aspId, String authMode,
                                 String responseUrl, String p12CertificatePath, String p12CertiPwd, String tickImagePath,
                                 int serverTime, String alias, String nameToShowOnSignatureStamp,
                                 String locationToShowOnSignatureStamp, String reasonForSign, String pdfPassword,
                                 String txn, String respSignatureType, java.util.ArrayList<Integer> listOfPageNumbers,
                                 java.util.ArrayList<Integer> listOfxCoordinates, java.util.ArrayList<Integer> listOfyCoordinates,
                                 java.util.ArrayList<Integer> listOfSignatureHeights, java.util.ArrayList<Integer> listOfSignatureWidths) {
     // call into jar
     return esignApp.getEsignRequestXml(ekycId, pdfReadServerPath, aspId, authMode, responseUrl,
             p12CertificatePath, p12CertiPwd, tickImagePath, serverTime, alias,
             nameToShowOnSignatureStamp, locationToShowOnSignatureStamp, reasonForSign, pdfPassword,
             txn, respSignatureType, listOfPageNumbers, listOfxCoordinates, listOfyCoordinates,
             listOfSignatureHeights, listOfSignatureWidths);
 }

 public String generateUnsignedEsignRequestXml(String ekycId, String pdfReadServerPath, String aspId, String authMode,
                                               String responseUrl, String tickImagePath, int serverTime,
                                               String nameToShowOnSignatureStamp, String locationToShowOnSignatureStamp,
                                               String reasonForSign, String pdfPassword, String txn, String respSignatureType,
                                               java.util.ArrayList<Integer> listOfPageNumbers, java.util.ArrayList<Integer> listOfxCoordinates,
                                               java.util.ArrayList<Integer> listOfyCoordinates, java.util.ArrayList<Integer> listOfSignatureHeights,
                                               java.util.ArrayList<Integer> listOfSignatureWidths) throws Exception {
     return esignApp.generateUnsignedEsignRequestXml(ekycId, pdfReadServerPath, aspId, authMode, responseUrl,
             tickImagePath, serverTime, nameToShowOnSignatureStamp, locationToShowOnSignatureStamp, reasonForSign,
             pdfPassword, txn, respSignatureType, listOfPageNumbers, listOfxCoordinates, listOfyCoordinates,
             listOfSignatureHeights, listOfSignatureWidths);
 }

 public String signRequestXmlUsingPrivateCertificate(String unsignedReqXml, String p12CertificatePath,
                                                     String p12CertiPwd, String alias) {
     return esignApp.signRequestXmlUsingPrivateCertificate(unsignedReqXml, p12CertificatePath, p12CertiPwd, alias);
 }

 public String generateEsignRequestXmlUsingHash(String ekycId, String documentHash, String aspId, String authMode,
                                                String responseUrl, String p12CertificatePath, String p12CertiPwd,
                                                String alias, String txn, String respSignatureType) {
     return esignApp.generateEsignRequestXmlUsingHash(ekycId, documentHash, aspId, authMode,
             responseUrl, p12CertificatePath, p12CertiPwd, alias, txn, respSignatureType);
 }

 public String getSignOnDocument(String eSignResp, String pdfReadServerPath, String tickImagePath, int serverTime,
                                 String nameToShowOnSignatureStamp, String locationToShowOnSignatureStamp,
                                 String reasonForSign, String pdfPassword, String outputFinalPdfPath,
                                 java.util.ArrayList<Integer> listOfPageNumbers, java.util.ArrayList<Integer> listOfxCoordinates,
                                 java.util.ArrayList<Integer> listOfyCoordinates, java.util.ArrayList<Integer> listOfSignatureHeights,
                                 java.util.ArrayList<Integer> listOfSignatureWidths) throws Exception {
     return esignApp.getSignOnDocument(eSignResp, pdfReadServerPath, tickImagePath, serverTime,
             nameToShowOnSignatureStamp, locationToShowOnSignatureStamp, reasonForSign, pdfPassword,
             outputFinalPdfPath, listOfPageNumbers, listOfxCoordinates, listOfyCoordinates,
             listOfSignatureHeights, listOfSignatureWidths);
 }

 // GenrateXMLController methods
 public String genrateEsignDocXML(String aadhaar, String aspId, String authMode, String responseUrl, String txn,
                                  String p12CertificatePath, String p12CertiPwd, java.util.TreeMap<String, String> docHashMap,
                                  String alias, String respSignatureType) {
     return genXmlCtrl.genrateEsignDocXML(aadhaar, aspId, authMode, responseUrl, txn, p12CertificatePath, p12CertiPwd, docHashMap, alias, respSignatureType);
 }

 public String prepareUnsignedRequestXmlUsingHash(String aadhaar, String aspId, String authMode, String responseUrl,
                                                  String txn, java.util.TreeMap<String, String> docHashMap, String respSigType) {
     return genXmlCtrl.prepareUnsignedRequestXmlUsingHash(aadhaar, aspId, authMode, responseUrl, txn, docHashMap, respSigType);
 }
}
