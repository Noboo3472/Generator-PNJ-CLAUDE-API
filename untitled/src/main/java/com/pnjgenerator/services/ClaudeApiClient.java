package com.pnjgenerator.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.ArrayNode;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;

public class ClaudeApiClient {
    private static final String API_URL = "https://api.anthropic.com/v1/messages";
    private final String apiKey;

    public ClaudeApiClient(){
        this.apiKey=System.getenv("ANTHROPIC_API_KEY");
        if (apiKey==null||apiKey.isBlank()){
            throw new IllegalStateException("La clé ANTHROPIC_API_KEY n'est pas définie");
        }
    }

    public String envoyerPrompt (String prompt) throws Exception{
        ObjectMapper mapper = new ObjectMapper();

        ObjectNode message = mapper.createObjectNode();
        message.put("role", "user");
        message.put("content", prompt);

        ArrayNode messages = mapper.createArrayNode();
        messages.add(message);

        ObjectNode body = mapper.createObjectNode();
        body.put("model", "claude-sonnet-4-5");
        body.put("max_tokens", 2000);
        body.set("messages", messages);

        String jsonBody = mapper.writeValueAsString(body);

        HttpClient client= HttpClient.newBuilder().build();

        HttpRequest request=HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .header("x-api-key",apiKey)
                .header("anthropic-version","2023-06-01")
                .header("content-type","application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() !=200){
            throw new RuntimeException("Erreur API CLAUDE, code" + response.statusCode() + " : " + response.body());
        }
        return null;
    }
}
