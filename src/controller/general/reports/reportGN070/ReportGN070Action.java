/*********************************************************************
*
* File  Name:				ReportGN070Action.java 
* Date of Creation:		    12-DEC-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "Penalty Report" Report Page's request 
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

package controller.general.reports.reportGN070;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.general.report.gn070.IGN070SBeanGeneric;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ReportGN070Action extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final String REPORT_PAGE_NAME = "Reports.General.Statistical.Penalty Report";
	
	private ArrayList<CntCombo> categoryDesc,paymentTypeDesc;
	IGN070SBeanGeneric objLocalRemote = null;
	
	public ReportGN070Action()  // Default Constructor
	{
		super();
		populateDropDown();	
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		12-DEC-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
			
		categoryDesc = new ArrayList<CntCombo>();
		paymentTypeDesc = new ArrayList<CntCombo>();
		
		
		categoryDesc.add(new CntCombo("DEBIT", "Debit"));		
		categoryDesc.add(new CntCombo("CREDIT", "Credit"));
		categoryDesc.add(new CntCombo("All", "All"));
		
		paymentTypeDesc.add(new CntCombo("EDI", "EDI"));		
		paymentTypeDesc.add(new CntCombo("PCS", "PCS"));
		paymentTypeDesc.add(new CntCombo("All", "All"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		12-DEC-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IGN070SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IGN070SBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GN070SBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGN070SBeanGeneric) obj;
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		12-DEC-2013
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
	* Date of Creation:		12-DEC-2013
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

	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		12-DEC-2013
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
	* Method Name:			lookupAgent
	* Date of Creation:		12-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateAgentLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		12-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupBank(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateBankLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CounterPaymentEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	public ArrayList<CntCombo> getCategoryDesc() {
		return categoryDesc;
	}

	public void setCategoryDesc(ArrayList<CntCombo> categoryDesc) {
		this.categoryDesc = categoryDesc;
	}

	public ArrayList<CntCombo> getPaymentTypeDesc() {
		return paymentTypeDesc;
	}

	public void setPaymentTypeDesc(ArrayList<CntCombo> paymentTypeDesc) {
		this.paymentTypeDesc = paymentTypeDesc;
	}
}//End of ReportGN070Action Class.
