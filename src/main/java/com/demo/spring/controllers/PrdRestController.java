package com.demo.spring.controllers;


import com.demo.spring.entity.Product;
import com.demo.spring.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prd")
public class PrdRestController {

    @Autowired
    private ProductService prdService;

    public PrdRestController(ProductService prdService) {
        this.prdService = prdService;
    }


    @GetMapping(path = "/",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Product>> findAllPrds(){
        return ResponseEntity.ok(prdService.getAllProducts());
    }

    @GetMapping(path = "/{id}",produces=MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Product> getOnePrd(@PathVariable Long id){
        return ResponseEntity.ok(prdService.getOnePrd(id));
    }

    @PostMapping(path = "/",produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Product> addPrd(@RequestBody Product p){
        return ResponseEntity.ok(prdService.saveProduct(p));
    }

    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return prdService.getProductsByCategory(category);
    }

    @GetMapping("/price/{price}")
    public List<Product> getByPrice(@PathVariable Double price) {
        return prdService.getProductsCheaperThan(price);

    }



}
