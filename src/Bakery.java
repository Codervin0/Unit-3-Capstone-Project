public class Bakery {
   private int difGoodsSelling;
   private double moneyInBank;
   private String name;
   private boolean open;
   
   
   
   
   
   
   public Bakery() { 
      difGoodsSelling = 5;
      moneyInBank = 30,000;
      name = "Default Bakery";
      open = true;
   }
   public Bakery(String name,int difGoodsSelling,double moneyInBank,boolean open,//need to add 3rd variable) {
      this.name = name;
      this.difGoodsSelling = difGoodsSelling;
      this.moneyInBank = moneyInBank;
      this.isopen = isopen;
      //this.somthing
   }
   public Bakery(String name, boolean isopen) {
      this.name;
      this.isopen;
   }
   
   
   
   
   
   public String getName() {
      return name;
   }
   public int getDifGoodsSelling() {
      return difGoodsSelling;
   }
   public double getMoneyInBank() {
      return moneyInBank;
   }
   public boolean getOpen() {
      return open;
   }
}
