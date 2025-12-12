package controller.portOperation.reports.dailyCollectionReport;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class DailyCollectionReportAction  extends CommonActionHandler{
private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Cargo Operation.Reports.Daily Collection Report";
	
	private ArrayList<CntCombo> categoryDesc;
	private ArrayList<CntCombo> paymentStatusDesc;
	private ArrayList<CntCombo> paymentTypeDesc;
	
	public DailyCollectionReportAction()  // No Argument Constructor of The Class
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
				
		categoryDesc.add(new CntCombo("DEBIT", "Debit"));
		categoryDesc.add(new CntCombo("CREDIT", "Credit")); 
		categoryDesc.add(new CntCombo("BOTH", "Both")); 
		
		paymentStatusDesc.add(new CntCombo("Pending","Pending")); 
		paymentStatusDesc.add(new CntCombo("Cleared", "Cleared"));
		paymentStatusDesc.add(new CntCombo("Both", "Both"));
		
		/*paymentTypeDesc.add(new CntCombo("Refund","Refund")); 
		paymentTypeDesc.add(new CntCombo("Assessment", "Assessment"));*/
		paymentTypeDesc.add(new CntCombo(null,"All"));
		paymentTypeDesc.add(new CntCombo("EDI","EDI")); 
		paymentTypeDesc.add(new CntCombo("PCS","PCS"));
		
		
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

}
