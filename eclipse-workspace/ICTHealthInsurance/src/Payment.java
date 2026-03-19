public class Payment {
	private String policyId;
	private double monthlyPremium;
	private int noOfMonths;
	private double paymentAmount;

	public String getPolicyId() {
		return policyId;
	}

	public void setPolicyId(String policyId) {
		this.policyId = policyId;
	}

	public double getMonthlyPremium() {
		return monthlyPremium;
	}

	public void setMonthlyPremium(double monthlyPremium) {
		this.monthlyPremium = monthlyPremium;
	}

	public int getNoOfMonths() {
		return noOfMonths;
	}

	public void setNoOfMonths(int noOfMonths) {
		this.noOfMonths = noOfMonths;
	}

	public double getPaymentAmount() {
		return paymentAmount;
	}

	public void setPaymentAmount(double paymentAmount) {
		this.paymentAmount = paymentAmount;
	}

	public void calculatePaymentAmount() {
		paymentAmount = monthlyPremium * (double) noOfMonths;
		double percentage = 0.0;
		if (noOfMonths > 1 && noOfMonths <= 5) {
			percentage = 3;
		} else if (noOfMonths > 5 && noOfMonths <= 12) {
			percentage = 5;
		} else if (noOfMonths > 12) {
			percentage = 7;
		}
		double penalty = paymentAmount * percentage / 100.0;
		paymentAmount -= penalty;
	}

	@Override
	public String toString() {
		return "Payment{" + "policyId='" + policyId + '\'' + ", monthlyPremium=" + monthlyPremium + ", noOfMonths="
				+ noOfMonths + ", paymentAmount=" + paymentAmount + '}';
	}
}