import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

import java.sql.PreparedStatement;

public class Main {
	public static void main(String[] args) {
		DBHandler db1 = new DBHandler();
		// db1.estabilishConnection();
		TravelAgency tag = new TravelAgency();
		// Scanner scanner=new Scanner(System.in);
		// System.out.println("Enter the file to read");
		// String filename=scanner.next();
		List<Package> plist = tag.generatePackageCost("VarshTourPackageDetails.txt");
		System.out.println("=====All Packages after cost calcualation=== ");
		for (Package pack : plist) {
			try {

				System.out.println(pack.getPackageId() + " " + pack.getSourcePlace() + " " + pack.getDestinationPlace()
						+ " " + pack.getNoOfdays() + " " + pack.getPackageCost());
				Connection con = db1.estabilishConnection();

				PreparedStatement ps = con.prepareStatement("insert into Package_Details values(?,?,?,?,?)");
				ps.setString(1, pack.getPackageId());
				ps.setString(2, pack.getSourcePlace());
				ps.setString(3, pack.getDestinationPlace());
				ps.setInt(4, pack.getNoOfdays());
				int pcost = (int) pack.getPackageCost();
				ps.setDouble(5, pcost);
				ps.executeUpdate();

			} catch (Exception e) {

				System.out.println(e);
			}
		}
		List<Package> finalpackage = tag.findPackagesWithMinimunNumberOfDays();
		System.out.println("====Holiday's packages with minimum no. of days=====");
		{
			for (Package pack : finalpackage) {

				System.out.println(pack.getPackageId() + " " + pack.getSourcePlace() + " " + pack.getDestinationPlace()
						+ " " + pack.getNoOfdays() + " " + pack.getPackageCost());
			}
		}

	}

}
