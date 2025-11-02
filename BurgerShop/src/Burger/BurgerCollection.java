
package Burger;

public class BurgerCollection {
    private Burger[] burgerArray=new Burger[0];
    
    public void extend(){
        Burger[] tempArray=new Burger[burgerArray.length+1];
        
        for (int i = 0; i < burgerArray.length; i++) {
            tempArray[i]=burgerArray[i];
        }
        burgerArray=tempArray;
    }
    public boolean addburger(Burger burger){
        extend();
        burgerArray[burgerArray.length-1]=burger;
        return true;
    }
    public Burger searchID(String id){
        for (int i = 0; i < burgerArray.length; i++) {
            if(id.equalsIgnoreCase(burgerArray[i].getID())){
                return burgerArray[i];
            }
        }
        return null;
    }
    public Burger checkCustID(String custID){
        for (int i = 0; i < burgerArray.length; i++) {
            if(custID.equals(burgerArray[i].getCustID())){
                return burgerArray[i];
            }
        }
        return null;
    }
   public Burger checkCustomerID(String ORDERID){
       for (int i = 0; i < burgerArray.length; i++) {
           if(burgerArray[i].getID().equalsIgnoreCase(ORDERID)){
               return burgerArray[i];
           }
       }
       return null;
   }
   public boolean UpdateOrderDetails(Burger Update){
     int index = IndexOf(Update);
     burgerArray[index]=Update;
     return true;
   }
   
   public int IndexOf(Burger update){
       for (int i = 0; i < burgerArray.length; i++) {
           if(burgerArray[i].getID().equalsIgnoreCase(update.getID())){
               return i;
           }
       }
       return -1;
   }
   public String GenarateOrderID(){
       if(burgerArray.length==0){
           return "B0001";
       }
       
       String LastOrderID = burgerArray[burgerArray.length-1].getID();
       int getInegernumber = Integer.parseInt(LastOrderID.substring(1));
       String createOrderID = String.format("B%04d",getInegernumber+1);
       return createOrderID;
   }
    public Burger[] toArray(){
       Burger[] tempArray=new Burger[burgerArray.length];
       for (int i = 0; i < burgerArray.length; i++) {
          tempArray[i]=burgerArray[i];
       }
       return tempArray;
   }
    
   public Burger preperedOrderlist(){
       for (int i = 0; i < burgerArray.length; i++) {
           if(burgerArray[i].getOrderStatus().equalsIgnoreCase("prepered")){
               return burgerArray[i];
           }
       }
       return null;
   }
   public Burger[] CustSearch(String custid){
       int count=0;
       for (int i = 0; i < burgerArray.length; i++) {
        if (burgerArray[i].getCustID().equalsIgnoreCase(custid)) {
            count++;
        }
    }
    // Create new array for matches
    Burger[] result = new Burger[count];
    int index = 0;
    for (int i = 0; i < burgerArray.length; i++) {
        if (burgerArray[i].getCustID().equalsIgnoreCase(custid)) {
            result[index++] = burgerArray[i];
        }
    }
    return result;
   }
   
   public Burger[] deliveredOrder(String delivered){
       int count=0;
       for (int i = 0; i < burgerArray.length; i++) {
           if(burgerArray[i].getOrderStatus().equalsIgnoreCase(delivered)){
               count++;
           }
       }
       
       Burger[] deliveredOrder=new Burger[count];
       int index=0;
       for (int i = 0; i < burgerArray.length; i++) {
           if(burgerArray[i].getOrderStatus().equalsIgnoreCase(delivered)){
               deliveredOrder[index++]=burgerArray[i];
           }
       }
       return deliveredOrder;
   }
   
   public Burger[] preperedOrder(String prepered){
       int count = 0;
       for (int i = 0; i < burgerArray.length; i++) {
           if(burgerArray[i].getOrderStatus().equalsIgnoreCase(prepered)){
               count++;
           }
       }
       
       Burger[] getarray=new Burger[count];
       int index = 0;
       for (int i = 0; i < getarray.length; i++) {
           if(burgerArray[i].getOrderStatus().equalsIgnoreCase(prepered)){
               getarray[index++] = burgerArray[i];
           }
       }
       return getarray;
   }
   
   public Burger[] canselOrder(String Status){
       int count = 0;
       for (int i = 0; i < burgerArray.length; i++) {
           if(burgerArray[i].getOrderStatus().equalsIgnoreCase(Status)){
               count++;
           }
       }
       
       Burger[] cancelorder=new Burger[count];
       int index = 0;
       for (int i = 0; i < burgerArray.length; i++) {
           if(burgerArray[i].getOrderStatus().equalsIgnoreCase(Status)){
               cancelorder[index++]=burgerArray[i];
           }
       }
       return cancelorder;
   }
   public boolean CheckBest(Burger[] array,String custID){
       for (int i = 0; i < array.length; i++) {
           if(array[i].getCustID().equalsIgnoreCase(custID)){
               return true;
           }
       }
       return false;
   }
   
   

  
   
   

   
}
