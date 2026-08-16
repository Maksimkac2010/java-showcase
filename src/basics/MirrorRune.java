class MirrorRune {

    // ─── ТВОЯ РОБОТА ─────────────────────────────────────────────
    // Руна спрацьовує, якщо читається однаково зліва направо і справа наліво.
    // Великі/малі літери значення не мають: "Aba" — теж дзеркальна.
    // Зараз тут заглушка — прибери її й напиши реалізацію.
    static boolean isMirrorRune(String rune) {
        rune = rune.toLowerCase();
        boolean checker = false;
        if (rune.length()==0){
            return true;
        }
        for (int i = 0; i < rune.length(); i++) {

            if (rune.charAt(i) == rune.charAt(rune.length() - 1 - i)) {
                checker = true;
            } else {
                checker = false;
                break;
            }
        }
        return checker;
    }
    // ─────────────────────────────────────────────────────────────


    // ↓↓↓ ТЕСТЕР МЕНТОРА — НЕ ЧІПАТИ ↓↓↓
    static void main(String[] args) {
        String[] runes = {"", "a", "aa", "ab", "aba", "abba", "abca",
                "Aba", "RaceCar", "Dota", "xXx", "level", "creeper"};
        boolean[] expect = {true, true, true, false, true, true, false,
                true, true, false, true, true, false};

        int passed = 0;
        for (int i = 0; i < runes.length; i++) {
            boolean actual = isMirrorRune(runes[i]);
            boolean ok = actual == expect[i];
            if (ok) {
                passed++;
            }
            System.out.println((ok ? "PASS" : "FAIL")
                    + "  isMirrorRune(\"" + runes[i] + "\") = " + actual
                    + "   (очікується " + expect[i] + ")");
        }
        System.out.println("--------------------");
        System.out.println(passed + "/" + runes.length + " PASSED");
    }
}
