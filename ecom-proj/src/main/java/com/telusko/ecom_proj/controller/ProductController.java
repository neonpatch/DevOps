package com.telusko.ecom_proj.controller;


import com.telusko.ecom_proj.model.Product;
import com.telusko.ecom_proj.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    @Autowired
    ProductService productservice;
    //ProductService Service;

    @RequestMapping("/")
    public String greet(){
        return "Hello World";
    }

//    @GetMapping("/products")
//    public List<Product> getAllProducts(){
//        return productservice.getAllProducts();
//        //return service.getAllProducts();
//    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(productservice.getAllProducts(), HttpStatus.OK);

    }

    @GetMapping("/product/{id}")
    public Product getProduct(@PathVariable int id){
        return productservice.getProductById(id);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product,
                                        @RequestPart MultipartFile imageFile){
        try{
            Product product1 = productservice.addProduct(product, imageFile);
            return new ResponseEntity<>(product1, HttpStatus.CREATED);
        }

        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }

    @GetMapping("/product/{productId}/image")
   public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId){

        Product product = productservice.getProductById(productId);
        byte[] imageFile = product.getImageDate();

        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);

   }

   @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id,
                                                @RequestPart Product product,
                                                @RequestPart MultipartFile imageFile){
       Product product1 = null;
       try {
           product1 = productservice.updateProduct(id, product, imageFile);
       } catch (IOException e) {
           throw new RuntimeException(e);
       }
       if (product1 != null)
            return new ResponseEntity<>("Updated",HttpStatus.OK);
        else
            return new ResponseEntity<>("Failed to Update", HttpStatus.BAD_REQUEST);
   }

   @DeleteMapping("/product/{id}")
    public ResponseEntity<String > deleteProduct(@PathVariable int id){
        Product product1 = productservice.getProductById(id);

        if(product1 != null){
            productservice.deleteProduct(id);
            return new ResponseEntity<>("Product Deleted", HttpStatus.OK);
        }
        else
            return new ResponseEntity<>("Product Not Found", HttpStatus.BAD_REQUEST);


    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){
        List<Product> products = productservice.searchProducts(keyword);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

//    @PostMapping("/productss")
//    public Product upprod (@RequestPart Product Product){
//        return productservice.productUpdate(product);
//    }




}
