package controller.chlp.report.ch017;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ProductivityOfPortAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "CHLP.Report.Productivity Of Port /Dock Labour Report";
	private ArrayList<CntCombo> yearDesc;
	private ArrayList<CntCombo> monthDesc;
	
	public ArrayList<CntCombo> getYearDesc() {
		return yearDesc;
	}

	public void setYearDesc(ArrayList<CntCombo> yearDesc) {
		this.yearDesc = yearDesc;
	}
	
	public ArrayList<CntCombo> getMonthDesc() {
		return monthDesc;
	}

	public void setMonthDesc(ArrayList<CntCombo> monthDesc) {
		this.monthDesc = monthDesc;
	}
	public ProductivityOfPortAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}
	
	public String populateDropDown() {
		yearDesc = new ArrayList<CntCombo>();
		monthDesc = new ArrayList<CntCombo>();
		
		monthDesc.add(new CntCombo("SM", "--Select--"));
		monthDesc.add(new CntCombo("JANUARY", "January"));
		monthDesc.add(new CntCombo("FEBRUARY", "February"));
		monthDesc.add(new CntCombo("MARCH", "March"));
		monthDesc.add(new CntCombo("APRIL", "April"));
		monthDesc.add(new CntCombo("MAY", "May"));
		monthDesc.add(new CntCombo("JUNE", "June"));
		monthDesc.add(new CntCombo("JULY", "July"));
		monthDesc.add(new CntCombo("AUGUST", "August"));
		monthDesc.add(new CntCombo("SEPTEMBER", "September"));
		monthDesc.add(new CntCombo("OCTOBER", "October"));
		monthDesc.add(new CntCombo("NOVEMBER", "November"));
		monthDesc.add(new CntCombo("DECEMBER", "December"));
		
		yearDesc.add(new CntCombo("SY", "--Select--"));
		yearDesc.add(new CntCombo("2000", "2000"));
		yearDesc.add(new CntCombo("2001", "2001"));
		yearDesc.add(new CntCombo("2002", "2002"));
		yearDesc.add(new CntCombo("2003", "2003"));
		yearDesc.add(new CntCombo("2004", "2004"));
		yearDesc.add(new CntCombo("2005", "2005"));
		yearDesc.add(new CntCombo("2006", "2006"));
		yearDesc.add(new CntCombo("2007", "2007"));
		yearDesc.add(new CntCombo("2008", "2008"));
		yearDesc.add(new CntCombo("2009", "2009"));
		yearDesc.add(new CntCombo("2010", "2010"));
		yearDesc.add(new CntCombo("2011", "2011"));
		yearDesc.add(new CntCombo("2012", "2012"));
		yearDesc.add(new CntCombo("2013", "2013"));
		yearDesc.add(new CntCombo("2014", "2014"));
		yearDesc.add(new CntCombo("2015", "2015"));
		yearDesc.add(new CntCombo("2016", "2016"));
		yearDesc.add(new CntCombo("2017", "2017"));
		yearDesc.add(new CntCombo("2018", "2018"));
		yearDesc.add(new CntCombo("2019", "2019"));
		yearDesc.add(new CntCombo("2020", "2020"));
		yearDesc.add(new CntCombo("2021", "2021"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		26-NOVEMBER-2012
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
