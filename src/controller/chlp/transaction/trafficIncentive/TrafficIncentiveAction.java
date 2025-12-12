package controller.chlp.transaction.trafficIncentive;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.chlp.transaction.trafficIncentive.ITrafficIncentiveSBeanGeneric;
import model.chlp.transaction.trafficIncentive.TrafficIncentiveEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.portOperation.transaction.igm.IIGMSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;
import controller.portOperation.transaction.igm.IGMAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class TrafficIncentiveAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String SHOW_PAGE_NAME = "CHLP.Transaction.Traffic Incentive.Show";
	private static final String VIEW_PAGE_NAME = "CHLP.Transaction.Traffic Incentive.View";
	
	ITrafficIncentiveSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> operationTypeDesc;
	
	private TrafficIncentiveEBean bean;
	
	public TrafficIncentiveAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {
		operationTypeDesc = new ArrayList<CntCombo>();
		
		operationTypeDesc.add(new CntCombo("G", "Grab"));
		operationTypeDesc.add(new CntCombo("S", "Sling")); 
		operationTypeDesc.add(new CntCombo("B", "Bulk")); 
		
		return null;
	}

	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.transaction.igm.IIGMSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ITrafficIncentiveSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("TrafficIncentiveSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ITrafficIncentiveSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
		
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		TrafficIncentiveEBean igm = (TrafficIncentiveEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1],pkValArry[2],pkValArry[3],pkValArry[4]});
		
		if (actn != null)
		{
			((TrafficIncentiveAction) actn).setBean(igm);
		}
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		ControllerUtil.enableViewMode(request);				
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String incentive_date_s = request.getParameter("incentive_date_s_rs");
		String shift = request.getParameter("shift_rs");
		String emp_no = request.getParameter("emp_no_rs");
		String datum = request.getParameter("datum_rs");
		String incentive_amount = request.getParameter("incentive_amount_rs");
		
		
		if(incentive_date_s == null)
		{
			incentive_date_s = "";
		}
		if(shift == null)
		{
			shift = "";
		}
		if(emp_no == null)
		{
			emp_no = "";
		}
		if(datum == null)
		{
			datum = "";
		}
		if(incentive_amount == null)
		{
			incentive_amount = "";
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				incentive_date_s,
				shift,
				emp_no,
				datum,
				incentive_amount,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,TrafficIncentiveEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name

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
	
	
	public ITrafficIncentiveSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(ITrafficIncentiveSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ArrayList<CntCombo> getOperationTypeDesc() {
		return operationTypeDesc;
	}

	public void setOperationTypeDesc(ArrayList<CntCombo> operationTypeDesc) {
		this.operationTypeDesc = operationTypeDesc;
	}

	public TrafficIncentiveEBean getBean() {
		return bean;
	}

	public void setBean(TrafficIncentiveEBean bean) {
		this.bean = bean;
	}

	
}
