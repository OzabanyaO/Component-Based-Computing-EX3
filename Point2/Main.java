package Point2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LiveScoreBean liveScore = new LiveScoreBean();

        liveScore.addPropertyChangeListener(new SubscriberBean("TV Channel"));
        liveScore.addPropertyChangeListener(new SubscriberBean("Mobile App"));

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter Score ");
            String input = sc.nextLine();
            if (input.isEmpty()) {
                break;
            }
            liveScore.setScoreLine(input);
        }
        sc.close();
    }
}
