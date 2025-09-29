public class CricketRunsScored extends Cricket{
    public CricketRunsScored(String Batsman, String Stadium, int RunsScored) {
        super(Batsman, Stadium, RunsScored);
    }
    public void printReport(String Batsman,  String Stadium, int RunsScored){
        System.out.println("BATSMAN RUNS SCORED REPORT");
        System.out.println("**********************************");
        System.out.println("CRICKET PLAYER: "+getBatsman());
        System.out.println("STADIUM: "+getStadium());
        System.out.println("TOTAL RUNS SCORED: "+getRunsScored());
    }
}
