package controller.portOperation.reports.po062A;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PO062AAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Reports.Cargo Operation.Gate Movements.Remittance Slip Abstract";
	
	private ArrayList<CntCombo> P_LOCATION_DESC;
	
	public ArrayList<CntCombo> getP_LOCATION_DESC() {
		return P_LOCATION_DESC;
	}

	public void setP_LOCATION_DESC(ArrayList<CntCombo> p_LOCATION_DESC) {
		P_LOCATION_DESC = p_LOCATION_DESC;
	}

	public PO062AAction()  // Default Constructor
	{
		super();	
		populateDropDown();
	}
	
	
	public String populateDropDown() {
		
		P_LOCATION_DESC = new ArrayList<CntCombo>();
		
		P_LOCATION_DESC.add(new CntCombo("GG", "GREEN GATEPASS SECTION"));
		P_LOCATION_DESC.add(new CntCombo("CT", "CONTAINER PASS SECTION"));
		P_LOCATION_DESC.add(new CntCombo("CP", "CHECKPOST PASS SECTION"));
		P_LOCATION_DESC.add(new CntCombo("VP", "VISITOR PASS SECTION"));
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		10-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		10-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		10-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}


}
