package expense_tracker.product.exception;

public class DuplicateProductExpenseException extends RuntimeException{


    public DuplicateProductExpenseException (String message){
        super(message);
    }

}
