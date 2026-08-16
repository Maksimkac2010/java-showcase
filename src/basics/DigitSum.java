class DigitSum {

    // ============================================================
    // ТВОЯ РОБОТА — рівно цей метод.
    // digitSum(4821) = 4 + 8 + 2 + 1 = 15
    // Тільки РЕКУРСІЯ. Жодного for, while, do-while.
    // n завжди >= 0.
    // ============================================================
    static int digitSum(int n) {
        if (n == 0) {
            return 0;
        }
        int n1 = n % 10;
        int n2 = n / 10;
        return n1+digitSum(n2);
    }

    // ============================================================
    // ТЕСТЕР (не чіпати) — гоняє digitSum по 12 кейсах.
    // Мета: 12/12 PASSED.
    // ============================================================
    static int passed = 0;
    static int total = 0;

    static void check(int input, int expected) {
        total++;
        int actual = digitSum(input);
        if (actual == expected) {
            passed++;
            System.out.println("PASS  digitSum(" + input + ") = " + actual);
        } else {
            System.out.println("FAIL  digitSum(" + input + ") = " + actual
                    + ", а очікувалось " + expected);
        }
    }

    static void main(String[] args) {
        check(0, 0);
        check(7, 7);
        check(9, 9);
        check(10, 1);
        check(19, 10);
        check(90, 9);
        check(100, 1);
        check(123, 6);
        check(999, 27);
        check(1000, 1);
        check(4821, 15);
        check(987654321, 45);

        System.out.println();
        System.out.println(passed + "/" + total + " PASSED");
    }
}
