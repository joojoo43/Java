package main;
import model.Company;
import model.Person;
import model.Employee;
public class ClassDiagrams04 {

	public static void main(String[] args) {
		
		Company company = new Company("HalliHallo");
		
	Person p1 = new Person("Max Schmid");
	Person p2 = new Person("Seline Schmid");
	Person p3 = new Person("Gustav Schmid");
		
	Employee e1 = new Employee(1, p1, 50000);
	Employee e2 = new Employee(1, p2, 50000);
	Employee e3 = new Employee(1, p3, 50000);

	company.addEmployee(e1);
	company.addEmployee(e2);
	company.addEmployee(e3);
	
	
	company.addEmployee(new Employee(4, new Person("Peter Schmidt"), 55000));
	
	System.out.println(company.toString());
	}
	
}
