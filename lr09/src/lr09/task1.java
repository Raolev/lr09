package lr09;

public class task1 {

    // Пример 1: Вывод последовательности x = 2*x+1, где 0 ≤ x < 20
    public static void example1(int x) {
        if (x >= 0 && x < 20) {
            System.out.print(x + " ");
            example1(2 * x + 1);
        }
    }

    // Пример 2: Вывод последовательности в обратном порядке
    public static void example2(int x) {
        if (x >= 0 && x < 20) {
            example2(2 * x + 1);
            System.out.print(x + " ");
        }
    }

    // Пример 3: Демонстрация вывода до и после рекурсивного вызова
    public static void example3(int x) {
        if (x >= 0 && x < 20) {
            System.out.println("До вызова: x = " + x);
            example3(2 * x + 1);
            System.out.println("После вызова: x = " + x);
        }
    }

    // Пример 4: Вычисление факториала
    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // Пример 5: Числа Фибоначчи с выводом дерева вызовов
    public static int fibonacci(int n, String indent) {
        System.out.println(indent + "fibonacci(" + n + ")");
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1, indent + "  ") + fibonacci(n - 2, indent + "  ");
    }

    public static void main(String[] args) {
        System.out.println("Пример 1 (прямой порядок):");
        example1(1);

        System.out.println("\n\nПример 2 (обратный порядок):");
        example2(1);

        System.out.println("\n\nПример 3 (до и после вызова):");
        example3(1);

        System.out.println("\nПример 4 (факториал 5): " + factorial(5));

        System.out.println("\nПример 5 (число Фибоначчи для n=5):");
        int result = fibonacci(5, "");
        System.out.println("Результат: " + result);
    }
}