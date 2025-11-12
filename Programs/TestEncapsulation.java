public class TestEncapsulation {
    public static void main(String[] args) {
        EmpAccountDetails emp = new EmpAccountDetails();

        // Accessing data using getters
        System.out.println("Employee Name: " + emp.getEmpName());
        System.out.println("Salary: " + emp.getSal());
        System.out.println("Account No: " + emp.getEmpAccNo());

        // Modifying data using setters
        emp.setEmpName("Nandan");
        emp.setSal(120000);
        emp.setEmpAccNo(123456789);

        // Displaying updated values
        System.out.println("Updated Name: " + emp.getEmpName());
        System.out.println("Updated Salary: " + emp.getSal());
        System.out.println("Updated Account No: " + emp.getEmpAccNo());
    }
}
