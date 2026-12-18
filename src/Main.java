
public class Main {
    public static void main(String[] args) {

        Employee[] employees = new Employee[3];
        employees[0] = new Employee();
        employees[0].setFname("Gala");
        employees[0].setLname("Sup");
        employees[0].setsalary(123);

        employees[1] = new Employee("Meir", "S", 420.2);
        employees[2] = new Employee("Arlot", "D", 40.2);

        for (int i = 0; i<3; i++){
            System.out.println(employees[i]);
        }





    }
}