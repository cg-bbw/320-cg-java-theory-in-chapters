package ch.bbw.cge._12_design_patterns.mediator;

import java.util.LinkedList;
import java.util.Queue;

public class ControlTower implements AirTrafficMediator {
    private final Queue<Plane> waitingPlanes = new LinkedList<>();
    private Plane planeOnRunway;

    @Override
    public void requestLanding(Plane plane) {
        if (planeOnRunway == null) {
            allowLanding(plane);
        } else {
            System.out.println("Tower: Runway is busy, " + plane.getName() + " has to wait.");
            waitingPlanes.add(plane);
            plane.hold();
        }
    }

    @Override
    public void leaveRunway(Plane plane) {
        if (plane != planeOnRunway) {
            return;
        }
        planeOnRunway = null;

        Plane nextPlane = waitingPlanes.poll();
        if (nextPlane != null) {
            allowLanding(nextPlane);
        }
    }

    private void allowLanding(Plane plane) {
        planeOnRunway = plane;
        System.out.println("Tower: " + plane.getName() + ", you are cleared to land.");
        plane.land();
    }
}
