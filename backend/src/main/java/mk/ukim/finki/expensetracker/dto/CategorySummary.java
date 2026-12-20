package mk.ukim.finki.expensetracker.dto;

import java.math.BigDecimal;

public record CategorySummary(Long id, String name, String color, BigDecimal total) {
}
