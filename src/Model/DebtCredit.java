package Model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DebtCredit {

    private int id;
    private Users users;
    private Category category;
    private String name;
    private BigDecimal amountDebts;
    private LocalDate dueDate;

    public DebtCredit(int id, Users users, Category category, String name, BigDecimal amountDebts, LocalDate dueDate){
        this.id = id;
        this.users = users;
        this.category = category;
        this.name = name;
        this.amountDebts = amountDebts;
        this.dueDate = dueDate;
    }

    public Users getUsers(){
        return users;
    }
    public Category getCategory(){
        return category;
    }
    public String getName(){
        return name;
    }
    public BigDecimal getAmountDebts(){
        return amountDebts;
    }

}
