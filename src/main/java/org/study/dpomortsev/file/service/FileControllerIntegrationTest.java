package org.study.dpomortsev.file.service;

import org.study.dpomortsev.file.service.model.FileLoadRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FileControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private static final String TEST_FILENAME = "data_storage.json";
    private static final String VALID_SOURCE = "Ivanov";
    private static final String INVALID_SOURCE = "Petrov";

    @BeforeEach
    void setUp() throws Exception {
        // Удаляем тестовый файл перед каждым тестом
        Files.deleteIfExists(Path.of(TEST_FILENAME));
    }

    @AfterAll
    static void tearDown() throws Exception {
        // Очищаем после всех тестов
        Files.deleteIfExists(Path.of(TEST_FILENAME));
    }

    @Test
    @Order(1)
    void whenValidReplaceRequest_thenFileCreated() throws Exception {
        FileLoadRequest request = new FileLoadRequest(VALID_SOURCE, 1L, "Test content");

        mockMvc.perform(put("/replace")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                        .andExpect(status().isOk());
    }

    @Test
    @Order(2)
    void whenInvalidSource_thenBadRequest() throws Exception {
        mockMvc.perform(put("/replace")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString("")))
                        .andExpect(status().isBadRequest());
    }

    @Test
    @Order(3)
    void whenGetFileExists_thenReturnContent() throws Exception {
        String expectedContent = "Hello from test!";
        FileLoadRequest request = new FileLoadRequest(VALID_SOURCE, 1L, expectedContent);

        mockMvc.perform(put("/replace")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                        .andExpect(status().isOk());

        mockMvc.perform(get("/get"))
                .andExpect(status().isOk())
                .andExpect(content().string(expectedContent));
    }

    @Test
    @Order(4)
    void whenGetFileNotExists_thenReturnNotFound() throws Exception {
        mockMvc.perform(get("/get"))
                .andExpect(status().isNotFound());
    }
}