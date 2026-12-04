package weekly_assignments;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private String department;
    private int salary;

    public Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " - " + department + " - " + salary;
    }
}

public class Weekly_Assignment_20Nov2026_JavaStreamAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Employee> employees = Arrays.asList(
			    new Employee("Rahul", "IT", 60000),
			    new Employee("Priya", "HR", 45000),
			    new Employee("Amit", "IT", 75000),
			    new Employee("Neha", "Finance", 55000),
			    new Employee("Karan", "IT", 60000),
			    new Employee("Simran", "HR", 50000),
			    new Employee("Rohit", "Finance", 75000),
			    new Employee("Ankit", "IT", 40000)
			);
		
System.out.println("***** All employees whose salary is greater than 50,000 *****");
		
		List<Employee> filterList1 = 
		employees.stream().filter
		(s->s.getName().startsWith("A")||s.getName().startsWith("B"))
		.collect(Collectors.toList());
		
		for(Employee obj:filterList1)
		{
			System.out.println(obj.getName());
		}
		
		
		
	}

}
