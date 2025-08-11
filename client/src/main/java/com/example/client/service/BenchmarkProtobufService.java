package com.example.client.service;

import com.example.proto.LargeDataObjectList;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class BenchmarkProtobufService {

    private final WebClient webClient;

    public BenchmarkProtobufService(WebClient webClient, @Value("${server.protobuf.url:http://localhost:8080/api/protobuf}") String baseUrl) {
        this.webClient = webClient.mutate()
            .baseUrl(baseUrl)
            .build();
    }

    public long benchmarkProtobuf(int sizeKb, int iterations) {
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            byte[] responseBytes = webClient.get()
                    .uri(uriBuilder -> uriBuilder.queryParam("sizeKb", sizeKb).build())
                    .accept(MediaType.parseMediaType("application/x-protobuf"))
                    .retrieve()
                    .bodyToMono(byte[].class)
                    .block();

            try {
                // Deserialize the protobuf bytes into LargeDataObjectList
                LargeDataObjectList response = LargeDataObjectList.parseFrom(responseBytes);
                // Optionally measure payload size: responseBytes.length
            } catch (Exception e) {
                throw new RuntimeException("Failed to parse protobuf response", e);
            }
        }
        long end = System.nanoTime();
        return (end - start) / 1_000_000; // ms
    }
}
