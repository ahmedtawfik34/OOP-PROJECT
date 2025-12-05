public class Employee
{
    int emp_id;
    String ename;
    String depart;
    double salary;
    double bounus;
    boolean resident;

    public Employee()
    {
        emp_id=100;
        ename ="No Name";
        salary = 3000;
        bounus = 500;
        depart = "No assigned yet" ;
        resident = true;
    }
    public Employee ( int idno, String n)
    {
        emp_id=idno;
        ename =n;

    }

    public Employee(int idno,String n,boolean r)
    {
        this(idno, n);
        resident = r;
    }

    public void print_emp_data()
    {
        System.out.println("ID" +emp_id);
        System.out.println("NAME" +ename);
        System.out.println("DEPART" +depart);
        System.out.println("SALARY" +salary);
        System.out.println("BOUNUS" +bounus);
        System.out.println("RESIDENT"+resident);
    }
}
