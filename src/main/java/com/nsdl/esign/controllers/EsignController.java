package com.nsdl.esign.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

//package com.example.esign.controller;
//package com.example.esign.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nsdl.esign.dto.GenerateEsignRequestUsingHashRequest;
import com.nsdl.esign.dto.GenerateUnsignedXmlRequest;
import com.nsdl.esign.dto.GenericResponse;
import com.nsdl.esign.dto.GenrateDocXmlRequestDto;
import com.nsdl.esign.dto.GetEsignRequestXmlRequest;
import com.nsdl.esign.dto.PrepareUnsignedHashXmlDto;
import com.nsdl.esign.dto.SignOnDocumentRequest;
import com.nsdl.esign.dto.SignRequestXmlUsingP12Request;
import com.nsdl.esign.services.EsignFacadeService;

@RestController
@RequestMapping("/api/esign")
public class EsignController {
 private static final Logger log = LoggerFactory.getLogger(EsignController.class);
 private final EsignFacadeService facade;

 @Autowired
 public EsignController(EsignFacadeService facade) {
     this.facade = facade;
 }

 @PostMapping("/request-xml")
 public ResponseEntity<GenericResponse> getEsignRequestXml(@RequestBody GetEsignRequestXmlRequest req) {
     // mask aadhaar in logs
     log.info("Requesting eSign XML for ekycId: {}", mask(req.ekycId()));
     try {
         java.util.ArrayList<Integer> p = toArrayList(req.listOfPageNumbers());
         java.util.ArrayList<Integer> xs = toArrayList(req.listOfxCoordinates());
         java.util.ArrayList<Integer> ys = toArrayList(req.listOfyCoordinates());
         java.util.ArrayList<Integer> hs = toArrayList(req.listOfSignatureHeights());
         java.util.ArrayList<Integer> ws = toArrayList(req.listOfSignatureWidths());

         String xml = facade.getEsignRequestXml(req.ekycId(), req.pdfReadServerPath(), req.aspId(),
                 req.authMode(), req.responseUrl(), req.p12CertificatePath(), req.p12CertiPwd(), req.tickImagePath(),
                 req.serverTime(), req.alias(), req.nameToShowOnSignatureStamp(), req.locationToShowOnSignatureStamp(),
                 req.reasonForSign(), req.pdfPassword(), req.txn(), req.respSignatureType(), p, xs, ys, hs, ws);

         return ResponseEntity.ok(new GenericResponse("OK", "Request XML generated", xml));
     } catch (Exception e) {
         log.error("Error generating request XML", e);
         return ResponseEntity.status(500).body(new GenericResponse("ERROR", "Failed to generate request XML", e.getMessage()));
     }
 }

 @PostMapping("/generate-unsigned-xml")
 public ResponseEntity<GenericResponse> generateUnsignedXml(@RequestBody GenerateUnsignedXmlRequest req) {
     try {
         java.util.ArrayList<Integer> p = toArrayList(req.listOfPageNumbers());
         java.util.ArrayList<Integer> xs = toArrayList(req.listOfxCoordinates());
         java.util.ArrayList<Integer> ys = toArrayList(req.listOfyCoordinates());
         java.util.ArrayList<Integer> hs = toArrayList(req.listOfSignatureHeights());
         java.util.ArrayList<Integer> ws = toArrayList(req.listOfSignatureWidths());

         String xml = facade.generateUnsignedEsignRequestXml(req.ekycId(), req.pdfReadServerPath(), req.aspId(),
                 req.authMode(), req.responseUrl(), req.tickImagePath(), req.serverTime(),
                 req.nameToShowOnSignatureStamp(), req.locationToShowOnSignatureStamp(), req.reasonForSign(),
                 req.pdfPassword(), req.txn(), req.respSignatureType(), p, xs, ys, hs, ws);

         return ResponseEntity.ok(new GenericResponse("OK", "Unsigned XML generated", xml));
     } catch (Exception e) {
         log.error("Error generating unsigned XML", e);
         return ResponseEntity.status(500).body(new GenericResponse("ERROR", "Failed to generate unsigned XML", e.getMessage()));
     }
 }

 @PostMapping("/sign-xml-p12")
 public ResponseEntity<GenericResponse> signXmlUsingP12(@RequestBody SignRequestXmlUsingP12Request req) {
     try {
         String signed = facade.signRequestXmlUsingPrivateCertificate(req.unsignedReqXml(), req.p12CertificatePath(), req.p12CertiPwd(), req.alias());
         return ResponseEntity.ok(new GenericResponse("OK", "Signed XML", signed));
     } catch (Exception e) {
         log.error("Error signing XML", e);
         return ResponseEntity.status(500).body(new GenericResponse("ERROR", "Failed to sign XML", e.getMessage()));
     }
 }

 @PostMapping("/generate-hash-request")
 public ResponseEntity<GenericResponse> generateHashRequest(@RequestBody GenerateEsignRequestUsingHashRequest req) {
     try {
         String xml = facade.generateEsignRequestXmlUsingHash(req.ekycId(), req.documentHash(), req.aspId(), req.authMode(),
                 req.responseUrl(), req.p12CertificatePath(), req.p12CertiPwd(), req.alias(), req.txn(), req.respSignatureType());
         return ResponseEntity.ok(new GenericResponse("OK", "Hash-based request XML generated", xml));
     } catch (Exception e) {
         log.error("Error generating hash request", e);
         return ResponseEntity.status(500).body(new GenericResponse("ERROR", "Failed to generate hash request", e.getMessage()));
     }
 }

 @PostMapping("/sign-on-document")
 public ResponseEntity<GenericResponse> signOnDocument(@RequestBody SignOnDocumentRequest req) {
     try {
         java.util.ArrayList<Integer> p = toArrayList(req.listOfPageNumbers());
         java.util.ArrayList<Integer> xs = toArrayList(req.listOfxCoordinates());
         java.util.ArrayList<Integer> ys = toArrayList(req.listOfyCoordinates());
         java.util.ArrayList<Integer> hs = toArrayList(req.listOfSignatureHeights());
         java.util.ArrayList<Integer> ws = toArrayList(req.listOfSignatureWidths());

         String result = facade.getSignOnDocument(req.eSignResp(), req.pdfReadServerPath(), req.tickImagePath(), req.serverTime(),
                 req.nameToShowOnSignatureStamp(), req.locationToShowOnSignatureStamp(), req.reasonForSign(), req.pdfPassword(),
                 req.outputFinalPdfPath(), p, xs, ys, hs, ws);

         return ResponseEntity.ok(new GenericResponse("OK", result, null));
     } catch (Exception e) {
         log.error("Error in signOnDocument", e);
         return ResponseEntity.status(500).body(new GenericResponse("ERROR", "Failed to insert signature into document", e.getMessage()));
     }
 }

 // GenrateXMLController endpoints
 @PostMapping("/genrate-doc-xml")
 public ResponseEntity<GenericResponse> genrateDocXml(@RequestBody GenrateDocXmlRequestDto dto) {
     try {
         // dto: aadhaar, aspId, authMode, responseUrl, txn, p12CertificatePath, p12CertiPwd, docHashMap, alias, respSignatureType
         java.util.TreeMap<String,String> map = new java.util.TreeMap<>(dto.docHashMap());
         String xml = facade.genrateEsignDocXML(dto.aadhaar(), dto.aspId(), dto.authMode(), dto.responseUrl(),
                 dto.txn(), dto.p12CertificatePath(), dto.p12CertiPwd(), map, dto.alias(), dto.respSignatureType());
         return ResponseEntity.ok(new GenericResponse("OK", "Generated and Signed Doc XML", xml));
     } catch (Exception e) {
         log.error("Error generating doc xml", e);
         return ResponseEntity.status(500).body(new GenericResponse("ERROR", "Failed to generate doc xml", e.getMessage()));
     }
 }

 @PostMapping("/prepare-unsigned-hash-xml")
 public ResponseEntity<GenericResponse> prepareUnsignedHashXml(@RequestBody PrepareUnsignedHashXmlDto dto) {
     try {
         java.util.TreeMap<String,String> map = new java.util.TreeMap<>(dto.docHashMap());
         String xml = facade.prepareUnsignedRequestXmlUsingHash(dto.aadhaar(), dto.aspId(), dto.authMode(), dto.responseUrl(),
                 dto.txn(), map, dto.respSigType());
         return ResponseEntity.ok(new GenericResponse("OK", "Unsigned hash XML prepared", xml));
     } catch (Exception e) {
         log.error("Error preparing unsigned hash xml", e);
         return ResponseEntity.status(500).body(new GenericResponse("ERROR", "Failed to prepare unsigned hash xml", e.getMessage()));
     }
 }

 // Helpers
 private static java.util.ArrayList<Integer> toArrayList(java.util.List<Integer> l) {
     return l == null ? new java.util.ArrayList<>() : new java.util.ArrayList<>(l);
 }

 private static String mask(String s) {
     if (s == null) return null;
     return s.length() <= 4 ? "****" : "****" + s.substring(s.length() - 4);
 }
}

