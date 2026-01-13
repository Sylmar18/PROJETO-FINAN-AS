import Service.FinanceService;


public class Main {
    public static void main(String[] args) {

        FinanceService service = new FinanceService();
        System.out.println("              ");
        System.out.println("LISTA DE DÉBITOS 💸💸");
        System.out.println("              ");
        service.debtCredit.forEach(d -> {
            System.out.println(
                    "Usuário: " + d.getUsers().getName() +
                            " | Dívida: " + d.getName() +
                            " | Categoria: " + d.getCategory().getName() +
                            " | Valor: R$ " + d.getAmountDebts()
            );
        });
        System.out.println("-----------------------------------------------------------------------------------------------------");
        System.out.println("              ");
        System.out.println(" LIMITES DE CARTÃO 💳 ");

        service.creditCard.forEach(c -> {
            System.out.println(
                    "Usuário: " + c.getUsers().getName() +
                            " | Limite disponível: R$ " + c.getAvailableLimitCredit()
            );
        });
    }
}







