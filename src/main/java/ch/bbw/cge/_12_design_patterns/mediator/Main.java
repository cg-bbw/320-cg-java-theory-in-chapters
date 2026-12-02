package ch.bbw.cge._12_design_patterns.mediator;

public class Main {
    public static void main(String[] args) {
        AirTrafficMediator tower = new ControlTower();

        Plane swiss = new Plane("Swiss", tower);
        Plane edelweiss = new Plane("Edelweiss", tower);
        Plane lufthansa = new Plane("Lufthansa", tower);

        swiss.requestLanding();
        edelweiss.requestLanding();
        lufthansa.requestLanding();

        swiss.leaveRunway();
        edelweiss.leaveRunway();
        lufthansa.leaveRunway();
    }
}
