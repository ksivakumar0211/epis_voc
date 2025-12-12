package controller.general.reports.GN050;

import java.util.ArrayList;
import java.util.Calendar;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class GN050Action extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "General.Reports.Assessment Details";
	private ArrayList<CntCombo> yearDesc;
	private ArrayList<CntCombo> monthDesc;
	
	public GN050Action()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		08-AUG-2013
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

	public String populateDropDown() {
		
		monthDesc = new ArrayList<CntCombo>();	
		yearDesc = new ArrayList<CntCombo>();
		
		monthDesc.add(new CntCombo("SM", "--Select--"));
		monthDesc.add(new CntCombo("JANUARY", "JANUARY"));
		monthDesc.add(new CntCombo("FEBRUARY", "FEBRUARY"));
		monthDesc.add(new CntCombo("MARCH", "MARCH"));
		monthDesc.add(new CntCombo("APRIL", "APRIL"));
		monthDesc.add(new CntCombo("MAY", "MAY"));
		monthDesc.add(new CntCombo("JUNE", "JUNE"));
		monthDesc.add(new CntCombo("JULY", "JULY"));
		monthDesc.add(new CntCombo("AUGUST", "AUGUST"));
		monthDesc.add(new CntCombo("SEPTEMBER", "SEPTEMBER"));
		monthDesc.add(new CntCombo("OCTOBER", "OCTOBER"));
		monthDesc.add(new CntCombo("NOVEMBER", "NOVEMBER"));
		monthDesc.add(new CntCombo("DECEMBER", "DECEMBER"));	
		
		yearDesc.add(new CntCombo("SY", "--Select--"));
		int year = Calendar.getInstance().get(Calendar.YEAR);
		// current year
		yearDesc.add(new CntCombo(Integer.toString(year), Integer.toString(year)));
		// previous years
		for(int i=10;i>0;i--)
		{
			int yearValue=year-i;
			yearDesc.add(new CntCombo(Integer.toString(yearValue), Integer.toString(yearValue)));
		}
		// future years
		for(int i=1;i<=10;i++)
		{
			int yearValue=year+i;
			yearDesc.add(new CntCombo(Integer.toString(yearValue), Integer.toString(yearValue)));
		}
		
		return null;
	}
	
		
	public ArrayList<CntCombo> getMonthDesc() {
		return monthDesc;
	}

	public void setMonthDesc(ArrayList<CntCombo> monthDesc) {
		this.monthDesc = monthDesc;
	}
	
	public ArrayList<CntCombo> getYearDesc() {
		return yearDesc;
	}

	public void setYearDesc(ArrayList<CntCombo> yearDesc) {
		this.yearDesc = yearDesc;
	}
	
	
}
