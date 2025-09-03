package org.va.vetsapimockjava.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import java.io.FileReader;
import java.io.IOException;

@RestController
@RequestMapping("/my_health")
public class medicalRecordsFHIRRestController {
    String fileAbsolutePath = "";

    public medicalRecordsFHIRRestController() {
        this.fileAbsolutePath = System.getProperty("user.dir")+ "/" +"json";
    }

    @GetMapping("/hello")
    public String hello(){
        return "hello medical records:"+fileAbsolutePath;
    }

    @GetMapping("/v1/medical_records/labs_and_tests")
    public JSONObject labsAndTests(){
        try {
            String fileName = "fhir/labs_and_tests.json";
            String fileFullPath = fileAbsolutePath + "/" +fileName;
            Object obj = new JSONParser().parse(new FileReader(fileFullPath));
            return (JSONObject) obj;

        } catch (IOException | ParseException e) {
            JSONObject item = new JSONObject();
            item.put("error",  e.getMessage());
            return item;
        }
    }

}
