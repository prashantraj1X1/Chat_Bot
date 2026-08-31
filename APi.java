import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import okhttp3.*; // For HTTP requests
import org.json.JSONObject; // For JSON parsing


public class APi {
    
    private static final String API_KEY = "AIzaSyA-1LrrRjkYlysEnts4fOionUW5lOSXQ4w";
    private static final String GEMINI_ENDPOINT = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent";

    // Function to read the content of a file
    private static String readFileAsString(String filePath) throws IOException {
        return new String(Files.readAllBytes(Paths.get(filePath)));
    }

    // Function to generate summary using Gemini API
    public static Map<String, String> generateSummary(String filePath, String user1, String user2) throws IOException {
        OkHttpClient client = new OkHttpClient();
        
        // Read the file content
        String fileContent = readFileAsString(filePath);

        // Prepare JSON request body
        JSONObject requestBody = new JSONObject();
        requestBody.put("prompt", fileContent + 
            "\nCombine the detected text into a clear, meaningful, and human-readable summary in which message is being conveyed to " + user2 + 
            ". Feel free to use emojis to enhance readability. Just provide the final output without any additional explanation. " +
            "You can change lines of text and format it as you like. Make it an informal chat.");
        
        // Create request
        Request request = new Request.Builder()
            .url(GEMINI_ENDPOINT + "?key=" + API_KEY)
            .post(RequestBody.create(requestBody.toString(), MediaType.parse("application/json")))
            .build();
        
        // Execute request and get response
        Response response = client.newCall(request).execute();
        
        // Parse response JSON
        String responseBody = response.body().string();
        JSONObject jsonResponse = new JSONObject(responseBody);
        String summaryText = jsonResponse.getJSONObject("candidates").getString("content");

        // Store result in a map
        Map<String, String> result = new HashMap<>();
        result.put(user1, summaryText);
        return result;
    }

}
