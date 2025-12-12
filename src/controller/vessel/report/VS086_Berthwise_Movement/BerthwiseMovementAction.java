/*********************************************************************
*
* File  Name:				BerthwiseMovementAction.java 
* Date of Creation:		    07-MAY-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "Berthwise Movement" Page's request 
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
package controller.vessel.report.VS086_Berthwise_Movement;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class BerthwiseMovementAction extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> BerthTypeDesc;
	
	public ArrayList<CntCombo> getBerthTypeDesc() {
		return BerthTypeDesc;
	}

	private static final String REPORT_PAGE_NAME = "Vessel.Vessel Movement.Berthwise Movement Details";
	
	public BerthwiseMovementAction()  // Default Constructor
	{
		super();		
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		07-MAY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {		
		BerthTypeDesc = new ArrayList<CntCombo>();
		
	
		BerthTypeDesc.add(new CntCombo("Normal", "Normal"));
		BerthTypeDesc.add(new CntCombo("Priority", "Priority"));
		BerthTypeDesc.add(new CntCombo("Ousting Priority", "Ousting Priority"));
				
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		07-MAY-2013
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
	* Date of Creation:		07-MAY-2013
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
	* Date of Creation:		07-MAY-2013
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

	public ArrayList<CntCombo> getMovementTypeDesc() {
		return BerthTypeDesc;
	}

	public void setBerthTypeDesc(ArrayList<CntCombo> BerthTypeDesc) {
		this.BerthTypeDesc = BerthTypeDesc;
	}

}






	
	