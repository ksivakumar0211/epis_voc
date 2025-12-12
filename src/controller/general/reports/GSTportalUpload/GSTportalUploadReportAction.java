package controller.general.reports.GSTportalUpload;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class GSTportalUploadReportAction extends CommonActionHandler{
private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "General.Reports.GST.GST Portal Upload Report";
	
	private ArrayList<CntCombo>categoryList,reportTypeList;
	
	

	public ArrayList<CntCombo> getCategoryList() {
		return categoryList;
	}
	public void setCategoryList(ArrayList<CntCombo> categoryList) {
		this.categoryList = categoryList;
	}
	
	
	public ArrayList<CntCombo> getReportTypeList() {
		return reportTypeList;
	}
		public void setReportTypeList(ArrayList<CntCombo> reportTypeList) {
		this.reportTypeList = reportTypeList;
	}
	
		
	public GSTportalUploadReportAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown(); 
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		
	
		
		categoryList = new ArrayList<CntCombo>();
		categoryList.add(new CntCombo("All", "All"));
		categoryList.add(new CntCombo("Assessments", "Assessments"));
		categoryList.add(new CntCombo("Rental Advance", "Rental Advance"));
		categoryList.add(new CntCombo("Rental Advance", "Refund"));
		categoryList.add(new CntCombo("Rental Advance", "Penalty"));
		categoryList.add(new CntCombo("Rental Advance", "Rental Demand"));
		categoryList.add(new CntCombo("Rental Advance", "Service Amount is 0"));
		
		reportTypeList = new ArrayList<CntCombo>();
		reportTypeList.add(new CntCombo("1", "All"));
		reportTypeList.add(new CntCombo("2", "SAC Missing"));
		reportTypeList.add(new CntCombo("3", "GST Missing"));
		
		return null;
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


