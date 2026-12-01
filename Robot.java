/**
 * A robot that drives around an x-y grid.
 * Heading: 0 = North (+y), 1 = East (+x), 2 = South (-y), 3 = West (-x).
 */
public class Robot {
    private String name;
    private int x;
    private int y;
    private int heading;
    private int distanceTravelled;

    /** Makes a robot at (x, y) facing North. */
    public Robot(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
        heading = 0;
        distanceTravelled = 0;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getDistanceTravelled() { return distanceTravelled; }

    /** Returns "N", "E", "S" or "W". */
    public String getHeading() {
        return "NESW".substring(heading, heading + 1);
    }

    /** Turns 90 degrees clockwise. */
    public void turnRight() {
        heading = (heading + 1) % 4;
    }

    /** Turns 90 degrees counter-clockwise. */
    public void turnLeft() {
        heading = (heading + 3) % 4;
    }

    /** Moves steps squares in the direction the robot is facing. */
    public void forward(int steps) {
        if (heading == 0) {
            y += steps;
        } else if (heading == 1) {
            x += steps;
        } else if (heading == 2) {
            y -= steps;
        } else {
            x -= steps;
        }
        distanceTravelled += steps;
    }
    
    /** Returns the grid ("taxicab") distance between this robot and other. */
    public int distanceTo(Robot other) {
        return Math.abs(x - other.x) + Math.abs(y - other.y);
    }

    /** Returns true if both robots are on the same square. */
    public boolean sameSpot(Robot other) {
        return x == other.x && y == other.y;
    }

    public String toString() {
        return name + " at (" + x + ", " + y + ") facing " + getHeading();
    }
}
