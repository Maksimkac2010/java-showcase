public class NickCheck {
    static int countChar(String nick, char target) {
        int count = 0;
        for (int i = 0; i < nick.length(); i++) {
            if (nick.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }

    static int countVowels(String nick) {
        int count = 0;
        for (int i = 0; i < nick.length(); i++) {
            if (nick.charAt(i) == 'a' || nick.charAt(i) == 'e' || nick.charAt(i) == 'i' || nick.charAt(i) == 'o' || nick.charAt(i) == 'u') {
                count++;
            }
        }
        return count;
    }

    static void checkNick(String nick) {
        nick = nick.toLowerCase();
        if (nick.length() < 3) {
            System.out.println("Нікнейм " + nick + " занадто короткий треба щонайменше 3 символи");
        } else if (countVowels(nick) == 0) {
            System.out.println("нікнейм " + nick + " не є коректним бо в ньому 0 голосних CountVowels(" + nick + ") " + countVowels(nick));
        } else {
            System.out.println("Нік " + nick + " пройшов перевірку (голосних: "+ countVowels(nick)+", літер x: " + countChar(nick,'x')+")");
        }
    }

    static void main(String[] args) {
        String nick1 = "maxim";
        String nick2 = "dIma";
        String nick3 = "zsdght";
        String nick4 = "";
        checkNick(nick1);

        checkNick(nick2);

        checkNick(nick3);

        checkNick(nick4);
    }
}
