import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TravelAgency {

	List<Package> generatePackageCost(String filePath)
	{
		List<Package> packageList = new ArrayList<Package>();
		BufferedReader br=null;
		String line=null;
		try
		{
		 br = new BufferedReader(new FileReader(filePath)); 
		 line=br.readLine();
		}catch(Exception e)
		{
			
		}
		try
		{
		while ((line = br.readLine()) != null && !line.isEmpty()) 
		{
		try
		{
			
			
			 // Reading header, Ignoring
			 
				String[] fields = line.split(","); 
				String packageId = fields[0]; 
				String sourcePlace = fields[1]; 
				String destinationPlace = fields[2]; 
				double basicFare=Double.parseDouble(fields[3]);
				int noOfDays=Integer.parseInt(fields[4]);
				
				if(validate(packageId))
				{
				Package p=new Package();
				p.setPackageId(packageId);
				p.setSourcePlace(sourcePlace);
				p.setDestinationPlace(destinationPlace);
				p.setBasicFare(basicFare);
				p.setNoOfdays(noOfDays);
				
				p.calculatePackageCost();
				
				p.setPackageCost(p.getBasicFare());;
				
				
				
				
				packageList.add(p); } 

			}
			
		catch(InvalidPackageException e)
		{
			
			System.out.println(e);
			continue;
			
		}
		
		
	}}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		return packageList;
	}
	boolean validate(String packageId)throws InvalidPackageException
	{
		String pattern="[0-9]{3}[/]{1}[A-Z]{3}";
		if(packageId.length()==7)
		{
			if(packageId.matches(pattern))
			{
				return true;
			}
		
			{
				throw new InvalidPackageException("Invalid Package ID");
			}
		}
		return false;
		
	}
	
	List<Package> findPackagesWithMinimunNumberOfDays()
	{
		List<Package> packageList=new ArrayList();
		DBHandler db1=new DBHandler();
		try
		{
		Connection con=db1.estabilishConnection();
		PreparedStatement ps=con.prepareStatement("select * from Package_Details order by no_of_days asc");
		ResultSet rs=ps.executeQuery();
		while(rs.next())
		{
			Package package1=new Package();
			
			package1.setPackageId(rs.getString("package_id"));
			package1.setSourcePlace(rs.getString("source_place"));
			package1.setDestinationPlace(rs.getString("destination_place"));
			package1.setNoOfdays(rs.getInt("no_of_days"));
			package1.setPackageCost(rs.getInt("package_cost"));
			
			packageList.add(package1);
		}
		}catch(Exception e)
		{
			System.out.println(e);
		}
		return packageList;
	}
}
