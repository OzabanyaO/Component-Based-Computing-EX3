package Point1;

import java.util.ArrayList;
import java.util.List;

public class ScoreSource {
    private List<ScoreListener> listeners = new ArrayList<>();

    public void addScoreListener(ScoreListener l) {
        listeners.add(l);
    }

    public void removeScoreListener(ScoreListener l) {
        listeners.remove(l);
    }

    public void setScoreLine(String scoreLine) {
        ScoreEvent event = new ScoreEvent(scoreLine);
        for (ScoreListener l : listeners) {
            l.scoreChange(event);
        }
    }
}
