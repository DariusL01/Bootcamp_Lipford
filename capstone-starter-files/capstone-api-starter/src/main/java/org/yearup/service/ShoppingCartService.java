package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

@Service
public class ShoppingCartService
{
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        ShoppingCart cart = new ShoppingCart();

        for (CartItem row : shoppingCartRepository.findByUserId(userId))
        {
            ShoppingCartItem item = new ShoppingCartItem();
            item.setProduct(productService.getById(row.getProductId()));
            item.setQuantity(row.getQuantity());
            cart.add(item);
        }

        return cart;
    }

    public void addProduct(int userId, int productId)
    {
        if (productService.getById(productId) == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        CartItem row = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (row == null)
        {
            row = new CartItem(); // quantity starts at 1
            row.setUserId(userId);
            row.setProductId(productId);
        }
        else
        {
            row.setQuantity(row.getQuantity() + 1);
        }

        shoppingCartRepository.save(row);
    }

    public void updateQuantity(int userId, int productId, int quantity)
    {
        CartItem row = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (row != null)
        {
            row.setQuantity(quantity);
            shoppingCartRepository.save(row);
        }
    }

    @Transactional
    public void clearCart(int userId)
    {
        shoppingCartRepository.deleteByUserId(userId);
    }
}
