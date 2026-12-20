package mk.ukim.finki.expensetracker.repository;

import mk.ukim.finki.expensetracker.model.Expense;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    @EntityGraph(attributePaths = "category")
    List<Expense> findAllByOrderBySpentOnDescIdDesc();

    @EntityGraph(attributePaths = "category")
    List<Expense> findBySpentOnBetweenOrderBySpentOnDescIdDesc(LocalDate from, LocalDate to);
}
