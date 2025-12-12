package controller.portOperation.reports.PO435;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.report.rentalAllotmentwiseRentPaymentRpt.IRentalAllotmentwiseRentPaymentSBeanGeneric;
import model.portOperation.report.rentalAllotmentwiseRentPaymentRpt.RentalAllotmentwiseRentPaymentEBean;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PO435Action extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Port Operation.Reports.Allotment Wise Rent Payment (Marshaling Yard)";

	IRentalAllotmentwiseRentPaymentSBeanGeneric objLocalRemote = null;
	
	public PO435Action()  // No Argument Constructor of The Class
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

	public String lookupAllotmentNoForMarshaling(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupAllotmentNoForMarshaling(null);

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

}
