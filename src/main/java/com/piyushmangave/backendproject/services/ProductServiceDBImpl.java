package com.piyushmangave.backendproject.services;

import com.piyushmangave.backendproject.exceptions.ProductNotFoundException;
import com.piyushmangave.backendproject.models.Category;
import com.piyushmangave.backendproject.models.Product;
import com.piyushmangave.backendproject.repositories.CategoryRepository;
import com.piyushmangave.backendproject.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("dbProductService")
public class ProductServiceDBImpl implements ProductService
{
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public ProductServiceDBImpl(ProductRepository productRepository, CategoryRepository categoryRepository)
    {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Product createProduct(Product product)
    {
        String categoryName = product.getCategory().getName();
        Optional<Category> category = categoryRepository.findByName(categoryName);
        Category toBePutInProduct = null;
        if(category.isEmpty())
        {
            Category toSaveCategory = new Category();
            toSaveCategory.setName(categoryName);
            toBePutInProduct = categoryRepository.save(toSaveCategory);
        }
        else
        {
            toBePutInProduct = category.get();
        }

        product.setCategory(toBePutInProduct);
        Product savedProduct = productRepository.save(product);
        return savedProduct;
    }

    @Override
    public List<Product> getAllProducts()
    {
        return productRepository.findAll();
    }

    @Override
    public Product partialUpdateProduct(Long productId, Product product) throws ProductNotFoundException {
        Optional<Product> productToUpdateOptional = productRepository.findById(productId);

        if(productToUpdateOptional.isEmpty())
        {
            throw new ProductNotFoundException();
        }

        Product productToUpdate = productToUpdateOptional.get();

        if(product.getDescription() != null)
        {
            productToUpdate.setDescription(product.getDescription());
        }

        if(product.getPrice() != null)
        {
            productToUpdate.setPrice(product.getPrice());
        }

        if(product.getTitle() != null)
        {
            productToUpdate.setTitle(product.getTitle());
        }

        if(product.getCategory() != null)
        {
            String categoryName = product.getCategory().getName();
            Optional<Category> category = categoryRepository.findByName(categoryName);
            Category toBePutInProduct = null;
            if(category.isEmpty())
            {
                Category toSaveCategory = new Category();
                toSaveCategory.setName(categoryName);
                toBePutInProduct = categoryRepository.save(toSaveCategory);
            }
            else
            {
                toBePutInProduct = category.get();
            }

            productToUpdate.setCategory(toBePutInProduct);
        }

        return productRepository.save(productToUpdate);
    }
}
