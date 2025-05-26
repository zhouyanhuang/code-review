package org.zyh.codecheckzyh.util;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.lang.reflect.Type;

public class GsonUtil {
    private static final Gson gson = new Gson();

    public GsonUtil() {
    }

    public static String toJson (Object object){
        return gson.toJson(object);
    }

    public static <T > T fromJson(JsonObject json, Class < T > clz) {
        return gson.fromJson(json, clz);
    }

    public static <T > T fromJson(String json, Class < T > clz) {
        return gson.fromJson(json, clz);
    }

    public static <T > T fromJson(String json, Type type) {
        return gson.fromJson(json, type);
    }
}
