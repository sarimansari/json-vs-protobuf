package com.example.server.controller;

import com.example.proto.LargeDataObject;
import com.example.proto.LargeDataObjectList;
import com.example.server.service.LargePayloadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TestController {

    @Autowired
    private LargePayloadService largePayloadService;

    @GetMapping(value = "api/json", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<com.example.server.model.LargeDataObject> getJson(@RequestParam(defaultValue = "1024") int sizeKb) {
        return largePayloadService.generateLargePayloadForJson(sizeKb);
    }

    @GetMapping(value = "/api/protobuf", produces = "application/x-protobuf")
    public ResponseEntity<byte[]> getProtobuf(@RequestParam(defaultValue = "1024") int sizeKb) {
        List<LargeDataObject> largeDataObjects = largePayloadService.generateLargePayloadForProtoBuf(sizeKb);
        LargeDataObjectList.Builder builder = LargeDataObjectList.newBuilder();
        builder.addAllData(largeDataObjects);
        return ResponseEntity.ok().body(builder.build().toByteArray());
    }

}
