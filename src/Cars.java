import java.util.Random;


public class Cars {
    public static void main(String[] args) {

        int[] carYear = new int[50];
        Random random = new Random();
        int currentYear = 2026;

        for (int i = 0; i < carYear.length; i++) {
            carYear[i] = 2000 + random.nextInt(27);
        }
        //выводим машины, выпущ после 2015
        System.out.println("Машины, выпущенные после 2015 года: ");
        long sumYear = 0;

        for (int year : carYear) {
            if (year > 2015) {
                System.out.print(year + " ");
            }
            sumYear += year;
        }
        //считаем ср возраст

        double averageYear = (double) sumYear / carYear.length;
        double averageAge = currentYear - averageYear;
        System.out.printf("\n Средний возраст авто: %.2f лет", averageAge );
    }
}
