package org.va.vetsapimockjava.rest;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.va.vetsapimockjava.shared.Helper;

@RestController
@RequestMapping("/my_health")
public class medicalRecordsRestController {

    @GetMapping("/v1/medical_records/radiology")
    public JSONArray radiology() {
        return  Helper.getJsonArrayFromFile("/classic/radiology.json");
    }

    @GetMapping("/v1/messaging/folders")
    public JSONObject messagingFolder() {
        return  Helper.getJsonFromFile("/classic/messagingFolder.json");
    }
}
