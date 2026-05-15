public class Salesperson {
    private int id;
    private double annualSalesAmount;

    public Salesperson(int id, double annualSalesAmount) {
        this.id = id;
        this.annualSalesAmount = annualSalesAmount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getAnnualSalesAmount() {
        return annualSalesAmount;
    }

    public void setAnnualSalesAmount(double annualSalesAmount) {
        this.annualSalesAmount = annualSalesAmount;
    }
}
