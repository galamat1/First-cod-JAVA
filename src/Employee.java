public class Employee {
    private int id;
    private String Firstname;
    private String Lastname;
    private double salary;
    static private int idnum = 1;

    public Employee() {
        id = idnum++;
    }
    public Employee(String Firstname, String Lastname, double salary){
        id = idnum++;
        this.Firstname = Firstname;
        this.Lastname = Lastname;
        this.salary = salary;
    }
    public int getid(){
        return id;
    }
    public String getFname(){
        return Firstname;
    }
    public String getLname(){
        return Lastname;
    }
    public double getSal(){
        return salary;
    }
    public void setsalary(double salary){
        this.salary = salary;
    }

    public void setFname(String Furstname){
        this.Firstname = Firstname;
    }

    public void setLname(String Lastname){
        this.Lastname = Lastname;
    }


    @Override
    public String toString(){
        return id + " " + Firstname + " " + Lastname + " " + salary;
 }
}
