public enum SatelliteState {
    STANDBY,
    COMMAND,
    MANEUVERING,
    RELAYING,
    STEALTH,
    CALIBRATING,
    IMAGING,
    TRANSMITTING,
    DECOMMISSIONED
}

public enum SatelliteType {
    COMMUNICATION,
    MILITARY,
    ASTRONOMICAL,
    OBSERVATION
}

import java.util.ArrayList;
import java.util.List;

public abstract class Satellite {

    protected String name;
    protected int health;

    protected SatelliteState state;
    protected SatelliteType type;

    protected int timer;

    public Satellite(String name, SatelliteType type) {

        this.name = name;
        this.type = type;

        health = 100;
        state = SatelliteState.STANDBY;
        timer = 0;
    }

    // ------------------
    // Getters
    // ------------------

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public SatelliteState getState() {
        return state;
    }

    public SatelliteType getType() {
        return type;
    }

    // ------------------
    // Common Actions
    // ------------------

    public void ping() {

        if(state == SatelliteState.COMMAND) {
            System.out.println(name + " responding.");
        }
    }

    public void changeName(String newName){

        if(state == SatelliteState.COMMAND){
            name = newName;
        }
    }

    public void enterCommandMode(){

        if(state == SatelliteState.STANDBY){
            state = SatelliteState.COMMAND;
        }
    }

    public void decommission(){

        state = SatelliteState.DECOMMISSIONED;
    }

    public abstract void damage(int amount);

    public abstract void tick();

    public abstract List<String> getAvailableActions();

}