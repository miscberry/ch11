public class VendingMachine {
    
    private String name;
    private int stock, price, credit;
    private static int totalSold;
    
    VendingMachine(String name, int stock, int price) {
	this.name = name;
	this.stock = stock;
	this.price = price;
	credit = 0;
    }
    
    public static int getTotalSold() {
	return totalSold;
    }
    
    public int getCredit() {
	return credit;
    }
    
    public boolean isSoldOut() {
	return stock == 0;
    }
    
    public boolean insert(int amount) {
	if (isSoldOut()) return false;
	credit += amount;
	return true;
    }
    
    public int purchase() {
	if (isSoldOut() || credit < price) return -1;
	int change = credit - price;
	credit = 0;
	stock--;
	totalSold++;
	return change;
    }
    
    public int cancel() {
	int refund = credit;
	credit = 0;
	return refund;
    }
    
    public String toString() {
	return name + ": " + stock + " left @ " + price + "c, credit " + credit + "c";
    }
    
    //-1 happens when the chips only had 100c for 150c chips, when the chips were sold out, and when the juice only had 200c for 225c juice
    //insert(200) prints false because the chips are sold out, so the machine doesn't take the money and the credit stays 0c
    //totalSold has to be static, and the last line (3) proves it because it adds the 2 chips and 1 juice together
}
