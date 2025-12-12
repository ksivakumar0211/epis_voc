/*********************************************************************
*
* File Name:				RentRequisitionApprovalAction.java 
* Date of Creation:		    03-july-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Country Page's request 
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/
package controller.portOperation.transaction.rentRequisitionApproval;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.rentRequisitionApproval.IRentRequisitionApprovalSBeanGeneric;

import model.portOperation.transaction.rentRequisition.RentRequisitionEBean;
import model.portOperation.master.vehicleTypeMaster.VSMUOMVWEBean;
import model.portOperation.transaction.rentRequisition.LocMasterVwEBean;
import model.portOperation.transaction.rentRequisition.Party2VwEBean;
import model.portOperation.transaction.rentRequisition.TCGNMUserVwEBean;
import model.portOperation.transaction.rentRequisition.VSMCargoMst1VwEBean;
import model.portOperation.transaction.rentRequisition.VSMCargoType1VwEBean;
import model.portOperation.transaction.rentRequisition.VSMServices1VwEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class RentRequisitionApprovalAction extends CommonActionHandler {
	
private static final long serialVersionUID = 1L;
	
	IRentRequisitionApprovalSBeanGeneric objLocalRemote = null;
	private RentRequisitionEBean bean;
	
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Rent Requisition Approval.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Rent Requisition Approval.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Rent Requisition Approval.View";
	
	private ArrayList<CntCombo> dangerousCategoryTypeDesc;
	private ArrayList<CntCombo> freshAllotmentDesc;
	private ArrayList<CntCombo> statusFlagDesc;


	public ArrayList<CntCombo> getDangerousCategoryTypeDesc() {
		return dangerousCategoryTypeDesc;
	}
	public void setDangerousCategoryTypeDesc(
			ArrayList<CntCombo> dangerousCategoryTypeDesc) {
		this.dangerousCategoryTypeDesc = dangerousCategoryTypeDesc;
	}
	public ArrayList<CntCombo> getFreshAllotmentDesc() {
		return freshAllotmentDesc;
	}
	public void setFreshAllotmentDesc(ArrayList<CntCombo> freshAllotmentDesc) {
		this.freshAllotmentDesc = freshAllotmentDesc;
	}
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	public RentRequisitionEBean getBean() {
		return bean;
	}
	public void setBean(RentRequisitionEBean bean) {
		this.bean = bean;
	}
	
	//Default Constructor
		public RentRequisitionApprovalAction() {
			super();
			populateDropDown();
			objLocalRemote = getSBean();
		}

		/*********************************************************************
		*
		* Method Name:			populateDropDown
		* Date of Creation:		07-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		N/A
		* Outputs:				java.lang.String
		* Purpose:				Populates the drop down list
		*
		********************************************************************/
			
		public String populateDropDown() {
			
			dangerousCategoryTypeDesc = new ArrayList<CntCombo>();
			freshAllotmentDesc = new ArrayList<CntCombo>();
			statusFlagDesc = new ArrayList<CntCombo>();
			
			dangerousCategoryTypeDesc.add(new CntCombo("Y", "Yes"));
			dangerousCategoryTypeDesc.add(new CntCombo("N", "No"));
			
			freshAllotmentDesc.add(new CntCombo("Y", "Yes"));
			freshAllotmentDesc.add(new CntCombo("N", "No"));
			
			/*statusFlagDesc.add(new CntCombo("D", "Draft"));*/
			statusFlagDesc.add(new CntCombo("S", "Submit"));
			statusFlagDesc.add(new CntCombo("A", "Approved"));
			statusFlagDesc.add(new CntCombo("R", "Rejected"));
			statusFlagDesc.add(new CntCombo("T", "Return"));
			statusFlagDesc.add(new CntCombo("N", "Pending"));
			
			return null;
			
		}
		
		/*********************************************************************
		*
		* Method Name:			getSBean
		* Date of Creation:		07-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		N/A
		* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
		* Purpose:				To get the instance of the session bean
		*
		********************************************************************/
		
		private IRentRequisitionApprovalSBeanGeneric getSBean() {
			Object obj = null;
			try {
				obj = ControllerUtil.getGenericSessionBean("RentRequisitionApprovalSBean");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return (IRentRequisitionApprovalSBeanGeneric) obj;
		}
		
		/*********************************************************************
		*
		* Method Name:			execute
		* Date of Creation:		07-MAY-2012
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
		* Method Name:			show
		* Date of Creation:		27-APR-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				Show records in show page
		*
		********************************************************************/	
		public String show(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
					
			String[] obArry = {
						sesInfo.getUserInfo().getUser_id(),
						sesInfo.getUserInfo().getAgent_cd(),
						sesInfo.getUserInfo().getSelectedZoneID()					
						  };
			
			@SuppressWarnings("rawtypes")
			//ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
			ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
			//Object ret = (CALINFHeaderEBean)ret1;
			
			
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,CALINFHeaderEBean.class.getName());
			}*/
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			
			return "show"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		28-JUL-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the edit page.
		*
		********************************************************************/
		public String edit(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			String strPKs = (String) request.getParameter("pk");
			StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
			String[] pkValArry = new String[stPkValues.countTokens()];
			if(pkValArry.length > 0)
			{
				int i = 0;
				while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
			}
			ControllerUtil.multiEntryClean(request); // M.E. ***********
			
			RentRequisitionEBean ret = (RentRequisitionEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			if (actn != null)
			{
				((RentRequisitionApprovalAction) actn).setBean(ret);
			}
			
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
			/* Open Edit Page in View Mode Only when
			 * CALINF Approval Status will be either any of the following
			 * S ->Submit
			 * D ->Draft
			 * */
			
			if( ret.getStatus_flag().equals("A") )
			{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);				
			}
			return ControllerUtil.multiEntrySetForward(request, "edit"); // M.E. ***********
		}
		
		/*********************************************************************
		*
		* Method Name:			editSave
		* Date of Creation:		05-AUG-2011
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
				bean = ((RentRequisitionApprovalAction) actn).getBean();
			}
			RentRequisitionEBean oldBean = (RentRequisitionEBean) objLocalRemote.getByPK(new String[]{bean.getRent_req_document_no(),bean.getRent_req_amend_no()});
			ControllerUtil.refheshAuditInfo(request, bean, oldBean);
			
			///Added for ZONE-Id
			ControllerUtil.setAuditInfo(request, bean);
		
			 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			 String agentCd = sesInfo.getUserInfo().getAgent_cd();
			 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			 bean.setZone_id(zoneID);		
			///End
			 
			Object ret = objLocalRemote.edit(bean);
					
			if (((String[])ret)[0].equals("success"))
			{
				ControllerUtil.setPageSuccessMessage(request,"Rent Requisition Approval Modified Successfully");
			}
			else
			{		
				ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				return edit(request, response, actn);
			}
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			return show(request, response, actn);
		}
		
		/*********************************************************************
		*
		* Method Name:			formValidate
		* Date of Creation:		03-july-2012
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
			/*if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
			{
				return validateAddEdit(request, response, actn, "add");
			}*/
			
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
		* Date of Creation:		08-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				Validate the Add/Edit Page of Country.  
		*
		********************************************************************/	
		private Object validateAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
			// TODO Auto-generated method stub
			
			return null;	
		}
		
		/*********************************************************************
		*
		* Method Name:			filteredShow
		* Date of Creation:		21-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				To display the records based on Show Page Filtered Parameters.  
		*
		********************************************************************/	
		public String filteredShow(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			String applicationNO= request.getParameter("application_no_rs");
			String applicationDate= request.getParameter("application_date_s_rs");
			String applicantName= request.getParameter("applicant_name_rs");
			String partyCode= request.getParameter("party_code");
			String rentStartDate= request.getParameter("rent_start_date_s_rs");
			String rentEndDate= request.getParameter("rent_end_date_s_rs");
			String noOfPeriods= request.getParameter("no_of_periods_rs");
			String statusFlag= request.getParameter("statusFlagDesc_rs");
			String routedTo = request.getParameter("routed_to_rs");
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			
			if(applicationNO == null)
			{
				applicationNO = "";
			}
			if(applicationDate == null)
			{
				applicationDate = "";
			}		
			if(applicantName == null)
			{
				applicantName = "";
			}
			if(partyCode == null)
			{
				partyCode = "";
			}
			if(rentStartDate == null)
			{
				rentStartDate = "";
			}
			if(rentEndDate == null)
			{
				rentEndDate = "";
			}		
			if(noOfPeriods == null)
			{
				noOfPeriods = "";
			}		
			if(statusFlag == null)
			{
				statusFlag = "";
			}
			if(routedTo == null)
			{
				routedTo = "";
			}
			
			String[] obArry = {
					applicationNO,
					applicationDate,
					applicantName,
					partyCode,
					rentStartDate,
					rentEndDate,
					noOfPeriods,
					statusFlag,
					routedTo,			
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID()
					  };	
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,RentRequisitionEBean.class.getName());
			}
			
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			return "show"; // Forward name

		}
		
		/*********************************************************************
		*
		* Method Name:			lookUpParty
		* Date of Creation:		03-july-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Voyage lookup table.
		*
		********************************************************************/
		
		public String lookUpParty(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			@SuppressWarnings("rawtypes") 
			ArrayList ret = (ArrayList) objLocalRemote.lookUpParty(null);
			
			if (ret != null)
				try {
				ControllerUtil.setLookupResult(request, response, ret, Party2VwEBean.class.getName());
			
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; 				// Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookUpService
		* Date of Creation:		03-july-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Voyage lookup table.
		*
		********************************************************************/
			
		public String lookUpService(HttpServletRequest request,
					HttpServletResponse response, Object actn) throws Exception {

			@SuppressWarnings("rawtypes") 
			ArrayList ret = (ArrayList) objLocalRemote.lookUpService(null);
			
			if (ret != null)
				try {
				ControllerUtil.setLookupResult(request, response, ret, VSMServices1VwEBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
			
		}
			
		/*********************************************************************
		*
		* Method Name:			lookUpCargoType
		* Date of Creation:		03-july-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Voyage lookup table.
		*
		********************************************************************/
				
		public String lookUpCargoType(HttpServletRequest request,
						HttpServletResponse response, Object actn) throws Exception {

			@SuppressWarnings("rawtypes") 
			ArrayList ret = (ArrayList) objLocalRemote.lookUpCargoType(null);
					
				if (ret != null)
					try {
					ControllerUtil.setLookupResult(request, response, ret, VSMCargoType1VwEBean.class.getName());
					
					} catch (Exception e) {
						e.printStackTrace();
					}
				return "lookup"; 				// Forward name
				
		}
				
					
		/*********************************************************************
		*
		* Method Name:			lookUpCargo
		* Date of Creation:		03-july-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Voyage lookup table.
		*
		********************************************************************/
					
		public String lookUpCargo(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {

			@SuppressWarnings("rawtypes") 
			ArrayList ret = (ArrayList) objLocalRemote.lookUpCargo(null);
						
				if (ret != null)
					try {
					ControllerUtil.setLookupResult(request, response, ret, VSMCargoMst1VwEBean.class.getName());
						
					} catch (Exception e) {
						e.printStackTrace();
					}
					return "lookup"; 				// Forward name
					
		}
								

		/*********************************************************************
		*
		* Method Name:			lookUpLocMaster
		* Date of Creation:		03-july-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Voyage lookup table.
		*
		********************************************************************/
			
		public String lookUpLocMaster(HttpServletRequest request,
								HttpServletResponse response, Object actn) throws Exception {

			@SuppressWarnings("rawtypes") 
			ArrayList ret = (ArrayList) objLocalRemote.lookUpLocMaster(null);
							
				if (ret != null)
					try {
						ControllerUtil.setLookupResult(request, response, ret, LocMasterVwEBean.class.getName());
					
					} catch (Exception e) {
						e.printStackTrace();
					}
					return "lookup"; 				// Forward name
				
		}
		
		/*********************************************************************
		*
		* Method Name:			lookUpUom
		* Date of Creation:		03-july-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Voyage lookup table.
		*
		********************************************************************/
			
		public String lookUpUom(HttpServletRequest request,
								HttpServletResponse response, Object actn) throws Exception {

			@SuppressWarnings("rawtypes") 
			ArrayList ret = (ArrayList) objLocalRemote.lookUpUom(null);
							
				if (ret != null)
					try {
						ControllerUtil.setLookupResult(request, response, ret, VSMUOMVWEBean.class.getName());
					
					} catch (Exception e) {
						e.printStackTrace();
					}
					return "lookup"; 				// Forward name
				
		}
		
		/*********************************************************************
		*
		* Method Name:			lookUpRoute
		* Date of Creation:		03-july-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Voyage lookup table.
		*
		********************************************************************/
			
		public String lookUpRoute(HttpServletRequest request,
								HttpServletResponse response, Object actn) throws Exception {

			@SuppressWarnings("rawtypes") 
			ArrayList ret = (ArrayList) objLocalRemote.lookUpRoute(null);
							
				if (ret != null)
					try {
						ControllerUtil.setLookupResult(request, response, ret, TCGNMUserVwEBean.class.getName());
					
					} catch (Exception e) {
						e.printStackTrace();
					}
					return "lookup"; 				// Forward name
				
		}
		
}
