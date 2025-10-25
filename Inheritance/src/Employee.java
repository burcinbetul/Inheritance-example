public class Employee {
    private String nameSurname;
    private int id;
    private double salary;

    public Employee(String nameSurname,int id,double salary){
        this.setNameSurname(nameSurname);
        this.setId(id);
        this.setSalary(salary);
    }
    public void showtheInfo(){
        System.out.println("Employee's name is: "+ getNameSurname());
        System.out.println("Employee's id is: "+ getId());
        System.out.println("Employee's salary is: "+ getSalary());
    }
    public void getRise(double amount){
        salary += amount;
        System.out.println("New salary is: "+ getSalary());
    }


    public String getNameSurname() {
        return nameSurname;
    }

    public void setNameSurname(String nameSurname) {
        this.nameSurname = nameSurname;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
