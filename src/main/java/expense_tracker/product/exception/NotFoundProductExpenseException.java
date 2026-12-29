package expense_tracker.product.exception;

public class NotFoundProductExpenseException extends  RuntimeException{

    public NotFoundProductExpenseException(String message){
        super(message);
    }
}
