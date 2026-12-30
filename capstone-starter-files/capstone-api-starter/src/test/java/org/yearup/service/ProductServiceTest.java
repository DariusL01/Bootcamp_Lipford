package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ProductServiceTest
{
    @Test
    void search_withNoFilters_includesNonFeaturedProducts()
    {
        ProductRepository repository = mock(ProductRepository.class);
        Product featured = new Product();
        featured.setFeatured(true);
        Product notFeatured = new Product();
        notFeatured.setFeatured(false);
        when(repository.findAll()).thenReturn(List.of(featured, notFeatured));

        List<Product> results = new ProductService(repository).search(null, null, null, null);

        assertEquals(2, results.size());
    }

    @Test
    void update_changesStock()
    {
        ProductRepository repository = mock(ProductRepository.class);
        Product existing = new Product();
        existing.setStock(5);
        Product changes = new Product();
        changes.setStock(20);
        when(repository.findById(1)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Product result = new ProductService(repository).update(1, changes);

        assertEquals(20, result.getStock());
    }
}
