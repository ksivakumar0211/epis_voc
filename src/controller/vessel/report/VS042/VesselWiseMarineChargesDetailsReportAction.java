package controller.vessel.report.VS042;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.vessel.common.VesselInfoViewEBean;
import model.vessel.report.vs042.IVS042VesselwiseMarineBillCharges;
import model.vessel.report.vs047.IPerformanceInformationStatementSBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselWiseMarineChargesDetailsReportAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "Vessel.Report.Vessel Wise Marine Charges Details Report";
	
	IVS042VesselwiseMarineBillCharges objLocalRemote = null;
	
	public VesselWiseMarineChargesDetailsReportAction()  // No Argument Constructor of The Class
	{
		super();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		19-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVS042VesselwiseMarineBillCharges getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VS042VesselwiseMarineBillChargesSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVS042VesselwiseMarineBillCharges) obj;
	}

	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		06-DEC-2012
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
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		19-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
			
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupAgent(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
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
