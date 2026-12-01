public class ClickCounter {
    
    private int clicks, max;
    
    ClickCounter(int max) {
	clicks = 0;
	this.max = max;
    }
    public void click() {
	if (clicks < max) clicks++;
    }
    
    public int getCount() {
	return clicks;
    }
    
    public boolean isFull() {
	return clicks == max;
    }
    
    public void reset() {
	clicks = 0;
    }
    
    public String toString() {
	return "Count: " + clicks + "/" + max;
    }
    
    //the count stops going up once it hits the max, which the Count: 3/3 line gave away after 4 clicks
    //the last line shows gym at 1 and door at 0 at the same time, so each counter has its own count, which can't happen if count is static
}
