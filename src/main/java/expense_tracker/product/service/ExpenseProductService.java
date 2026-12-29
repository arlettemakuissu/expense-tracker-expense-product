package expense_tracker.product.service;

import expense_tracker.product.exception.DuplicateProductExpenseException;
import expense_tracker.product.exception.NotFoundProductExpenseException;
import expense_tracker.product.model.entity.ProductExpense;
import expense_tracker.product.model.request.ProductExpenseRequest;
import expense_tracker.product.model.response.ProductExpenseResponse;
import expense_tracker.product.repository.ProductExpenseRepository;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class ExpenseProductService {
  private final ProductExpenseRepository productExpenseRepository;

    public ProductExpenseResponse save(ProductExpenseRequest req) {

        if(productExpenseRepository.existsByName(req.getName()))
            throw new DuplicateProductExpenseException("product with name " + req.getName()+ "already present in the database");
        ProductExpense entity = ProductExpense.builder()
                .name(req.getName())
                .amount(req.getAmount())
                .qty(req.getQty())
                .build();
        ProductExpense save = productExpenseRepository.save(entity);
        return  ProductExpenseResponse.fromEntityToResponse(save);
    }

    public ProductExpenseResponse getProduct(Long id) {
        ProductExpense productExpense = productExpenseRepository.findById(id)
                .orElseThrow(()->new NotFoundProductExpenseException("no expense Product found with id" + id));
        return  ProductExpenseResponse.fromEntityToResponse(productExpense);
    }

    public List<ProductExpense> getProducts() {
         List<ProductExpense> products= productExpenseRepository.findAll();
        return products;
    }

    public ProductExpenseResponse update(Long id, ProductExpenseRequest req) {

        ProductExpense product = productExpenseRepository.findById(id)
                .orElseThrow(()->new NotFoundProductExpenseException("no product found with id " + id));

               product.setName(req.getName());
               product.setQty(req.getQty());
               product.setAmount(req.getAmount());

       ProductExpense saved= productExpenseRepository.save(product);
        return ProductExpenseResponse.fromEntityToResponse(saved);
    }

    public String delete(Long id) {
        ProductExpense product = productExpenseRepository.findById(id)
                .orElseThrow(()->new NotFoundProductExpenseException("no product found with id " + id));
        productExpenseRepository.deleteById(id);
        return "la remozione è avenuto con successo";
    }
}
