package controller.portOperation.reports.PO256;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PO256Action extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Port Operation.Reports.Yearly Occupancy Veranda";
	

	private ArrayList<CntCombo> monthDescFrm;
	private ArrayList<CntCombo> yearDescFrm;
	private ArrayList<CntCombo> monthDescTo;
	private ArrayList<CntCombo> yearDescTo;
	
	public ArrayList<CntCombo> getMonthDescFrm() {
		return monthDescFrm;
	}

	public void setMonthDescFrm(ArrayList<CntCombo> monthDescFrm) {
		this.monthDescFrm = monthDescFrm;
	}

	public ArrayList<CntCombo> getYearDescFrm() {
		return yearDescFrm;
	}

	public void setYearDescFrm(ArrayList<CntCombo> yearDescFrm) {
		this.yearDescFrm = yearDescFrm;
	}

	public ArrayList<CntCombo> getMonthDescTo() {
		return monthDescTo;
	}

	public void setMonthDescTo(ArrayList<CntCombo> monthDescTo) {
		this.monthDescTo = monthDescTo;
	}

	public ArrayList<CntCombo> getYearDescTo() {
		return yearDescTo;
	}

	public void setYearDescTo(ArrayList<CntCombo> yearDescTo) {
		this.yearDescTo = yearDescTo;
	}

	public PO256Action()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}

	public String populateDropDown() {
		monthDescFrm = new ArrayList<CntCombo>();
		yearDescFrm = new ArrayList<CntCombo>();
		monthDescTo = new ArrayList<CntCombo>();
		yearDescTo = new ArrayList<CntCombo>();
		
		setMonthYrDescription(monthDescFrm,yearDescFrm);
		setMonthYrDescription(monthDescTo,yearDescTo);
		
		
		return null;
	}
	
	public void setMonthYrDescription(ArrayList<CntCombo> monthDesc, ArrayList<CntCombo> yearDesc){
		
		monthDesc.add(new CntCombo("SM", "--Select--"));
		monthDesc.add(new CntCombo("01", "January"));
		monthDesc.add(new CntCombo("02", "February"));
		monthDesc.add(new CntCombo("03", "March"));
		monthDesc.add(new CntCombo("04", "April"));
		monthDesc.add(new CntCombo("05", "May"));
		monthDesc.add(new CntCombo("06", "June"));
		monthDesc.add(new CntCombo("07", "July"));
		monthDesc.add(new CntCombo("08", "August"));
		monthDesc.add(new CntCombo("09", "September"));
		monthDesc.add(new CntCombo("10", "October"));
		monthDesc.add(new CntCombo("11", "November"));
		monthDesc.add(new CntCombo("12", "December"));
		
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
		yearDesc.add(new CntCombo("2022", "2022"));
		yearDesc.add(new CntCombo("2023", "2023"));
		yearDesc.add(new CntCombo("2024", "2024"));
		yearDesc.add(new CntCombo("2025", "2025"));
	}
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-April-2013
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
