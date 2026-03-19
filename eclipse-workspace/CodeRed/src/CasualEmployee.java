public class CasualEmployee extends Employee {

	private int supplementaryHours;
	private double foodAllowance;

	public int getSupplementaryHours() {
		return supplementaryHours;
	}

	public void setSupplementaryHours(int supplementaryHours) {
		this.supplementaryHours = supplementaryHours;
	}

	public double getFoodAllowance() {
		return foodAllowance;
	}

	public void setFoodAllowance(double foodAllowance) {
		this.foodAllowance = foodAllowance;
	}

	public CasualEmployee(String EmployeeId, String EmployeeName, int yearsOfExperience, String gender, double salary,
			int supplementaryHours, double foodAllowance) {
		super(EmployeeId, EmployeeName, yearsOfExperience, gender, salary);
		this.supplementaryHours = supplementaryHours;
		this.foodAllowance = foodAllowance;
	}

	public double calculateIncrementedSalary(int incrementPercentage) {
		double total = (supplementaryHours * 1000) + foodAllowance + this.salary;
		double incsalary = total + (total * incrementPercentage / 100);
		return incsalary;
	}

}

