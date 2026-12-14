package ru.levin.greenapi.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import ru.levin.greenapi.config.GreenApiProperties;
import ru.levin.greenapi.dto.InstanceRequest;
import ru.levin.greenapi.dto.SendFileByUrlRequest;
import ru.levin.greenapi.dto.SendMessageRequest;
import ru.levin.greenapi.exception.GreenApiClientException;

import java.net.URI;
import java.util.Locale;

@Service
public class GreenApiService {

    private static final String DEFAULT_FILE_NAME = "file.bin";

    private final RestClient restClient;
    private final GreenApiProperties properties;
    private final ObjectMapper objectMapper;

    public GreenApiService(RestClient restClient, GreenApiProperties properties, ObjectMapper objectMapper) {
        this.restClient = restClient;
        this.properties = properties;
        this.objectMapper = objectMapper;
    }

    public JsonNode getSettings(InstanceRequest request) {
        return get(buildUrl(request.idInstance(), request.apiTokenInstance(), "getSettings"));
    }

    public JsonNode getStateInstance(InstanceRequest request) {
        return get(buildUrl(request.idInstance(), request.apiTokenInstance(), "getStateInstance"));
    }

    public JsonNode sendMessage(SendMessageRequest request) {
        ObjectNode body = objectMapper.createObjectNode();
        body.put("chatId", normalizeChatId(request.phone()));
        body.put("message", request.message());
        return post(buildUrl(request.idInstance(), request.apiTokenInstance(), "sendMessage"), body);
    }

    public JsonNode sendFileByUrl(SendFileByUrlRequest request) {
        ObjectNode body = objectMapper.createObjectNode();
        body.put("chatId", normalizeChatId(request.phone()));
        body.put("urlFile", request.urlFile());
        body.put("fileName", extractFileName(request.urlFile()));
        return post(buildUrl(request.idInstance(), request.apiTokenInstance(), "sendFileByUrl"), body);
    }

    private JsonNode get(String url) {
        try {
            String response = restClient.get()
                    .uri(url)
                    .retrieve()
                    .body(String.class);
            return readJson(response);
        } catch (RestClientResponseException exception) {
            throw new GreenApiClientException(exception.getStatusCode().value(), exception.getResponseBodyAsString());
        }
    }

    private JsonNode post(String url, ObjectNode body) {
        try {
            String response = restClient.post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(String.class);
            return readJson(response);
        } catch (RestClientResponseException exception) {
            throw new GreenApiClientException(exception.getStatusCode().value(), exception.getResponseBodyAsString());
        }
    }

    private String buildUrl(String idInstance, String apiTokenInstance, String method) {
        String baseUrl = trimTrailingSlash(properties.url());
        return baseUrl + "/waInstance" + idInstance + "/" + method + "/" + apiTokenInstance;
    }

    private String normalizeChatId(String phone) {
        String value = phone.trim();
        String lower = value.toLowerCase(Locale.ROOT);
        if (lower.endsWith("@c.us") || lower.endsWith("@g.us")) {
            return value;
        }
        return value + "@c.us";
    }

    private String extractFileName(String urlFile) {
        try {
            String path = URI.create(urlFile.trim()).getPath();
            if (path == null || path.isBlank() || "/".equals(path)) {
                return DEFAULT_FILE_NAME;
            }
            int slashIndex = path.lastIndexOf('/');
            String name = slashIndex >= 0 ? path.substring(slashIndex + 1) : path;
            if (name.isBlank() || !name.contains(".")) {
                return DEFAULT_FILE_NAME;
            }
            return name;
        } catch (Exception ignored) {
            return DEFAULT_FILE_NAME;
        }
    }

    private JsonNode readJson(String response) {
        if (response == null || response.isBlank()) {
            return objectMapper.createObjectNode();
        }
        try {
            return objectMapper.readTree(response);
        } catch (Exception exception) {
            return objectMapper.getNodeFactory().textNode(response);
        }
    }

    private String trimTrailingSlash(String value) {
        if (value.endsWith("/")) {
            return value.substring(0, value.length() - 1);
        }
        return value;
    }
}
