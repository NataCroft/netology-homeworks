package ru.netology.homeworks;

import java.util.Scanner;

public class Lesson4Netology {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int earnings = 0;
        int spendings = 0;

        while (true) {
            System.out.println("""
                    Выберите операцию и введите её номер:
                    1. Добавить новый доход
                    2. Добавить новый расход
                    3. Выбрать систему налогообложения"""
            );

            String input = scanner.nextLine();
            if ("end".equals(input)) {
                break;
            }

            int operation = Integer.parseInt(input);
            switch (operation) {
                case 1:
                    System.out.println("Введите сумму дохода:");
                    String earningsValueAsString = scanner.nextLine();
                    int ernMoney = Integer.parseInt(earningsValueAsString);
                    earnings += ernMoney;
                    break;
                case 2:
                    System.out.println("Введите сумму расхода:");
                    String spendingsValueAsString = scanner.nextLine();
                    int spendMoney = Integer.parseInt(spendingsValueAsString);
                    spendings += spendMoney;
                    break;
                case 3:
                    System.out.println("Выбрать систему налогообложения");
                    int taxEarningsMinusSpendings = taxEarningsMinusSpendings(earnings, spendings);
                    int taxSimple = taxSimple(earnings);
                    if (taxEarningsMinusSpendings == taxSimple) {
                        System.out.printf("""
                                Можете выбрать любую систему налогообложения
                                Ваш налог по УСН Доходы минус расходы составит: %d рублей
                                Ваш налог по УСН составит: %d рублей
                                %n""",
                                taxEarningsMinusSpendings, taxSimple
                        );
                    } else if (taxEarningsMinusSpendings < taxSimple) {
                        System.out.printf(
                                """
                                        Мы советуем вам УСН доходы минус расходы
                                        Ваш налог составит: %d рублей
                                        Налог на другой системе: %d рублей
                                        Экономия: %d рублей
                                        %n""",
                                 taxEarningsMinusSpendings, taxSimple, taxSimple - taxEarningsMinusSpendings
                        );
                    } else {
                        System.out.printf(
                                """
                                        Мы советуем вам УСН доходы
                                        Ваш налог составит: %d рублей
                                        Налог на другой системе: %d рублей
                                        Экономия: %d рублей
                                        %n""",
                                taxSimple, taxEarningsMinusSpendings, taxEarningsMinusSpendings - taxSimple
                        );
                    }
                    break;
                default:
                    System.out.println("Такой операции нет");
            }
        }
        System.out.println("Программа завершена!");
    }

    public static int taxEarningsMinusSpendings(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }

    public static int taxSimple(int earnings) {
        int tax = earnings * 6 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }
}
