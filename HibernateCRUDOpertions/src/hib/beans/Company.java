package hib.beans;

public class Company {

    private int regNo;
    private String cmpName;
    private String address;
    private String city;
    private long contact;
    private String platform;
    private float turnOver;
    private int rank;
    private String technology;
    private int totalBranches;

    // public Company(int registrationNo, String cmpName1, String address1, String city1, long contactNo, float turnOver1, String technologies, int totalNoOfBranches, String platform1, int rank1) {
    //}
    @Override
    public String toString() {
        return getRegNo() + " " + getCmpName() + " " + getAddress() + " " + getCity() + " " + " " + getContact() + " " + getPlatform() + " " + getTurnOver() + " " + getRank() + " " + getTechnology() + " " + getTotalBranches();
    }

    public Company() {
    }

    public Company(int registrationNo, String cmpName, String address, String city, long contact, String platform, float turnOver, int rank, String technology, int totalBranches) {
        this.regNo = registrationNo;
        this.cmpName = cmpName;
        this.address = address;
        this.city = city;
        this.contact = contact;
        this.platform = platform;
        this.turnOver = turnOver;
        this.rank = rank;
        this.technology = technology;
        this.totalBranches = totalBranches;
    }

    /**
     * @return the regNo
     */
    public int getRegNo() {
        return regNo;
    }

    /**
     * @param regNo the regNo to set
     */
    public void setRegNo(int regNo) {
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
     * @return the contact
     */
    public long getContact() {
        return contact;
    }

    /**
     * @param contact the contact to set
     */
    public void setContact(long contact) {
        this.contact = contact;
    }

    /**
     * @return the platform
     */
    public String getPlatform() {
        return platform;
    }

    /**
     * @param platform the platform to set
     */
    public void setPlatform(String platform) {
        this.platform = platform;
    }

    /**
     * @return the turnOver
     */
    public float getTurnOver() {
        return turnOver;
    }

    /**
     * @param turnOver the turnOver to set
     */
    public void setTurnOver(float turnOver) {
        this.turnOver = turnOver;
    }

    /**
     * @return the rank
     */
    public int getRank() {
        return rank;
    }

    /**
     * @param rank the rank to set
     */
    public void setRank(int rank) {
        this.rank = rank;
    }

    /**
     * @return the technology
     */
    public String getTechnology() {
        return technology;
    }

    /**
     * @param technology the technology to set
     */
    public void setTechnology(String technology) {
        this.technology = technology;
    }

    /**
     * @return the totalBranches
     */
    public int getTotalBranches() {
        return totalBranches;
    }

    /**
     * @param totalBranches the totalBranches to set
     */
    public void setTotalBranches(int totalBranches) {
        this.totalBranches = totalBranches;
    }
}
