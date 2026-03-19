import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TravelAgency {

	List<Package> generatePackageCost(String filePath) {
		List<Package> packageList = new ArrayList<Package>();
		try {
			BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath));
			Scanner scanner = new Scanner(bufferedReader);

			while (scanner.hasNext()) {
				String[] records = scanner.nextLine().split(",");
				String packageId = records[0];
				boolean correctId = false;
				try {
					correctId = validate(packageId);

					if (correctId) {
						String sourcePlace = records[1];
						String destinationPlace = records[2];
						double basicFare = Double.parseDouble(records[3]);
						int noOfDays = Integer.parseInt(records[4]);

						Package p = new Package();

						p.setPackageId(packageId);
						p.setSourcePlace(sourcePlace);
						p.setDestinationPlace(destinationPlace);
						p.setBasicFare(basicFare);
						p.setNoOfdays(noOfDays);

						p.calculatePackageCost();

						packageList.add(p);
					}

				}

				catch (InvalidPackageException e) {

					System.out.println(e);
					continue;

				}

			}
		} catch (Exception e) {
			System.out.println(e);
		}

		return packageList;
	}

	boolean validate(String packageId) throws InvalidPackageException {

		Pattern pattern = Pattern.compile("^[0-9]{3}[/]{1}[A-Z]{3}$");
		Matcher matcher = pattern.matcher(packageId);

		if (matcher.matches()) {
			return true;
		} else {
			throw new InvalidPackageException("Invalid Package ID");
		}

	}

	List<Package> findPackagesWithMinimunNumberOfDays() {
		List<Package> packageList = new ArrayList();
		DBHandler db1 = new DBHandler();
		try {
			Connection con = db1.estabilishConnection();
			PreparedStatement ps = con
					.prepareStatement("select *\r\n" + "from package_details\r\n" + "where no_of_days = (\r\n"
							+ "    select min(no_of_days)\r\n" + "    from package_details\r\n" + ");");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Package package1 = new Package();

				package1.setPackageId(rs.getString("package_id"));
				package1.setSourcePlace(rs.getString("source_place"));
				package1.setDestinationPlace(rs.getString("destination_place"));
				package1.setNoOfdays(rs.getInt("no_of_days"));
				package1.setPackageCost(rs.getInt("package_cost"));

				packageList.add(package1);
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return packageList;
	}
}
