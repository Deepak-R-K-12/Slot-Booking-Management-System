package com.slotbooking.dto;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public record CreateSlotRequest(@NotBlank String title, @NotNull LocalDateTime startTime, @NotNull LocalDateTime endTime) {}
