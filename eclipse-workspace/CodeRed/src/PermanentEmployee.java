public class PermanentEmployee extends Employee {
	private double medicalAllowance;
	private double VehicleAllowance;

	public double getMedicalAllowance() {
		return medicalAllowance;
	}

	public void setMedicalAllowance(double medicalAllowance) {
		this.medicalAllowance = medicalAllowance;
	}

	public double getVehicleAllowance() {
		return VehicleAllowance;
	}

	public void setVehicleAllowance(double vehicleAllowance) {
		VehicleAllowance = vehicleAllowance;
	}

	public PermanentEmployee(String EmployeeId, String EmployeeName, int yearsOfExperience, String gender,
			double salary, double medicalAllowance, double vehicleAllowance) {
		super(EmployeeId, EmployeeName, yearsOfExperience, gender, salary);
		this.medicalAllowance = medicalAllowance;
		this.VehicleAllowance = vehicleAllowance;
	}

	public double calculateIncrementedSalary(int incrementPercentage) {
		double total = medicalAllowance + VehicleAllowance + this.salary;
		double incsalary = total + (total * incrementPercentage / 100);
		return incsalary;
	}
}