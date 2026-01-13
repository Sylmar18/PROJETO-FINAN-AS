package Model;

import java.math.BigDecimal;

public class CreditCard {

    private int id;
    private Users users;
    private BigDecimal limitCredit;
    private BigDecimal creditUsed;

    public CreditCard(int id, Users users, BigDecimal limitCredit, BigDecimal creditUsed){
        this.id = id;
        this.users = users;
        this.limitCredit = limitCredit;
        this.creditUsed = creditUsed;
    }

    public Users getUsers(){
        return users;

    }
    public BigDecimal getAvailableLimitCredit() {
        return limitCredit.subtract(creditUsed);
    }

}
