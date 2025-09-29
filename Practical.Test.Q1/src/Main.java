import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] city = {"Kingsmead", "St Georges", "Wanderers"};
        String[] names = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        int[][] numbers = new int[names.length][city.length];

        System.out.println("------------------------------------------");
        System.out.println("SA CRICKETER APPLICATION");
        System.out.println("------------------------------------------");

        for (int i = 0; i < city.length; i++) {
            for (int x = 0; x < names.length; x++) {
                System.out.print("Enter the number runs scored by " + names[x] + " at " + city[i] + ": ");
                numbers[x][i] = scanner.nextInt();
            }
        }
        System.out.println();

        System.out.println("------------------------------------------");
        System.out.println("RUNS SCORED REPORT");
        System.out.println("------------------------------------------");

        for (int x = 0; x < names.length; x++) {
            for (int i = 0; i < city.length; i++) {
                System.out.println(names[x] + " runs scored at " + city[i] + ": " + numbers[x][i]);
            }
        }

        System.out.println("------------------------------------------");
        System.out.println("TOTAL RUNS AT STADIUMS");
        System.out.println("------------------------------------------");

        int maxStadiumRun = 0;
        String highestRunStadium = "";

        int[] cityTotal = new int[city.length];

        for (int i = 0; i < city.length; i++) {
            cityTotal[i] = 0;

            for (int x = 0; x < names.length; x++) {
                cityTotal[i] += numbers[x][i];
            }
            System.out.println(city[i] + "\t" + cityTotal[i]);
            if (cityTotal[i] > maxStadiumRun) {
                maxStadiumRun = cityTotal[i];
                highestRunStadium = city[i];
            }
        }

        System.out.println("STADIUM WITH THE MOST RUNS: " + highestRunStadium);
        System.out.println("------------------------------------------");

    }
}