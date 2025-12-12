package controller.portOperation.reports.po010;

import java.util.ArrayList;
import java.util.Calendar;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class SummeryOfTrafficPerformanceAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Port Operation.Transactional.Summery Of Traffic Performance";
	private ArrayList<CntCombo> monthDesc;
	private ArrayList<CntCombo> yearDesc;
	public SummeryOfTrafficPerformanceAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}
	
	public String populateDropDown() {
		yearDesc = new ArrayList<CntCombo>();
		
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
		
		
		monthDesc = new ArrayList<CntCombo>();
		
		monthDesc.add(new CntCombo("", "--Select--"));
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


