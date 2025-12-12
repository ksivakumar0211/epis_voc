package controller.chlp.report.CH046_Payment_Pending_Status;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PaymentPendingStatusCHDRptAction  extends CommonActionHandler {

private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "CHD-Call Point Operation.Reports.Payment Pending Status (CHD)";
	
	public PaymentPendingStatusCHDRptAction()  // No Argument Constructor of The Class
	{
		super();
		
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
}
