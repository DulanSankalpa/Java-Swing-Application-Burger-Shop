/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Burger;

public class Burger { 
    public static final int UNIT_PRICE = 500;
    private String ID;
    private String CustID;
    private String CustName;
    private int OrderQty;
    private String OrderStatus;

    public Burger() {
    }

    public Burger(String ID, String CustID, String CustName, int OrderQty, String OrderStatus) {
        this.ID = ID;
        this.CustID = CustID;
        this.CustName = CustName;
        this.OrderQty = OrderQty;
        this.OrderStatus = OrderStatus;
    }

    
    
    
    /**
     * @return the ID
     */
    public String getID() {
        return ID;
    }

    /**
     * @param ID the ID to set
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * @return the CustID
     */
    public String getCustID() {
        return CustID;
    }

    /**
     * @param CustID the CustID to set
     */
    public void setCustID(String CustID) {
        this.CustID = CustID;
    }

    /**
     * @return the CustName
     */
    public String getCustName() {
        return CustName;
    }

    /**
     * @param CustName the CustName to set
     */
    public void setCustName(String CustName) {
        this.CustName = CustName;
    }

    /**
     * @return the OrderQty
     */
    public int getOrderQty() {
        return OrderQty;
    }

    /**
     * @param OrderQty the OrderQty to set
     */
    public void setOrderQty(int OrderQty) {
        this.OrderQty = OrderQty;
    }

    /**
     * @return the OrderStatus
     */
    public String getOrderStatus() {
        return OrderStatus;
    }

    /**
     * @param OrderStatus the OrderStatus to set
     */
    public void setOrderStatus(String OrderStatus) {
        this.OrderStatus = OrderStatus;
    }
    
    
}
