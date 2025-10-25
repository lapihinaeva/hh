package org.example;

public class BankAccount {
    private final String accountNumber;

    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public static void main(String[] args) {
        BankAccount userAccount = new BankAccount("1111111");
        System.out.println(userAccount.getAccountNumber());
    }
}
//нельзя так как у нас переменная аккаунт намбер обозначается
// как финал и ее невозможно изменить,
// оно может быть объявлено только один раз //

System.out.println("hello")

