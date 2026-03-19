public class TraineeEmployees extends Employee {
	private int supplementaryTrainingHours;
	private int scorePoints;

	public int getSupplementaryTrainingHours() {
		return supplementaryTrainingHours;
	}

	public void setSupplementaryTrainingHours(int supplementaryTrainingHours) {
		this.supplementaryTrainingHours = supplementaryTrainingHours;
	}

	public int getScorePoints() {
		return scorePoints;
	}

	public void setScorePoints(int scorePoints) {
		this.scorePoints = scorePoints;
	}

	public TraineeEmployees(String EmployeeId, String EmployeeName, int yearsOfExperience, String gender, double salary,
			int supplementaryTrainingHours, int scorePoints) {
		super(EmployeeId, EmployeeName, yearsOfExperience, gender, salary);
		this.supplementaryTrainingHours = supplementaryTrainingHours;
		this.scorePoints = scorePoints;
	}

	public double calculateIncrementedSalary(int incrementPercentage) {
		double total = (supplementaryTrainingHours * 500) + (scorePoints * 50) + this.salary;
		double incsalary = total + (total * incrementPercentage / 100);
		return incsalary;
	}
}