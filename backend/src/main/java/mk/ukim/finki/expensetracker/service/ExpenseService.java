package mk.ukim.finki.expensetracker.service;

import mk.ukim.finki.expensetracker.dto.CategorySummary;
import mk.ukim.finki.expensetracker.dto.ExpenseRequest;
import mk.ukim.finki.expensetracker.dto.ExpenseResponse;
import mk.ukim.finki.expensetracker.exception.NotFoundException;
import mk.ukim.finki.expensetracker.model.Category;
import mk.ukim.finki.expensetracker.model.Expense;
import mk.ukim.finki.expensetracker.repository.CategoryRepository;
import mk.ukim.finki.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseService(ExpenseRepository expenseRepository, CategoryRepository categoryRepository) {
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public List<ExpenseResponse> findAll(YearMonth month) {
        List<Expense> expenses = month == null
                ? expenseRepository.findAllByOrderBySpentOnDescIdDesc()
                : expenseRepository.findBySpentOnBetweenOrderBySpentOnDescIdDesc(month.atDay(1), month.atEndOfMonth());
        return expenses.stream().map(ExpenseResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<CategorySummary> summary(YearMonth month) {
        Map<Long, BigDecimal> totals = new HashMap<>();
        for (ExpenseResponse e : findAll(month)) {
            if (e.categoryId() != null) {
                totals.merge(e.categoryId(), e.amount(), BigDecimal::add);
            }
        }
        return categoryRepository.findAll().stream()
                .map(c -> new CategorySummary(c.getId(), c.getName(), c.getColor(),
                        totals.getOrDefault(c.getId(), BigDecimal.ZERO)))
                .sorted(Comparator.comparing(CategorySummary::total).reversed()
                        .thenComparing(CategorySummary::name))
                .toList();
    }

    @Transactional
    public ExpenseResponse create(ExpenseRequest request) {
        Expense expense = new Expense();
        apply(expense, request);
        return ExpenseResponse.from(expenseRepository.save(expense));
    }

    @Transactional
    public ExpenseResponse update(Long id, ExpenseRequest request) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Трошокот не постои"));
        apply(expense, request);
        return ExpenseResponse.from(expense);
    }

    @Transactional
    public void delete(Long id) {
        if (!expenseRepository.existsById(id)) {
            throw new NotFoundException("Трошокот не постои");
        }
        expenseRepository.deleteById(id);
    }

    private void apply(Expense expense, ExpenseRequest request) {
        expense.setTitle(request.title().trim());
        expense.setAmount(request.amount());
        if (request.spentOn() != null) {
            expense.setSpentOn(request.spentOn());
        }
        Category category = null;
        if (request.categoryId() != null) {
            category = categoryRepository.findById(request.categoryId())
                    .orElseThrow(() -> new NotFoundException("Категоријата не постои"));
        }
        expense.setCategory(category);
    }
}
