package controller.vessel.transaction.vesselSailOut;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.transaction.vesselSailOut.IVesselSailOutSBeanGeneric;
import model.vessel.transaction.vesselSailOut.VesselSailOutEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class VesselSailOutAction extends CommonActionHandler {
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	IVesselSailOutSBeanGeneric objLocalRemote = null;
	private VesselSailOutEBean bean;
//	private ArrayList<CntCombo> activeFlagDesc; 
	
//	public ArrayList<CntCombo> getActiveFlagDesc() {
//		return activeFlagDesc;
//	}
//
//
//	public void setActiveFlagDesc(ArrayList<CntCombo> activeFlagDesc) {
//		this.activeFlagDesc = activeFlagDesc;
//	}

	public VesselSailOutEBean getBean() {
		return bean;
	}
	public void setBean(VesselSailOutEBean bean) {
		this.bean = bean;
	}

	public VesselSailOutAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	 * 
	 * Method Name: 				populateDropDown 
	 * Date of Creation: 			03-MAY-2012 
	 * Author Name:				    Data Core India Pvt. Ltd. 
	 * Inputs Params:				N/A 
	 * Outputs: 					java.lang.String
	 * Purpose: 					Populates the drop down list
	 * 
	 ********************************************************************/
	
	public String populateDropDown() {
//		activeFlagDesc = new ArrayList<CntCombo>();
//		activeFlagDesc.add(new CntCombo("N", "Yes"));
//		activeFlagDesc.add(new CntCombo("Y", "No"));

		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselSailOutSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselSailOutSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselSailOutSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//				
//		String[] obArry = {
//					sesInfo.getUserInfo().getUser_id()
//					  };
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
////
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,VesselSailOutEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings({ "unchecked" })
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vessel_no= request.getParameter("vessel_no_rs");
		String vessel_name= request.getParameter("vessel_name_rs");
		String sailed_date_s= request.getParameter("sailed_date_s_rs");
		
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				
				vessel_no,
				vessel_name,
				sailed_date_s,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID() //Priyanka added as per instruction of suvashish da @ 03.04.2013//
				  };
	
		
		ArrayList<VesselSailOutEBean> ret = (ArrayList<VesselSailOutEBean>) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,VesselSailOutEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.Show");
		return "show"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the vessel Sail Out edit page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		VesselSailOutEBean Bean = new VesselSailOutEBean();
		Date Currentdate =new Date();
		DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		String cuttentdatetime = datetime.format(Currentdate);
		Bean.setSailed_date_s(cuttentdatetime);
		
		((VesselSailOutAction) actn).setBean(Bean);
		ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.Add");
		request.getSession().setAttribute("PAGE","add");
		showForVesselSailOut(request, response);
		return "vesselSailOut";
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the vessel Sail Out edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		request.getSession().setAttribute("PAGE","edit");
		return vesselSailOut(request,response,actn);
	}
	/*********************************************************************
	*
	* Method Name:			vesselSailOut
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String vesselSailOut(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		String pagename =(String)request.getSession().getAttribute("PAGE");
		String strPK = (String) request.getParameter("pk");
		
		VesselSailOutEBean ret = (VesselSailOutEBean) objLocalRemote.getByPK(strPK);
		
		
		
		Object agentcode = ret.getParty_cd();
		if(agentcode==null || agentcode.equals(""))
		{
			ret.setAgent_name("");
		}
		else{
				String agentname = (String)objLocalRemote.getAgentname(agentcode);
				ret.setAgent_name(agentname);
				
		}
		
				
		Object vesselno = ret.getVessel_no();
		if(vesselno==null || vesselno.equals(""))
		{
			ret.setVessel_name("");
		}
		else{
				String vesselname = (String)objLocalRemote.getVesselname(vesselno);
				ret.setVessel_name(vesselname);
				
		}
		
		 vesselno = ret.getVessel_no();
		if(vesselno==null || vesselno.equals(""))
		{
			ret.setClearanceDate_s("");
		}
		else{
				Date clearancedt = (Date)objLocalRemote.getClearancedt(vesselno);
				if(clearancedt!=null)
				{
				DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
				String clearancedatetime = datetime.format(clearancedt);
				ret.setClearanceDate_s(clearancedatetime);
				}
				
		}
		
//		String mt_mvflag = ret.getMv_mt_flag();
//		if(mt_mvflag==null)
//		{
//			ret.setMv_mt_flagDesc("");
//		}
//		else if(mt_mvflag.equals("V"))
//		{
//			ret.setMv_mt_flagDesc("MV");
//		}
//		else if(mt_mvflag.equals("T"))
//		{
//			ret.setMv_mt_flagDesc("MT");
//		}
//		else
//		{
//			ret.setMv_mt_flagDesc("");
//		}
		
		String mvMtFlagDesc=ret.getMv_mt_flagDesc();
		
		if(mvMtFlagDesc!=null)
		{
			if(mvMtFlagDesc.equals("MV"))
			{
				ret.setMv_mt_flag("MV");
			}
		else if(mvMtFlagDesc.equals("MT"))
			{
				ret.setMv_mt_flag("MT");
			}
		}
		
		
		if (actn != null)
		{
			((VesselSailOutAction) actn).setBean(ret);			
		}
		
	///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////
				
		int count=Integer.parseInt(objLocalRemote.readOnlyDtl(vesselno).toString());
		if(count>0)
			{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.View");	
			ControllerUtil.setPageErrorMessage(request,"Vessel is Already Endorsed");
			}
		else
			ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.Edit");	
			
	  ///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
				
		if(pagename==null || pagename.equals("add"))
		{
			showForVesselSailOut(request, response);
			ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.Add");	
		}
		else if(pagename==null || pagename.equals("edit"))
		{
			ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.Edit");
		}

		return "vesselSailOut";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			vesselSailOutSave
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String vesselSailOutSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String pagename =(String)request.getSession().getAttribute("PAGE");
		if (actn != null) {
			bean = ((VesselSailOutAction) actn).getBean();
			
		}
//Priyanka added as per instruction of suvashish da @ 03.04.2013:starts //
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
//Priyanka added as per instruction of suvashish da @ 03.04.2013:ends//     
		if(pagename ==null || pagename.equals("add"))
		{
		    ControllerUtil.setAuditInfo(request, bean);
		}
		else if(pagename.equals("edit"))
		{
			VesselSailOutEBean oldBean = (VesselSailOutEBean) objLocalRemote.getByPK(bean.getVessel_no());
			ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		}
		
		String flag= bean.getMv_mt_flag();
		    if(flag.equals("MV"))
			bean.setMv_mt_flag("V");
		else 
			if(flag.equals("MT"))
		    bean.setMv_mt_flag("T");
				
		Object ret = objLocalRemote.edit(bean);
		
		if(pagename ==null || pagename.equals("add"))
		{
				if (((String[])ret)[0].equals("success"))
				{	
					ControllerUtil.setPageSuccessMessage(request,
							"Vessel Sail Out Added Successfully");
				} else {
					ControllerUtil.setPageErrorMessage(request, "Error:"
							+ ((Object[]) ret)[1]);			
				}
				
				((VesselSailOutAction) actn).setBean(null);
				
				ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.Add");
				
				showForVesselSailOut(request, response);
				
				return "vesselSailOut"; // Forward name
		}
		else if(pagename.equals("edit"))
		{
			
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Vessel Sail Out Modified Successfully");
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);			
			}
			
			ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.Edit");
			request.getSession().setAttribute("PAGE","add");
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			showForVesselSailOut
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForVesselSailOut(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate(),
				sesInfo.getUserInfo().getSelectedZoneID()
						};
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForVesselSailOut(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselSailOutEBean.class.getName());
		
		return "vesselSailOut"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		20-APR-2012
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
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		String pagename =(String)request.getSession().getAttribute("PAGE");
		
		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("vesselSailOutSave")) 
		{
			return validateVesselSailOut(request, response, actn, pagename);
		}
		
		
		return null;
	}

	
	
	/*********************************************************************
	*
	* Method Name:			validateVesselSailOut
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the vesselSailOut Page of VesselSailOut.  
	*
	********************************************************************/
	
	private Object validateVesselSailOut(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((VesselSailOutAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
					
			if (bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().length() <= 0) 
			{
				addFieldError("bean.vessel_no","Vessel No. is required");
				found = true;
			}
			
			if (bean.getSailed_date_s() == null || bean.getSailed_date_s().equals("") || bean.getSailed_date_s().length() <= 0) 
			{
				addFieldError("bean.sailed_date_s","Sailed Date is required");
				found = true;
			}
			
			if(bean.getSailed_date_s().isEmpty()== false || bean.getSailed_date_s().length()>0)
			{
				
				Date currentDate =new Date();
				Date beanDate=bean.getSailed_date();
				
				DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy");
				String currentdate = datetime.format(currentDate);
				String beandate = datetime.format(beanDate);
				
				try {
					currentDate=(Date) datetime.parse(currentdate);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					beanDate =(Date) datetime.parse(beandate);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				if (beanDate.after(
						currentDate)) {
	    			addFieldError(
							"bean.sailed_date_s",
							"Sailed Date should be equal or lesser than Current Date");
					found = true;
				}
			}
		}
		if (found)
		{	
			try {
				showForVesselSailOut(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName ==null || pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.Add");	
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.Edit");	
			}
			return (Object) new Object[] { "vesselSailOut", getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	

	@SuppressWarnings("rawtypes")
	public String lookUpVesselNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		ArrayList ret = (ArrayList) objLocalRemote.lookUpVesselNumber(null); //Priyanka commented as per instruction of suvashish da @ 03.04.2013//
		//Priyanka added as per instruction of suvashish da @ 03.04.2013 :starts//
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVesselNumber(new Object[]{params,zoneId});
		//Priyanka added as per instruction of suvashish da @ 03.04.2013 :ends//
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselSailOutEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	public String lookUpAutoVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID(); 
		ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUpAutoVslNo(new String[]{"vessel_no","%"+request.getParameter("term")+"%",zoneId}));
		return "ajaxReturn";
	}
	
	
	/* Achintya Start - 23082013 
	 * Type of Change: To Add the following method which check whether Vessel Clearence Certificate is issued or not
	 * Reason for Change: Suvasis Da told me to call the  SQL function for Validation Purpose on 22082013 
	 * Issue ID : VS01AUG13_0013 */ 
	/*********************************************************************
	*@author Achintya
	* Method Name:			isVslHaveValidClearanceCertificate
	* Date of Creation:		23-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To Check whether a given Vessel have valid Clearance Certificate or not.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public Object isVslHaveValidClearanceCertificate(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((VesselSailOutAction) actn).getBean();			
		}
		if(((String)objLocalRemote.isValidClearanceCertificate(bean.getVessel_no())).equals("F"))
		{		
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Clearance Certificate is not issued.");			
			al.add("Vessel No. "+ bean.getVessel_no() +" can not be Sailed Out");
			String sailOutDateTime = bean.getSailed_date_s();
			bean = new VesselSailOutEBean();
			bean.setSailed_date_s(sailOutDateTime);
			((VesselSailOutAction) actn).setBean(bean);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);	
		}
		ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Sail Out.Add");
		request.getSession().setAttribute("PAGE","add");		
		showForVesselSailOut(request, response);
		return "vesselSailOut";
	}
	
	/* Achintya End - 23082013 */
}
