package controller;


	

	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;

import entity.Product;
import service.ProductService;

	//import com.example.entity.Product;
	//import com.example.service.ProductService;

	@RestController
	@RequestMapping("/products")
	@CrossOrigin("*")
	public class ProductController {

	    @Autowired
	    private ProductService service;

	    @PostMapping
	    public Product addProduct(@RequestBody Product p) {
	        return service.save(p);
	    }

	    @GetMapping
	    public List<Product> getAll() {
	        return service.getAll();
	    }

	    @GetMapping("/name/{name}")
	    public List<Product> getByName(@PathVariable String name) {
	        return service.getByName(name);
	    }

	    @GetMapping("/category/{category}")
	    public List<Product> getByCategory(@PathVariable String category) {
	        return service.getByCategory(category);
	    }

	    @GetMapping("/price")
	    public List<Product> getByPriceRange(@RequestParam double min,
	                                         @RequestParam double max) {
	        return service.getByPriceRange(min, max);
	    }

	    @GetMapping("/search")
	    public List<Product> search(@RequestParam String keyword) {
	        return service.search(keyword);
	    }

	    @DeleteMapping("/{id}")
	    public String delete(@PathVariable Long id) {
	        service.delete(id);
	        return "Deleted Successfully";
	    }
	}

