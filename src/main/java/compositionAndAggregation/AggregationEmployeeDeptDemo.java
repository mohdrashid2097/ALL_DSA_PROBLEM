package compositionAndAggregation;

class Employee{
	
	private String name;
	Employee(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
}


public class AggregationEmployeeDeptDemo {
	
	private Employee employee;
	AggregationEmployeeDeptDemo(Employee employee){
		this.employee = employee;
	}
	
	void showEmployee() {
		System.out.println("Employee: "+employee.getName());
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp = new Employee("Rahul");
		AggregationEmployeeDeptDemo agg = new AggregationEmployeeDeptDemo(emp);
		
		agg.showEmployee();
		
		//2. Aggregation (Weak HAS-A relationship)
		//A department has employees, but employees can exist independently of the department.

	}

}
