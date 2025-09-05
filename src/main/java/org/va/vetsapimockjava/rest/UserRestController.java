package org.va.vetsapimockjava.rest;

import org.json.simple.JSONObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.va.vetsapimockjava.shared.Helper;

@RestController
public class UserRestController {

    @GetMapping("/v0/user")
    public JSONObject user() {
        return  Helper.getJsonFromFile("/classic/user.json");
    }
}
