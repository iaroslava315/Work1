
void main() {

//    Employee aaa = new Employee("Ivan Ivanovich Ivanov", 1, 150);
//    Employee bbb = new Employee("Petr Petrovich Petrov", 2, 200);
//    Employee ccc = new Employee("Ludvig Ivanovich Rock", 3, 350);
//    Employee eee = new Employee("Ivan Ivanovich Ivanov", 4, 150);

//    System.out.println(aaa);
//    System.out.println(bbb);
//    System.out.println(ccc);
//    System.out.println(eee);
////
//    if (aaa.equals(bbb)) {
//        System.out.println(true);
//    } else {
//        System.out.println(false);
//    }
//
//    if (aaa.equals(eee)) {
//        System.out.println(true);
//    } else {
//        System.out.println(false);
//    }

//    aaa.printShortInfo();
//    bbb.printShortInfo();
//    ccc.printShortInfo();
//    eee.printShortInfo();


    EmployeeBook eb = new EmployeeBook();
    eb.getAllEmployees();
    eb.getAverageSalary();
    eb.getTax("PROGRESSIVE");
}
