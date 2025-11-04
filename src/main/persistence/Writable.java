package persistence;

import org.json.JSONObject;

// based on the JsonSerializationDemo
public interface Writable {
    // EFFECTS: returns this as a JSON object
    JSONObject toJson();
}
