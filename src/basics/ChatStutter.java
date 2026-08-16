class ChatStutter {

    // ─── ТВОЯ РОБОТА ─────────────────────────────────────────────
    // Скільки разів у тексті дві ОДНАКОВІ літери стоять поруч.
    // "creeper" -> 1 (ee),  "aaa" -> 2 (пари 0-1 і 1-2),  "Ssss" -> 3 (регістр не важливий).
    // Зараз тут заглушка — прибери її й напиши реалізацію.
    static int countDoubles(String text) {
        text = text.toLowerCase();
        int count = 0;
        for (int i = 0; i < text.length()-1; i++) {
                if(text.charAt(i)==text.charAt(i+1)){
                    count++;

            }
        }
        return count;
    }
    // ─────────────────────────────────────────────────────────────


    // ↓↓↓ ТЕСТЕР МЕНТОРА — НЕ ЧІПАТИ ↓↓↓
    static void main(String[] args) {
        String[] texts = {"", "a", "aa", "aaa", "abc", "creeper", "hello",
                          "aabb", "Ssss", "zZ", "Bookkeeper", "MinecrafT"};
        int[] expect = {0, 0, 1, 2, 0, 1, 1,
                        2, 3, 1, 3, 0};

        int passed = 0;
        for (int i = 0; i < texts.length; i++) {
            int actual = countDoubles(texts[i]);
            boolean ok = actual == expect[i];
            if (ok) {
                passed++;
            }
            System.out.println((ok ? "PASS" : "FAIL")
                    + "  countDoubles(\"" + texts[i] + "\") = " + actual
                    + "   (очікується " + expect[i] + ")");
        }
        System.out.println("--------------------");
        System.out.println(passed + "/" + texts.length + " PASSED");
    }
}
