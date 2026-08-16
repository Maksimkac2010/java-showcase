public class DamageForge {
    static double damage(int base) {
        return damage(base, false);
    }

    static double damage(int base, boolean crit) {
        return damage(base, crit, 1.0);

    }

    static double damage(int base, boolean crit, double multiplier) {
        return ((crit ? base * 2 : base) * multiplier);
    }

    static void main(String[] args) {
        System.out.println(damage(10));
        System.out.println(damage(10, true));
        System.out.println(damage(10, true, 1.5));
    }
}
