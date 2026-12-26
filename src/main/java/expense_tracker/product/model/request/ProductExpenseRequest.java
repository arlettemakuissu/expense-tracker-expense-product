package expense_tracker.product.model.request;

import lombok.Data;

@Data
public class ProductExpenseRequest {

    private String name;
    private int qty;
    private double amount;

}
