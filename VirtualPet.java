public class VirtualPet {
    
    private String name;
    private int hunger, happiness;
    
    VirtualPet(String na) {
	name = na;
	happiness = 5;
	hunger = 5;
    }
    
    VirtualPet(String na, int hu, int ha) {
	name = na;
	happiness = ha;
	hunger = hu;
    }
    
    
    public String getName() {
	return name;
    }
    
    public int getHunger() {
	return hunger;
    }
    
    public int getHappiness() {
	return happiness;
    }
    
    public boolean isHappy() {
	return happiness >= 7 && hunger <= 4;
    }
    
    public String toString() {
	return name + " (hunger " + hunger + ", happiness " + happiness + ")";
    }
    
    public void feed() {
	hunger -= 3;
	if(hunger < 0) hunger = 0;
    }
    
    public void play() {
	happiness += 2;
	if(happiness > 10) happiness = 10;
	hunger++;
	if(hunger > 10) hunger = 10;
    }
    
}
