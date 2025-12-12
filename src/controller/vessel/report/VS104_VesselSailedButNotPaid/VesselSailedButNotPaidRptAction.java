package controller.vessel.report.VS104_VesselSailedButNotPaid;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselSailedButNotPaidRptAction  extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	
	/* Achintya Start - 30082013 
	 * Type of Change: Block the following Page name and re-write it as per Menu 
	 * Reason for Change: To sync with Menu... */
	
//	private static final String REPORT_PAGE_NAME = "Vessel.Report.Vessel Sailed but not Paid";
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Bill and Payment.Vessel Sailed but not Paid";
	
	/* Achintya End - 30082013 */
	private ArrayList<CntCombo>vesselAgentWiselist;
	
	public ArrayList<CntCombo> getVesselAgentWiselist() {
		return vesselAgentWiselist;
	}

	public void setVesselAgentWiselist(ArrayList<CntCombo> vesselAgentWiselist) {
		this.vesselAgentWiselist = vesselAgentWiselist;
	}

	public VesselSailedButNotPaidRptAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown(); 
	}

	/*********************************************************************
		*
		* Method Name:			populateDropDown
		* Date of Creation:		03-MAY-2013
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
						
			return null;
		}
		/*********************************************************************
		*
		* Method Name:			report
		* Date of Creation:		03-MAY-2013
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
