package controller.vessel.report.vslTtfGrtDwtNrt;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VslTtfGrtDwtNrtReportAction extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> vslTrfDesc;
	
	/* Achintya Start - 09072013 
	 * Type of Change: Add Zone Drop Down in Corresponding Report Page. */
	private ArrayList<CntCombo> zoneDesc;
	/* Achintya End - 09072013 */
	
	private static final String REPORT_PAGE_NAME = "Vessel.Vessel Performance.Vessel Traffic by GRT/DWT/NRT size";
	
	public VslTtfGrtDwtNrtReportAction()  // Default Constructor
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
		
		/* Achintya Start - 09072013 
		 * Type of Change: Add Zone Drop Down in Corresponding Report Page. */
		
		zoneDesc = new ArrayList<CntCombo>();
		
		zoneDesc.add(new CntCombo("ZONE/1", "Zone A"));		
		zoneDesc.add(new CntCombo("ZONE/2", "Zone B"));
		/* Achintya End - 09072013 */
		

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
	public ArrayList<CntCombo> getZoneDesc() {
		return zoneDesc;
	}
	public void setZoneDesc(ArrayList<CntCombo> zoneDesc) {
		this.zoneDesc = zoneDesc;
	}



}


