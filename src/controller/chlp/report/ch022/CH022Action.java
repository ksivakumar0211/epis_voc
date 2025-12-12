/*********************************************************************
*
* File  Name:				CH022Action.java 
* Date of Creation:		    08-DEC-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "Shore Data Sheet" Page's request 
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/
package controller.chlp.report.ch022;

import java.util.ArrayList;
import java.util.Calendar;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.employee.CHLPEmployeeEBean;

import model.chlp.report.ch022.ICH022SBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CH022Action extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	ICH022SBeanGeneric objLocalRemote = null;
		
	private static final String REPORT_PAGE_NAME = "Reports.CHD-Call Point Operation.Transactional.Piece Rate and Other Allowance Detail";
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
	
	public CH022Action()  // Default Constructor
	{
		super();		
		objLocalRemote = getSBean();
		populateDropDown();
	}

	public String populateDropDown() {
		
		monthDesc = new ArrayList<CntCombo>();
		yearDesc = new ArrayList<CntCombo>();
		
		monthDesc.add(new CntCombo("SM", "--Select--"));
		monthDesc.add(new CntCombo("January", "January"));
		monthDesc.add(new CntCombo("February", "February"));
		monthDesc.add(new CntCombo("March", "March"));
		monthDesc.add(new CntCombo("April", "April"));
		monthDesc.add(new CntCombo("May", "May"));
		monthDesc.add(new CntCombo("June", "June"));
		monthDesc.add(new CntCombo("July", "July"));
		monthDesc.add(new CntCombo("August", "August"));
		monthDesc.add(new CntCombo("September", "September"));
		monthDesc.add(new CntCombo("October", "October"));
		monthDesc.add(new CntCombo("November", "November"));
		monthDesc.add(new CntCombo("December", "December"));
		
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
	
		
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		08-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICH022SBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CH022SBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICH022SBeanGeneric) obj;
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

		
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		08-DEC-2012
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
	
	
	/*********************************************************************
	*
	* Method Name:			lookupEmployee
	* Date of Creation:		08-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Employee lookup table.
	*
	********************************************************************/
	
	public String lookupEmployee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateEmployeeLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CHLPEmployeeEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
}

