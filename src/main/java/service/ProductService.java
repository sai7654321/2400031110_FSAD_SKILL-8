package service;








import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entity.Product;
import repository.ProductRepository;

//import com.example.product.entity.Product;
//import com.example.product.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public Product save(Product p) {
        return repo.save(p);
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public List<Product> getByName(String name) {
        return repo.findByName(name);
    }

    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<Product> getByPriceRange(double min, double max) {
        return repo.findProductsInRange(min, max);
    }

    public List<Product> search(String keyword) {
        return repo.searchByName(keyword);   // ✅ FIXED
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}