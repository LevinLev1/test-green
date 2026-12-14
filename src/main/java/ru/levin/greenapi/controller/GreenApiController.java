package ru.levin.greenapi.controller;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.levin.greenapi.dto.InstanceRequest;
import ru.levin.greenapi.dto.SendFileByUrlRequest;
import ru.levin.greenapi.dto.SendMessageRequest;
import ru.levin.greenapi.service.GreenApiService;

@RestController
@RequestMapping("/api/green")
public class GreenApiController {

    private final GreenApiService greenApiService;

    public GreenApiController(GreenApiService greenApiService) {
        this.greenApiService = greenApiService;
    }

    @PostMapping("/getSettings")
    public JsonNode getSettings(@Valid @RequestBody InstanceRequest request) {
        return greenApiService.getSettings(request);
    }

    @PostMapping("/getStateInstance")
    public JsonNode getStateInstance(@Valid @RequestBody InstanceRequest request) {
        return greenApiService.getStateInstance(request);
    }

    @PostMapping("/sendMessage")
    public JsonNode sendMessage(@Valid @RequestBody SendMessageRequest request) {
        return greenApiService.sendMessage(request);
    }

    @PostMapping("/sendFileByUrl")
    public JsonNode sendFileByUrl(@Valid @RequestBody SendFileByUrlRequest request) {
        return greenApiService.sendFileByUrl(request);
    }
}
