public class DiceLab {
    public static void main(String[] args) {
	int count = 0;
	Die dSix1 = new Die(6);
	Die dSix2 = new Die(6);
	
	for(int i = 0; i < 1000; i++) {
	    if (dSix1.roll() + dSix2.roll() == 7) count++;
	}
	
	System.out.printf("there were %d times out of 1000 that the sum of the die equalled 7, for a percentage of %.1f%%%n%n", count, count/1000.0*100);
	//there were 177 times out of 1000 that the sum of the die equalled 7, for a percentage of 17.7%
	
	count = 1;
	Die y1 = new Die(6);
	Die y2 = new Die(6);
	Die y3 = new Die(6);
	Die y4 = new Die(6);
	Die y5 = new Die(6);
	
	while (!y1.matches(y2) || !y2.matches(y3) || !y3.matches(y4) || !y4.matches(y5)) {
	    y1.roll();
	    y2.roll();
	    y3.roll();
	    y4.roll();
	    y5.roll();
	    count++;
	}
	
	System.out.printf("all %ds after %d rolls%n%n", y1.getValue(), count);
	//my average was lower than expected but over a larger observation it would be closer due to the count forming an exponential graph
	
	int d6Count = 0;
	int d20Count = 0;
	Die d20 = new Die(20);

	for(int i = 0; i < 10000; i++) {
	    if (dSix1.roll() + dSix2.roll() >= 9) d6Count++;
	    if(d20.roll() >= 15) d20Count++;
	}
	
	System.out.printf("2d6 at or over 9: %d, d20 at or over 15: %d%n", d6Count, d20Count);
	//the d20 over or equal to 15 is more likely than the 2d6 at or over 9
	
    }
}
