public class MainC1 {
    public static void main(String[] args) {
        ClickCounter door = new ClickCounter(3);
        System.out.println(door);
        door.click();
        door.click();
        System.out.println(door.getCount());
        System.out.println(door.isFull());
        door.click();
        door.click();
        System.out.println(door.isFull());
        System.out.println(door);
        door.reset();
        System.out.println(door);
        ClickCounter gym = new ClickCounter(40);
        gym.click();
        System.out.println(gym + " and " + door);
    }
}
