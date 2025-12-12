package controller.vessel.transaction.vesselMiscellaneousAssessment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.util.SessionInfo;

import model.vessel.transaction.vesselMiscellaneousAssessment.IVesselMiscellaneousAssessmentSBeanGeneric;
import model.vessel.transaction.vesselMiscellaneousAssessment.VesselMiscellaneousAssessmentEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class VesselMiscellaneousAssessmentAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	
	private VesselMiscellaneousAssessmentEBean bean;
	IVesselMiscellaneousAssessmentSBeanGeneric objLocalRemote = null;
	
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Miscellaneous Assessment.Add";
    private static final String EDIT_PAGE_NAME="Vessel.Transaction.Miscellaneous Assessment.Edit";
   	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Miscellaneous Assessment.Show";	
   	private static final String VIEW_PAGE_NAME="Vessel.Transaction.Miscellaneous Assessment.View";
	
   	private ArrayList<CntCombo> paymentModeFlagDesc;
	private ArrayList<CntCombo> endorAppliFlagDesc;
	private ArrayList<CntCombo> stAppliFlagDesc;
	private ArrayList<CntCombo> tdsAppliFlagDesc;
	private ArrayList<CntCombo> marineTrafficFlagDesc;
	
	public VesselMiscellaneousAssessmentAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		23-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	

		marineTrafficFlagDesc = new ArrayList<CntCombo>();
		
		marineTrafficFlagDesc.add(new CntCombo("M", "Marine"));
		marineTrafficFlagDesc.add(new CntCombo("T", "Traffic"));
		
		return null;
	}
	
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		23-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselMiscellaneousAssessmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselMiscellaneousAssessmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselMiscellaneousAssessmentSBeanGeneric) obj;
	}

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
		
		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.equals("populateCalculateDtl"))
		{
		return validateCalculate(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.equals("populateCalculateDtl"))
		{
		return validateCalculate(request, response, actn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean nan = false;//for number validation
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((VesselMiscellaneousAssessmentAction) actn).getBean();
		}

		if (bean != null)
		{
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
				
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent(),"Agent","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.agent",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getMisc_cfs_dt_s(),"CFS Date","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.misc_cfs_dt_s",chkFldErrMsg);
				found = true;
			}
			
			
			if(bean.getMarine_trafic_flag().equalsIgnoreCase("M"))
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M");
				if (chkFldErrMsg != null) 
				{
					addFieldError("bean.vessel_no",chkFldErrMsg);
					found = true;
				}
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGl_code(),"Gl Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.gl_code",chkFldErrMsg);
				found = true;
			}
			
			if(bean.getService_amt().equalsIgnoreCase("0"))
			{
				addFieldError("bean.service_amt","Service Amount Should be greater than 0." );
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getService_amt(),"Service Amount","MPF#10,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.service_amt",chkFldErrMsg);
				found = true;
			}
			
//			Boolean result =  objLocalRemote.checkForDuplicateVno(bean); 
//			if(result == true)
//			{
//				try {
//					addFieldError("bean.vessel_no","Duplicate Vessel No");
//					found = true;
//				} catch (Exception e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//			}
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateCalculate
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateCalculate(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;	
  
		
		if (actn != null)
		{
			bean = ((VesselMiscellaneousAssessmentAction) actn).getBean();
		}

		if (bean != null) {
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getService_amt(),"Service Amount","MPF#10,2");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.service_amt",chkFldErrMsg);
				found = true;
			}
		}
		if (found)
		{	
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			  return (Object) new Object[] { pageName, getFieldErrors() };
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				return (Object) new Object[] { pageName, getFieldErrors() };
			}
			
		} 
		else
		{
			return null;
		}
	}
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() 
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselMiscellaneousAssessmentEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		showForAdd(request, response);
		
		bean=new VesselMiscellaneousAssessmentEBean();
		
		bean.setMisc_cfs_dt(new Date());
		//bean.setService_amt("0.00");
		bean.setTot_amt("0.00");
		bean.setTds("0.00");
		bean.setSt_amt("0.00");
		bean.setEdu_cess("0.00");
		bean.setH_edu_cess("0.00");
		bean.setPenalty_amount("0.00");
		bean.setSt_appli_flag("True");
		bean.setEndor_appli_flag("True");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************;
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		23-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((VesselMiscellaneousAssessmentAction) actn).getBean();
			
		}
		
		if(bean.getSt_appli_flag().equalsIgnoreCase("True"))
			{
				bean.setSt_appli_flag("Y");
			}
		else if (bean.getSt_appli_flag().equalsIgnoreCase("False"))
			{
				bean.setSt_appli_flag("N");
			}
		
		if(bean.getTds_appli_flag().equalsIgnoreCase("True"))
			{
				bean.setTds_appli_flag("Y");
			}
		else if (bean.getTds_appli_flag().equalsIgnoreCase("False"))
			{
				bean.setTds_appli_flag("N");
			}
		
		if(bean.getEndor_appli_flag().equalsIgnoreCase("True"))
		{
			bean.setEndor_appli_flag("Y");
		}
		else if (bean.getEndor_appli_flag().equalsIgnoreCase("False"))
		{
			bean.setEndor_appli_flag("N");
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Miscellaneous Charges With CFS No : '"+((String[])ret)[1]+"' Added Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		ControllerUtil.multiEntryClean(request);
		((VesselMiscellaneousAssessmentAction) actn).setBean(null);

		return add(request,response,actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		23-JAN-2013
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
	* Date of Creation:		23-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		VesselMiscellaneousAssessmentEBean ret = (VesselMiscellaneousAssessmentEBean) objLocalRemote.getByPK(strPK);
		
//		ControllerUtil.setPageSuccessMessage(request,
//	"Miscellaneous Assessment No : <b>"+(ret.getMisc_cfs_no()+"</b>" ));
		
		if (ret.getSt_appli_flag()!=null)
		{
			if(ret.getSt_appli_flag().equalsIgnoreCase("Y"))
			{
				ret.setSt_appli_flag("True");
			}
			else if (ret.getSt_appli_flag().equalsIgnoreCase("N"))
			{
				ret.setSt_appli_flag("False");
			}
		}
		
		if (ret.getTds_appli_flag()!=null)
		{
			if(ret.getTds_appli_flag().equalsIgnoreCase("Y"))
			{
				ret.setTds_appli_flag("True");
			}
			else if (ret.getTds_appli_flag().equalsIgnoreCase("N"))
			{
				ret.setTds_appli_flag("False");
			}
		}
		
		if (ret.getEndor_appli_flag()!=null)
		{
			if(ret.getEndor_appli_flag().equalsIgnoreCase("Y"))
			{
				ret.setEndor_appli_flag("True");
			}
			else if (ret.getEndor_appli_flag().equalsIgnoreCase("N"))
			{
				ret.setEndor_appli_flag("False");
			}
		}
		
		if (actn != null)
		{
			((VesselMiscellaneousAssessmentAction) actn).setBean(ret);			
		}
     
		String vesselNo = ret.getVessel_no();
		
		if(vesselNo==null)
		{
			ret.setVesselName("");
			ret.setMvMtFlag("");
			ret.setGrt("");
			ret.setNrt("");
			ret.setLoa("");
			ret.setVoyagestatus("");
			ret.setVcn("");
			
		}
		else{
			
				    ArrayList<Object> list = (ArrayList<Object>)objLocalRemote.getVesselNameAndMTMVFlagAgent(vesselNo);
                for(int i=0;list!=null && i<list.size();i++)
                {
                	Object[] obj =(Object[])list.get(i);
                	if(obj==null)
                	{
                		ret.setVesselName("");
            			ret.setMvMtFlag("");
            			ret.setGrt("");
            			ret.setNrt("");
            			ret.setLoa("");
            			ret.setVoyagestatus("C");
            			ret.setVcn("");
                	}
                	else
                	{
                		ret.setVesselName(obj[0].toString());
            			ret.setMvMtFlag(obj[1].toString());
            			ret.setGrt(obj[2].toString());
            			ret.setNrt(obj[3].toString());
            			ret.setLoa(obj[4].toString());
            			ret.setVoyagestatus(obj[5].toString());
            			ret.setVcn(obj[6].toString());
                    }
               
                }

		}
			
		VesselMiscellaneousAssessmentEBean mcBean =(VesselMiscellaneousAssessmentEBean)bean;
				
				String stamt=mcBean.getSt_amt();
				String amt=mcBean.getService_amt();
				String tot=mcBean.getTot_amt();
				
				 String stFlag= bean.getSt_appli_flag();
				 if(stFlag.equals(null))
				 {
					 if(stamt==null ||stamt.length()<=0)
					 {
						 stamt="0.00";
					 }
					
				 }
				
				if(amt==null ||tot==null ||amt.length()<=0||tot.length()<=0)
				{
					
					amt="0.00";
					tot="0.00";
				}
		if (actn != null)
		{
			((VesselMiscellaneousAssessmentAction) actn).setBean(ret);			
		}
		ControllerUtil.enableViewMode(request);
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		23-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((VesselMiscellaneousAssessmentAction) actn).getBean();
		}
		
		if(bean.getSt_appli_flag().equalsIgnoreCase("True"))
			{
				bean.setSt_appli_flag("Y");
			}
		else if (bean.getSt_appli_flag().equalsIgnoreCase("False"))
			{
				bean.setSt_appli_flag("N");
			}
		
		if(bean.getTds_appli_flag().equalsIgnoreCase("True"))
			{
				bean.setTds_appli_flag("Y");
			}
		else if (bean.getTds_appli_flag().equalsIgnoreCase("False"))
			{
				bean.setTds_appli_flag("N");
			}
		
		if(bean.getEndor_appli_flag().equalsIgnoreCase("True"))
		{
			bean.setEndor_appli_flag("Y");
		}
		else if (bean.getEndor_appli_flag().equalsIgnoreCase("False"))
		{
			bean.setEndor_appli_flag("N");
		}
		
		VesselMiscellaneousAssessmentEBean oldBean = (VesselMiscellaneousAssessmentEBean) objLocalRemote.getByPK(bean.getMisc_cfs_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Misllenious Assessment Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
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
		
		String cfsNo=request.getParameter("misc_cfs_no_rs");
		String cfsDt=request.getParameter("misc_cfs_dt_s_rs");
		String vesselNo= request.getParameter("vessel_no_rs");
		String vesselNm= request.getParameter("vesselName_rs");
		
		String serviceAmt=request.getParameter("service_amt_rs");
		String tot_amt= request.getParameter("tot_amt_rs");
		String remarks= request.getParameter("remarks_rs");
		String endr_no= request.getParameter("endr_no_rs");
		
		String agent=request.getParameter("agent_rs");
		String paymentFlag= request.getParameter("paymentModeFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				cfsNo,
				cfsDt,
				vesselNo,
				vesselNm,
				serviceAmt,
				tot_amt,
				remarks,
				endr_no,
				agent,
				paymentFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),
						  };
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,VesselMiscellaneousAssessmentEBean.class.getName());
		}
	
	 	ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		23-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	@SuppressWarnings("rawtypes")
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList ret = (ArrayList) objLocalRemote.lookUpAgent(new Object[]{params,zoneId});
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselMiscellaneousAssessmentEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.setAttribute(ControllerUtil.Lookup_Disable_Value,"3###Bank A/C not Found");
		return "lookup"; // Forward name
	}	
	
	/*********************************************************************
	*
	* Method Name:			lookUpGlCd
	* Date of Creation:		23-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	@SuppressWarnings("rawtypes")
	public String lookUpGlCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");			
		ArrayList ret = (ArrayList) objLocalRemote.lookUpGlCd(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselMiscellaneousAssessmentEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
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
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVesselNumber(new Object[]{params,zoneId});
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselMiscellaneousAssessmentEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.setAttribute(ControllerUtil.Lookup_Disable_Value,"10###Bank A/C not Found");
		return "lookup"; // Forward name
	}	
	
	/*********************************************************************
	*
	* Method Name:			populateCalculateDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo detail according to vcn
	*
	********************************************************************/
	
	public String populateCalculateDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
	
		//bean=((VesselMiscellaneousAssessmentAction) actn).getBean();
			
//		String amt=request.getParameter("amt"); 
//		Double amtIndbl=Double.parseDouble(amt);
//		Double servAmount = Math.ceil(amtIndbl);
//		String servAmt = servAmount.toString();
//		bean=new VesselMiscellaneousAssessmentEBean();
//		bean.setService_amt(servAmt);
		
		String servAmt=request.getParameter("amt"); 
		String serviceFlag=request.getParameter("stAppli"); 
		String voyageStatus=request.getParameter("voyage"); 
		String tds=request.getParameter("tds");
		
		String servDt=request.getParameter("servDt"); 
		String cfsDt=request.getParameter("cfsDt"); 
		String data="";
		
//		String servAmt=bean.getService_amt();
//		String serviceFlag=bean.getSt_appli_flag();
//		String voyageStatus=bean.getVoyagestatus();
		
		//String tds=bean.getTds_appli_flag();
		//String tds=bean.getSt_appli_flag();
		
		Object param[]={servAmt,serviceFlag,voyageStatus,tds};
		
		if(servAmt!="")
			{
				ArrayList ret = (ArrayList) objLocalRemote.getserviceTax(param);
				Object[] ob=(Object[]) ret.get(0);
				
				if(ob.length==5)
					data=ob[0].toString()+"|||"+ob[1].toString()+"|||"+ob[2].toString()+"|||"+ob[3].toString();
				if(ob.length==4)
					data=ob[0].toString()+"|||"+ob[1].toString()+"|||"+ob[2].toString()+"|||"+"0";
				
//				bean.setSt_amt(ob[0].toString());
//				bean.setEdu_cess(ob[1].toString());
//				bean.setH_edu_cess(ob[2].toString());
//				bean.setTds(ob[3].toString());
//				bean.setTot_amt(ob[4].toString());
		
//				String totalAmt=(ob[4].toString());  // Ptiyanka Commented as per instruction of suvashis da @ 17.06.2013 for resolving bug //
//				String servDt=bean.getService_dt_s();
//				String cfsDt=bean.getMisc_cfs_dt_s();
		
//				Object paramForPenaltyAmt[]={totalAmt,servDt,cfsDt}; // Ptiyanka Commented as per instruction of suvashis da @ 17.06.2013 for resolving bug //
				
				Object paramForPenaltyAmt[]={servAmt,servDt,cfsDt}; // Ptiyanka Added as per instruction of suvashis da @ 17.06.2013 for resolving bug //
				
				ArrayList retForPenaltyAmt = (ArrayList) objLocalRemote.getPenaltyAmt(paramForPenaltyAmt);
				BigDecimal obForPenaltyAmt=(BigDecimal) retForPenaltyAmt.get(0);
				BigDecimal totalAmount = null;
				if(ob.length==5)
				{
					totalAmount=(BigDecimal) ob[4];
				}
				
				if(ob.length==4)
				{
					totalAmount=(BigDecimal) ob[3];
				}
				
				
				totalAmount=totalAmount.add(obForPenaltyAmt);
				
				data=data+"|||"+totalAmount.toString()+"|||"+obForPenaltyAmt.toString();
				
//				bean.setPenalty_amount(obForPenaltyAmt.toString());
				}
		
		
		ControllerUtil.setAjaxReturnData(request,response,data);
		return "ajaxReturn";
		
//		String pageName = (String) request.getParameter("pageName");
//		if(pageName.equalsIgnoreCase("add"))
//			{
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//			return "add";
//			}
//		else
//			{
//			ControllerUtil.enableViewMode(request);
//			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//			//ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//			return "edit";
//			}
				
	}
	
	/*********************************************************************
	*
	* Method Name:			populateCalculateDtlForChkBox
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo detail according to vcn
	*
	********************************************************************/
	
	public String populateCalculateDtlForChkBox(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
	
		bean=((VesselMiscellaneousAssessmentAction) actn).getBean();
		
		String servAmt=bean.getService_amt();
		String serviceFlag=bean.getSt_appli_flag();
		String voyageStatus=bean.getVoyagestatus();
		//String tds=bean.getTds_appli_flag();
		String tds=bean.getSt_appli_flag();
		
		Object param[]={servAmt,serviceFlag,voyageStatus,tds};
		
		if(!param[0].equals(""))
			{
				ArrayList ret = (ArrayList) objLocalRemote.getserviceTax(param);
				Object[] ob=(Object[]) ret.get(0);
				Object totalAmount="";
				if(ob.length==5)
				{
					bean.setSt_amt(ob[0].toString());
					bean.setEdu_cess(ob[1].toString());
					bean.setH_edu_cess(ob[2].toString());
					bean.setTds(ob[3].toString());
					totalAmount=ob[4].toString();
					bean.setTot_amt(ob[4].toString());
				}
				
				if(ob.length==4)
				{
					bean.setSt_amt(ob[0].toString());
					bean.setEdu_cess(ob[1].toString());
					bean.setH_edu_cess(ob[2].toString());
//					bean.setTds(ob[3].toString());
					bean.setTds("0");
					totalAmount=ob[3].toString();
					bean.setTot_amt(ob[3].toString());	
				}
				
//				String totalAmt=(ob[4].toString()); // Ptiyanka Commented as per instruction of suvashis da @ 17.06.2013 for resolving bug //
				String servDt=bean.getService_dt_s();
				String cfsDt=bean.getMisc_cfs_dt_s();
		
//				Object paramForPenaltyAmt[]={totalAmt,servDt,cfsDt};// Ptiyanka Commented as per instruction of suvashis da @ 17.06.2013 for resolving bug //
				
				Object paramForPenaltyAmt[]={servAmt,servDt,cfsDt}; // Ptiyanka Added as per instruction of suvashis da @ 17.06.2013 for resolving bug //
				
				ArrayList retForPenaltyAmt = (ArrayList) objLocalRemote.getPenaltyAmt(paramForPenaltyAmt);
				BigDecimal obForPenaltyAmt=(BigDecimal) retForPenaltyAmt.get(0);
				
				int total=Integer.parseInt(totalAmount.toString());
				 total=total+obForPenaltyAmt.intValue() ;
				bean.setTot_amt(Integer.toString(total));	
				bean.setPenalty_amount(obForPenaltyAmt.toString());
				}
		
		String pageName = (String) request.getParameter("pageName");
		if(pageName.equalsIgnoreCase("add"))
			{
			return "add";
			}
		else
			{
			return "edit";
			}
	}
	/////////////////////////////////////////////////////////

	public VesselMiscellaneousAssessmentEBean getBean() {
		return bean;
	}

	public void setBean(VesselMiscellaneousAssessmentEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getPaymentModeFlagDesc() {
		return paymentModeFlagDesc;
	}

	public void setPaymentModeFlagDesc(ArrayList<CntCombo> paymentModeFlagDesc) {
		this.paymentModeFlagDesc = paymentModeFlagDesc;
	}

	public ArrayList<CntCombo> getEndorAppliFlagDesc() {
		return endorAppliFlagDesc;
	}

	public void setEndorAppliFlagDesc(ArrayList<CntCombo> endorAppliFlagDesc) {
		this.endorAppliFlagDesc = endorAppliFlagDesc;
	}

	public ArrayList<CntCombo> getStAppliFlagDesc() {
		return stAppliFlagDesc;
	}

	public void setStAppliFlagDesc(ArrayList<CntCombo> stAppliFlagDesc) {
		this.stAppliFlagDesc = stAppliFlagDesc;
	}

	public ArrayList<CntCombo> getTdsAppliFlagDesc() {
		return tdsAppliFlagDesc;
	}

	public void setTdsAppliFlagDesc(ArrayList<CntCombo> tdsAppliFlagDesc) {
		this.tdsAppliFlagDesc = tdsAppliFlagDesc;
	}

	public ArrayList<CntCombo> getMarineTrafficFlagDesc() {
		return marineTrafficFlagDesc;
	}

	public void setMarineTrafficFlagDesc(ArrayList<CntCombo> marineTrafficFlagDesc) {
		this.marineTrafficFlagDesc = marineTrafficFlagDesc;
	}

	
	
	

}
