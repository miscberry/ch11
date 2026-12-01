public class ColorTest {
    public static void main(String[] args) {
	for(int i = 0; i <= 5; i++) {
	    RGBColor g = new RGBColor(255 - 255 * i / 5, 0, 255 * i / 5);
	    System.out.println(g + " " + g.toHex());
	}
	System.out.println();
	
	RGBColor c1 = new RGBColor(200, 100, 300);
	RGBColor c2 = c1;
	RGBColor c3 = new RGBColor(200, 100, 255);
	System.out.println(c1);
	System.out.println(c1 == c3);
	System.out.println(c1.equals(c3));
	c2.brighten(50);
	System.out.println(c1);
	RGBColor c4 = c1.mix(c3);
	System.out.println(c4);
	c4.inverse();
	System.out.println(c4.toHex());
	System.out.println(c1 == c2);
	//because c1 and c2 both refer to the same object
	//because == checks if they are the same object, but equals checks if their red, green and blue are the same
	//because inverse makes a new colour and doesn't change c4, and the new colour was never saved
	
	
	
	RGBColor teal = new RGBColor(14, 91, 102);
	RGBColor amber = new RGBColor(155, 20, 88);
	RGBColor paper = new RGBColor(242, 243, 241);
	System.out.println(darkest(teal, amber, paper));
	System.out.println(darkest(paper, amber, teal) == teal);
    }
    
    public static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c) {
	if(a.brightness() <= b.brightness() && a.brightness() <= c.brightness() ) return a;
	if(b.brightness() <= a.brightness() && b.brightness() <= c.brightness() ) return b;
	return c;
    }
}
