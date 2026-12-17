// пример пользы инкапсуляции на банковском счёте

class Account {
    // поле закрыто, напрямую снаружи его не изменить
    private int balance = 0;

    // посмотреть баланс можно только через этот метод
    int getBalance() {
        return balance;
    }

    // пополнение с проверкой
    void deposit(int sum) {
        if (sum > 0) {
            balance += sum;
        } else {
            System.out.println("сумма должна быть больше нуля");
        }
    }

    // снятие с проверкой
    void withdraw(int sum) {
        if (sum > 0 && sum <= balance) {
            balance -= sum;
        } else {
            System.out.println("нельзя снять " + sum);
        }
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Account account = new Account();

        account.deposit(100);
        account.withdraw(500); // не получится, денег мало
        account.withdraw(30);

        // account.balance = -1000; // так нельзя, будет ошибка компиляции

        System.out.println("баланс: " + account.getBalance());

        // вывод: польза в том, что баланс нельзя случайно испортить.
        // небольшой минус в том, что приходится писать больше кода
        // (отдельные методы даже для простых действий)
    }
}
