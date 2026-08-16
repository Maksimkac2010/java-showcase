class GoldCount {

    // ============================================================
    // ЕТАЛОН (не чіпати) — сумарне золото РЕКУРСІЄЮ.
    // Рахує від індексу i до кінця масиву.
    // sumGoldRec(gold, 0) = все золото за гру.
    // ============================================================
    static int sumGoldRec(int[] gold, int i) {
        if (i == gold.length) {
            return 0;
        }

        return gold[i] + sumGoldRec(gold, i + 1);
    }

    // ============================================================
    // TODO — збери сюди ітеративну версію з рядків задачі 017.
    //        Виклику самого себе тут бути не може.
    //        Заглушку return 0 прибрати.
    // ============================================================
    static int sumGoldLoop(int[] gold) {
        int total = 0;
        int i = 0;
        while (i < gold.length) {
            total += gold[i];
            i++;
        }

        return total;
    }

    static void main(String[] args) {
        int[] gold = {520, 890, 1240, 550};
        int[] afk = {};
        System.out.println("Сума рекурсія " + sumGoldRec(gold, 0));
        System.out.println("Сума цикл " + sumGoldLoop(gold));
        System.out.println("Краєвий випадок рекурсія " + sumGoldRec(afk, 0));
        System.out.println("Краєвий випадок цикл " + sumGoldLoop(afk));

        // TODO — див. критерії 4 і 5 у задачі 017:
        //        обидві версії на gold, обидві версії на afk,
        //        підпис має називати МЕТОД, а не групу.
    }
}
