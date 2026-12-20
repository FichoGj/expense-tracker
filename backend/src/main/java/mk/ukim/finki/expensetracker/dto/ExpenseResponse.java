package mk.ukim.finki.expensetracker.dto;

import mk.ukim.finki.expensetracker.model.Category;
import mk.ukim.finki.expensetracker.model.Expense;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseResponse(
        Long id,
        String title,
        BigDecimal amount,
        LocalDate spentOn,
        Long categoryId,
        String categoryName,
        String categoryColor
) {
    public static ExpenseResponse from(Expense expense) {
        Category c = expense.getCategory();
        return new ExpenseResponse(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getSpentOn(),
                c != null ? c.getId() : null,
                c != null ? c.getName() : null,
                c != null ? c.getColor() : null
        );
    }
}
