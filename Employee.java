package GUI;

abstract public class Employee {

    private int id;
    private String name; 
    private int age;
    private String department;
    private String position;
    protected double salary;
    protected String type;


    public Employee(int id , String name , int age , String department , String position) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.position = position;

    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getId() {
        return id;
    }

    public String getDepartment() {
        return department;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public void setAge(int a) {
        age = a;
    }

    public void setDepartment(String d) {
        department = d;
    }

    public void setId(int i) {
        id = i;
    }

    public void setPosition(String p) {
        position = p;
    }

    public void setName(String n) {
        name = n;
    }

    abstract void calcSalary();
    public String getEmployeeType() {
        return type;
    }

}

class Fulltime extends Employee {
    private double basicsalary;
    private double bonus;
    public Fulltime(int id , String name , int age , String department , String position , double bonus , double basicsalary) {
        super(id , name , age , department ,position);
        this.bonus = bonus;
        this.basicsalary = basicsalary;
        this.type = "FullTime";
        calcSalary();
    }

    public double getBasicSalary() {
        return basicsalary;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBasicSalary(double b) {
        basicsalary = b;
        calcSalary();
    }

    public void setBonus(double bo) {
        bonus = bo;
        calcSalary();
    }

    @Override 
    public void calcSalary() {
        salary = basicsalary + bonus;
    }

}

class Parttime extends Employee {

    private double hours;
    private double rate;
    public Parttime(int id , String name , int age , String department , String position , double hours , double rate) {
        super(id , name , age , department ,position);
        this.hours = hours;
        this.rate = rate;
        this.type = "PartTime";
        calcSalary();
    }

    public double getHours() {
        return hours;
    }

    public double getRate() {
        return rate;
    }

    public void setHours(double h) {
        hours = h;
        calcSalary();
    }

    public void setRate(double r) {
        rate = r;
        calcSalary();
    }

    @Override 
    public void calcSalary() {
        salary = hours * rate;
    }
}

