/*********************************************************************
*
* File  Name:				ListOFVesselsAction.java 
* Date of Creation:		    30-APR-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "List of Vessels" Page's request 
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
package controller.vessel.report.VS085_LIST_OF_VESSELS;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ListOFVesselsAction extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> MovementTypeDesc;
	
	private static final String REPORT_PAGE_NAME = "Vessel.Vessel Movement.Movementwise Vessel Details";
	
	public ListOFVesselsAction()  // Default Constructor
	{
		super();		
		populateDropDown();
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
		MovementTypeDesc = new ArrayList<CntCombo>();
		
		MovementTypeDesc.add(new CntCombo("AN", "Anchored"));
		MovementTypeDesc.add(new CntCombo("BR", "Berthed"));
		MovementTypeDesc.add(new CntCombo("SH", "Shifted"));
		MovementTypeDesc.add(new CntCombo("VC", "Vacated"));
		MovementTypeDesc.add(new CntCombo("SA", "Sailed"));
		
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		30-APR-2013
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
	* Date of Creation:		24-FEB-2012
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
	* Date of Creation:		30-APR-2013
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
		return MovementTypeDesc;
	}

	public void setMovementTypeDesc(ArrayList<CntCombo> MovementTypeDesc) {
		this.MovementTypeDesc = MovementTypeDesc;
	}

}






	
	