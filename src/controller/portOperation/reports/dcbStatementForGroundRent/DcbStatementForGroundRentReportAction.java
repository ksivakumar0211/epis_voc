package controller.portOperation.reports.dcbStatementForGroundRent;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class DcbStatementForGroundRentReportAction extends CommonActionHandler {
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "Cargo Operation.Reports.DCB Statement For Ground Rent";
	
	private ArrayList<CntCombo> statusDesc;
	
	public DcbStatementForGroundRentReportAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		07-JUN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
			
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}

	public String populateDropDown() 
	{	
		statusDesc = new ArrayList<CntCombo>();
						
		statusDesc.add(new CntCombo(null,"All"));
		statusDesc.add(new CntCombo("P", "Pending")); 
		statusDesc.add(new CntCombo("C", "Collected")); 
		
		return null;
	} 
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}

	public ArrayList<CntCombo> getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
		this.statusDesc = statusDesc;
	}
	
	
}
