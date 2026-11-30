package ch.bbw.cge._12_design_patterns.mediator;

public interface AirTrafficMediator {
    void requestLanding(Plane plane);

    void leaveRunway(Plane plane);
}
