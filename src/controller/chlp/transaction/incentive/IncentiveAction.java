package controller.chlp.transaction.incentive;

import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.chlp.transaction.incentive.IIncentiveSBeanGeneric;
import model.chlp.transaction.incentive.IncentiveEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class IncentiveAction extends CommonActionHandler 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	IIncentiveSBeanGeneric objLocalRemote = null;
	private IncentiveEBean bean;
	
	private static final String EDIT_PAGE_NAME="CHD-Call Point Operation.Transaction.Incentive.Edit";
	private static final String SHOW_PAGE_NAME="CHD-Call Point Operation.Transaction.Incentive.Show";
	
	public IncentiveAction() {
		super();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IIncentiveSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("IncentiveSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IIncentiveSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//				
//		String[] obArry = {sesInfo.getUserInfo().getUser_id()};
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,IncentiveEBean.class.getName());
//		}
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

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		14-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String incentiveDate=(String) request.getParameter("incentive_dt_s_rs");
		String shift=(String) request.getParameter("shift_name_rs");
		String employeeName=(String) request.getParameter("emp_name_rs");
		String cargoName=(String) request.getParameter("cargo_name_rs");
		String vcn=(String) request.getParameter("vcn_rs");
		String amount=(String) request.getParameter("incentive_amt_rs");
		String dustAllow=(String) request.getParameter("dust_allow_desc_rs");
		String stAgent=(String) request.getParameter("stevedor_agent_name_rs");
		
		if(dustAllow==null)
			dustAllow="";
		String craneAllow=(String) request.getParameter("crane_allow_desc_rs");
		if(craneAllow==null)
			craneAllow="";
		String[] param={incentiveDate,shift,employeeName,cargoName,vcn,amount,dustAllow,craneAllow,stAgent};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,IncentiveEBean.class.getName());
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception 
	{
       String strPK = (String) request.getParameter("pk");
       StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
       IncentiveEBean ret = (IncentiveEBean) objLocalRemote.getByPK(pkValArry);
       
       if (actn != null)
       {
    	   ((IncentiveAction) actn).setBean(ret);			
       }
       ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
       return "edit";
	}
	
	public IncentiveEBean getBean() {
		return bean;
	}

	public void setBean(IncentiveEBean bean) {
		this.bean = bean;
	}

}
