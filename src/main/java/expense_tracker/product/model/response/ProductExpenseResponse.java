package expense_tracker.product.model.response;

import expense_tracker.product.model.entity.ProductExpense;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductExpenseResponse {

    private Long id;
    private String name;
    private int qty ;
    private double amount;


    public static ProductExpenseResponse fromEntityToResponse(ProductExpense productExpense){
        if(productExpense==null){
            return null;
        }
        return ProductExpenseResponse.builder()
                .id(productExpense.getId())
                .name(productExpense.getName())
                .amount(productExpense.getAmount())
                .qty(productExpense.getQty())
                .build();}
}
