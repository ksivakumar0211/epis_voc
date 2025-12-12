package controller.portOperation.reports.PO062C;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class RemittanceSlipAbstractReportAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Reports.Cargo Operation.Gate Movements.Remittance Slip Abstract";
	
	private ArrayList<CntCombo> P_LOCATION_DESC;

	public ArrayList<CntCombo> getP_LOCATION_DESC() {
		return P_LOCATION_DESC;
	}

	public void setP_LOCATION_DESC(ArrayList<CntCombo> p_LOCATION_DESC) {
		P_LOCATION_DESC = p_LOCATION_DESC;
	}
	
	public RemittanceSlipAbstractReportAction()  // Default Constructor
	{
		super();	
		populateDropDown();
	}
	
	public String populateDropDown() {
		
		P_LOCATION_DESC = new ArrayList<CntCombo>();
		
		P_LOCATION_DESC.add(new CntCombo("Check Post", "CHECKPOST PASS SECTION"));
		P_LOCATION_DESC.add(new CntCombo("Green gate", "GREEN GATEPASS SECTION"));
		P_LOCATION_DESC.add(new CntCombo("Container", "CONTAINER PASS SECTION"));
		P_LOCATION_DESC.add(new CntCombo("Visitor", "VISITOR PASS SECTION"));
		//P_LOCATION_DESC.add(new CntCombo("Others", "Others"));
		
		return null;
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
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}
	
	
	
	

}
