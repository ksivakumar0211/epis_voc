package controller.vessel.report.VS113_BerthWiseVesselRelatedCharges;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.vessel.report.VS113_BerthWiseVesselRelatedCharges.IBerthWiseVesselRelatedChargesReportSBeanGeneric;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class BerthWiseVesselRelatedChargesReportAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "Vessel.Report.Berth Wise Vessel Related Charges";
	IBerthWiseVesselRelatedChargesReportSBeanGeneric objLocalRemote = null;
	public BerthWiseVesselRelatedChargesReportAction() // No Argument Constructor of The Class
	{
		super();
		objLocalRemote = getSBean();
		
	}
		
		/*********************************************************************
		*
		* Method Name:			getSBean
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		N/A
		* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
		* Purpose:				To get the instance of the session bean
		*
		********************************************************************/
		
		private IBerthWiseVesselRelatedChargesReportSBeanGeneric getSBean() {
			Object obj = null;
			try {
				obj = ControllerUtil.getGenericSessionBean("BerthWiseVesselRelatedChargesReportSBean");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return (IBerthWiseVesselRelatedChargesReportSBeanGeneric) obj;
		}
	

	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		10-DEC-2012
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
	* Method Name:			lookupBerth
	* Date of Creation:		22-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupBerth(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		ArrayList<Object> ret = (ArrayList<Object>) objLocalRemote.lookupBerth(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, VesselEndorsementDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
}
