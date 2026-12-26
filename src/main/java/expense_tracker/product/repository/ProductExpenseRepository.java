package expense_tracker.product.repository;

import expense_tracker.product.model.entity.ProductExpense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductExpenseRepository extends JpaRepository<ProductExpense,Long> {

    boolean existsByName(String name);
}
