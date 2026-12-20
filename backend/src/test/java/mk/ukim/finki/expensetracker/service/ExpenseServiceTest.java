package mk.ukim.finki.expensetracker.service;

import mk.ukim.finki.expensetracker.dto.CategorySummary;
import mk.ukim.finki.expensetracker.dto.ExpenseRequest;
import mk.ukim.finki.expensetracker.exception.NotFoundException;
import mk.ukim.finki.expensetracker.model.Category;
import mk.ukim.finki.expensetracker.model.Expense;
import mk.ukim.finki.expensetracker.repository.CategoryRepository;
import mk.ukim.finki.expensetracker.repository.ExpenseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ExpenseService expenseService;

    private Category category(long id, String name) {
        Category c = new Category(name, "#000000");
        c.setId(id);
        return c;
    }

    private Expense expense(String title, String amount, Category category) {
        Expense e = new Expense();
        e.setTitle(title);
        e.setAmount(new BigDecimal(amount));
        e.setCategory(category);
        e.setSpentOn(LocalDate.of(2026, 12, 10));
        return e;
    }

    @Test
    void summaryAddsUpAmountsPerCategory() {
        Category food = category(1, "Храна");
        Category transport = category(2, "Транспорт");
        YearMonth december = YearMonth.of(2026, 12);

        when(expenseRepository.findBySpentOnBetweenOrderBySpentOnDescIdDesc(december.atDay(1), december.atEndOfMonth()))
                .thenReturn(List.of(
                        expense("Ручек", "350", food),
                        expense("Вечера", "500", food),
                        expense("Такси", "200", transport)));
        when(categoryRepository.findAll()).thenReturn(List.of(food, transport));

        List<CategorySummary> result = expenseService.summary(december);

        assertEquals(2, result.size());
        assertEquals("Храна", result.get(0).name());
        assertEquals(0, new BigDecimal("850").compareTo(result.get(0).total()));
        assertEquals(0, new BigDecimal("200").compareTo(result.get(1).total()));
    }

    @Test
    void createFailsForUnknownCategory() {
        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());
        ExpenseRequest request = new ExpenseRequest("Кино", new BigDecimal("400"), 99L, null);

        assertThrows(NotFoundException.class, () -> expenseService.create(request));
        verify(expenseRepository, never()).save(any());
    }
}
