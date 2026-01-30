package com.example.orch.rules;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;

import java.io.InputStream;
import java.util.List;

public class JsonRuleLoader {
    public static List<Rule> load(String resourcePath) throws Exception {
        ObjectMapper m = new ObjectMapper();
        ClassPathResource r = new ClassPathResource(resourcePath);
        try (InputStream is = r.getInputStream()) {
            return m.readValue(is, new TypeReference<List<Rule>>(){});
        }
    }
}
