import java.util.Random;

public class DiceFate {
    static int rollD6(Random rnd) {
        int rolld6 = rnd.nextInt(1, 7);
        return rolld6;
    }

    static void main(String[] args) {
        Random random = new Random();
        int[] countDice = new int[6];
        boolean checker = true;
        for (int i = 0; i < 1000; i++) {
            int roll = rollD6(random);
            if (roll == 0) {
                System.out.println("щось пішло не так і випала грань 0");
                checker = false;
                break;
            } else if (roll > 6) {
                System.out.println("Щось пішло не так і випала грань більше 6");
                checker = false;
                break;
            }
                countDice[roll - 1]++;
        }
        int rollWait = 0;
        for (int dice : countDice) {
            rollWait = rollWait + dice;
        }

        rollWait = rollWait / 6;
        for (int i = 0; i < countDice.length; i++) {
            if (countDice[i] == 0){
                System.out.println("грань " + (i+1) + " жодного разу не випала");
                checker=false;
            }
            System.out.println("Грань номер " + (i + 1) + " упала " + countDice[i] + " разів, з очікуваних " + rollWait);
        }
        if (checker){
            System.out.println("кубик чесний");
        }
    }
}
