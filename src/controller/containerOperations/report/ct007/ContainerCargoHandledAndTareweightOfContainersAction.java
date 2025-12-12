package controller.containerOperations.report.ct007;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ContainerCargoHandledAndTareweightOfContainersAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Container Operation.Report.Container Cargo Handled And Tare weight Of Containers Report";
	private ArrayList<CntCombo> yearDesc;
	
	public ArrayList<CntCombo> getYearDesc() {
		return yearDesc;
	}

	public void setYearDesc(ArrayList<CntCombo> yearDesc) {
		this.yearDesc = yearDesc;
	}

	public ContainerCargoHandledAndTareweightOfContainersAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}
	
	public String populateDropDown() {
		yearDesc = new ArrayList<CntCombo>();
		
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
