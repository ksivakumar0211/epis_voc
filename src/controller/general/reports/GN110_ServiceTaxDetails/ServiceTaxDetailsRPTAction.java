package controller.general.reports.GN110_ServiceTaxDetails;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ServiceTaxDetailsRPTAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "General.Reports.Service Tax Details";
	
	private ArrayList<CntCombo> categoryDesc;
	private ArrayList<CntCombo> paymentStatusDesc;
	private ArrayList<CntCombo> paymentTypeDesc;
	private ArrayList<CntCombo> serviceDesc;
	
	public ServiceTaxDetailsRPTAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}
	
	
	
	
	public String populateDropDown() 
	{	
		categoryDesc = new ArrayList<CntCombo>();
		paymentStatusDesc = new ArrayList<CntCombo>();
		paymentTypeDesc = new ArrayList<CntCombo>();
		serviceDesc = new ArrayList<CntCombo>();	
		
		categoryDesc.add(new CntCombo("DEBIT", "Debit"));
		categoryDesc.add(new CntCombo("CREDIT", "Credit")); 
		categoryDesc.add(new CntCombo(null, "Both")); 
		
		paymentStatusDesc.add(new CntCombo("Pending","Pending")); 
		paymentStatusDesc.add(new CntCombo("Cleared", "Cleared"));
		paymentStatusDesc.add(new CntCombo(null, "Both"));
		
		paymentTypeDesc.add(new CntCombo(null,"All"));
		paymentTypeDesc.add(new CntCombo("EDI","EDI")); 
		paymentTypeDesc.add(new CntCombo("PCS","PCS"));
		
		
		
		serviceDesc.add(new CntCombo("%Marine%","Marine")); 
		serviceDesc.add(new CntCombo("%Traffic%","Traffic"));
		serviceDesc.add(new CntCombo("%Rental%","Rental"));
		serviceDesc.add(new CntCombo("%CHD%","CHD"));
		serviceDesc.add(new CntCombo("%%","All"));
		
		
		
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

	public ArrayList<CntCombo> getCategoryDesc() {
		return categoryDesc;
	}

	public void setCategoryDesc(ArrayList<CntCombo> categoryDesc) {
		this.categoryDesc = categoryDesc;
	}

	public ArrayList<CntCombo> getPaymentStatusDesc() {
		return paymentStatusDesc;
	}

	public void setPaymentStatusDesc(ArrayList<CntCombo> paymentStatusDesc) {
		this.paymentStatusDesc = paymentStatusDesc;
	}

	public ArrayList<CntCombo> getPaymentTypeDesc() {
		return paymentTypeDesc;
	}

	public void setPaymentTypeDesc(ArrayList<CntCombo> paymentTypeDesc) {
		this.paymentTypeDesc = paymentTypeDesc;
	}

	public ArrayList<CntCombo> getServiceDesc() {
		return serviceDesc;
	}

	public void setServiceDesc(ArrayList<CntCombo> serviceDesc) {
		this.serviceDesc = serviceDesc;
	}		
}

