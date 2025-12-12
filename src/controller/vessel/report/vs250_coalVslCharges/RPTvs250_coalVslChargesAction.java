package controller.vessel.report.vs250_coalVslCharges;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.vessel.master.location.LocationEBean;
import model.vessel.report.vs250_coalVslCharges.IRPTvs250_coalVslChargesSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class RPTvs250_coalVslChargesAction  extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> flagDesc;

	private static final String REPORT_PAGE_NAME = "Vessel.Report.Coal Vessel Charges";

	IRPTvs250_coalVslChargesSBeanGeneric objLocalRemote = null;

public RPTvs250_coalVslChargesAction()  // No Argument Constructor of The Class
{
	super();
	objLocalRemote = getSBean();
	
	populateDropDown();
}

/*********************************************************************
*
* Method Name:			populateDropDown
* Date of Creation:		30-APR-2013
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		N/A
* Outputs:				java.lang.String
* Purpose:				Populates the drop down list
*
********************************************************************/

public String populateDropDown() {		
	
	flagDesc = new ArrayList<CntCombo>();
	flagDesc.add(new CntCombo("All", "All"));
	flagDesc.add(new CntCombo("F", "Foreign"));
	flagDesc.add(new CntCombo("C", "Coastal"));
	
	return null;
}

/*********************************************************************
*
* Method Name:			getSBean
* Date of Creation:		19-DEC-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		N/A
* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
* Purpose:				To get the instance of the session bean
*
********************************************************************/

private IRPTvs250_coalVslChargesSBeanGeneric getSBean() {
	Object obj = null;
	try {
		obj = ControllerUtil.getGenericSessionBean("RPTvs250_coalVslChargesSBean");
	} catch (Exception e) {
		e.printStackTrace();
	}
	return (IRPTvs250_coalVslChargesSBeanGeneric) obj;
}

/*********************************************************************
*
* Method Name:			report
* Date of Creation:		06-DEC-2012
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

/*********************************************************************
*
* Method Name:			lookupBerth
* Date of Creation:		19-DEC-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				To display the Agent lookup table.
*
********************************************************************/

public String lookupBerth(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	
	String params=request.getParameter("paramLists");
	
	ArrayList ret = (ArrayList) objLocalRemote.lookupBerth(params);

	if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
	return "lookup"; // Forward name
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

public ArrayList<CntCombo> getFlagDesc() {
	return flagDesc;
}

public void setFlagDesc(ArrayList<CntCombo> flagDesc) {
	this.flagDesc = flagDesc;
}


}

