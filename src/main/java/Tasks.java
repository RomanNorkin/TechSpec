import java.util.Scanner;

public class Tasks {
    private static final Scanner scanner = new Scanner(System.in);
    private static boolean valid = false;
    private static int intA;
    private static int intB;

    public static void proga1() {
        do {
            System.out.print("Пожалуйста введите число a: ");
            String a = scanner.nextLine();
            System.out.print("Пожалуйста введите число b: ");
            String b = scanner.nextLine();
            try {
                intA = Integer.parseInt(a);
                intB = Integer.parseInt(b);
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println(e + " - не является числом! Введите число БЕЗ пробелов!");
            }
        } while (!valid);

        System.out.println("Сравниваем...");
        if (intA > intB) {
            System.out.println(intA + " > " + intB);
        } else if (intA < intB) {
            System.out.println(intA + " < " + intB);
        } else {
            System.out.println(intA + " = " + intB);
        }

        System.out.println("Проводим арифметические действия...");
        try {
            System.out.println(intA + " + " + intB + " = " + (intA + intB));
            System.out.println(intA + " - " + intB + " = " + (intA - intB));
            System.out.println(intA + " * " + intB + " = " + (intA * intB));
            System.out.println(intA + " / " + intB + " = " + ((float) intA / intB));
        } catch (ArithmeticException e) {
            System.out.println("На нуль делить нельзя!");
        }
    }

    public static void proga2() {
        String s1 = "Войну и Мир от корки до корки";
        System.out.print("Пожалуйста перепишите 'Войну и Мир от корки до корки': ");
        String s2 = scanner.nextLine();
        if (s1.equals(s2)) {
            System.out.println("Строки идентичны\n" + s1 + " = " + s2);
        } else {
            System.out.println("Строки неидентичны\n" + s1 + " != " + s2);
        }
    }

    public static void proga3() {
        boolean f = true;
        int[] arry = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        for (int j : arry) {
            if (j % 2 == 0) {
                if (!f) {
                    System.out.print(", ");
                }
                System.out.print(j);
                f = false;
            }
        }
        System.out.print(".");

    }

}
