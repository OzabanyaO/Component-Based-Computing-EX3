package Point2;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class SubscriberBean implements PropertyChangeListener {
    private String name;

    public SubscriberBean(String name) {
        this.name = name;
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        System.out.println("live result (" + name + "): " + evt.getNewValue());
    }
}
