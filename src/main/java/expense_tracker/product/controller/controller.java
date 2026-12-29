package expense_tracker.product.controller;

import expense_tracker.product.model.entity.ProductExpense;
import expense_tracker.product.model.request.ProductExpenseRequest;
import expense_tracker.product.model.response.ProductExpenseResponse;
import expense_tracker.product.service.ExpenseProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@AllArgsConstructor
@RestController
@RequestMapping("/api/product-expenses")
public class controller {
    private final ExpenseProductService  expenseProductService;

    @PostMapping("save")
    public ResponseEntity<ProductExpenseResponse> save(@RequestBody ProductExpenseRequest req ){
        ProductExpenseResponse expenseProduct = expenseProductService.save(req);
        return  new ResponseEntity<>(expenseProduct, HttpStatus.CREATED);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductExpenseResponse> getProduct(@PathVariable Long id){
        ProductExpenseResponse product = expenseProductService.getProduct(id);
        return  new ResponseEntity<>(product,HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<ProductExpense>> getProducts(){
        List<ProductExpense> products = expenseProductService.getProducts();
        return  new ResponseEntity<>(products,HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ProductExpenseResponse> update(@PathVariable Long id,@RequestBody ProductExpenseRequest req){
        ProductExpenseResponse product = expenseProductService.update(id,req);
        return new ResponseEntity<>(product,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        return new ResponseEntity<>(expenseProductService.delete(id),HttpStatus.OK);
    }

}
