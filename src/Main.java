
public class Main {
    public static void main(String[] args) {

        // начальный счет
        int balance = 100;

        // сумма пополнения
        int refill = 1100;

        // бонус
        int bonus = 0;

        // проверка условия
        if (refill > 1000) {
            bonus = refill / 100;
        }

        // итоговый счет
        int total = balance + refill + bonus;

        // вывод результата
        System.out.println("Бонус: " + bonus);
        System.out.println("Итоговый счет: " + total);
    }
}