package observer;

public class AccountHolder implements BankAccountObserver {

    private String name;

    public AccountHolder(String name) {
        this.name = name;
    }

    @Override
    public void update(double balance) {
        System.out.println(
                name + ", баланс рахунку змінено. Новий баланс: "
                        + balance + " грн"
        );
    }
}