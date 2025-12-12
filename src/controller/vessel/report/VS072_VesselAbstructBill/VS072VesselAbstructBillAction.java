package controller.vessel.report.VS072_VesselAbstructBill;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.vessel.report.vs047.IPerformanceInformationStatementSBeanGeneric;
import model.vessel.report.vs072VesselwiseAbstructBill.IVS072VesselAbstructBillSBeanGeneric;
import model.vessel.report.vs072VesselwiseAbstructBill.VesselAbstructBillDummyEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VS072VesselAbstructBillAction  extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Vessel.Reports.Vesselwise Bill Abstract";
	IVS072VesselAbstructBillSBeanGeneric objLocalRemote = null;
	
	public VS072VesselAbstructBillAction()  // No Argument Constructor of The Class
	{		
		super();	
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	
	public String populateDropDown() {
				
		return null;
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
	
	private IVS072VesselAbstructBillSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VS072VesselAbstructBillSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVS072VesselAbstructBillSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		21-SEPTEMBER-2012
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
	* Date of Creation:		19-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupVesselNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupVesselNo(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, VesselAbstructBillDummyEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}


}
