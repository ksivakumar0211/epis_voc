package controller.general.reports.GN100;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class GN100Action extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	private ArrayList<CntCombo> categoryDesc;
	
	public ArrayList<CntCombo> getCategoryDesc() {
		return categoryDesc;
	}

	public void setCategoryDesc(ArrayList<CntCombo> categoryDesc) {
		this.categoryDesc = categoryDesc;
	}

	private static final String REPORT_PAGE_NAME = "General.Reports.Service Tax TDS Report";
	
	public GN100Action()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}
	public String populateDropDown() 
	{	
		categoryDesc = new ArrayList<CntCombo>();
		
		categoryDesc.add(new CntCombo("Marine", "Marine"));
		categoryDesc.add(new CntCombo("Traffic", "Traffic")); 
		categoryDesc.add(new CntCombo("Refund", "Refund")); 
		categoryDesc.add(new CntCombo("CHD", "CHD"));
		categoryDesc.add(new CntCombo("Zone-B", "Zone-B"));
		categoryDesc.add(new CntCombo(null, "All"));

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

}
