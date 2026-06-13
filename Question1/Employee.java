abstract class Employee {
    String name;
    double salary;

    public Employee (String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    abstract double countbonus();

    void showinfo(){
        System.out.println("Employee Name :" + name);
        System.out.println("Total salary with the bonus: " + countbonus());

    }


}

class Developer extends Employee{

    public Developer(String name, double salary){
      super(name, salary);
    }

    @Override
    double countbonus() {
        return salary + (salary*0.2);

    }
}

class Manager extends Employee{

    public Manager(String name, double salary){
        super(name, salary);
    }
    @Override
    double countbonus() {
        return salary + (salary*0.3);
    }
}

