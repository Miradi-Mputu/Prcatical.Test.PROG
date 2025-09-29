import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
String Batsman;
String Stadium;
int RunsScored;
        System.out.println("Enter the name of the cricketer:");
Batsman= scanner.next();
        System.out.println("Enter the stadium");
Stadium= scanner.next();
        System.out.println("Enter the total runs scored by "+Batsman);
RunsScored= scanner.nextInt();


CricketRunsScored cricketRunsScored= new CricketRunsScored(Batsman, Stadium, RunsScored);
cricketRunsScored.printReport(Batsman, Stadium, RunsScored);
    }
}