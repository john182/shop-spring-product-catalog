package com.shop.product.catalog.infrastructure.persistence.product;


import com.shop.product.catalog.application.PageModel;
import com.shop.product.catalog.application.product.query.ProductDetailOutput;
import com.shop.product.catalog.application.product.query.ProductQueryService;
import com.shop.product.catalog.application.product.query.ProductSummaryOutput;
import com.shop.product.catalog.application.utility.Mapper;
import com.shop.product.catalog.domain.model.product.Product;
import com.shop.product.catalog.domain.model.product.ProductNotFoundException;
import com.shop.product.catalog.domain.model.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductQueryServiceImpl implements ProductQueryService {

    private final ProductRepository productRepository;
    private final Mapper mapper;

    @Override
    public ProductDetailOutput findById(UUID productId) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException(productId));
        return mapper.convert(product, ProductDetailOutput.class);
    }

    @Override
    public PageModel<ProductSummaryOutput> filter(Integer size, Integer number) {
        return null;
    }
}