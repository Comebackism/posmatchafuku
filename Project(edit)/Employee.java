public class Employee {

    protected String empId;
    protected String name;
    protected String phone;

    public Employee(String empId, String name, String phone) {
        this.empId = empId;
        this.name = name;
        this.phone = phone;
    }

    public String getEmpId() { 
        return empId;
    }

    public String getName() { 
        return name; 
    }
}