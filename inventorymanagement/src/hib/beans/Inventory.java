/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hib.beans;

/**
 *
 * @author ankitporwal
 */
public class Inventory 
{
    private String pid;
    private String pName;
    private float price;
    private String category;
    private int qunatity;

    public Inventory() {
    }

    public Inventory(String pid, String pName, float price, String category, int qunatity) {
        this.pid = pid;
        this.pName = pName;
        this.price = price;
        this.category = category;
        this.qunatity = qunatity;
    }

    @Override
    public String toString() {
        return getPid()+""+getpName()+""+getPrice()+""+getCategory()+""+getQunatity();
    }
    

    /**
     * @return the pid
     */
    public String getPid() {
        return pid;
    }

    /**
     * @param pid the pid to set
     */
    public void setPid(String pid) {
        this.pid = pid;
    }

    /**
     * @return the pName
     */
    public String getpName() {
        return pName;
    }

    /**
     * @param pName the pName to set
     */
    public void setpName(String pName) {
        this.pName = pName;
    }

    /**
     * @return the price
     */
    public float getPrice() {
        return price;
    }

    /**
     * @param price the price to set
     */
    public void setPrice(float price) {
        this.price = price;
    }

    /**
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    /**
     * @param category the category to set
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * @return the qunatity
     */
    public int getQunatity() {
        return qunatity;
    }

    /**
     * @param qunatity the qunatity to set
     */
    public void setQunatity(int qunatity) {
        this.qunatity = qunatity;
    }
}
