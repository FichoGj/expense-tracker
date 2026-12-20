package mk.ukim.finki.expensetracker.service;

import mk.ukim.finki.expensetracker.dto.CategoryRequest;
import mk.ukim.finki.expensetracker.exception.ConflictException;
import mk.ukim.finki.expensetracker.model.Category;
import mk.ukim.finki.expensetracker.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> findAll() {
        return categoryRepository.findAllByOrderByNameAsc();
    }

    @Transactional
    public Category create(CategoryRequest request) {
        String name = request.name().trim();
        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new ConflictException("Категоријата веќе постои");
        }
        String color = request.color() != null ? request.color() : "#888888";
        return categoryRepository.save(new Category(name, color));
    }
}
