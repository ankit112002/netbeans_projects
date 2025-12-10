/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hib.beans;

/**
 *
 * @author ankitporwal
 */
public class Complain 
{
    private int complainid;
    private int userid;
    private String category;
    private String complain;
    private String date;
    private String status;

    public Complain(int userid, String category, String complain, String date, String status) {
        this.userid = userid;
        this.category = category;
        this.complain = complain;
        this.date = date;
        this.status = status;
    }

    public Complain() {
    }

    

    public int getUserid() {
        return userid;
    }

    public void setUserid(int userid) {
        this.userid = userid;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getComplain() {
        return complain;
    }

    public void setComplain(String complain) {
        this.complain = complain;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setComplainid(int complainid) {
        this.complainid = complainid;
    }

    public int getComplainid() {
        return complainid;
    }
    
    
}
