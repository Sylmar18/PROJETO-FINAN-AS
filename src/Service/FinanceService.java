package Service;

import Model.Category;
import Model.CreditCard;
import Model.DebtCredit;
import Model.Users;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FinanceService {

    public List<Users> users = new ArrayList<>();
    public List<Category> category = new ArrayList<>();
    public List<DebtCredit> debtCredit = new ArrayList<>();
    public List<CreditCard> creditCard = new ArrayList<>();

    public FinanceService() {
        loadData();
    }

    private void loadData(){

        Users u1 = new Users(1, "Sylmar Monteiro", "Sylmar", "12345678909");
        Users u2 = new Users(2, "Gabrielly Freire", "Gabrielly", "98765432100");
        Users u3 = new Users(3, "Lucimaria Monteiro", "Lucimaria", "11144477735");
        Users u4 = new Users(4, "Silvano Monteiro", "Silvano", "93541134780");

        users.addAll(List.of(u1,u2,u3,u4));

        Category c1 = new Category(1, "PS4", "DESPESA");
        Category c2 = new Category(2, "Faculdade", "DESPESA");
        Category c3 = new Category(3, "Cartão credito", "DESPESA");
        Category c4 = new Category(4, "Salário", "RECEITA");

        category.addAll(List.of(c1,c2,c3,c4));

        debtCredit.add(new DebtCredit(1, u1,c1, "PS4 JANEIRO" , new BigDecimal("230.00"), LocalDate.of(2026,1,8)));

        debtCredit.add(new DebtCredit(2, u1, c2, "Faculdade Janeiro",
                new BigDecimal("260.00"), LocalDate.of(2026, 1, 21)));

        debtCredit.add(new DebtCredit(3, u2, c3, "Cartão de credito",
                new BigDecimal("92.50"), LocalDate.of(2026, 1, 8)));

        debtCredit.add(new DebtCredit(1, u3, c2, "Faculdade Fevereiro",
                new BigDecimal("260.00"), LocalDate.of(2026, 2, 10)));

        debtCredit.add(new DebtCredit(1, u3, c2, "Cartão de Crédito",
                new BigDecimal("188.00"), LocalDate.of(2026, 2, 10)));

        debtCredit.add(new DebtCredit(5, u4, c1, "Cartão de Crédito",
                new BigDecimal("275.00"), LocalDate.of(2026, 2, 8)));

        creditCard.add(new CreditCard(1, u1,
                new BigDecimal("5000.00"), new BigDecimal("1200.50")));

        creditCard.add(new CreditCard(2, u2,
                new BigDecimal("3000.00"), BigDecimal.ZERO));

        creditCard.add(new CreditCard(3, u3,
                new BigDecimal("7000.00"), new BigDecimal("3500.75")));
    }
}



