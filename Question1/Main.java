public class Main {
    public static void main(String [] args){
        Employee emp1 = new Developer("Kasundi", 100000);
        Employee emp2 = new Manager("Thesanya",200000);

        emp1.showinfo();
        emp2.showinfo();

    }
}