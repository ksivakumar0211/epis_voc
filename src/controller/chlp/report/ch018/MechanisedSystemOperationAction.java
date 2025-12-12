package controller.chlp.report.ch018;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class MechanisedSystemOperationAction extends CommonActionHandler
{
private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Reports.CHD-Call Point Operation.Transactional.CHD Payment Status";
	
	private ArrayList<CntCombo> categoryDesc;
	private ArrayList<CntCombo> paymentStatusDesc;
	private ArrayList<CntCombo> paymentTypeDesc;
	
	public MechanisedSystemOperationAction()  // No Argument Constructor of The Class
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
		categoryDesc.add(new CntCombo(null, "Both")); 
		
		paymentStatusDesc.add(new CntCombo("Pending","Pending")); 
		paymentStatusDesc.add(new CntCombo("Cleared", "Cleared"));
		paymentStatusDesc.add(new CntCombo(null, "Both"));
		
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
/*
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "CHLP.Report.Mechanised Sytem Operation Report";
	private ArrayList<CntCombo> yearDesc;
	private ArrayList<CntCombo> monthDesc;
	
	public ArrayList<CntCombo> getYearDesc() {
		return yearDesc;
	}

	public void setYearDesc(ArrayList<CntCombo> yearDesc) {
		this.yearDesc = yearDesc;
	}
	
	public ArrayList<CntCombo> getMonthDesc() {
		return monthDesc;
	}

	public void setMonthDesc(ArrayList<CntCombo> monthDesc) {
		this.monthDesc = monthDesc;
	}

	public MechanisedSystemOperationAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}
	
	public String populateDropDown() {
		yearDesc = new ArrayList<CntCombo>();
		monthDesc = new ArrayList<CntCombo>();
		
		monthDesc.add(new CntCombo("SM", "--Select--"));
		monthDesc.add(new CntCombo("JANUARY", "January"));
		monthDesc.add(new CntCombo("FEBRUARY", "February"));
		monthDesc.add(new CntCombo("MARCH", "March"));
		monthDesc.add(new CntCombo("APRIL", "April"));
		monthDesc.add(new CntCombo("MAY", "May"));
		monthDesc.add(new CntCombo("JUNE", "June"));
		monthDesc.add(new CntCombo("JULY", "July"));
		monthDesc.add(new CntCombo("AUGUST", "August"));
		monthDesc.add(new CntCombo("SEPTEMBER", "September"));
		monthDesc.add(new CntCombo("OCTOBER", "October"));
		monthDesc.add(new CntCombo("NOVEMBER", "November"));
		monthDesc.add(new CntCombo("DECEMBER", "December"));
		
		yearDesc.add(new CntCombo("SY", "--Select--"));
		yearDesc.add(new CntCombo("2000", "2000"));
		yearDesc.add(new CntCombo("2001", "2001"));
		yearDesc.add(new CntCombo("2002", "2002"));
		yearDesc.add(new CntCombo("2003", "2003"));
		yearDesc.add(new CntCombo("2004", "2004"));
		yearDesc.add(new CntCombo("2005", "2005"));
		yearDesc.add(new CntCombo("2006", "2006"));
		yearDesc.add(new CntCombo("2007", "2007"));
		yearDesc.add(new CntCombo("2008", "2008"));
		yearDesc.add(new CntCombo("2009", "2009"));
		yearDesc.add(new CntCombo("2010", "2010"));
		yearDesc.add(new CntCombo("2011", "2011"));
		yearDesc.add(new CntCombo("2012", "2012"));
		yearDesc.add(new CntCombo("2013", "2013"));
		yearDesc.add(new CntCombo("2014", "2014"));
		yearDesc.add(new CntCombo("2015", "2015"));
		yearDesc.add(new CntCombo("2016", "2016"));
		yearDesc.add(new CntCombo("2017", "2017"));
		yearDesc.add(new CntCombo("2018", "2018"));
		yearDesc.add(new CntCombo("2019", "2019"));
		yearDesc.add(new CntCombo("2020", "2020"));
		yearDesc.add(new CntCombo("2021", "2021"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		20-NOVEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
/*	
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
*/	
		
