package com.cts.pdms.util;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;
import com.cts.pdms.exception.PostalDeptMgmtException;

public class ApplicationUtil {


	public static List<String> readFile(String inputfeed) throws PostalDeptMgmtException {
		List <String> nscHolderList = new ArrayList <String> ();
		// TYPE YOUR CODE HERE
		try {
			Reader reader = new FileReader(inputfeed);
			BufferedReader br = new BufferedReader(reader);
			String lineInput;			
			while((lineInput = br.readLine()) != null) {
				String[] values = lineInput.split(",");				
				if(checkIfMaturesThisMonth(stringToDateConverter(values[7]))) {
					nscHolderList.add(lineInput);
				}
			}
			br.close();
			reader.close();
			//System.out.println("Size of list : "+nscHolderList.size());
		} catch(Exception e) {
			throw new PostalDeptMgmtException();
		}
		return nscHolderList;
	}
	public static java.sql.Date utilToSqlDateConverter(java.util.Date utDate) {
		java.sql.Date sqlDate = null;
		
		// TYPE YOUR CODE HERE
		sqlDate = new java.sql.Date(utDate.getTime());
		return sqlDate;
	}
	
	public static java.util.Date stringToDateConverter(String stringDate) throws PostalDeptMgmtException {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			return sdf.parse(stringDate);
		} catch(Exception e) {
			throw new PostalDeptMgmtException();
		}
	}
	public static boolean checkIfMaturesThisMonth(Date maturityDate)
	{
		// Checks if the month of maturityDate and month of currentDate are same
		// Assumption is all NSCs mature on 30th or 31st of any month
		
		// TYPE YOUR CODE HERE
		Calendar calendar = Calendar.getInstance();
		int currentMonth = calendar.get(Calendar.MONTH);
		Calendar maturity = Calendar.getInstance();
		maturity.setTime(maturityDate);
		int maturityMonth = maturity.get(Calendar.MONTH);
		if(currentMonth == maturityMonth) {
			return true;
		}
		
		return false;
	}
}

