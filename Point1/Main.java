package Point1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ScoreSource source = new ScoreSource();

        source.addScoreListener(new Subscriber("TV Channel"));
        source.addScoreListener(new Subscriber("Mobile App"));

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter Score ");
            String input = sc.nextLine();
            if (input.isEmpty()) {
                break;
            }
            source.setScoreLine(input);
        }
        sc.close();
    }
}
