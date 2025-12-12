package controller.railwayOperation.report.RL06;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PenaltyAmountAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Reports.Railway Operation.Transactional.Penalty Amount";
	
	private ArrayList<CntCombo> moduleDesc;
		
	public PenaltyAmountAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}

	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-SEPTEMBER-2012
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
	
	public String populateDropDown() 
	{	
		moduleDesc = new ArrayList<CntCombo>();
				
		moduleDesc.add(new CntCombo("Railway", "Railway"));
		moduleDesc.add(new CntCombo("Equipment", "Equipment")); 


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

	public ArrayList<CntCombo> getModuleDesc() {
		return moduleDesc;
	}

	public void setModuleDesc(ArrayList<CntCombo> moduleDesc) {
		this.moduleDesc = moduleDesc;
	}

	
	
	
	
}
