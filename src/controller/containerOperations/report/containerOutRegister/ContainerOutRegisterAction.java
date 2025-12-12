package controller.containerOperations.report.containerOutRegister;
import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ContainerOutRegisterAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	private ArrayList<CntCombo> shiftDesc;
	private static final String REPORT_PAGE_NAME = "Container Operations.Report.Container Out Register";
	
	public ContainerOutRegisterAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down 

list
	*
	

********************************************************************/
	
	public String populateDropDown() {
		
		
		shiftDesc = new ArrayList<CntCombo>();
		
		shiftDesc.add(new CntCombo(null, "ALL"));
		shiftDesc.add(new CntCombo("1", "I-SHIFT"));
		shiftDesc.add(new CntCombo("2", "II-SHIFT"));
		shiftDesc.add(new CntCombo("3", "III-SHIFT"));
		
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
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		21-NOV-2012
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

	
	
}



