class Employee 
{
    protected int id;
    protected int age;
    protected String name;
    protected boolean isPermanent;

    public static void main(String[] args) {
        Employee emp = new Employee();

        emp.id = 18;            
        emp.name = "Chloe";        
        emp.isPermanent = true;

        emp.age = (int) 35.5;     

        System.out.println("Successfully started");
        System.out.println("Employee Details:");
        System.out.println("ID: " + emp.id);
        System.out.println("Name: " + emp.name);
        System.out.println("Age: " + emp.age);
        System.out.println("Permanent: " + emp.isPermanent);
    }
}