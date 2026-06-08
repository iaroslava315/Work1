import java.util.Objects;

public class Employee {
    private String fullName;
    private int department;
    private int salary;
    private int idEmployee;


    private static int id = 0;

    public Employee(String fullName, int department, int salary) {
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
        this.idEmployee = ++id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    public int getIdEmployee() {
        return idEmployee;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee employee = (Employee) o;
        return salary == employee.salary && Objects.equals(fullName, employee.fullName);
    }

    @Override
    public String toString() {
        return "ID сотрудника: " + this.idEmployee + ", Ф.И.О сотрудника: " + this.fullName +
                ", отдел работы: " + this.department +
                ", зарплата сотрудника: " + this.salary;
    }

    public void printShortInfo() {
        System.out.println("Ф.И.О сотрудника: " + this.fullName +
                ", зарплата сотрудника: " + this.salary);
    }
}
