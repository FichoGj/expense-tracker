package mk.ukim.finki.expensetracker.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseRequest(
        @NotBlank(message = "Описот е задолжителен")
        @Size(max = 120)
        String title,

        @NotNull(message = "Износот е задолжителен")
        @DecimalMin(value = "0.01", message = "Износот мора да е поголем од 0")
        BigDecimal amount,

        Long categoryId,

        LocalDate spentOn
) {
}
