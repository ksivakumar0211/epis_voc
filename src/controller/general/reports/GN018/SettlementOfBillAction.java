package controller.general.reports.GN018;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class SettlementOfBillAction extends CommonActionHandler{

	
	private static final long serialVersionUID = 1L;
	
	private ArrayList<CntCombo> MerineTrafficDesc;
	private ArrayList<CntCombo> ZoneDesc;
	
	private static final String REPORT_PAGE_NAME = "General.Reports.Settlement Of Bills";
	
	public SettlementOfBillAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		07-June-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {		
		MerineTrafficDesc = new ArrayList<CntCombo>();
		ZoneDesc = new ArrayList<CntCombo>();
		
		MerineTrafficDesc.add(new CntCombo("Marine", "Marine"));
		MerineTrafficDesc.add(new CntCombo("Traffic", "Traffic"));
        	
		ZoneDesc.add(new CntCombo("ZONE/1", "ZONE A"));
		ZoneDesc.add(new CntCombo("ZONE/2", "ZONE B"));		
		return null;
	}
		
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		12-January-2013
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
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		30-APR-2013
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
	* Date of Creation:		24-FEB-2012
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

	
	public ArrayList<CntCombo> getZoneDesc() {
		return ZoneDesc;
	}

	public void setZoneDesc(ArrayList<CntCombo> ZoneDesc) {
		this.ZoneDesc = ZoneDesc;
	}
	
	public ArrayList<CntCombo> getMerineTrafficDesc() {
		return MerineTrafficDesc;
	}

	public void setMerineTrafficDesc(ArrayList<CntCombo> MerineTrafficDesc) {
		this.MerineTrafficDesc = MerineTrafficDesc;
	}

}
