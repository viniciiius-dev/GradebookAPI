package com.viniciiiusdev.gradebookapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record GradeRecord(@Min(value = 0, message = "Score needs to be between 0 and 10") @Max(value = 10, message = "Score needs to be between 0 and 10") Double score, @Min(value = 1, message = "Subject IDs go from 1 to 12") @Max(value = 12, message = "Subject IDs go from 1 to 12") Long subjectId, Long studentId) {
}
