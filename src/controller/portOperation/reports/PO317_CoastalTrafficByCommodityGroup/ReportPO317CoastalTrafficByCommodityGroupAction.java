package controller.portOperation.reports.PO317_CoastalTrafficByCommodityGroup;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ReportPO317CoastalTrafficByCommodityGroupAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "General.Statistical.34-Coastal Traffic by Commodity Group";
	
	public ReportPO317CoastalTrafficByCommodityGroupAction()  // No Argument Constructor of The Class
	{
		super();
	}
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		08-AUG-2013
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
