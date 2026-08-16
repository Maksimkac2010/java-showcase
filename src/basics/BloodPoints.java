public class BloodPoints {
    static int bonus = 0;
    static int limit = 8000;
    static int lowerLimit = 5000;
    static int addSum = 1000;
    static int allSum = 0;
    static int bloodCount(int[] a){
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum = sum + a[i];
        }
        if (sum > limit) {
            sum = limit;
        }
        if (sum > lowerLimit) {
            sum = sum + addSum;
            bonus++;
        }
        allSum = allSum + sum;
        return sum;
    }
    public static void main(String[] args) {
        String[] name = {"maks", "dima", "zaraza", "noob"};
        int[] blood1 = {520, 1300, 780, 240};
        int[] blood2 = {2100, 1900, 1500, 1400};
        int[] blood3 = {0, 450, 2000, 60};
        int[] blood4 = {3000, 2500, 2000, 1800};


        int sum1 = bloodCount(blood1);
        System.out.println(name[0] + " -> " + sum1);
        ;

        int sum2 = bloodCount(blood2);
        System.out.println(name[1] + " -> " + sum2);


        int sum3 = bloodCount(blood3);
        System.out.println(name[2] + " -> " + sum3);


        int sum4 = bloodCount(blood4);

        System.out.println(name[3] + " -> " + sum4);

        System.out.printf("%s%n","==============");
        System.out.println("razom " + allSum);
        System.out.println("serednye " + allSum / 4);
        System.out.println("bonusiv " + bonus);
    }
}
