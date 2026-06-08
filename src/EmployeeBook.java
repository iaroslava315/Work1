public class EmployeeBook {
    Employee[] book = new Employee[10];

    {
        book[0] = new Employee("Ivan Ivanovich Ivanov", 1, 100);
        book[1] = new Employee("GHB NHY nJ", 2, 200);
        book[2] = new Employee("GHB NJH KMN", 2, 300);
    }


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
                aveSalary = sum / count;
            } else {
                break;
            }
            System.out.println(aveSalary);
        }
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

            }
        }
    }
}
