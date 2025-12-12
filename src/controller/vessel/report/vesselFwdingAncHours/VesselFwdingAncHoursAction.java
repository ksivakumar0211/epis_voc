package controller.vessel.report.vesselFwdingAncHours;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.report.finalBill.IFinalBillReportSBeanGeneric;
import model.view.EnorsementReportVwEBean;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselFwdingAncHoursAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "Vessel.Forwarding  of Anchorage Hours";
	IFinalBillReportSBeanGeneric objLocalRemote = null;
	public VesselFwdingAncHoursAction()  // No Argument Constructor of The Class
	{
		super();
        objLocalRemote = getSBean();
		
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IFinalBillReportSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("FinalBillReportSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IFinalBillReportSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		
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
	/*********************************************************************
	*
	* Method Name:			lookupVesselNo
	* Date of Creation:		22-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupVesselNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList<VesselInfoViewEBean> ret = (ArrayList<VesselInfoViewEBean>) objLocalRemote.lookupVesselNoFwdingAncHours(zoneID);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
}
