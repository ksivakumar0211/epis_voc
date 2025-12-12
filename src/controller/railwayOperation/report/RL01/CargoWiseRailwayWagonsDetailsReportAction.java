package controller.railwayOperation.report.RL01;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.cargo.CargoEBean;
import model.railwayOperation.report.RL01.ICargoWiseRailwayWagonsDetailsReportSBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CargoWiseRailwayWagonsDetailsReportAction extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	ICargoWiseRailwayWagonsDetailsReportSBeanGeneric objLocalRemote = null;
		
	private static final String REPORT_PAGE_NAME = "Reports.Railway Operation.Transactional.Cargo Wise Railway Wagons Details";
	
	public CargoWiseRailwayWagonsDetailsReportAction()  // Default Constructor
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
	
	private ICargoWiseRailwayWagonsDetailsReportSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoWiseRailwayWagonsDetailsReportSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoWiseRailwayWagonsDetailsReportSBeanGeneric) obj;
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
	* Method Name:			lookupCargo
	* Date of Creation:		17-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Employee lookup table.
	*
	********************************************************************/
	
	public String lookupCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateCargoLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
}
