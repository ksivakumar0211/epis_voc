package controller.portOperation.reports.po026;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.report.PO026.IPortReportChartSBeanGeneric;
import model.portOperation.report.PO026.PortReportChartEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PO026Action  extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Port Operation.Reports.Chart";
	
	IPortReportChartSBeanGeneric objLocalRemote = null;
	

	public PO026Action()  // No Argument Constructor of The Class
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
	* Method Name:			report
	* Date of Creation:		26-December-2012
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
	* Method Name:			getSBean
	* Date of Creation:		27-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private IPortReportChartSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PortReportChartSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPortReportChartSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupChart
	* Date of Creation:		27-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	public String lookupChart(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateChartLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PortReportChartEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}


}
