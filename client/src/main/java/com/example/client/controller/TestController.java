package com.example.client.controller;

import com.example.client.service.BenchmarkJsonService;
import com.example.client.service.BenchmarkProtobufService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private BenchmarkJsonService benchmarkJsonService;

    @Autowired
    private BenchmarkProtobufService benchmarkProtobufService;

    @GetMapping("/api/test-json")
    public String testJson(@RequestParam(defaultValue = "1024") int sizeKb, @RequestParam(defaultValue = "1") int iterations) {
        long ms = benchmarkJsonService.benchmarkJson(sizeKb, iterations);
        return "Json: " + ms + " ms for " + iterations + " requests";
    }

    @GetMapping("/api/test-protobuf")
    public String testProtobuf(@RequestParam(defaultValue = "1024") int sizeKb, @RequestParam(defaultValue = "1") int iterations) {
        long ms = benchmarkProtobufService.benchmarkProtobuf(sizeKb, iterations);
        return "Protobuf: " + ms + " ms for " + iterations + " requests";
    }

}
