public class Bakery {
   private int difGoodsSelling;
   private double moneyInBank;
   private String name;
   private boolean open;
   
   
   
   
   
   
   public Bakery() { 
      difGoodsSelling = 5;
      moneyInBank = 30000;
      name = "Default Bakery";
      open = true;
   }
   public Bakery(String name,int difGoodsSelling,double moneyInBank,boolean open) { //need to add 3rd variable
      this.name = name;
      this.difGoodsSelling = difGoodsSelling;
      this.moneyInBank = moneyInBank;
      this.open = open;
      //this.somthing
   }
   public Bakery(String name, boolean open) {
      this.name = name;
      this.open = open;
   }
   
   
   
   
   public String getName() {
      return this.name;
   }
   public void setName(String name) {
      this.name = name;
   }
   
   public int getDifGoodsSelling() {
      return this.difGoodsSelling;
   }
   public void SetDifGoodsSelling(int difGoodsSelling) {
      this.difGoodsSelling = difGoodsSelling;
   }
   
   public double getMoneyInBank() {
      return this.moneyInBank;
   }
   public void SetMoneyInBank(double moneyInBank) {
      this.moneyInBank = moneyInBank;
   }
   
   public boolean getOpen() {
      return this.open;
   }
   public void IsOpen(boolean open) {
      this.open = open;
   }
   
   public String toString() {
      return "your bakery's name: " + this.name + " your bakery is selling this many diffrent goods: " + this.difGoodsSelling + " your bakery has this much money in the bank: " + this.moneyInBank + "$" + "your bakery is open: " + this.open;
   }
}