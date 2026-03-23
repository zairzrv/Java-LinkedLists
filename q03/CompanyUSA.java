package q03;

public class CompanyUSA {
    
    private String name;
    private String sector;
    private String address;
    private double revenue;
    private double profit;
    private int employeeNum;
    private int rank;

    public CompanyUSA(int rank, String name, String sector, String address, double revenue, double profit, int employeeNum) {
        this.rank = rank;
        this.name = name;
        this.sector = sector;
        this.address = address;
        this.revenue = revenue;
        this.profit = profit;
        this.employeeNum = employeeNum;
    }

    public void updateRank(int rank){
        this.rank = rank;
    }

    public void updateName(String name){
        this.name = name;
    }

    public void updateAddress(String address){
        this.address = address;
    }

    public void updateSector(){
        this.sector = sector;
    }

    public void updateRevenue(double revenue){
        this.revenue = revenue;
    }

    public void updateProfit(double profit){
        this.profit = profit;
    }

    public void updateEmployeeNum(int num){
        this.employeeNum = num;
    }

    public int getRank(){
        return this.rank;
    }

    public String getName(){
        return this.name;
    }

    public String getAddress(){
        return this.address;
    }

    public String getSector(){
        return this.sector;
    }

    public double getRevenue(){
        return this.revenue;
    }

    public double getProfit(){
        return this.profit;
    }

    public int getEmployeeNum(){
        return this.employeeNum;
    }

    @Override
    public String toString() {
    return "Rank: " + rank + " " +
           "Name: " + name + " " +
           "Sector: " + sector + " " +
           "Address: " + address + " " +
           "Revenue: $" + revenue + " " +
           "Profit: $" + profit + " " +
           "Employee Number: " + employeeNum;
    }

}
