package controller.vessel.report.VS242_PilotageIncentive;

import java.util.ArrayList;
import java.util.Calendar;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VS242PilotageIncentiveAction  extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	
	/* Achintya Start - 28082013 
	 * Type of Change: Block the following code and re-write it.
	 * Reason for Change: Page Name Corrected as per Menu. */
//	private static final String REPORT_PAGE_NAME = "Vessel.Reports.Pilotage Incentive (Contractual Pilot)";
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Bill and Payment.Pilotage Incentive (Contractual Pilot)";
	/* Achintya End - 28082013 */
	
	private ArrayList<CntCombo> monthDesc;
	private ArrayList<CntCombo> yearDesc;
	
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

	public VS242PilotageIncentiveAction()  // No Argument Constructor of The Class
	{		
		super();	
		populateDropDown();
	}
	
	
	public String populateDropDown() {
		monthDesc = new ArrayList<CntCombo>();
		yearDesc = new ArrayList<CntCombo>();
		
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
		
		/* Achintya Start - 2882013 
		 * Type of Change: Block the following Hard Code and make it dynamic (i.e. upto Current Year)
		 * Reason for Change: Remove Wrong Hard Code */		
				
//		yearDesc.add(new CntCombo("2000", "2000"));
//		yearDesc.add(new CntCombo("2001", "2001"));
//		yearDesc.add(new CntCombo("2002", "2002"));
//		yearDesc.add(new CntCombo("2003", "2003"));
//		yearDesc.add(new CntCombo("2004", "2004"));
//		yearDesc.add(new CntCombo("2005", "2005"));
//		yearDesc.add(new CntCombo("2006", "2006"));
//		yearDesc.add(new CntCombo("2007", "2007"));
//		yearDesc.add(new CntCombo("2008", "2008"));
//		yearDesc.add(new CntCombo("2009", "2009"));
//		yearDesc.add(new CntCombo("2010", "2010"));
//		yearDesc.add(new CntCombo("2011", "2011"));
//		yearDesc.add(new CntCombo("2012", "2012"));
//		yearDesc.add(new CntCombo("2013", "2013"));
//		yearDesc.add(new CntCombo("2014", "2014"));
//		yearDesc.add(new CntCombo("2015", "2015"));
//		yearDesc.add(new CntCombo("2016", "2016"));
//		yearDesc.add(new CntCombo("2017", "2017"));
//		yearDesc.add(new CntCombo("2018", "2018"));
//		yearDesc.add(new CntCombo("2019", "2019"));
//		yearDesc.add(new CntCombo("2020", "2020"));
//		yearDesc.add(new CntCombo("2021", "2021"));
//		yearDesc.add(new CntCombo("2012", "2022"));
//		yearDesc.add(new CntCombo("2013", "2023"));
//		yearDesc.add(new CntCombo("2014", "2024"));
//		yearDesc.add(new CntCombo("2015", "2025"));
//		yearDesc.add(new CntCombo("2016", "2026"));
//		yearDesc.add(new CntCombo("2017", "2027"));
//		yearDesc.add(new CntCombo("2018", "2028"));
//		yearDesc.add(new CntCombo("2019", "2029"));
//		yearDesc.add(new CntCombo("2020", "2030"));
		
		for (int ctr = 2002; ctr <= Calendar.getInstance().get(Calendar.YEAR); ctr++)
			yearDesc.add(new CntCombo(Integer.toString(ctr), Integer.toString(ctr)));
		
		/* Achintya End - 2882013 */
		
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



}
