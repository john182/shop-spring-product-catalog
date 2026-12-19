package com.shop.product.catalog.infrastructure.persistence.category;

import com.shop.product.catalog.application.PageModel;
import com.shop.product.catalog.application.ResourceNotFoundException;
import com.shop.product.catalog.application.category.query.CategoryDetailOutput;
import com.shop.product.catalog.application.category.query.CategoryQueryService;
import com.shop.product.catalog.application.utility.Mapper;
import com.shop.product.catalog.domain.model.category.Category;
import com.shop.product.catalog.domain.model.category.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryQueryServiceImpl implements CategoryQueryService {

    private final CategoryRepository categoryRepository;
    private final Mapper mapper;

    @Override
    public PageModel<CategoryDetailOutput> filter(Integer size, Integer number) {
        return null;
    }

    @Override
    public CategoryDetailOutput findById(UUID categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(ResourceNotFoundException::new);
        return mapper.convert(category, CategoryDetailOutput.class);
    }
}