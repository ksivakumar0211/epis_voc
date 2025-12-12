package controller.containerOperations.report.storageChargesFortnightEnding;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class StorageChargesFortnightEndingAction extends CommonActionHandler{

	
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "Container Operations.Report.Container Storage Charges For The Fortnight Ending";
	private ArrayList<CntCombo> amountDesc;
	
	public StorageChargesFortnightEndingAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
	}
	
    public String populateDropDown() {
		
		
		amountDesc = new ArrayList<CntCombo>();
		
		amountDesc.add(new CntCombo(null, "All"));
		amountDesc.add(new CntCombo("0", "No Rent"));
		amountDesc.add(new CntCombo("1", "Rent"));

		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		12-March-2013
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
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	public ArrayList<CntCombo> getAmountDesc() {
		return amountDesc;
	}

	public void setAmountDesc(ArrayList<CntCombo> amountDesc) {
		this.amountDesc = amountDesc;
	}
	
	
}


