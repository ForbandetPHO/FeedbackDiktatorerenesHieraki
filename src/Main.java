import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Leader> leaders = new ArrayList<>();

        leaders.add(new MilitaryDictator("Putin", "Russia", 99, "Big Boss"));
        leaders.add(new PoliticalDictator("Trump", "USA", 7, "Conservatives"));

        for (Leader leader : leaders) {
            System.out.println(leader.printDetails());
            System.out.println(leader.giveSpeech());
            if (leader instanceof PoliticalDictator) {
                System.out.println(((PoliticalDictator) leader).implementPolicy());
                System.out.println(((PoliticalDictator) leader).repressOpposition());
                System.out.println(((PoliticalDictator) leader).holdParade());
            }
            if (leader instanceof MilitaryDictator) {
                System.out.println(((MilitaryDictator) leader).implementPolicy());
                System.out.println(((MilitaryDictator) leader).repressOpposition());
                System.out.println(((MilitaryDictator) leader).holdParade());
            }
            System.out.println();
        }
    }
}
