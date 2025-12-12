package controller.vessel.transaction.creditNote;


import java.text.DecimalFormat;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.transaction.creditNote.CreditNoteEBean;
import model.vessel.transaction.creditNote.ICreditNoteSBeanGeneric;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CreditNoteAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	private static final String ADD_PAGE_NAME ="Vessel.Transaction.Credit Note.Add";
	private static final String EDIT_PAGE_NAME ="Vessel.Transaction.Credit Note.Edit";	
	private static final String APPROVAL_PAGE_NAME ="Vessel.Transaction.Credit Note.Approval";
	private static final String SHOW_PAGE_NAME ="Vessel.Transaction.Credit Note.Show";
	private static final String SHOW_APPROVAL_PAGE_NAME ="Vessel.Transaction.Credit Note.ShowApproval";
	private static final String VIEW_PAGE_NAME ="Vessel.Transaction.Credit Note.View";
	
	ICreditNoteSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> stApplicable,tdsApplicable,marineTraficFlag;
	
	
	public ArrayList<CntCombo> getMarineTraficFlag() {
		return marineTraficFlag;
	}

	public void setMarineTraficFlag(ArrayList<CntCombo> marineTraficFlag) {
		this.marineTraficFlag = marineTraficFlag;
	}

	public ArrayList<CntCombo> getStApplicable() {
		return stApplicable;
	}

	public void setStApplicable(ArrayList<CntCombo> stApplicable) {
		this.stApplicable = stApplicable;
	}

	public ArrayList<CntCombo> getTdsApplicable() {
		return tdsApplicable;
	}

	public void setTdsApplicable(ArrayList<CntCombo> tdsApplicable) {
		this.tdsApplicable = tdsApplicable;
	}

	private CreditNoteEBean bean;

	public CreditNoteEBean getBean() {
		return bean;
	}

	public void setBean(CreditNoteEBean bean) {
		this.bean = bean;
	} 
	
	// Default Constructor
		public CreditNoteAction() {
			super();
			populateDropDown();
			objLocalRemote = getSBean();
		}
		
		/*********************************************************************
		*
		* Method Name:			populateDropDown
		* Date of Creation:		02-JULY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		N/A
		* Outputs:				java.lang.String
		* Purpose:				Populates the drop down list
		*
		********************************************************************/
		
		public String populateDropDown() {
			
			stApplicable = new ArrayList<CntCombo>();
			
			stApplicable.add(new CntCombo("Y", "Yes"));
			stApplicable.add(new CntCombo("N", "No"));
			
			tdsApplicable = new ArrayList<CntCombo>();
			
			tdsApplicable.add(new CntCombo("Y", "Yes"));
			tdsApplicable.add(new CntCombo("N", "No"));
			
			marineTraficFlag = new ArrayList<CntCombo>();
			
			marineTraficFlag.add(new CntCombo("M", "Marine"));
			marineTraficFlag.add(new CntCombo("T", "Traffic"));
			return null;
		}
		
		
		/*********************************************************************
		*
		* Method Name:			getSBean
		* Date of Creation:		02-JULY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		N/A
		* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
		* Purpose:				To get the instance of the session bean
		*
		********************************************************************/
		
		private ICreditNoteSBeanGeneric getSBean() {
			Object obj = null;
			try {
				obj = ControllerUtil.getGenericSessionBean("CreditNoteSBean");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return (ICreditNoteSBeanGeneric) obj;
		}
		
		/*********************************************************************
		*
		* Method Name:			execute
		* Date of Creation:		02-JULY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
		* Outputs:				java.lang.String
		* Purpose:				executes when no task is specified 
		*
		********************************************************************/
		@Override
		public String execute(HttpServletRequest request,
				HttpServletResponse response) throws Exception {
			return null;
		}
		
		/*********************************************************************
		*
		* Method Name:			show
		* Date of Creation:		02-JULY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				Show records in show page
		*
		********************************************************************/	
		public String show(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			request.getSession().setAttribute("SHOW", "show");
			ControllerUtil.setPageName(request,SHOW_PAGE_NAME);
			return "show"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			show
		* Date of Creation:		02-JULY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				Show records in show page
		*
		********************************************************************/	
		public String showApproval(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			request.getSession().setAttribute("SHOW", "approve");
			ControllerUtil.setPageName(request,SHOW_APPROVAL_PAGE_NAME);
			return "show"; // Forward name
		}
		/*********************************************************************
		*
		* Method Name:			add
		* Date of Creation:		02-JULY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the add page.
		*
		********************************************************************/
		
		public String add(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {
			
			if (actn != null) {
				bean = ((CreditNoteAction) actn).getBean();
			}
			if (bean!=null)
			{
				 CreditNoteEBean bean = new CreditNoteEBean();
				 String flag = request.getParameter("bean.marine_trafic_flag").toString();
				 bean.setMarine_trafic_flag(flag);				 
				((CreditNoteAction) actn).setBean(bean);
			}else
			{
				//request.getSession().setAttribute("_CreditNoteADD", null);
			}
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

			return "add";
			
			
		}
		
		/*********************************************************************
		*
		* Method Name:			addSave
		* Date of Creation:		02-JULY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				Object
		* Purpose:				To add a record in DataBase.
		*
		********************************************************************/
		@SuppressWarnings("unused")
		public String addSave(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			try{
			if (actn != null) {
				bean = ((CreditNoteAction) actn).getBean();
			}
						
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String agentCd = sesInfo.getUserInfo().getAgent_cd();
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			bean.setZone_id(zoneID);
			
			//beanForUpdate.setConv_date_s(bean.getConv_date_s());
			//beanForUpdate.setAgent_code(bean.getAgent_code());
			
			ControllerUtil.setAuditInfo(request, bean);
			Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"Credit Note saved successfully with  Credit Note Number :" +((String[])ret)[1]
			 + " and with Refund Order :"+((String[])ret)[2]+" and with EDI File :"+((String[])ret)[3]);
			request.getSession().setAttribute("_CreditNoteADD", ((String[])ret)[1]);	
		//	request.getSession().setAttribute("PRINT", "Yes");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		((CreditNoteAction) actn).setBean(null);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			}catch(Exception e){e.printStackTrace();}
		
		
		
			return add(request, response, actn);
		}
		
		/*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		02-JULY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the edit page.
		*
		********************************************************************/
		@SuppressWarnings("unchecked")
		public String edit(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			String strPK = (String) request.getParameter("pk");
		    CreditNoteEBean ret = (CreditNoteEBean) objLocalRemote.getByPK(strPK);
		    
		    
		    String vesselNo = ret.getVessel_no();
		       
			
			if(vesselNo==null)
			{
				ret.setVessel_name("");
				ret.setAgent("");
				ret.setMv_mt_flag("");
				
				//ret.setGrt("");
				ret.setNrt("");
				ret.setLoa("");
				ret.setVoyagestatus("C");
				
				
			}
			else{
				
								
					
					ArrayList<Object> list = (ArrayList<Object>)objLocalRemote.getVesselInfo(vesselNo);
	                for(int i=0;list!=null && i<list.size();i++)
	                {
	                	Object[] obj =(Object[])list.get(i);
	                	if(obj==null)
	                	{
	                		ret.setVessel_name("");
	            			ret.setMv_mt_flag("");
	            			ret.setGrt("");
	            			ret.setNrt("");
	            			ret.setLoa("");
	            			ret.setVoyagestatus("");
	                	}
	                	else
	                	{
	                		ret.setVessel_name(obj[0].toString());
	            			ret.setMv_mt_flag(obj[1].toString());
	            			ret.setGrt(obj[2].toString());
	            			ret.setNrt(obj[3].toString());
	            			ret.setLoa(obj[4].toString());
	            			ret.setVoyagestatus(obj[5].toString());
	                	}
	                	
	                }

					
			}
		    String partycode = ret.getParty_cd();
		    String agent_nm=(String)objLocalRemote.getAgentName(partycode);
		    ret.setAgent(agent_nm);
		    
		    String gl_code= ret.getGl_code();
		    String gl_desc=(String)objLocalRemote.getGlDescription(gl_code);
		    ret.setGl_description(gl_desc);
		    
		    DecimalFormat decim = new DecimalFormat("#0.00");
		    
	//....................... Null Handling in decimal fields:Starts...........................................// 	    
		    if(ret.getCredit_note_amt()==null)
		    {
		    	ret.setCredit_note_amt("0.00");
		    }
		    
		    if(ret.getSt_amt()==null)
		    {
		    	ret.setSt_amt("0.00");
		    }
		    
		    if(ret.getEdu_cess()==null)
		    {
		    	ret.setEdu_cess("0.00");
		    }
		    
		    if(ret.getH_edu_cess()==null)
		    {
		    	ret.setH_edu_cess("0.00");
		    }
		    
		    if(ret.getTds_amt()==null)
		    {
		    	ret.setTds_amt("0.00");
		    }
		    
		    if(ret.getGrand_tot_amt()==null)
		    {
		    	ret.setGrand_tot_amt("0.00");
		    }
		    
  //....................... Null Handling in decimal fields:ends...........................................//	
		    
		    
		    ret.setCredit_note_amt(decim.format(Double.parseDouble(ret.getCredit_note_amt()))) ;
		    //ret.setSt_amt(decim.format(Double.parseDouble(ret.getCredit_note_amt()))) ;//Commented by Soumita on 13-06-2018
		    ret.setSt_amt(decim.format(Double.parseDouble(ret.getSt_amt()))) ;//Added by Soumita on 13-06-2018
		    ret.setEdu_cess(decim.format(Double.parseDouble(ret.getEdu_cess()))) ;
		    ret.setH_edu_cess(decim.format(Double.parseDouble(ret.getH_edu_cess()))) ;
		    if(ret.getTds_amt().equals(""))
		    {
		    	
		    }else
		        ret.setTds_amt(decim.format(Double.parseDouble(ret.getTds_amt()))) ;
		    
		    ret.setGrand_tot_amt(decim.format(Double.parseDouble(ret.getGrand_tot_amt()))) ;
		    
				
			if (actn != null)
			{
				((CreditNoteAction) actn).setBean(ret);			
			}
			
			String flag=(String)request.getSession().getAttribute("SHOW");
			if(flag.equals("show"))
			{
			
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request,VIEW_PAGE_NAME);
			}
			else if(flag.equals("approve"))
			{
			  //	ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request,APPROVAL_PAGE_NAME);
			}
			return "edit";
			
			
			
		}
		
		/*********************************************************************
		*
		* Method Name:			editSave
		* Date of Creation:		02-MAY-2012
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
				bean = ((CreditNoteAction) actn).getBean();
			}
			CreditNoteEBean oldBean = (CreditNoteEBean) objLocalRemote.getByPK(bean.getCredit_note_no());
			ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
			
			Object ret = objLocalRemote.edit(bean);
			
			if (((String[])ret)[0].equals("success"))
			{
				ControllerUtil.setPageSuccessMessage(request,
						"Credit Note Approved Successfully");
			}
			else
			{		
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);
			}
			
			return showApproval(request, response, actn);
		}
		
		
		/*********************************************************************
		*
		* Method Name:			calculation
		* Date of Creation:		02-JULY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the edit page.
		*
		********************************************************************/
		@SuppressWarnings("rawtypes")
		public String calculation(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			String credit_note_amt=request.getParameter("credit_note_amt").toString();
			String st_applicable=request.getParameter("st_applicable").toString();
			
			
			Gson gson = new GsonBuilder().serializeNulls().create();
			Object param[]={credit_note_amt,st_applicable};
			ArrayList dataSet=(ArrayList)objLocalRemote.getserviceTax(param);
			request.setAttribute("AjaxData",gson.toJson(dataSet) );
			return "ajaxReturn"; // Forward name

		}
			
			
	
		
		/*********************************************************************
		*
		* Method Name:			formValidate
		* Date of Creation:		16-JUNE-2012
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
			
			 /************** Add Page **************/ 
			if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
			{
				return validateAddEdit(request, response, actn, "add");
			}
			
			
			 /************** Edit Page **************/ 
//			if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
//			{
//				return validateAddEdit(request, response, actn, "edit");
//			}
			
			
			return null;
		}
		
		/*********************************************************************
		*
		* Method Name:			validateAddEdit
		* Date of Creation:		16-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				Validate the Add/Edit Page of Country.  
		*
		********************************************************************/	
		private Object validateAddEdit(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) {
			boolean found = false;
			if (actn != null)
			{
				bean = ((CreditNoteAction) actn).getBean();
			}
			if (bean != null) {
				
				/* ***************************************
				 * Mandatory Field Validation Starts 
				 * *************************************** */
				
				if (bean.getAgent() == null || bean.getAgent().equals("") || bean.getAgent().length() <= 0) 
				{
					addFieldError("bean.agent","Agent is required");
					found = true;
				}
				
				if(bean.getMarine_trafic_flag().equals("M"))
				{
					if (bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().length() <= 0) 
					{
						addFieldError("bean.vessel_no","Vessel No is required");
						found = true;
					}
				}
				
				if (bean.getGl_description() == null || bean.getGl_description().equals("") || bean.getGl_description().length() <= 0) 
				{
					addFieldError("bean.gl_description","Income Code is required");
					found = true;
				}
										
			}
			
			if (found)
			{	
			
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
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
		* Method Name:			filteredShow
		* Date of Creation:		13-May-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				To display the records based on Show Page Filtered Parameters.  
		*
		********************************************************************/


		@SuppressWarnings("rawtypes")
		public String filteredShow(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			String flag=(String)request.getSession().getAttribute("SHOW");
	//		refund_order_no,agent,vessel_no,vessel_name,gl_code,gl_description,credit_note_amt,grand_tot_amt
			
			String refund_order_no=ControllerUtil.getFieldValueFrmFilteredSearch("refund_order_no",request);
			String agent=ControllerUtil.getFieldValueFrmFilteredSearch("agent",request);
			String vesselNo= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_no",request);
			String vesselNm =ControllerUtil.getFieldValueFrmFilteredSearch("vessel_name",request);
			String gl_code= ControllerUtil.getFieldValueFrmFilteredSearch("gl_code",request);
			String gl_description= ControllerUtil.getFieldValueFrmFilteredSearch("gl_description",request);
			String amt= ControllerUtil.getFieldValueFrmFilteredSearch("credit_note_amt",request);
			String total= ControllerUtil.getFieldValueFrmFilteredSearch("grand_tot_amt",request);
		

			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			
			String[] obArry = {
					flag,
					vesselNo,
					vesselNm,
					agent,
					gl_code,
					amt,
					total,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID(),
					refund_order_no,
					gl_description
					  };

			
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
			
			

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,CreditNoteEBean.class.getName());
			}
			
			if(flag.equals("show"))
			{
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			 // return "show"; // Forward name
			}
			else if(flag.equals("approve"))
			{
				ControllerUtil.setPageName(request, SHOW_APPROVAL_PAGE_NAME);
				//return "show"; // Forward name
			}
           
			return "show";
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
			String param=request.getParameter("paramLists");
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			Object[] params={param,zoneID};
			
			ArrayList ret = (ArrayList) objLocalRemote.lookUpVesselNumber(params);
			if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CreditNoteEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			request.setAttribute(ControllerUtil.Lookup_Disable_Value,"11###Bank A/C not Found");
			
			return "lookup"; // Forward name
		}	
		
		/*********************************************************************
		*
		* Method Name:			lookUpAgent
		* Date of Creation:		05-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				Object
		* Purpose:				To open lookup window
		*
		********************************************************************/
	
		@SuppressWarnings("rawtypes")
		public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
		{
			
			String param=request.getParameter("paramLists");
			String[] params=param.split(",");
			Object[] passingParam={params[0],params[1]};
			ArrayList ret = (ArrayList) objLocalRemote.lookUpAgent(passingParam);
			if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CreditNoteEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			request.setAttribute(ControllerUtil.Lookup_Disable_Value,"3###Bank A/C not Found");
			
			return "lookup"; // Forward name
		}	
		
		/*********************************************************************
		*
		* Method Name:			lookUpglcode
		* Date of Creation:		05-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				Object
		* Purpose:				To open lookup window
		*
		********************************************************************/
	
		@SuppressWarnings("rawtypes")
		public String lookUpglcode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
		{
			//String param=request.getParameter("paramLists");		
			ArrayList ret = (ArrayList) objLocalRemote.lookUpglcode(null);
			if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CreditNoteEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "lookup"; // Forward name
		}	
		
		public String printReport (HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
		{
			String creditNote=null;
			String flag=(String)request.getSession().getAttribute("SHOW");
			if(flag==null)
			{
				creditNote= request.getParameter("bean.credit_note_no").toString() ;
				request.getSession().setAttribute("_creditNoteNo", creditNote);
				request.getSession().setAttribute("_CreditNoteADD", null);
			}
			else if(flag.equals("show"))
			{
			   creditNote = (String) request.getParameter("pk");
			   request.getSession().setAttribute("SHOW", "approve");
			   request.getSession().setAttribute("_creditNoteNo", creditNote);
			  
			}else{ 
				creditNote = (String) request.getParameter("pk");
				if(creditNote==null||creditNote=="")
					creditNote= request.getParameter("bean.credit_note_no").toString() ;
				request.getSession().setAttribute("_creditNoteNo", creditNote);
				request.getSession().setAttribute("_CreditNoteADD", null);
				}
			
			//request.getSession().setAttribute("_creditNoteNo", creditNote);
			return "report";
			
		}
}
