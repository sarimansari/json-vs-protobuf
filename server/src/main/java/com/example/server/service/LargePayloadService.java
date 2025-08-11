package com.example.server.service;

import com.example.proto.LargeDataObject;
import com.example.proto.NestedObject;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class LargePayloadService {
    public List<com.example.server.model.LargeDataObject> generateLargePayloadForJson(int sizeKb) {
        int approxObjSize = 2 * 1024; // ~2KB per object
        int count = Math.max(1, (sizeKb * 1024) / approxObjSize);
        List<com.example.server.model.LargeDataObject> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(randomObjectForJson(i));
        }
        return list;
    }

    public List<LargeDataObject> generateLargePayloadForProtoBuf(int sizeKb) {
        int approxObjSize = 2 * 1024; // ~2KB per object
        int count = Math.max(1, (sizeKb * 1024) / approxObjSize);
        List<LargeDataObject> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(randomObjectForProtobuf(i));
        }
        return list;
    }

    private LargeDataObject randomObjectForProtobuf(long id) {
        NestedObject nested = NestedObject.newBuilder()
                .setLevel(1)
                .setInfo(randomString(256))
                .build();
        return LargeDataObject.newBuilder()
                .setId(id)
                .setName(randomString(128))
                .setDescription(randomString(1024))
                .addTags(randomString(32))
                .addTags(randomString(32))
                .addTags(randomString(32))
                .setNested(nested)
                .build();
    }

    private com.example.server.model.LargeDataObject randomObjectForJson(long id) {
        com.example.server.model.LargeDataObject obj = new com.example.server.model.LargeDataObject();
        obj.setId(id);
        obj.setName(randomString(128));
        obj.setDescription(randomString(1024));
        obj.setTags(List.of(randomString(32), randomString(32), randomString(32)));
        com.example.server.model.LargeDataObject.NestedObject nested = new com.example.server.model.LargeDataObject.NestedObject();
        nested.setLevel(1);
        nested.setInfo(randomString(256));
        obj.setNested(nested);
        return obj;
    }

    private String randomString(int len) {
        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            sb.append((char) ('a' + r.nextInt(26)));
        }
        return sb.toString();
    }
}
