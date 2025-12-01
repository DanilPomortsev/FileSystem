package org.study.dpomortsev.file.service.model;

public record FileLoadRequest(
    String source,
    Long id,
    String payload
) {
}
