package controller.vessel.report.VS253VesselHandledAtSBIVIII;

import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.vessel.master.location.LocationEBean;
import model.vessel.report.VS253VesselHandledAtSBIVIII.IVS253SBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselHandledAtSBIVIIIAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "Vessel.Report.Bill and Payment.Vessel Handled At SB-I/VIII";

	IVS253SBeanGeneric objLocalRemote = null;
	
	public VesselHandledAtSBIVIIIAction()  // No Argument Constructor of The Class
	{
		super();
	
		/* Reason For change: To Add Berth LOV in Report Page.*/
		objLocalRemote = getSBean();
	}
	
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
	
	private IVS253SBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VS253SBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVS253SBeanGeneric) obj;
	}
	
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
	

}

