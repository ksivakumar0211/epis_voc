/*********************************************************************
*
* File  Name:				TugUtilizationReportRptAction.java 
* Date of Creation:		    23-MAY-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "Tugwise Utilization Report" Page's request 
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
package controller.vessel.report.VS097_Tug_Utilization_Report;

import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class TugUtilizationReportRptAction extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> TugDateWiseDesc;
	
	private static final String REPORT_PAGE_NAME = "Vessel.Tug Utilization Report";
	
	public TugUtilizationReportRptAction()  // Default Constructor
	{
		super();		
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		23-MAY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {		
		TugDateWiseDesc = new ArrayList<CntCombo>();
		
		TugDateWiseDesc.add(new CntCombo("Datewise", "Datewise"));
		TugDateWiseDesc.add(new CntCombo("Tugwise", "Tugwise"));
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		23-MAY-2013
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
	* Date of Creation:		23-MAY-2012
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
	* Date of Creation:		23-MAY-2013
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

	public ArrayList<CntCombo> getTugDateWiseDesc() {
		return TugDateWiseDesc;
	}

	public void setTugDateWiseDesc(ArrayList<CntCombo> TugDateWiseDesc) {
		this.TugDateWiseDesc = TugDateWiseDesc;
	}

}

	
	