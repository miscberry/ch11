public class TestRobot {
    public static void main(String[] args) {
	Robot r = new Robot("Bolt", 2, 3);
	r.forward(4);
	r.turnRight();
	r.forward(3);
	r.turnRight();
	r.turnRight();
	r.turnRight();
	System.out.println(r);
	r.turnLeft();
	r.forward(10);
	Robot s = new Robot("Volt", 0, 0);
	System.out.println(r);
	System.out.println(r.distanceTo(s));
	System.out.println(r.getDistanceTravelled());
	
	
	
	Robot l = new Robot("Loop Bot 3000", 0, 0);
	System.out.println(l + ", travelling " + l.getDistanceTravelled() + " squares");
	for(int i = 0; i < 4; i++) {
	    l.forward(5);
	    l.turnLeft();
	}
	System.out.println(l + ", travelling " + l.getDistanceTravelled() + " squares");
	
	Robot m = new Robot("Mover", 1, 1);
	moveTo(m, -4, 7);
	System.out.println(m);
	moveTo(m, 0, 0);
	System.out.println(m.sameSpot(s));
	
	Robot stay = new Robot("Stay", 0,0);
	Robot spiral = new Robot("Spiral", 0,0);
	int moves = 0;
	while (spiral.distanceTo(stay) <= 20) {
	    moves++;
	    spiral.forward(moves);
	    spiral.turnRight();
	}
	
	System.out.printf("[%d, %d], %d moves, %d total squares travelled%n", spiral.getX(), spiral.getY(), moves, spiral.getDistanceTravelled());
	
    }
    
    public static void moveTo(Robot r, int targetX, int targetY) {
	String dir = "E";
	if(targetX < r.getX()) dir = "W";
	while(!r.getHeading().equals(dir)) r.turnRight();
	r.forward(Math.abs(targetX - r.getX()));
	
	dir = "N";
	if(targetY < r.getY()) dir = "S";
	while(!r.getHeading().equals(dir)) r.turnRight();
	r.forward(Math.abs(targetY - r.getY()));
    }
}
