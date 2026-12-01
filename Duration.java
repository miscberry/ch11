public class Duration {
    
    private int h, m, s;
    
    public Duration(int hours, int minutes, int seconds) {
	s = seconds % 60;
	m = minutes + seconds / 60;
	h = hours + m / 60;
	m %= 60;
    }
    
    public Duration(int totalSeconds) {
	h = totalSeconds / 3600;
	m = totalSeconds % 3600 / 60;
	s = totalSeconds % 60;
    }
    
    public int getHours() {
	return h;
    }
    
    public int getMinutes() {
	return m;
    }
    
    public int getSeconds() {
	return s;
    }
    
    public int getTotalSeconds() {
	return h * 3600 + m * 60 + s;
    }
    
    public Duration add(Duration other) {
	Duration added = new Duration(other.getTotalSeconds() + getTotalSeconds());
	return added;
    }
    
    public boolean equals(Duration other) {
	return other.getTotalSeconds() == getTotalSeconds();
    }
    
    public void increment(int secs) {
	s += secs;
	m += s / 60;
	s %= 60;
	h += m / 60;
	m %= 60;
    }
    
    public String toString() {
	return String.format("%d:%02d:%02d", h, m, s);
    }
}
