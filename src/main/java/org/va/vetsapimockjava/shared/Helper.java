package org.va.vetsapimockjava.shared;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.va.vetsapimockjava.response.JsonResponse;

import java.io.FileReader;
import java.io.IOException;

public class Helper {

    public static JSONObject  getJsonFromFile(String pathRelativeToJson) {
        JsonResponse   jsonResponse = getJsonFromRelativePath(pathRelativeToJson);
        if(jsonResponse.isSuccess()){
            return jsonResponse.getObj();
        }
        return getErrorObject(jsonResponse.getErrorMessage());
    }

    public static JSONArray getJsonArrayFromFile(String pathRelativeToJson) {

        String fileAbsolutePath = System.getProperty("user.dir")+ "/" +"json";
        String fileFullPath = fileAbsolutePath + pathRelativeToJson;
        JSONParser parser = new JSONParser();
        try (FileReader reader = new FileReader(fileFullPath)) {
            // Parse the file content as a JSONArray
            return (JSONArray) parser.parse(reader);
        } catch (Exception e) {
            System.out.println(">>>----------error: " + e.getMessage());
            JSONArray jsonArray = new JSONArray();
            // Adding a JSONObject to the array
            JSONObject user = new JSONObject();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("error", e.getMessage());
            jsonArray.add(jsonObject);
            return jsonArray;
        }
    }

    public static JsonResponse getJsonFromRelativePath(String pathRelativeToJson){
        JsonResponse jsonResponse = new JsonResponse();
        try {
            String fileAbsolutePath = System.getProperty("user.dir")+ "/" +"json";
            String fileFullPath = fileAbsolutePath + pathRelativeToJson;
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
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("error", errorMessage);
        return jsonObject;
    }
}
