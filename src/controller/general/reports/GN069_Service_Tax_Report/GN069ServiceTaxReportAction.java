package controller.general.reports.GN069_Service_Tax_Report;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class GN069ServiceTaxReportAction extends CommonActionHandler{
	
private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "General.Reports.Service Tax Report";
	
	
	private ArrayList<CntCombo>typeTransDesc;
	private ArrayList<CntCombo> ZoneDesc;
	
	
	public GN069ServiceTaxReportAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown(); 
	}
	
	    public String populateDropDown() 
    {    
    	typeTransDesc = new ArrayList<CntCombo>();
    	ZoneDesc = new ArrayList<CntCombo>();
    	
    	typeTransDesc.add(new CntCombo("Assessment", "Assessment"));
    	typeTransDesc.add(new CntCombo("Refund", "Refund"));
    	
    	ZoneDesc.add(new CntCombo("ALL", "ALL"));
    	ZoneDesc.add(new CntCombo("ZONE/1", "ZONE A"));
		ZoneDesc.add(new CntCombo("ZONE/2", "ZONE B"));
		ZoneDesc.add(new CntCombo("CHD", "CHD"));
               
        return null;
    }
    
    
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		21-SEPTEMBER-2012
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

	public ArrayList<CntCombo> getTypeTransDesc() {
		return typeTransDesc;
	}

	public void setTypeTransDesc(ArrayList<CntCombo> typeTransDesc) {
		this.typeTransDesc = typeTransDesc;
	}
	
	public ArrayList<CntCombo> getZoneDesc() {
		return ZoneDesc;
	}

	public void setZoneDesc(ArrayList<CntCombo> ZoneDesc) {
		this.ZoneDesc = ZoneDesc;
	}

	
}
