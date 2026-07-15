package com.tw.joi.delivery.service;

import com.tw.joi.delivery.domain.GroceryProduct;
import com.tw.joi.delivery.exception.ProductNotFoundException;
import com.tw.joi.delivery.seedData.SeedData;
import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final List<GroceryProduct> products= SeedData.groceryProducts;

    public GroceryProduct getProduct(String productId, String outletId) {
        return products.stream()
            .filter(groceryProduct ->
                        groceryProduct.getProductId().equals(productId)
                            && groceryProduct.getStore().getOutletId().equals(outletId))
            .findFirst()
            .orElse(null);
    }
    public GroceryProduct fetchProduct(String productId) {
        return SeedData.groceryProducts.stream()
                .filter(product -> productId.equals(product.getProductId()))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }

}
