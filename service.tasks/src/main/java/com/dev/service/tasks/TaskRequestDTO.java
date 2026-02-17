package com.dev.service.tasks;

import java.time.LocalDateTime;

public record TaskRequestDTO(String title, String email, LocalDateTime dueDate, Boolean notified) {
}
