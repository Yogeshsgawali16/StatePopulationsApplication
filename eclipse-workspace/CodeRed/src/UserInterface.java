import java.util.Scanner;

public class UserInterface {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee Id");
		String EmployeeId = sc.next();
		System.out.println("Enter Employee name");
		String EmployeeName = sc.next();
		System.out.println("Enter Experience in years");
		int yearsOfExperience = sc.nextInt();
		System.out.println("Enter Gender");
		String gender = sc.next();
		System.out.println("Enter Salary");
		double salary = sc.nextDouble();
		double incSalary = 0;
		if (yearsOfExperience >= 1 && yearsOfExperience <= 5) {
			System.out.println("Enter Supplementary Training Hours");
			int supplementaryTrainingHours = sc.nextInt();
			System.out.println("Enter Score Points");
			int scorePoints = sc.nextInt();
			TraineeEmployees te = new TraineeEmployees(EmployeeId, EmployeeName, yearsOfExperience, gender, salary,
					supplementaryTrainingHours, scorePoints);
			incSalary = te.calculateIncrementedSalary(5);
			System.out.println("Incremented Salary is " + incSalary);
		} else if (yearsOfExperience >= 6 && yearsOfExperience <= 10) {
			System.out.println("Enter Supplementary Hours");
			int supplementaryHours = sc.nextInt();
			System.out.println("Enter Food Allowance");
			double foodAllowance = sc.nextDouble();
			CasualEmployee ce = new CasualEmployee(EmployeeId, EmployeeName, yearsOfExperience, gender, salary,
					supplementaryHours, foodAllowance);
			incSalary = ce.calculateIncrementedSalary(12);
			System.out.println("Incremented Salary is " + incSalary);
		} else if (yearsOfExperience >= 10 && yearsOfExperience <= 25) {
			System.out.println("Enter Medical Allowance");
			double medicalAllowance = sc.nextDouble();
			System.out.println("Enter Vehicle Allowance");
			double vehicleAllowance = sc.nextDouble();
			PermanentEmployee pe = new PermanentEmployee(EmployeeId, EmployeeName, yearsOfExperience, gender, salary,
					medicalAllowance, vehicleAllowance);
			incSalary = pe.calculateIncrementedSalary(12);
			System.out.println("Incremented Salary is " + incSalary);
		} else
			System.out.println("Provide valid Years of Experience");
	}
}