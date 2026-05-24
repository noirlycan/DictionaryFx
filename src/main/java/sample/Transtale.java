package sample;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class Transtale {
    private static final String API_HOST = "google-translate20.p.rapidapi.com";
    private static final String API_KEY = "d5187ae4femsha463feea0619d31p144c47jsn1646ff88fc27";
    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private static final JSONParser jsonParser = new JSONParser();

    public static String translate(String text, String targetLang, String sourceLang) throws ParseException {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(String.format(
                            "https://%s/translate?text=%s&tl=%s&sl=%s",
                            API_HOST,
                            java.net.URLEncoder.encode(text, java.nio.charset.StandardCharsets.UTF_8),
                            targetLang,
                            sourceLang)))
                    .header("x-rapidapi-host", API_HOST)
                    .header("x-rapidapi-key", API_KEY)
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() != 200) {
                throw new ParseException(new IOException("HTTP error: " + response.statusCode()));
            }

            JSONObject jo = (JSONObject) jsonParser.parse(response.body());
            Map<String, Object> data = (Map<String, Object>) jo.get("data");
            return deString((String) data.get("translation"));
            
        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Translation failed", e);
        }
    }

    public static String deString(String s) {
        if (s == null || s.isEmpty()) return "";
        
        StringBuilder result = new StringBuilder(s.length() + 10);
        int charCount = 0;
        final int MAX_CHARS_PER_LINE = 40;
        
        for (char c : s.toCharArray()) {
            result.append(c);
            if (c == ' ') {
                charCount++;
                if (charCount >= MAX_CHARS_PER_LINE) {
                    result.append('\n');
                    charCount = 0;
                }
            }
        }
        return result.toString();
    }
}
