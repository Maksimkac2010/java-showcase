public class WitherFight {
    static void main(String[] args) {
        int playerHP = 200;
        int witherHP = 300;
        int playerDamage = 17;
        int witherDamage = 23;
        int round = 1;
        while (true) {


            if (playerHP > 0) {
                if (round % 3 == 0) {
                    witherHP = witherHP - playerDamage * 2;
                    System.out.println("гравець критує");
                } else {
                    witherHP = witherHP - playerDamage;
                }
            }else {
                System.out.println("гравець вмер");
                break;
            }
            if (witherHP > 0) {
                playerHP = playerHP - witherDamage;
            } else {
                System.out.println("візер вмер");
                break;
            }
            round++;
            System.out.println("гравець "+playerHP + ", візер " + witherHP);
        }
    }
}
