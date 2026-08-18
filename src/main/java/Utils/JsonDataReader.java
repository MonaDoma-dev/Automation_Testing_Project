package Utils;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class JsonDataReader {
    private static JsonNode rootNode;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            rootNode = mapper.readTree(new File("src/test/resources/testdata.json"));
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to read testdata.json");
        }
    }

    public static String getData(String section, String key) {
        return rootNode.path(section).path(key).asText();
    }
}