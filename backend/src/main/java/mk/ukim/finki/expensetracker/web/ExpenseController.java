package mk.ukim.finki.expensetracker.web;

import jakarta.validation.Valid;
import mk.ukim.finki.expensetracker.dto.CategorySummary;
import mk.ukim.finki.expensetracker.dto.ExpenseRequest;
import mk.ukim.finki.expensetracker.dto.ExpenseResponse;
import mk.ukim.finki.expensetracker.service.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping
    public List<ExpenseResponse> findAll(@RequestParam(required = false) String month) {
        return expenseService.findAll(parseMonth(month));
    }

    @GetMapping("/summary")
    public List<CategorySummary> summary(@RequestParam(required = false) String month) {
        return expenseService.summary(parseMonth(month));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ExpenseResponse create(@Valid @RequestBody ExpenseRequest request) {
        return expenseService.create(request);
    }

    @PutMapping("/{id}")
    public ExpenseResponse update(@PathVariable Long id, @Valid @RequestBody ExpenseRequest request) {
        return expenseService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        expenseService.delete(id);
    }

    private YearMonth parseMonth(String month) {
        if (month == null || month.isBlank()) {
            return null;
        }
        try {
            return YearMonth.parse(month);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Месецот треба да е во формат YYYY-MM");
        }
    }
}
