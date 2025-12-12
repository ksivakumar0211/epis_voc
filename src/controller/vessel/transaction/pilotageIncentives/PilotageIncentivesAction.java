package controller.vessel.transaction.pilotageIncentives;


import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.transaction.pilotageIncentives.IPilotageIncentivesSBeanGeneric;
import model.vessel.transaction.pilotageIncentives.PilotageIncentivesEBean;
import model.vessel.transaction.pilotageIncentives.PilotageIncentivesSAPEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PilotageIncentivesAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;

	IPilotageIncentivesSBeanGeneric objLocalRemote = null;
	private PilotageIncentivesSAPEBean bean;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Pilotage Incentives.Add";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.PilotageIncentives.Show";
	
	public PilotageIncentivesAction() {
		super();
		//populateDropDown();
		objLocalRemote = getSBean();
	}
	
//	/*********************************************************************
//	*
//	* Method Name:			populateDropDown
//	* Date of Creation:		03-MAY-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		N/A
//	* Outputs:				java.lang.String
//	* Purpose:				Populates the drop down list
//	*
//	********************************************************************/
//	
//	public String populateDropDown() 
//	{	
//	
//		return null;
//	}
	
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				IPilotageIncentivesSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPilotageIncentivesSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PilotageIncentivesSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPilotageIncentivesSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		String vTask = (String) request.getParameter("task");
		
	
		if (vTask != null && vTask.equals("onOkClickForPilotageIncentivesOnAddPage")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
	
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Validate the Add/Edit Page of MiscellaneousCharges. 
	*
	********************************************************************/
private Object validateAddEdit(HttpServletRequest request,
		HttpServletResponse response, Object actn, String pageName) {
	// TODO Auto-generated method stub
	
	boolean found = false;
		
	if (actn != null)
	{
		bean = ((PilotageIncentivesAction) actn).getBean();
	}
	
	if(bean!=null)
	{
		if (bean.getStartTime() == null || bean.getStartTime().equals("") || bean.getStartTime().length() <= 0) 
		{
			addFieldError("bean.startTime","Start Time is required");
			found = true;
		}
		
		if (bean.getEndTime() == null || bean.getEndTime().equals("") || bean.getEndTime().length() <= 0) 
		{
			addFieldError("bean.endTime","End Time is required");
			found = true;
		}

//			if((bean.getStartTime().isEmpty()== false || bean.getStartTime().length()>0)&&(bean.getEndTime().isEmpty()== false || bean.getEndTime().length()>0))
//			{
//				
//				String startTime =bean.getStartTime();
//				String endTime=bean.getEndTime();
//				
//				DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy");
//				startTime=datetime.format(startTime);
//				endTime=datetime.format(endTime);
//				Date starttime = null;
//				Date endtime =null;
//				try {
//					starttime=(Date) datetime.parse(startTime);
//				} catch (ParseException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//				try {
//					endtime =(Date) datetime.parse(endTime);
//				} catch (ParseException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//				
//				if (starttime.after(endtime)) 
//				{
//					addFieldError("bean.startTime","Start Time should be equal or greater than End Time");
//					found = true;
//				}
//			}		
		
	}
	if (found)
	{	
		if(pageName.equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		   return null;
	} 
	else			
		return null;
	
}

/*********************************************************************
*
* Method Name:			add
* Date of Creation:		22-JUNE-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				To display the add page.
*
********************************************************************/

public String add(HttpServletRequest request, HttpServletResponse response,
		Object actn) throws Exception {	
		
	request.getSession().setAttribute("_OKBUTTON", "enabled");
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
	return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************;
}



/*********************************************************************
*
* Method Name:			addSave
* Date of Creation:		22-JUNE-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				Object
* Purpose:				To add a record in DataBase.
*
********************************************************************/

@SuppressWarnings({"unchecked"})
public String addSave(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {

	if (actn != null) {
		bean = ((PilotageIncentivesAction) actn).getBean();
		
	}
	
	/********************************
	 * MULTI ENTRY END
	 *********************************/			
	ControllerUtil.setAuditInfo(request, bean);
	
	
	ArrayList<PilotageIncentivesSAPEBean> beanlist = new ArrayList<PilotageIncentivesSAPEBean>();
	ArrayList<PilotageIncentivesEBean> List =(ArrayList<PilotageIncentivesEBean>)request.getSession().getAttribute("PILOTAGEINCENTIVESLIST"); //ControllerUtil.multiEntryCollectAll("PilotageIncentives_grid_id",request);// M.E. ************************
//	ArrayList<PilotageIncentivesEBean> List = (ArrayList<PilotageIncentivesEBean>)ControllerUtil.multiEntryCollectAll("PilotageIncentives_grid_id",request);// M.E. ************************
	if(List.size()!=0)
	{
		for(int i=0;List!=null && i<List.size();i++)
		{
			PilotageIncentivesEBean pbean = (PilotageIncentivesEBean)List.get(i);
			PilotageIncentivesSAPEBean beansap =new PilotageIncentivesSAPEBean();
			beansap.setAllowance_date_s(pbean.getAllowance_date_s());
			beansap.setAllowance_type(pbean.getAllowance_type());
			beansap.setAllowance_value(pbean.getAllowance_value());
			beansap.setEndTime(bean.getEndTime());
			beansap.setStartTime(bean.getStartTime());
			beansap.setCreated_by(bean.getCreated_by());
			beansap.setCreated_on(bean.getCreated_on());
			beansap.setPilot_cd(pbean.getPilot_cd());
			beanlist.add(beansap);
			
		}
	}
	Object[] param ={beanlist};
	Object ret = objLocalRemote.add(param);
	
	if (((String[])ret)[0].equals("success"))
	{	
		ControllerUtil.setPageSuccessMessage(request,
				"Pilotage Incentives Added Successfully");
	
	} else {
		ControllerUtil.setPageErrorMessage(request, "Error:"
				+ ((Object[]) ret)[1]);		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	}
	ControllerUtil.multiEntryClean(request);
	((PilotageIncentivesAction) actn).setBean(null);
	ArrayList<PilotageIncentivesEBean> detaillist = new ArrayList<PilotageIncentivesEBean>();
	ControllerUtil.setShowPageGridData(request,"PilotageIncentives_grid_id",detaillist,PilotageIncentivesEBean.class.getName());

	return show(request,response,actn); // Forward name
}

/*********************************************************************
*
* Method Name:			onOkClickForPilotageIncentivesOnAddPage
* Date of Creation:		19-AUG-2011
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				On OK button Pilotage Incentives  of Add Page.
*
********************************************************************/

public String onOkClickForPilotageIncentivesOnAddPage(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	
	ControllerUtil.multiEntrySetForward(request,"add");
	
	String ret = onOkClickForPilotageIncentives(request,response,actn);
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	
	return ret;
	
}	

/*********************************************************************
*
* Method Name:			onOkClickForPilotageIncentives
* Date of Creation:		19-AUG-2011
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				It is a common method for onOkClickForPilotageIncentivesOnAddPage()  method for Add page.
*
********************************************************************/

@SuppressWarnings({ "unchecked", "unused" })
private String onOkClickForPilotageIncentives(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {

	if (actn != null)
   {
	   bean =((PilotageIncentivesAction) actn).getBean();
   }
	PilotageIncentivesEBean pbean = new PilotageIncentivesEBean();
	Object[] param ={bean.getStartTime(),bean.getEndTime(),bean.getPilot_cd()};
	Object ret[] =(Object[])objLocalRemote.procedure(param);
	if(ret[0].equals("Exception"))
	{
		ControllerUtil.setPageErrorMessage(request, "This Month's Pilotage Incentives are already Entered");
	//	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((PilotageIncentivesAction) actn).setBean(null);
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	else if(ret[1].equals("Success"))
	{
		ArrayList<PilotageIncentivesEBean> detaillist = (ArrayList<PilotageIncentivesEBean>)ret[0];
		request.getSession().setAttribute("PILOTAGEINCENTIVESLIST", detaillist);
		request.getSession().setAttribute("_OKBUTTON", "disabled");
	//	ArrayList<PilotageIncentivesEBean> List = (ArrayList<PilotageIncentivesEBean>)ControllerUtil.multiEntryCollectAll("PilotageIncentives_grid_id",request);// M.E. ************************
//		for(int i=0;detaillist!=null && i<detaillist.size();i++){
//				
//				pbean =detaillist.get(i);
//				List.add(pbean);
//			}
		 if (bean != null) 
		   {
				ControllerUtil.setShowPageGridData(request,"PilotageIncentives_grid_id",detaillist,PilotageIncentivesEBean.class.getName());
			}
			
		//	((PilotageIncentivesAction) actn).setBean(null);
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	else
	{
		 ControllerUtil.setPageErrorMessage(request, "Error"+ ((Object[]) ret)[1]);
		((PilotageIncentivesAction) actn).setBean(null);
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
}

/*********************************************************************
*
* Method Name:			lookupPilot
* Date of Creation:		05-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				Object
* Purpose:				To open lookup window
*
********************************************************************/

@SuppressWarnings("rawtypes")
public String lookupPilot(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
{
//	String param=request.getParameter("paramLists");
	
	
	
	ArrayList ret = (ArrayList) objLocalRemote.lookupPilot(null);
	if (ret != null)
	try {
		ControllerUtil.setLookupResult(request, response, ret, PilotageIncentivesSAPEBean.class.getName());
	} catch (Exception e) {
		e.printStackTrace();
	}
	return "lookup"; // Forward name
}	

	
/*********************************************************************
*
* Method Name:			show
* Date of Creation:		03-MAY-2012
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
* Method Name:			filteredShow
* Date of Creation:		18-JUNE-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				Show records in show page
*
********************************************************************/

@SuppressWarnings("rawtypes")
public String filteredShow(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {

	
	 
    String pilotcd= request.getParameter("pilot_cd_rs");
    String allowanceDt= request.getParameter("allowance_date_s_rs");
    String allowancetype=request.getParameter("allowance_type_rs");
    String allowancevalue =request.getParameter("allowance_value_rs");
	
	SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
	
	String[] obArry = {
			pilotcd,
			allowanceDt,
			allowancetype,
			allowancevalue,
			sesInfo.getUserInfo().getUser_id(),
			sesInfo.getUserInfo().getSelectedZoneID(),
					  };
	ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
	if (ret != null) {
		ControllerUtil.setShowPageGridData(request,null,ret,PilotageIncentivesSAPEBean.class.getName());
	}

 	ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
	
	return "show"; // Forward name
}
	public PilotageIncentivesSAPEBean getBean() {
		return bean;
	}
	public void setBean(PilotageIncentivesSAPEBean bean) {
		this.bean = bean;
	}
	
	

}
