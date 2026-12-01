public class Temperature {
    
    private double t;
    
    Temperature(double t) {
	this.t = t;
    }
    
    public double getFahrenheit() {
	return t * 9/5 + 32;
    }
    
    public double getCelsius() {
	return t;
    }
    
    public boolean warmerThan(Temperature x) {
	return t > x.t;
    }
    
    public boolean isFreezing() {
	return t <= 0;
    }
    
    public void warm(double x) {
	t += x;
    }
    
    public static Temperature fromFahrenheit(double f) {
	return new Temperature((f - 32) * 5/9);
    }
    
    public boolean equals(Temperature x) {
	return t == x.t;
    }
    
    public String toString() {
	return String.format("%.1f C", t);
    }
    
    //it has to be public static and return a Temperature, so the header is public static Temperature fromFahrenheit(double f)
    //i only stored the celsius, because if you stored both you would have to change both every time or they would stop matching
}
