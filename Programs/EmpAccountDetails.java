public class EmpAccountDetails {
    // Private variables (data hiding)
    private String empName = "Rani";
    private double sal = 100000;
    private long empAccNo = 950280848;

    // Public getter method to access empName
    public String getEmpName() {
        return empName;
    }

    // Public setter method to update empName
    public void setEmpName(String name) {
        this.empName = name;
    }

    public double getSal() {
        return sal;
    }

    public void setSal(double sal) {
        this.sal = sal;
    }

    public long getEmpAccNo() {
        return empAccNo;
    }

    public void setEmpAccNo(long accNo) {
        this.empAccNo = accNo;
    }
}
