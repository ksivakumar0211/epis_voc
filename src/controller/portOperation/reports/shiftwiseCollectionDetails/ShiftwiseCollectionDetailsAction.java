package controller.portOperation.reports.shiftwiseCollectionDetails;



import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ShiftwiseCollectionDetailsAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Port Operation.Reports.Shiftwise Collection Details";
	
	private ArrayList<CntCombo> shiftDesc;
	private ArrayList<CntCombo> locDesc;
	
	
	public ShiftwiseCollectionDetailsAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String s = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		request.getSession().setAttribute("PARAM1", s);
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		10-APR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		shiftDesc = new ArrayList<CntCombo>();
		locDesc = new ArrayList<CntCombo>();
				
		shiftDesc.add(new CntCombo("1", "I"));
		shiftDesc.add(new CntCombo("2", "II")); 
		shiftDesc.add(new CntCombo("3", "III")); 
		
		locDesc.add(new CntCombo("GG","Green Gate Pass")); 
		locDesc.add(new CntCombo("CP", "Check Post Pass"));
		locDesc.add(new CntCombo("CT", "Container Pass"));
		locDesc.add(new CntCombo("VP", "Visitors Pass Section"));
		locDesc.add(new CntCombo("ZB", "Zone B Pass"));
		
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

	public ArrayList<CntCombo> getShiftDesc() {
		return shiftDesc;
	}

	public void setShiftDesc(ArrayList<CntCombo> shiftDesc) {
		this.shiftDesc = shiftDesc;
	}

	public ArrayList<CntCombo> getLocDesc() {
		return locDesc;
	}

	public void setLocDesc(ArrayList<CntCombo> locDesc) {
		this.locDesc = locDesc;
	}
}

