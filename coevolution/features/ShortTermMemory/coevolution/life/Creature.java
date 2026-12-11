package coevolution.life;

import coevolution.environment.Entity;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;

public class Creature {
    private StringProperty currentActionProperty = new SimpleStringProperty("");
    private ObjectProperty<Entity> currentlyReactingToProperty = new SimpleObjectProperty<Entity>(null);

    private String lastAction = "";
    private Entity lastReactedTo = null;


    public void step() {
        this.lastAction = currentActionProperty.get();
        this.lastReactedTo = currentlyReactingToProperty.get();
        original();
    }

    private void reactNecessity(Entity necessity) {
        setAction("go to necessity", necessity);
    	original(necessity);
    }
    
    private void reactThreat(Entity threat) {
    	setAction("run from threat", threat);
    	original(threat);
    }
    
    private void reactDesire(Entity desire) {
    	setAction("go to desire", desire);
    	original(desire);
    }
    
    private void wander() {
    	setAction("wander", null);
    	original();
    }

    public String getCurrentAction() {
        return currentActionProperty.get();
    }

    public Entity currentlyReactingTo() {
        return currentlyReactingToProperty.get();
    }

    private void setAction(String action, Entity reactingTo) {
        currentActionProperty.set(action);
        currentlyReactingToProperty.set(reactingTo);
    }

    public ReadOnlyStringProperty currentActionProperty() {
        return currentActionProperty;
    }

    public ReadOnlyObjectProperty currentlyReactingToProperty() {
        return currentlyReactingToProperty;
    }
}
