
void main() {
    Employee p1 = new Employee("Иванов Иван Иванович", 1, 150);
    Employee p2 = new Employee("Петров Петр Федорович", 2, 200);
    Employee p3 = new Employee("Сергеев Сергей Сергеевич", 3, 350);
    Employee p4 = new Employee("Смирнов Антон Владимирович", 4, 150);
    Employee p5 = new Employee("Сидоров Владимир Олегович", 2, 400);
    Employee p6 = new Employee("Фролов Олег Петрович", 1, 250);
    Employee p7 = new Employee("Орлов Иван Игнатович", 4, 300);
    Employee p8 = new Employee("Конюх Сергей Владимирович", 2, 400);
    Employee p9 = new Employee("Борисов Борис Львович", 1, 200);
    Employee p10 = new Employee("Краснов Игорь Николаевич", 3, 350);
    Employee p11 = new Employee("Яшкин Алексей Иванович", 3, 400);

    EmployeeBook eb = new EmployeeBook();

    eb.addEmployee(p1);
    eb.addEmployee(p2);
    eb.addEmployee(p3);
    eb.addEmployee(p4);
    eb.addEmployee(p5);
    eb.addEmployee(p6);
    eb.addEmployee(p7);
    eb.addEmployee(p8);
    eb.addEmployee(p9);
    eb.addEmployee(p10);
    eb.addEmployee(p11);

    System.out.println("Проверка метода получить список всех сотрудников");
    eb.getAllEmployees();

    System.out.println("Проверка метода Подсчитать среднее значение зарплат");
    eb.getAverageSalary();

    System.out.println("Проверка налога по схеме всегда 13%");
    eb.getTax("PROPORTIONAL");

    System.out.println("Проверка налога по схеме разных %");
    eb.getTax("PROGRESSIVE");

    System.out.println("Проверка индексации зп");
    eb.increaseSalaryByIndex(1, 2);

    System.out.println("Проверка большей зп");
    eb.getMaxSalary(2, 300);

    System.out.println("Проверка меньшей зп");
    eb.getMinSalary(200, 6);

    System.out.println("Проверка equals");
    eb.findEmployee(p2);

    System.out.println("Проверка метод для получения сотрудника по id");
    eb.findEmployeeId(6);

}
