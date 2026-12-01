public class Elevator {
    
    private int floor, floorsTravelled, topFloor;
    
    public Elevator(int tf) {
	floor = 1;
	floorsTravelled = 0;
	topFloor = tf;
    }
    
    public int getCurrentFloor() {
	return floor;
    }
    
    public int getFloorsTravelled() {
	return floorsTravelled;
    }
    
    public boolean goTo(int f) {
	boolean works = false;
	if (f >= 1 && f <= topFloor && f != floor) {
	    works = true;
	    floorsTravelled += Math.abs(f - floor);
	    floor = f;
	}
	return works;
    }
    
    public String toString() {
	return "Floor " + floor + " of " + topFloor;
    }
}
