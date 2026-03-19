package com.cts.pdms.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.cts.pdms.dao.PostalDeptMgmtDAO;
import com.cts.pdms.exception.PostalDeptMgmtException;
import com.cts.pdms.model.NSCHolderDetail;
import com.cts.pdms.util.ApplicationUtil;

public class PostalDeptMgmtService {

	
	/*
	 * 
	 * String propertyId;String ownersName;double areaInSqFt;String propertyType;double taxAmount;
		Date dateOfPyt;Date dueDate;double revisedTaxAmt;
	 */
	
	public static ArrayList <NSCHolderDetail> buildNSCHolderList(List <String> nscHolderRecords) throws PostalDeptMgmtException {
	
		final String COMMADELIMITER = ",";
		ArrayList <NSCHolderDetail> nscHolderList = new ArrayList<NSCHolderDetail>();
		
		// TYPE YOUR CODE HERE
		try {
			for(String record : nscHolderRecords) {
				String[] recordValues = record.split(COMMADELIMITER);
				NSCHolderDetail holder = new NSCHolderDetail();
				holder.setRecordId(recordValues[0]);
				holder.setCustomerId(recordValues[1]);
				holder.setCustomerName(recordValues[2]);
				holder.setCustomerPhone(recordValues[3]);
				holder.setCustomereMail(recordValues[4]);
				String[] nscIdNos = recordValues[5].split(";");
				holder.setNSCidNos(nscIdNos);
				holder.setDateOfIssue(ApplicationUtil.stringToDateConverter(recordValues[6]));
				holder.setMaturityDate(ApplicationUtil.stringToDateConverter(recordValues[7]));
				holder.setDenomination(Integer.parseInt(recordValues[8]));
				holder.setNoOfCertificates(Integer.parseInt(recordValues[9]));
				holder.setTotalCost(Double.parseDouble(recordValues[10]));
				holder.setInterestAccumulated(calculateTotalInterest(holder.getTotalCost()));
				holder.setTaxDeductionOnInterest(calculateTaxLiability(holder.getInterestAccumulated()));
				holder.setNettAmtPayable(0.0);
				nscHolderList.add(holder);
			}
		} catch(PostalDeptMgmtException e) {
			throw new PostalDeptMgmtException();
		}
		
		//System.out.println(nscHolderList.size());
		return nscHolderList;
	}
	
	public boolean addNSCHolderDetails(String inputFeed) throws PostalDeptMgmtException {
	   // TYPE YOUR CODE HERE
		boolean result = false;
		try {
			List<String> inputList = ApplicationUtil.readFile(inputFeed);
			ArrayList<NSCHolderDetail> nscHolderList = buildNSCHolderList(inputList);
			PostalDeptMgmtDAO postalDeptMgmtDAO = new PostalDeptMgmtDAO();
			result = postalDeptMgmtDAO.insertNSCHolderDetails(nscHolderList);			
		} catch(PostalDeptMgmtException e) {
			throw new PostalDeptMgmtException();
		}
		return result;
		 
	}
	
	public static double calculateTotalInterest(double totCost) {
		double totalAccuInterest=0.0;
		// Total Interest is calculated based on the Compounded Principal
		// Using the following formula - i is years
		//totalAccuInterest = totalAccuInterest + ((totCost+totalAccuInterest) * (i+1) * 5)/100;
		// i.e if the Period is 5 years
		// it is to be calculated in a for loop with int i ranging from 0 to 5
		
		// TYPE YOUR CODE HERE
		for(int i=1; i<6; i++) {
			totalAccuInterest += ((totCost + totalAccuInterest) * i * 5) / 100;
		}
		
		return totalAccuInterest;
	}
	
	public static double calculateTaxLiability(double totInterest) 
	{
		double totalTaxLiable=0.0;		
		
		// TYPE YOUR CODE HERE
		if(totInterest > 0 && totInterest < 100001) {
			totalTaxLiable = totInterest * 0.05;
		} else if(totInterest > 100000 && totInterest < 500001) {
			totalTaxLiable = totInterest * 0.10;
		} else if(totInterest > 500000 && totInterest < 1000001) {
			totalTaxLiable = totInterest * 0.20;
		} else if(totInterest > 1000000) {
			totalTaxLiable = totInterest * 0.30;
		}
		
		return totalTaxLiable;
		
		
	}
}
