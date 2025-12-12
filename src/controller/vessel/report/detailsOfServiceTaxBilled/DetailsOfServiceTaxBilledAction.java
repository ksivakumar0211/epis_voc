/*********************************************************************
*
* File  Name:				DetailsOfServiceTaxBilledAction.java 
* Date of Creation:		    11-SEP-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Details Of Service Tax Billed Page's request 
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

package controller.vessel.report.detailsOfServiceTaxBilled;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class DetailsOfServiceTaxBilledAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> servTaxDesc;
	
	private static final String REPORT_PAGE_NAME = "Vessel.Reports.Details of Service Tax";
	
	public DetailsOfServiceTaxBilledAction()  // Default Constructor
	{
		super();		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		30-APR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {		
		
		servTaxDesc = new ArrayList<CntCombo>();
		
		servTaxDesc.add(new CntCombo("Billed", "reports\\vessel\\detailsOfServiceTaxBilled\\VS_004DetailsOfServiceTaxBilled.rptdesign"));
		servTaxDesc.add(new CntCombo("Refunded","reports\\vessel\\VS035\\RPT_VS035.rptdesign"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-SEP-2012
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
	* Method Name:			execute
	* Date of Creation:		11-SEP-2012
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
	* Date of Creation:		11-SEP-2012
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

	public ArrayList<CntCombo> getServTaxDesc() {
		return servTaxDesc;
	}

	public void setServTaxDesc(ArrayList<CntCombo> servTaxDesc) {
		this.servTaxDesc = servTaxDesc;
	}
}// End of Action Class.
