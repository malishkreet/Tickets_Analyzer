package org.example.test.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.*;
import org.example.test.model.Ticket;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.util.List;

public final class TicketLoader {
    private static final String ROOT_KEY = "tickets";
    private static final TypeReference<List<Ticket>> TICKETS_TYPE = new TypeReference<>() {};
    private final ObjectMapper mapper = new ObjectMapper()
            .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public List<Ticket> load(String filePath) throws IOException {
        try (InputStream in = Files.newInputStream(Paths.get(filePath))) {
            JsonNode root = mapper.readTree(in);
            if (root == null || !root.isObject() || !root.has(ROOT_KEY) || !root.get(ROOT_KEY).isArray()) {
                throw new IOException("Ожидался JSON вида {\"tickets\": [...]}: " + filePath);
            }
            return mapper.convertValue(root.get(ROOT_KEY), TICKETS_TYPE);
        }
    }
}
