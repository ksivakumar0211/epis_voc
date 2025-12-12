package controller.vessel.report.berthPlanReport;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.vessel.report.berthPlanReport.IBerthPlanReportSBeanGeneric;
import model.vessel.transaction.actualBerthing.BerthProgrammeHdrEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class BerthPlanReportAction extends CommonActionHandler{
	
private static final long serialVersionUID = 1L;
	
		IBerthPlanReportSBeanGeneric objLocalRemote = null;

	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Vessel Movement.Berth Plan";
	
	public BerthPlanReportAction()  // No Argument Constructor of The Class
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
	
	private IBerthPlanReportSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BerthPlanReportSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBerthPlanReportSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		Date berthingDt=new Date();
		String berthingDt_s=ModelUtil.dateYYYYToString(berthingDt);
		request.setAttribute("berthingDt", berthingDt_s);
		
		String maxAmendmentNo=(String) objLocalRemote.maxAmendmentNo(berthingDt_s);
		request.setAttribute("maxAmend", maxAmendmentNo);
		
	//	request.setAttribute("maxAmend", "");
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupAmendmentNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupAmendmentNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAmendmentNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, BerthProgrammeHdrEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			maxAmendmentNo
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo detail according to vcn
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String maxAmendmentNo(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
		
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		
		String params=request.getParameter("dt");
		String maxAmendmentNo=(String) objLocalRemote.maxAmendmentNo(params);
		request.setAttribute("maxAmend", maxAmendmentNo);
		
		String data=maxAmendmentNo;
		ControllerUtil.setAjaxReturnData(request,response,data);
		return "ajaxReturn";
	
		
	
	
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