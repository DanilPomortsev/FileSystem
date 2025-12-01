package org.study.dpomortsev.file.service.controller.rest;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.study.dpomortsev.file.service.model.FileLoadRequest;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Slf4j
@RestController
public class FileController {
    private final String FILE_NAME = "data_storage.json";
    private final String SOURCE_SURNAME = "Ivanov";

    @PutMapping("replace")
    public ResponseEntity<Object> putFile(
            @RequestBody
            FileLoadRequest request
    ) {
        try {
            Files.writeString(Path.of(FILE_NAME), request.payload());

            return ResponseEntity.ok("File successfully replaced");
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error saving file: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unexpected error: " + e.getMessage());
        }
    }

    @GetMapping(value = "/get", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getFile() {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return ResponseEntity.notFound().build();
            }

            String fileContent = Files.readString(Path.of(FILE_NAME));

            return ResponseEntity.ok(fileContent);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error reading file: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unexpected error: " + e.getMessage());
        }
    }
}
