
package hib.beans;


public class JobDetails
{
   private String Reg; 
   private String cmName;
   private String jobtype;
   private String address;
   private double salary;
   private String duration;
   private String contact;

    public JobDetails() {
    }

    public JobDetails(String Reg, String cmName, String jobtype, String address, double salary, String duration, String contact) {
        this.Reg = Reg;
        this.cmName = cmName;
        this.jobtype = jobtype;
        this.address = address;
        this.salary = salary;
        this.duration = duration;
        this.contact = contact;
    }

    public String getReg() {
        return Reg;
    }

    public void setReg(String Reg) {
        this.Reg = Reg;
    }

    public String getCmName() {
        return cmName;
    }

    public void setCmName(String cmName) {
        this.cmName = cmName;
    }

    public String getJobtype() {
        return jobtype;
    }

    public void setJobtype(String jobtype) {
        this.jobtype = jobtype;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    
   
   
}
