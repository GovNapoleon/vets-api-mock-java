package org.va.vetsapimockjava.shared;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.va.vetsapimockjava.response.JsonResponse;

import java.io.FileReader;
import java.io.IOException;

public class Helper {

    public static JsonResponse getJsonFromRelativePath(String pathRelativeToJson){
        JsonResponse jsonResponse = new JsonResponse();
        try {
            String fileAbsolutePath = System.getProperty("user.dir")+ "/" +"json";
            String fileFullPath = fileAbsolutePath + "/" + pathRelativeToJson;
            Object obj = new JSONParser().parse(new FileReader(fileFullPath));
            jsonResponse.setSuccess(true);
            jsonResponse.setObj((JSONObject)obj);
            return jsonResponse;

        } catch (IOException | ParseException e) {
            System.out.println(">>>--------------------error:" + e.getMessage());
            jsonResponse.setErrorMessage(e.getMessage());
            return jsonResponse;
        }
    }

    public static JSONObject getErrorObject(String errorMessage){
        JSONObject item = new JSONObject();
        item.put("error", errorMessage);
        return item;
    }
}
