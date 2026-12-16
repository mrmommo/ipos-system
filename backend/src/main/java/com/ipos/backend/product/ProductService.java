package com.ipos.backend.product;

import com.ipos.backend.common.BusinessException;
import com.ipos.backend.common.ErrorCodes;
import com.ipos.backend.product.dto.ProductRequest;
import com.ipos.backend.product.dto.ProductResponse;
import com.ipos.backend.inventory.entity.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public List<ProductResponse> getAll() {
        return productRepository.findAll().stream()
                .map(ProductResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse getById(Long id) {
        return ProductResponse.from(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public ProductResponse getByCode(String code) {
        Product p = productRepository.findByProductCode(code)
                .orElseThrow(() -> new BusinessException(HttpStatus.NOT_FOUND, ErrorCodes.PRODUCT_NOT_FOUND));
        return ProductResponse.from(p);
    }

    @Transactional
    public ProductResponse create(ProductRequest req) {
        if (productRepository.existsByProductCode(req.getProductCode())) {
            throw new BusinessException(HttpStatus.CONFLICT, ErrorCodes.PRODUCT_CODE_DUPLICATE);
        }
        Product p = new Product();
        applyRequest(p, req);
        return ProductResponse.from(productRepository.save(p));
    }

    @Transactional
    public ProductResponse update(Long id, ProductRequest req) {
        Product p = findOrThrow(id);
        if (productRepository.existsByProductCodeAndIdNot(req.getProductCode(), id)) {
            throw new BusinessException(HttpStatus.CONFLICT, ErrorCodes.PRODUCT_CODE_DUPLICATE);
        }
        applyRequest(p, req);
        return ProductResponse.from(productRepository.save(p));
    }

    @Transactional
    public void delete(Long id) {
        productRepository.delete(findOrThrow(id));
    }

    // ---- helper ----
    private Product findOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new BusinessException(HttpStatus.NOT_FOUND, ErrorCodes.PRODUCT_NOT_FOUND));
    }

    private void applyRequest(Product p, ProductRequest req) {
        p.setProductCode(req.getProductCode());
        p.setProductName(req.getProductName());
        p.setPrice(req.getPrice());
        p.setCostPrice(req.getCostPrice());
        p.setUnit(req.getUnit());
        p.setActive(req.getActive() == null || req.getActive());
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> search(String keyword) {
        return productRepository.findByProductNameContainingIgnoreCase(keyword).stream()
                .map(ProductResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getActive() {
        return productRepository.findByActiveTrue().stream()
                .map(ProductResponse::from)
                .toList();
    }
}