public abstract class Employee {
	protected String EmployeeId;
	protected String EmployeeName;
	protected int yearsOfExperience;
	protected String gender;
	protected double salary;

	public abstract double calculateIncrementedSalary(int incrementPercentage);

	public String getEmployeeId() {
		return EmployeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.EmployeeId = employeeId;
	}

	public String getEmployeeName() {
		return EmployeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.EmployeeName = employeeName;
	}

	public int getYearsOfExperience() {
		return yearsOfExperience;
	}

	public void setYearsOfExperience(int yearsOfExperience) {
		this.yearsOfExperience = yearsOfExperience;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public Employee(String employeeId, String employeeName, int yearsOfExperience, String gender, double salary) {
		super();
		this.EmployeeId = employeeId;
		this.EmployeeName = employeeName;
		this.yearsOfExperience = yearsOfExperience;
		this.gender = gender;
		this.salary = salary;
	}
}