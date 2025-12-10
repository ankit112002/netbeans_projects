
package hib.beans;


public class Auth 
{
    private String regNo;
    private String cmpName;
    private String email;
    private String password;
    private String address;
    private String contact;
    private String city;
    private String jobdescription;
    private String npassword;


    public Auth(String regNo, String cmpName, String email, String password, String address, String contact, String city, String jobdescription) {
        this.regNo = regNo;
        this.cmpName = cmpName;
        this.email = email;
        this.password = password;
        this.address = address;
        this.contact = contact;
        this.city = city;
        this.jobdescription = jobdescription;
    }

    public Auth() {
    }

    /**
     * @return the regNo
     */
    public String getRegNo() {
        return regNo;
    }

    /**
     * @param regNo the regNo to set
     */
    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    /**
     * @return the cmpName
     */
    public String getCmpName() {
        return cmpName;
    }

    /**
     * @param cmpName the cmpName to set
     */
    public void setCmpName(String cmpName) {
        this.cmpName = cmpName;
    }

    /**
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * @return the address
     */
    public String getAddress() {
        return address;
    }

    /**
     * @param address the address to set
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * @return the contact
     */
    public String getContact() {
        return contact;
    }

    /**
     * @param contact the contact to set
     */
    public void setContact(String contact) {
        this.contact = contact;
    }

    /**
     * @return the city
     */
    public String getCity() {
        return city;
    }

    /**
     * @param city the city to set
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * @return the jobdescription
     */
    public String getJobdescription() {
        return jobdescription;
    }

    /**
     * @param jobdescription the jobdescription to set
     */
    public void setJobdescription(String jobdescription) {
        this.jobdescription = jobdescription;
    }

    public String getNpassword() {
        return npassword;
    }

    public void setNpassword(String npassword) {
        this.npassword = npassword;
    }

       
   
}
