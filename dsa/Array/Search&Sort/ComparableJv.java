// Comparable is used to define the natural/default ordering of objects inside the class.

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee> {

    int id;
    String name;
    int Salary;

    Employee(int id, String name, int Salary) {
        this.id = id;
        this.name = name;
        this.Salary = Salary;
    }

    public int compareTo(Employee e) {
        return Integer.compare(this.Salary, e.Salary);
    }

    public String toString() {
        return id + " " + name + " " + Salary;
    }
}

public class ComparableJv {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<Employee>();

        employees.add(new Employee(101, "Rahul", 30000));
        employees.add(new Employee(102, "Amit", 20000));
        employees.add(new Employee(103, "Priya", 40000));

        Collections.sort(employees);
        System.out.println(employees);
    }
}
