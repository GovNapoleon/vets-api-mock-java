package org.va.vetsapimockjava.response;

import org.json.simple.JSONObject;

import java.util.Optional;

public class JsonResponse {
    boolean success;
    JSONObject obj;
    String errorMessage;

    public JsonResponse(){
        success = false;
        obj = new JSONObject();
        this.errorMessage = "";
    }

    public JsonResponse(boolean success, JSONObject obj, String errorMessage){
        this.success = success;
        this.obj = obj;
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public JSONObject getObj() {
        return obj;
    }

    public void setObj(JSONObject obj) {
        this.obj = obj;
    }

    @Override
    public String toString() {
        return "JsonResponse{" +
                "success=" + success +
                ", obj=" + obj +
                ", errorMessage='" + errorMessage + '\'' +
                '}';
    }
}
