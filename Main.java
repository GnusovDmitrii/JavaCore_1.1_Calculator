public class Main {
    public static void main(String[] args) {
        // Получаем экземпляр калькулятора
        Calculator calc = Calculator.instance.get();

        int a = calc.plus.apply(1, 2);      // a = 3
        int b = calc.minus.apply(1, 1);     // b = 0

        // ОШИБКА: деление на ноль!
        // calc.devide.apply(a, b) вызовет ArithmeticException: / by zero
        // Причина: b = 0, а операция деления на ноль не определена.

        // Решение: добавить проверку на ноль перед делением
        if (b != 0) {
            int c = calc.devide.apply(a, b);
            calc.println.accept(c);
        } else {
            System.out.println("Ошибка: деление на ноль!");
        }


    }
}
