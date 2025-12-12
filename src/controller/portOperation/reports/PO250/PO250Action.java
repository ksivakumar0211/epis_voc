package controller.portOperation.reports.PO250;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.report.rentalAllotmentwiseRentPaymentRpt.IRentalAllotmentwiseRentPaymentSBeanGeneric;
import model.portOperation.report.rentalAllotmentwiseRentPaymentRpt.LocationPojo;
import model.portOperation.report.rentalAllotmentwiseRentPaymentRpt.RentalAllotmentwiseRentPaymentEBean;
import model.vessel.report.incomeCodeWiseTransactionDetail.GLCodeDescHolderPojo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PO250Action extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Port Operation.Reports.Allotment Wise Rent Payment";
	

	IRentalAllotmentwiseRentPaymentSBeanGeneric objLocalRemote = null;
	
	
	public PO250Action()  // No Argument Constructor of The Class
	{
		super();
		objLocalRemote = getSBean();
	}
	
	private IRentalAllotmentwiseRentPaymentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RentalAllotmentwiseRentPaymentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRentalAllotmentwiseRentPaymentSBeanGeneric) obj;
	}
	
	public String lookupAllotmentNoForGroundRent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupAllotmentNoForGroundRent(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, RentalAllotmentwiseRentPaymentEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-April-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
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
	* Method Name:			lookupGLCode
	* Date of Creation:		09-SEP-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the GL Code lookup table.
	*
	********************************************************************/
	
	public String populateLocationLookup(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {		
		//String s = ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID();
		
		//System.out.println(s);
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationPojo.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

}
