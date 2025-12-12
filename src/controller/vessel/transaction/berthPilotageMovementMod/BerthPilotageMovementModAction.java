package controller.vessel.transaction.berthPilotageMovementMod;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.transaction.berthPilotageMovementMod.BerthPilotageMovementModPOJO;
import model.vessel.transaction.berthPilotageMovementMod.IBerthPilotageMovementModSBeanGeneric;
import controller.cargoOperation.transaction.gateInMovement.GateInMovementAction;
import controller.portOperation.transaction.rentalEndorsement.RentalEndorsementAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class BerthPilotageMovementModAction extends CommonActionHandler  {
	
private static final long serialVersionUID = 1L;
	
   IBerthPilotageMovementModSBeanGeneric objLocalRemote = null;
	private static final String VIEW_PAGE_NAME="Vessel.Transaction.Berth Movement.View";
	
	private BerthPilotageMovementModPOJO bean;
	
	public BerthPilotageMovementModPOJO getBean() {
		return bean;
	}



	public void setBean(BerthPilotageMovementModPOJO bean) {
		this.bean = bean;
	}



	//Constructor For Action Class
	public BerthPilotageMovementModAction() {
		 super();
	     populateDropDown();
		 objLocalRemote = getSBean();
	}
	


	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-Jun-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-Jun-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IBerthPilotageMovementModSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BerthPilotageMovementModSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBerthPilotageMovementModSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			view
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String view(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);		

		return ControllerUtil.multiEntrySetForward(request, "view"); // M.E.
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		21-Jun-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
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
	* Method Name:			formValidate
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
      //  String vTask = (String) request.getParameter("task");
		
		/* ************** Add Page ************** */
//		if (vTask != null && vTask.length() > 0 && vTask.equals("viewSave")) {
//			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//			return validateAddEdit(request, response, atn,"view");
//		}
		
		
		return null;
	}
	/*public String[] lookupPaginationParam(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
		Object index=request.getParameter("indexs");
		System.out.println("index :"+index);
		if(index==null)
		{
			index="1";
		}
		Object searchfld=request.getParameter("searchFld");
		Object searchCond=request.getParameter("searchCond");
		Object searchVal=request.getParameter("searchVal");
		if(searchfld==null)
		{
			searchfld="";
		}
		if(searchCond==null)
		{
			searchCond="";
		}
		if(searchCond.equals("i")){
				if(searchVal==null)
				{
					searchVal="%%";
				}else searchVal="%"+searchVal+"%";
		}
		else if(searchCond.equals("s"))
		{
			if(searchVal==null)
			{
				searchVal=" %";
			}else searchVal=searchVal+"%";
		}else searchVal="%%";
		
		return new String[]{index.toString(),searchfld.toString(),searchVal.toString()};
	}*/
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVesselNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ HANDLING PAGINATION @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//
		  String[] retn =(String[])ControllerUtil.lookupPaginationParam( request,  response, actn);
		  String index =retn[0];	
		  String searchfld=retn[1];	
		  String searchVal=retn[2];
		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ HANDLING PAGINATION @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//	
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String portID = sesInfo.getUserInfo().getSelectedZoneID();
		
	    Object param[] ={portID,index,searchfld,searchVal};
		//Object param[] ={portID,index};
		ArrayList<BerthPilotageMovementModPOJO> ret = (ArrayList<BerthPilotageMovementModPOJO>) objLocalRemote.lookUpVesselNumber(param);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, BerthPilotageMovementModPOJO.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
		
	}
	
	/*********************************************************************
	*
	* Method Name:			getView
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String getView(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String vesselno=(String)request.getParameter("vesselNo");
//		String retn = (String) objLocalRemote.createViewReplace(vesselno);
//		if(retn.equals("success"))
//		{
		
		
		if (actn != null) 
		{
			bean = ((BerthPilotageMovementModAction) actn).getBean();
		}
		
		 String vesselno = bean.getVessel_no();
		 String anchrhr = (String)objLocalRemote.getAnchorageHour(vesselno);
		 bean.setAnchorageHours(anchrhr);
		 
			Object[] ret = (Object[]) objLocalRemote.createViewReplace(vesselno);
			ArrayList<BerthPilotageMovementModPOJO> berthDetailList =(ArrayList<BerthPilotageMovementModPOJO>)ret[0];
			ArrayList<BerthPilotageMovementModPOJO> pilotageList =(ArrayList<BerthPilotageMovementModPOJO>)ret[1];
			ArrayList<BerthPilotageMovementModPOJO> berthCancelList =(ArrayList<BerthPilotageMovementModPOJO>)ret[2];
			ArrayList<BerthPilotageMovementModPOJO> lightenList =(ArrayList<BerthPilotageMovementModPOJO>)ret[3];
			
			if (berthDetailList != null) 
			{
				
				ControllerUtil.setShowPageGridData(request,"view_grid_id",berthDetailList,BerthPilotageMovementModPOJO.class.getName());
				
			}	
			ControllerUtil.multiEntryArrangeAll("view_grid_id", request, berthDetailList,actn);// M.E. ************************
			
			if (pilotageList != null) 
			{
				
				ControllerUtil.setShowPageGridData(request,"detention_view_grid_id",pilotageList,BerthPilotageMovementModPOJO.class.getName());
				
			}	
			ControllerUtil.multiEntryArrangeAll("detention_view_grid_id", request, pilotageList,actn);// M.E. ************************
			
			if (berthCancelList != null) 
			{
				
				ControllerUtil.setShowPageGridData(request,"berthing_cancellation_view_grid_id",berthCancelList,BerthPilotageMovementModPOJO.class.getName());
				
			}	
			ControllerUtil.multiEntryArrangeAll("berthing_cancellation_view_grid_id", request, berthCancelList,actn);// M.E. ************************
			
			if (lightenList != null) 
			{
				
				ControllerUtil.setShowPageGridData(request,"lightening_view_grid_id",lightenList,BerthPilotageMovementModPOJO.class.getName());
				
			}	
			ControllerUtil.multiEntryArrangeAll("lightening_view_grid_id", request, lightenList,actn);// M.E. ************************
	//	}
		
	    ControllerUtil.setPageName(request, VIEW_PAGE_NAME);	
	   ((BerthPilotageMovementModAction) actn).setBean(bean);
		return "view"; // Forward name
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populate
	* Date of Creation:		21-APR-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the Berth Movement list
	*
	********************************************************************/
	
	public String populate(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null) 
		{
			bean = ((BerthPilotageMovementModAction) actn).getBean();
		}
		
		 String vesselno = bean.getVessel_no();
		 BerthPilotageMovementModPOJO ret = (BerthPilotageMovementModPOJO) objLocalRemote.populate(vesselno);
		 if (actn != null)
				((BerthPilotageMovementModAction) actn).setBean(ret);
		 this.getView(request, response, actn);
		 return "view";
	}
	
}
