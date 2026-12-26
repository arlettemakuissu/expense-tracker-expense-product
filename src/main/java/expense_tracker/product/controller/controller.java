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
}
