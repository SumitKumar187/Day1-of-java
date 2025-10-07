package com.sboot.utils;

import java.io.File;
import java.util.*;

import org.json.JSONArray;
import org.json.JSONException;

import com.google.common.base.Strings;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class ImsUtils {

	
	public static String getBillNumber() {
		Date date = new Date();
		long time = date.getTime();
		return "BILL-"+ time;
	}
	
	public static JSONArray getJsonArrayFromString(String data) throws JSONException{
		JSONArray jsonArray = new JSONArray(data);
		return jsonArray;
	}
	
	public static Map<String,Object> getMapFromJson(String data){
		if(!Strings.isNullOrEmpty(data)) 
			return new Gson().fromJson(data, new TypeToken<Map<String,Object>>(){
			}.getType());
		return new HashMap<>();
	}
	
//..........checks if Bill file exist or not...........	
	public static Boolean isFileExist(String path) {
		try {
			File file = new File(path);
			return (file != null && file.exists()) ? Boolean.TRUE:Boolean.FALSE;
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return false;
	}
}
