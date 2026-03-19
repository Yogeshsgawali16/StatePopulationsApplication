
public class Package {
	String packageId;
	String sourcePlace;
	String destinationPlace;
	double basicFare;
	int noOfdays;
	double packageCost;

	public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public String getSourcePlace() {
		return sourcePlace;
	}

	public void setSourcePlace(String sourcePlace) {
		this.sourcePlace = sourcePlace;
	}

	public String getDestinationPlace() {
		return destinationPlace;
	}

	public void setDestinationPlace(String destinationPlace) {
		this.destinationPlace = destinationPlace;
	}

	public double getBasicFare() {
		return basicFare;
	}

	public void setBasicFare(double basicFare) {
		this.basicFare = basicFare;
	}

	public int getNoOfdays() {
		return noOfdays;
	}

	public void setNoOfdays(int noOfdays) {
		this.noOfdays = noOfdays;
	}

	public double getPackageCost() {
		return packageCost;
	}

	public void setPackageCost(double packageCost) {
		this.packageCost = packageCost;
	}

	void calculatePackageCost() {
		if (noOfdays <= 5) {
			double pc1 = basicFare * noOfdays;
			// double pc2=pc1*(0/100);
			double pc3 = pc1 * (0.12);
			packageCost = pc1 + pc3;

		} else if (noOfdays > 5 && noOfdays <= 8) {
			double pc1 = basicFare * noOfdays;
			double pc2 = pc1 * (0.03);
			double pc3 = (pc1 - pc2) * (0.12);
			packageCost = (pc1 - pc2) + pc3;

		} else if (noOfdays > 8 && noOfdays <= 10) {
			double pc1 = basicFare * noOfdays;
			double pc2 = pc1 * (0.05);
			double pc3 = (pc1 - pc2) * (0.12);
			packageCost = (pc1 - pc2) + pc3;

		} else if (noOfdays > 10) {
			double pc1 = basicFare * noOfdays;
			double pc2 = pc1 * (0.07);
			double pc3 = (pc1 - pc2) * (0.12);
			packageCost = (pc1 - pc2) + pc3;

		}

	}

}
