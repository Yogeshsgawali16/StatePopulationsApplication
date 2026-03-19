package com.cts.pdms.dao;

import java.sql.BatchUpdateException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

import com.cts.pdms.exception.PostalDeptMgmtException;
import com.cts.pdms.model.NSCHolderDetail;
import com.cts.pdms.util.ApplicationUtil;

public class PostalDeptMgmtDAO {

	public static Connection connection = null;

	public boolean insertNSCHolderDetails(ArrayList<NSCHolderDetail> nscHolders) throws PostalDeptMgmtException {
		boolean recordsAdded = false;
		PreparedStatement nscHolderInsert = null;

		// TYPE YOUR CODE HERE
		try {
			connection = DBConnectionManager.getInstance().getConnection();
			connection.setAutoCommit(false);
			nscHolderInsert = connection.prepareStatement(
					"insert into nsc_holders VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
			for (NSCHolderDetail nscHolder : nscHolders) {
				//System.out.println(nscHolder);
				nscHolderInsert.setString(1, nscHolder.getRecordId());
				nscHolderInsert.setString(2, nscHolder.getCustomerId());
				nscHolderInsert.setString(3, nscHolder.getCustomerName());
				nscHolderInsert.setString(4, nscHolder.getCustomerPhone());
				nscHolderInsert.setString(5, nscHolder.getCustomereMail());
				nscHolderInsert.setString(6, nscHolder.getNSCidNos().toString());				
				nscHolderInsert.setDate(7, ApplicationUtil.utilToSqlDateConverter(nscHolder.getDateOfIssue()));				
				nscHolderInsert.setDate(8, ApplicationUtil.utilToSqlDateConverter(nscHolder.getMaturityDate()));
				nscHolderInsert.setInt(9, nscHolder.getDenomination());
				nscHolderInsert.setInt(10, nscHolder.getNoOfCertificates());
				nscHolderInsert.setDouble(11, nscHolder.getTotalCost());
				nscHolderInsert.setDouble(12, nscHolder.getInterestAccumulated());
				nscHolderInsert.setDouble(13, nscHolder.getTaxDeductionOnInterest());
				nscHolderInsert.setDouble(14, nscHolder.getNettAmtPayable());
				nscHolderInsert.addBatch();
			}

			try {
				nscHolderInsert.executeBatch();
				connection.commit();
				recordsAdded = true;
			} catch (BatchUpdateException e) {
				connection.rollback();				
			}

		} catch (Exception e) {
			throw new PostalDeptMgmtException();
		} finally {
			try {
				nscHolderInsert.close();
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block				
				throw new PostalDeptMgmtException();
			}

		}

		return recordsAdded;
	}

}
