package controller.portOperation.reports.demandNoteInsideGreenGate;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.report.demandNoteInsideGreenGate.IDemandNoteInsideGreenGateReportSBeanGeneric;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class DemandNoteInsideGreenGateReportAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "Cargo Operation.Reports.Demand Note Inside Green Gate";
	
	
	IDemandNoteInsideGreenGateReportSBeanGeneric objLocalRemote = null;
	
	public DemandNoteInsideGreenGateReportAction()  // No Argument Constructor of The Class
	{
		super();
		objLocalRemote = getSBean();
	}
	
	
	private IDemandNoteInsideGreenGateReportSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DemandNoteInsideGreenGateReportSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDemandNoteInsideGreenGateReportSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		10-JUN-2013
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
	
	public String lookupID(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupID(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LicenseRentDemandNoteGenerationEBean.class.getName());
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
