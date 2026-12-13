
package com.studyroom.storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DataStorage {

    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    public <T> List<T> load(String filePath, Class<T> type)
            throws IOException {

        File file = new File(filePath);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        JavaType listType = mapper.getTypeFactory()
                .constructCollectionType(List.class, type);

        return mapper.readValue(file, listType);
    }

    public <T> void save(String filePath, List<T> items)
            throws IOException {

        File file = new File(filePath);

        File parent = file.getParentFile();

        if (parent != null) {
            parent.mkdirs();
        }

        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(file, items);
    }
}
