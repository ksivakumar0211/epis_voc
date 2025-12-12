package controller.vessel.report.vesselRelatedChargesBerth;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.vessel.master.location.LocationEBean;
import model.vessel.report.vs052.IVS052SBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselRelatedChargesBerthAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "Vessel.Report.Bill and Payment.Berthwise Vessels Handle";
	
	/* Achintya Start - 13082013 
	 * Reason For change: To Add Berth LOV in Report Page.*/
	IVS052SBeanGeneric objLocalRemote = null;
	/* Achintya End - 13082013 */
	
	public VesselRelatedChargesBerthAction()  // No Argument Constructor of The Class
	{
		super();
		/* Achintya Start - 13082013 
		 * Reason For change: To Add Berth LOV in Report Page.*/
		objLocalRemote = getSBean();
		/* Achintya End - 13082013 */
	}
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		19-NOV-2012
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
	
	/* Achintya Start - 13082013
	 * Type of change: Add Berth LOV in Corresponding LOV Page. */
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		13-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IPageSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVS052SBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VS052SBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVS052SBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupBerth
	* Date of Creation:		13-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Module lookup table.
	*
	********************************************************************/
	
	public String lookupBerth(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateBerthLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	/* Achintya End - 13082013 */
}
