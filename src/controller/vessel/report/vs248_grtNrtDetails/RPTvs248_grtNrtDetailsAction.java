package controller.vessel.report.vs248_grtNrtDetails;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class RPTvs248_grtNrtDetailsAction  extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> vslTrfDesc;
	
	private static final String REPORT_PAGE_NAME = "Vessel.Reports.List of Vessels";
	
	public RPTvs248_grtNrtDetailsAction()  // Default Constructor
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
		vslTrfDesc = new ArrayList<CntCombo>();
		
		vslTrfDesc.add(new CntCombo("GRT", "GRT"));
		vslTrfDesc.add(new CntCombo("DWT", "DWT"));
		vslTrfDesc.add(new CntCombo("NRT", "NRT"));
	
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
	public ArrayList<CntCombo> getVslTrfDesc() {
		return vslTrfDesc;
	}
	public void setVslTrfDesc(ArrayList<CntCombo> vslTrfDesc) {
		this.vslTrfDesc = vslTrfDesc;
	}
	
}