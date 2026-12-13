package com.AutomationExercises.utils.DataReader;

import com.AutomationExercises.utils.Logs.LogsManager;
import com.jayway.jsonpath.JsonPath;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;

public class JsonReader {
    String jsonReader;
    String jsonFileName;

    public JsonReader(String jsonFileName) {
        this.jsonFileName = jsonFileName;
        try {
            JSONObject data = (JSONObject) new JSONParser().parse(new FileReader("src/test/resources/test-data/" + jsonFileName +".json"));
            jsonReader = data.toJSONString();
        }
        catch (Exception e) {
            LogsManager.error("Error reading json file: " +jsonFileName +e.getMessage());
            jsonReader = "{}";
        }
    }

    public String getJsonData(String jsonPath) {
        try {
            return JsonPath.read(jsonReader, jsonPath);
        }
        catch (Exception e) {
            LogsManager.error("Error reading JSON file: " + e.getMessage());
            return null;
        }
    }
}
