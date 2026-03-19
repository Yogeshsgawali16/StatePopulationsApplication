package com.cts.pdms.client;

import java.util.List;

import com.cts.pdms.exception.PostalDeptMgmtException;
import com.cts.pdms.service.PostalDeptMgmtService;
import com.cts.pdms.util.ApplicationUtil;

public class PostalDeptMgmt {

	public static void main(String[] args) throws PostalDeptMgmtException {
		// TODO Auto-generated method stub
		PostalDeptMgmtService postService = new PostalDeptMgmtService();
		boolean result = postService.addNSCHolderDetails("inputfeed.txt");
		if(result==true) {
			System.out.println("Insert has happened successfully");
		}else {
			System.out.println("Insert has not happened successfully");
		}
		
		
	}

}
