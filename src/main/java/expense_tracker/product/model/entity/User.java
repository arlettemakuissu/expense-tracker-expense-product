package expense_tracker.product.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User {
    private String firstName;
    private String lastName;
    private String adresse;
    private String role;


}
