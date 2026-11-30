package ch.bbw.cge._12_design_patterns.mediator;

public class Plane {
    private final String name;
    private final AirTrafficMediator tower;

    public Plane(String name, AirTrafficMediator tower) {
        this.name = name;
        this.tower = tower;
    }

    public String getName() {
        return name;
    }

    public void requestLanding() {
        System.out.println(name + ": Requesting to land.");
        tower.requestLanding(this);
    }

    public void leaveRunway() {
        System.out.println(name + ": Leaving the runway.");
        tower.leaveRunway(this);
    }

    public void land() {
        System.out.println(name + ": Landing now.");
    }

    public void hold() {
        System.out.println(name + ": Waiting in the air.");
    }
}
