public class Manager extends Employee{

    private String responsibleDepartment;

    public Manager(String nameSurname,int id,double salary,String responsibleDepartment){
        super(nameSurname, id, salary);
        this.responsibleDepartment = responsibleDepartment;

    }


    public void showtheInfo(){
        System.out.println("Name-Surname is: "+getNameSurname());
        System.out.println("id is: "+getId());
        System.out.println("Salary is: "+getSalary());
        System.out.println("Responsible department is:"+this.responsibleDepartment);

    }



}
