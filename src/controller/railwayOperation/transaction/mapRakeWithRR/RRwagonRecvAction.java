package controller.railwayOperation.transaction.mapRakeWithRR;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.transaction.mapRakeWithRR.IRRwagonRecvSBeanGeneric;
import model.railwayOperation.transaction.mapRakeWithRR.RRwagonRecvEBean;
import model.railwayOperation.transaction.railReceipt.RailReceiptEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.util.SessionInfo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class RRwagonRecvAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	
	IRRwagonRecvSBeanGeneric objLocalRemote = null;
	private RRwagonRecvEBean bean;
	
	private static final String  ADD_PAGE_NAME="Railway Operation.Transaction.Map Rake With RR.Add";
	private static final String EDIT_PAGE_NAME="Railway Operation.Transaction.Map Rake With RR.Edit";
	private static final String VIEW_PAGE_NAME="Railway Operation.Transaction.Map Rake With RR.View";
	private static final String SHOW_PAGE_NAME="Railway Operation.Transaction.Map Rake With RR.Show";
	
	
	public RRwagonRecvAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
		
	}
		/*********************************************************************
		*
		* Method Name:			populateDropDown
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		N/A
		* Outputs:				java.lang.String
		* Purpose:				Populates the drop down list
		*
		********************************************************************/
		
		public String populateDropDown() {
			
			
			return null;
		}
		
		/*********************************************************************
		*
		* Method Name:			getSBean
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		N/A
		* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
		* Purpose:				To get the instance of the session bean
		*
		********************************************************************/
		
		private IRRwagonRecvSBeanGeneric getSBean() {
			Object obj = null;
			try {
				obj = ControllerUtil.getGenericSessionBean("RRwagonRecvSBean");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return (IRRwagonRecvSBeanGeneric) obj;
		}
		
		/*********************************************************************
		*
		* Method Name:			show
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				Show records in show page
		*
		********************************************************************/
		
		public String show(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			return "show"; // Forward name

		}
		
		/*********************************************************************
		*
		* Method Name:			add
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the add page.
		*
		********************************************************************/
		
		public String add(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {	
			
			showForAdd(request, response);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

			return "add";
		}
		
		
		/*********************************************************************
		*
		* Method Name:			addSave
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				Object
		* Purpose:				To add a record in DataBase.
		*
		********************************************************************/
		public String addSave(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			if (actn != null) {
				bean = ((RRwagonRecvAction) actn).getBean();
				
			}

			ControllerUtil.setAuditInfo(request, bean);

			Object ret = objLocalRemote.add(bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Map Rake with RR Added Successfully");
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);			
			}
			
			((RRwagonRecvAction) actn).setBean(null);
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			
			showForAdd(request, response);
			
			return "add"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the edit page.
		*
		********************************************************************/
		
		public String edit(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {
	       
			String strPK = (String) request.getParameter("pk");
					
			RRwagonRecvEBean ret = (RRwagonRecvEBean) objLocalRemote.getByPK(strPK);
			
			if (actn != null)
			{
				((RRwagonRecvAction) actn).setBean(ret);			
			}
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return "edit";
		}
		
		/*********************************************************************
		*
		* Method Name:			editSave
		* Date of Creation:		23-MAY-2012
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
				bean = ((RRwagonRecvAction) actn).getBean();
			}
			RRwagonRecvEBean oldBean = (RRwagonRecvEBean) objLocalRemote.getByPK(bean.getRake_no());
			ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
			
			Object ret = objLocalRemote.edit(bean);
			
			if (((String[])ret)[0].equals("success"))
			{
				ControllerUtil.setPageSuccessMessage(request,
						"Map Rake with RR Modified Successfully");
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
		* Method Name:			execute
		* Date of Creation:		23-MAY-2012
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
		* Method Name:			showForAdd
		* Date of Creation:		21-MAY-2012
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
				ControllerUtil.setShowPageGridData(request,null,ret,RRwagonRecvEBean.class.getName());
			
			return "add"; // Forward name
		}

		/*********************************************************************
		*
		* Method Name:			formValidate
		* Date of Creation:		23-MAY-2012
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
			
			return null;
		}

		
		/*********************************************************************
		*
		* Method Name:			validateAddEdit
		* Date of Creation:		21-MAY-2012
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
			String chkFldErrMsg = null;
			
			if (actn != null)
			{
				bean = ((RRwagonRecvAction) actn).getBean();
			}

			if (bean != null)
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRake_no(),"Rake","M");
				if (chkFldErrMsg != null)
				{				
					addFieldError("bean.rake_no",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRr_no(),"RR","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.rr_no",chkFldErrMsg);
					found = true;
				}
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRr_dt(),"RR Date","MD",null,null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.rr_dt_s",chkFldErrMsg);
					found = true;
				}
				
			}	
			if (found)
			{	
				try 
				{
					showForAdd(request, response);
				} 	catch (Exception e) 
				{
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return (Object) new Object[] { pageName, getFieldErrors() };
			} 
			else
			{
				return null;
			}
			
	}// End of Class.

		/*********************************************************************
		*
		* Method Name:			delete
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				Object
		* Purpose:				To open lookup window
		*
		********************************************************************/
		
		public String delete(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception 
		{
			String strPKs = (String) request.getParameter("pk");
			Object ret =null;
			ret = objLocalRemote.delete(strPKs);
			if(ret==null){
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Record Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			}
			else if (((String[])ret)[0].equals("success")) {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Record Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Cannot Deleted Record");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
			
			return show(request,response,actn);
		}
		/*********************************************************************
		*
		* Method Name:			lookUpRake
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				Object
		* Purpose:				To open lookup window
		*
		********************************************************************/
		
		public String lookUpRake(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
		{
			String params=request.getParameter("paramLists");
			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpRake(params);
			if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, RakeGenerationHdrEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookUpRR
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				Object
		* Purpose:				To open lookup window
		*
		********************************************************************/
		
		public String lookUpRR(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
		{
			
			String params=request.getParameter("paramLists");
			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpRR(params);
			if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, RailReceiptEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookUpAgent
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				Object
		* Purpose:				To open lookup window
		*
		********************************************************************/
		
		public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
		{
			
			String params=request.getParameter("paramLists");
			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgent(params);
			if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "lookup"; // Forward name
		}
		
		
		/*********************************************************************
		*
		* Method Name:			filteredShow
		* Date of Creation:		3-May-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				To display the records based on Show Page Filtered Parameters.  
		*
		********************************************************************/
		
		
		public String filteredShow(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			String agentNm= request.getParameter("agentNm_rs");
			String rakeNo= request.getParameter("rake_no_rs");
			String arrivalDt= request.getParameter("arrvial_dt_s_rs");
			String rrNo= request.getParameter("rr_no_rs");
			String rrDt = request.getParameter("rr_dt_s_rs");
			
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			
			String[] obArry = {
					agentNm,
					rakeNo,
					arrivalDt,
					rrNo,
					rrDt,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
			
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,RRwagonRecvEBean.class.getName());
			}
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			return "show"; // Forward name

		}
		
		public RRwagonRecvEBean getBean() {
			return bean;
		}
		public void setBean(RRwagonRecvEBean bean) {
			this.bean = bean;
		}




}
