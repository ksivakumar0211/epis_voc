package controller.railwayOperation.report.RL04;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.railwayOperation.master.sideType.SideEBean;
import model.railwayOperation.report.RL04.ISidingWiseRailwayWagonsDetailsReportSBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class SidingWiseRailwayWagonsDetailsReportAction extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	ISidingWiseRailwayWagonsDetailsReportSBeanGeneric objLocalRemote = null;
		
	private static final String REPORT_PAGE_NAME = "Reports.Railway Operation.Transactional.Siding Wise Railway Wagons Details";
	
	public SidingWiseRailwayWagonsDetailsReportAction()  // Default Constructor
	{
		super();		
		objLocalRemote = getSBean();
	}
	
		
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		17-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ISidingWiseRailwayWagonsDetailsReportSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("SidingWiseRailwayWagonsDetailsReportSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ISidingWiseRailwayWagonsDetailsReportSBeanGeneric) obj;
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

		
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		17-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupSide
	* Date of Creation:		17-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Employee lookup table.
	*
	********************************************************************/
	
	public String lookupSide(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateSidingLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, SideEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
}
