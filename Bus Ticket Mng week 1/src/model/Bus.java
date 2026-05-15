package model;

public class Bus {
    private String busId;
    private String busName;
    private String route;
    private String time;
    private double fare;

    public Bus(String busId, String busName, String route, String time, double fare) {
        this.busId = busId;
        this.busName = busName;
        this.route = route;
        this.time = time;
        this.fare = fare;
    }

    public String getBusId() {
        return busId;
    }

    public String getBusName() {
        return busName;
    }

    public String getRoute() {
        return route;
    }

    public String getTime() {
        return time;
    }

    public double getFare() {
        return fare;
    }

    public void displayBusInfo() {
        System.out.println(busId + " | " + busName + " | " + route + " | " + time + " | " + fare + " Tk");
    }
}
