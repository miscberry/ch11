public class Hero{
    
    private String name;
    private int maxHP, HP, power;
    private static int heroCount;
    
    Hero(String n, int mHP, int p) {
	heroCount++;
	name = n;
	maxHP = HP = mHP;
	power = p;
    }
    
    public String getName() {
	return name;
    }
    
    public int getHp() {
	return HP;
    } 
    public int getPower() {
	return power;
    }
    
    public static int getHeroCount() {
	return heroCount;
    }
    
    public boolean isDefeated() {
	return HP <= 0;
    }
    
    public void takeDamage(int amount) {
	HP -= amount;
	if (HP < 0) HP = 0;
    }
    
    public void heal(int amount) {
	if (!isDefeated()) HP += amount;
	if (HP > maxHP) HP = maxHP;
    }
    
    public boolean attack(Hero target) {
	if (isDefeated() || target.isDefeated() || target == this) return false;
	target.takeDamage(power);
	return true;
    }
    
    public String toString() {
	if (HP > 0) return name + " [HP " + HP + "/" + maxHP + "]";
	return name + " [DEFEATED]";
    }
}
