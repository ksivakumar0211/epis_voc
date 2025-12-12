package controller.portOperation.reports.po102_GateOutReg;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class GateOutRegAction extends CommonActionHandler{
	
private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Port Operation.Reports.Gate Out Register";
	
	private ArrayList<CntCombo> shiftDesc;
	private ArrayList<CntCombo> locDesc;
	
	public GateOutRegAction()  // No Argument Constructor of The Class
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
		shiftDesc = new ArrayList<CntCombo>();
		locDesc = new ArrayList<CntCombo>();
				
		shiftDesc.add(new CntCombo("1", "I"));
		shiftDesc.add(new CntCombo("2", "II")); 
		shiftDesc.add(new CntCombo("3", "III")); 
		
		locDesc.add(new CntCombo("G1","Green Gate")); 
		locDesc.add(new CntCombo("G2", "Red Gate"));
		locDesc.add(new CntCombo("G3", "Blue Gate"));
		locDesc.add(new CntCombo("G4", "Yellow gate"));

		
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


	public ArrayList<CntCombo> getShiftDesc() {
		return shiftDesc;
	}


	public void setShiftDesc(ArrayList<CntCombo> shiftDesc) {
		this.shiftDesc = shiftDesc;
	}


	public ArrayList<CntCombo> getLocDesc() {
		return locDesc;
	}


	public void setLocDesc(ArrayList<CntCombo> locDesc) {
		this.locDesc = locDesc;
	}
	
	










}

