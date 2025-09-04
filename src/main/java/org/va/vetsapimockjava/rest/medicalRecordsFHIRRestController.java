package org.va.vetsapimockjava.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import org.json.simple.JSONObject;
import org.va.vetsapimockjava.response.JsonResponse;
import org.va.vetsapimockjava.shared.Helper;

@RestController
@RequestMapping("/my_health")
public class medicalRecordsFHIRRestController {
    String fileAbsolutePath = "";

    public medicalRecordsFHIRRestController() {
        this.fileAbsolutePath = System.getProperty("user.dir")+ "/" +"json";
    }

    @GetMapping("/hello")
    public JSONObject hello(){
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("message", "hello medical records");
        return jsonObject;
    }

    @GetMapping("/v1/medical_records/labs_and_tests")
    public JSONObject labsAndTests() {
        return  Helper.getJsonFromFile("fhir/labs_and_tests.json");
    }

}
