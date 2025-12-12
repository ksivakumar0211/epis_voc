package controller.general.reports.GN080_CFSpendingDetails;

import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CFSpendingDetailsRPTAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> mrneTrfcDesc;
	
	private static final String REPORT_PAGE_NAME = "General.Reports.CFS Pending Details";
	
	public CFSpendingDetailsRPTAction()  // Default Constructor
	{
		super();		
		populateDropDown();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-NOV-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {		
		mrneTrfcDesc = new ArrayList<CntCombo>();
		
		mrneTrfcDesc.add(new CntCombo("Marine", "Marine"));
		mrneTrfcDesc.add(new CntCombo("Traffic", "Traffic"));
		mrneTrfcDesc.add(new CntCombo("Both", "Both"));
	
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		21-NOV-2013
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
	* Date of Creation:		21-NOV-2013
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
	* Date of Creation:		21-NOVAPR-2013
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
	public ArrayList<CntCombo> getMrneTrfcDesc() {
		return mrneTrfcDesc;
	}
	public void setMrneTrfcDesc(ArrayList<CntCombo> mrneTrfcDesc) {
		this.mrneTrfcDesc = mrneTrfcDesc;
	}
	
}
	
	
	
