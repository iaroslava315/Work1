public class EmployeeBook {
    Employee[] book = new Employee[10];

    public void getAllEmployees() {
        for (Employee element : book) {
            if (element == null) {
                continue;
            }
            System.out.println(element.toString());
        }
    }

    public void getAverageSalary() {
        int sum = 0;
        int count = 0;
        int aveSalary;
        for (Employee element : book) {
            if (element != null) {
                sum += element.getSalary();
                count++;
            } else {
                break;
            }
        }
        aveSalary = sum / count;
        System.out.println(aveSalary);
    }

    public void getTax(String type) {
        switch (type) {
            case "PROPORTIONAL":
                for (Employee element : book) {
                    if (element != null) {
                        System.out.println(element.getSalary() * 0.13);
                    }
                }
                break;
            case "PROGRESSIVE":
                for (Employee element : book) {
                    if (element != null) {
                        if (element.getSalary() <= 150) {
                            System.out.println(element.getSalary() * 0.13);
                        } else if (element.getSalary() > 150 && element.getSalary() <= 350) {
                            System.out.println(element.getSalary() * 0.17);
                        } else {
                            System.out.println(element.getSalary() * 0.21);
                        }
                    }
                }
                break;
            default:
                System.out.println("Invalid type");
        }
    }

    public void increaseSalaryByIndex(int department, int index) {
        for (Employee element : book) {
            if (element != null) {
                if (element.getDepartment() != department) {
                    continue;
                } else {
                    element.setSalary((((element.getSalary() * index)) / 100) + element.getSalary());
                    System.out.println(element.getSalary());
                }
            }
        }
    }

    public void getMaxSalary(int department, int salary) {
        for (int i = 0; i < book.length; i++) {
            if (book[i] != null) {
                if (book[i].getSalary() > salary && book[i].getDepartment() == department) {
                    System.out.printf("ID сотрудника: " + book[i].getIdEmployee() + ", ");
                    book[i].printShortInfo();
                    break;
                }
            }
        }
    }

    public void getMinSalary(int wage, int employeeNumber) {
        int i = 0;
        int count = 0;
        while (i < book.length && count < employeeNumber) {
            if (book[i] == null) {
                break;
            }
            if (book[i].getSalary() < wage) {
                System.out.println(book[i].toString());
                count++;
            }
            if (count == employeeNumber) {
                break;
            }
            i++;
        }
    }

    public boolean findEmployee(Employee employee) {
        for (Employee element : book) {
            if (element == null) {
                break;
            }
            if (element.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(Employee newEmployee) {
        if (newEmployee == null) return false;
        for (int i = 0; i < book.length; i++) {
            if (book[i] == null) {
                book[i] = newEmployee;
                return true;
            }
        }
        return false;
    }

    public String findEmployeeId(int id) {
        for (Employee element : book) {
            if (element != null && element.getIdEmployee() == id) {
                System.out.println(element.getFullName());
            }
        }
        return "Сотрудника с таким id не существует.";
    }

}
