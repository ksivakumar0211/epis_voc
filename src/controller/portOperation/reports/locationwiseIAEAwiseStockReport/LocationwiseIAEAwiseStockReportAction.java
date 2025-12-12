package controller.portOperation.reports.locationwiseIAEAwiseStockReport;


import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.report.locationwiseIAEAwiseStockReport.ILocationwiseIAEAwiseStockReportSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class LocationwiseIAEAwiseStockReportAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Port Operation.Reports.Locationwise IAEAwise Stock Report";
	
	private ArrayList<CntCombo> shiftDesc;
	
	ILocationwiseIAEAwiseStockReportSBeanGeneric objLocalRemote = null;
	
	public LocationwiseIAEAwiseStockReportAction()  // No Argument Constructor of The Class
	{
		super();
		objLocalRemote = getSBean();
		populateDropDown();
	}
	
	
	public String populateDropDown() 
	{	
		shiftDesc = new ArrayList<CntCombo>();

				
		shiftDesc.add(new CntCombo("1", "1"));
		shiftDesc.add(new CntCombo("2", "2")); 
		shiftDesc.add(new CntCombo("3", "3")); 

		
		return null;
	} 
	
	private ILocationwiseIAEAwiseStockReportSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LocationwiseIAEAwiseStockReportSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILocationwiseIAEAwiseStockReportSBeanGeneric) obj;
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


	public ArrayList<CntCombo> getShiftDesc() {
		return shiftDesc;
	}

	public void setShiftDesc(ArrayList<CntCombo> shiftDesc) {
		this.shiftDesc = shiftDesc;
	}
	
}

