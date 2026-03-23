package com.example.bai6.service;

import com.example.bai6.dto.ProductPageResult;
import com.example.bai6.model.Category;
import com.example.bai6.model.Product;
import com.example.bai6.store.InMemoryStore;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

@Service
public class ProductService {
    private final InMemoryStore store;

    public ProductService(InMemoryStore store) {
        this.store = store;
    }

    public ProductPageResult searchProducts(String keyword, Integer categoryId, String sort, int page, int size) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);

        List<Product> filtered = store.getAllProducts().stream()
                .filter(product -> normalizedKeyword.isBlank() || product.getName().toLowerCase(Locale.ROOT).contains(normalizedKeyword))
                .filter(product -> categoryId == null || categoryId <= 0 || (product.getCategory() != null && product.getCategory().getId() == categoryId))
                .sorted(resolveComparator(sort))
                .toList();

        int totalItems = filtered.size();
        int totalPages = totalItems == 0 ? 0 : (int) Math.ceil((double) totalItems / size);
        int safePage = Math.max(0, page);
        if (totalPages > 0 && safePage >= totalPages) {
            safePage = totalPages - 1;
        }

        int fromIndex = Math.min(safePage * size, totalItems);
        int toIndex = Math.min(fromIndex + size, totalItems);
        List<Product> pageItems = filtered.subList(fromIndex, toIndex);

        return ProductPageResult.builder()
                .products(pageItems)
                .currentPage(safePage)
                .totalPages(totalPages)
                .first(safePage <= 0)
                .last(totalPages == 0 || safePage >= totalPages - 1)
                .build();
    }

    public Product getProductById(Long id) {
        return store.getProductById(id);
    }

    public void saveProduct(Product product) {
        normalizeProduct(product);
        store.saveProduct(product);
    }

    public void deleteProduct(Long id) {
        store.deleteProduct(id);
    }

    private void normalizeProduct(Product product) {
        if (product.getImage() == null || product.getImage().isBlank()) {
            product.setImage("https://via.placeholder.com/900x700?text=SmartStore");
        }
        if (product.getDescription() == null || product.getDescription().isBlank()) {
            product.setDescription("Sản phẩm nổi bật trong bộ sưu tập SmartStore, phù hợp học tập, làm việc và giải trí.");
        }
        Category category = product.getCategory();
        if (category != null) {
            product.setCategory(store.getCategoryById(category.getId()));
        }
    }

    private Comparator<Product> resolveComparator(String sort) {
        if ("price_asc".equalsIgnoreCase(sort)) {
            return Comparator.comparing(Product::getPrice);
        }
        if ("price_desc".equalsIgnoreCase(sort)) {
            return Comparator.comparing(Product::getPrice).reversed();
        }
        if ("name_asc".equalsIgnoreCase(sort)) {
            return Comparator.comparing(Product::getName, String.CASE_INSENSITIVE_ORDER);
        }
        return Comparator.comparing(Product::getId).reversed();
    }
}
