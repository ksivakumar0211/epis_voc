package controller.vessel.report.AssessmentDetailAfterVesselBerthing;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class AssessmentDetailAfterVesselBerthingRptAction extends CommonActionHandler{
private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Vessel.Reports.Agent wise Assessment -collected after berthing";
	private ArrayList<CntCombo>vesselAgentWiselist,collectedNotCollectedList;
	
	public ArrayList<CntCombo> getVesselAgentWiselist() {
		return vesselAgentWiselist;
	}

	public void setVesselAgentWiselist(ArrayList<CntCombo> vesselAgentWiselist) {
		this.vesselAgentWiselist = vesselAgentWiselist;
	}

	public ArrayList<CntCombo> getCollectedNotCollectedList() {
		return collectedNotCollectedList;
	}

	public void setCollectedNotCollectedList(
			ArrayList<CntCombo> collectedNotCollectedList) {
		this.collectedNotCollectedList = collectedNotCollectedList;
	}

	public AssessmentDetailAfterVesselBerthingRptAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown(); 
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		
	
		
		vesselAgentWiselist = new ArrayList<CntCombo>();
		vesselAgentWiselist.add(new CntCombo("A", "Agent"));
		vesselAgentWiselist.add(new CntCombo("V", "Vessel"));
		
		collectedNotCollectedList = new ArrayList<CntCombo>();
		collectedNotCollectedList.add(new CntCombo("Y", "Collected"));
		collectedNotCollectedList.add(new CntCombo("N", "Not Collected"));
		collectedNotCollectedList.add(new CntCombo("A", "All"));
		
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-SEPTEMBER-2012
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

