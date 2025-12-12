package controller.portOperation.reports.principalCommoditywiseDetailsP2;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class RptPO511PrincipalCommoditywiseDetailsAction  extends CommonActionHandler{
private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "General.Statistical.2-Principal Commoditywise Details Under The Proforma-10 (I - Import, Export Transshipment And Total)";
	
		
	public RptPO511PrincipalCommoditywiseDetailsAction()  // No Argument Constructor of The Class
	{
		super();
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

}