import java.util.Random;
import java.util.Scanner;

public class Dungeon {
    static int hp = 100;
    static int damage = 20;
    static int potion = 3;

    static int damageRnd(int damage, Random random) {
        int rndmax = 4;
        int rndmin = 3;
        damage = random.nextInt(damage - rndmin, damage + rndmax);
        return damage;
    }

    static int damageChecker(int damage) {
        if (damage <= 0) {
            damage = 1;
        }
        return damage;
    }

    static int damageBoom(int hp, String mobName, int mobHpHere) {
        int boom = 15;
        if (mobName.equals("Крипер") && mobHpHere <= 0) {
            hp = hp - boom;
            if (hp <= 0) {
                hp = 0;
            }
            System.out.println("Крипер взірвався і наніс герою додаткові " + boom + " урона, залишилося " + hp + " хп");

        }
        return hp;
    }

    static boolean fight(String mobName, int mobHp, int mobDamage, Random random) {
        int mobHpHere = mobHp;
        while (true) {
            int damageHere = damageRnd(damage, random);
            damageHere = damageChecker(damageHere);
            int mobDamageHere = damageRnd(mobDamage, random);
            mobDamageHere = damageChecker(mobDamageHere);
            mobHpHere = mobHpHere - damageHere;
            if (mobHpHere <= 0) {
                mobHpHere = 0;
            }
            System.out.println("Герой б'є " + mobName + " на " + damageHere + " дмг, у моба залишається " + mobHpHere);
            hp = damageBoom(hp, mobName, mobHpHere);
            if(hp<=0){
                return false;
            }
            if (mobHpHere <= 0) {
                return true;
            }
            hp = hp - mobDamageHere;
            if (hp <= 0) {
                hp = 0;
            }
            System.out.println(mobName + " б'є Героя на " + mobDamageHere + " дмг, у Героя залишається " + hp);
            if (hp <= 0) {
                return false;
            }


        }
    }

    static void main() {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        String[] mobName = {"Зомбі", "Скелет", "Крипер", "Відьма", "Візер"};
        int[] mobHp = {40, 55, 35, 70, 100};
        int[] mobDamage = {8, 11, 20, 9, 16};
        System.out.println("Ти герой ти йдеш в данж у тебе " + hp + " хп, " + damage + " дамага, " + potion + " зілля і попереду чекає " + mobName.length + " поверхів");
        int room = 0;
        for (int i = 0; i < mobName.length; i++) {
            System.out.println("рівень " + (i + 1) + ": попереду " + mobName[i]);
            if (!fight(mobName[i], mobHp[i], mobDamage[i], random)) {
                break;
            }
            room++;
            if (room == mobName.length) {
                break;
            }
            System.out.println("Введіть число 1 - випити зілля, 2 - йти далі");
            while (true) {
                if (scanner.hasNextInt()) {
                    int choice = scanner.nextInt();
                    if (choice == 1) {
                        if (potion > 0) {
                            hp = hp + 30;
                            potion--;
                            if (hp > 100) {
                                hp = 100;
                            }
                            System.out.println("Зілля випито тепер у вас " + hp + " хп");
                            break;
                        } else {
                            System.out.println("У вас закінчилися зілля");
                            break;
                        }
                    } else {
                        System.out.println("Йдемо далі");
                        break;
                    }
                } else {
                    System.out.println("Це не число");
                    scanner.next();
                }
            }
        }
        System.out.printf("%-6s %5s %8s %10s %13s%n", "Рівень", "Хп", "Зілля", "Перемога?", "Рівень смерті");
        if (room == mobName.length) {
            System.out.printf("%-6d %5d %8d %10s %13d%n", room, hp, potion, "Так", 0);
        } else {
            System.out.printf("%-6d %5d %8d %10s %13d%n", room, hp, potion, "Ні", room + 1);
        }
    }
}
