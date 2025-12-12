/*********************************************************************
*
* File Name:				RentRequisitionAction.java 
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

package controller.portOperation.transaction.rentRequisition;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.vehicleTypeMaster.VSMUOMVWEBean;
import model.portOperation.transaction.rentRequisition.CalinvVcnVW183EBean;
import model.portOperation.transaction.rentRequisition.IRentRequisitionSBeanGeneric;
import model.portOperation.transaction.rentRequisition.LandTypeViewEBean;
import model.portOperation.transaction.rentRequisition.LocMasterVwEBean;
import model.portOperation.transaction.rentRequisition.PackageTypeVW182EBean;
import model.portOperation.transaction.rentRequisition.Party2VwEBean;
import model.portOperation.transaction.rentRequisition.RentRequisitionEBean;
import model.portOperation.transaction.rentRequisition.TCGNMUserVwEBean;
import model.portOperation.transaction.rentRequisition.VSMCargoMst1VwEBean;
import model.portOperation.transaction.rentRequisition.VSMCargoType1VwEBean;
import model.portOperation.transaction.rentRequisition.VSMServices1VwEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class RentRequisitionAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	
	IRentRequisitionSBeanGeneric objLocalRemote = null;
	private RentRequisitionEBean bean;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Transaction.Requisition for Allotment of Land.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Requisition for Allotment of Land.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Requisition for Allotment of Land.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Requisition for Allotment of Land.View";
	
	private ArrayList<CntCombo> dangerousCategoryTypeDesc;
	private ArrayList<CntCombo> freshAllotmentDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> rentBasisDesc;
	private ArrayList<CntCombo> OpenClosedFlagDesc;
	

	public ArrayList<CntCombo> getRentBasisDesc() {
		return rentBasisDesc;
	}
	public void setRentBasisDesc(ArrayList<CntCombo> rentBasisDesc) {
		this.rentBasisDesc = rentBasisDesc;
	}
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
		public RentRequisitionAction() {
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
		rentBasisDesc = new ArrayList<CntCombo>();
		
		dangerousCategoryTypeDesc.add(new CntCombo("Y", "Yes"));
		dangerousCategoryTypeDesc.add(new CntCombo("N", "No"));
		
		freshAllotmentDesc.add(new CntCombo("Y", "Yes"));
		freshAllotmentDesc.add(new CntCombo("N", "No"));
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		rentBasisDesc.add(new CntCombo("W", "Weekly"));
		rentBasisDesc.add(new CntCombo("M", "Monthly"));
		
		OpenClosedFlagDesc = new ArrayList<CntCombo>();
		OpenClosedFlagDesc.add(new CntCombo("OPEN", "OPEN"));
		OpenClosedFlagDesc.add(new CntCombo("COVERED", "COVERED"));
		OpenClosedFlagDesc.add(new CntCombo("ROOM", "ROOM"));
		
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
	
	private IRentRequisitionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RentRequisitionSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRentRequisitionSBeanGeneric) obj;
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
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		// Priyanka added as per instruction of suman da @ 25-04-2013 : starts //
		
		bean=new RentRequisitionEBean();
		bean.setApplication_date(new Date());
//		bean.setRent_start_date(new Date());
		
		// Priyanka added as per instruction of suman da @ 25-04-2013 : ends //
		
		ControllerUtil.multiEntryClean(request);	// M.E. *************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		
		return ControllerUtil.multiEntrySetForward(request, "add"); 	// M.E. ************
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((RentRequisitionAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		///Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
		 
		 /* Hard Code Start */
			//bean.setCreated_by("A0001");
			//bean.setCreated_on(new Date());
		/* Hard Code End */
		
		Object ret = null;		
		ret = objLocalRemote.add(bean);
						
		if (((String[])ret)[0].equals("success"))
		{	
			String id = ((String[])ret)[1];
//			ControllerUtil.setPageSuccessMessage(request,
//					"Rent Requisition Added Successfully  - <b><font color='navy'>"+id+"</font></b>");
			ControllerUtil.setPageSuccessMessage(request,
					"Rent Requisition Added Successfully  - <b>"+id+"</b>"); // Priyanka Added as per instruction of subhabrata da @ 21.03.2013
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
		}
		
		ControllerUtil.multiEntryClean(request);
		((RentRequisitionAction) actn).setBean(null);
		
		return show(request,response,actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			reportGenerate
	* Date of Creation:		17-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String reportGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		String str = strPKs.split(",")[0];
		request.getSession().setAttribute("PARAM",str );
		return "report";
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
		String party_code =ret.getParty_code();
//		String agentCategory =(String)objLocalRemote.getAgentCategory(party_code);
//		String agentCategory =ret.getAgent_category();
		if (actn != null)
		{
			((RentRequisitionAction) actn).setBean(ret);
		}
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when
		 * CALINF Approval Status will be either any of the following
		 * S ->Submit
		 * D ->Draft
		 * */
// Priyanka Commented as per instruction of subhabrata da @ 21.03.2013 : starts //
//		if(ret.getStatus_flag()!=null)
//		{
//			if( ret.getStatus_flag().equals("S") ) // Priyanka Added for resolve bug @ 21.03.2013 //
//			{
//				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//				ControllerUtil.enableViewMode(request);				
//			}
//		}
// Priyanka Commented as per instruction of subhabrata da @ 21.03.2013 : ends //
		/** Prosenjit added,as instructed by Subhabrata da. **/
		if(ret.getStatus_flag()!=null) // Priyanka Added for resolve bug @ 21.03.2013 //
		{
			if( ret.getStatus_flag().equals("A") )
			{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);				
			}
		}
		/** end of addition **/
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
			bean = ((RentRequisitionAction) actn).getBean();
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
			ControllerUtil.setPageSuccessMessage(request,"Rent Requisition Modified Successfully");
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
	* Method Name:			delete
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length > 0)
			{
				int i = 0;
				while (stPkValues.hasMoreTokens())
				 pkValArry[i++] = stPkValues.nextToken();			
			}		
			
		String[] pk = {pkValArry[0],pkValArry[1]};
		
		if(pkValArry[1].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Rent Requisition Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//				ControllerUtil.setPageSuccessMessage(request,
//								"CALINF Application Deleted Successfully");
			} 
			else {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Rent Requisition");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//				ControllerUtil.setPageErrorMessage(request, "Error:"
//						+ ((Object[]) ret)[1]);	
			}
		}
		else
		{
//			ControllerUtil.setPageErrorMessage(request, "Can not Delete this CALINF, the Application Status is not in Draft mode...");
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Can't Delete Rent Requisition...");
			al.add("Rent Requisition is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
			
		return show(request,response,actn);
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
		
		boolean found = false,nan;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((RentRequisitionAction) actn).getBean();
		}
		
		if (bean != null) {
			
			 /****************************************
			 * Mandatory Field Validation Starts  	 *
			 * ***************************************/ 
			
//			 if (bean.getApplication_no() == null || bean.getApplication_no().length() <= 0) {
//				addFieldError("bean.application_no","Application No is Required.");
//				found = true;
//			}
			
			if (bean.getApplication_date_s() == null || bean.getApplication_date_s().length() <= 0) {
				addFieldError("bean.application_date_s","Request Date is Required.");
				found = true;
			}
			
			if (bean.getParty_code() == null || bean.getParty_code().length() <= 0) {
				addFieldError("bean.party_code","Agent is Required.");
				found = true;
			}

			//Comented by Soumita on 29.03.2013 as per cargo_mom_3 //
			/*if (bean.getRent_start_date_s() == null || bean.getRent_start_date_s().length() <= 0) {
				addFieldError("bean.rent_start_date_s","Required From is Required.");
				found = true;
			}*/
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getRent_start_date(),"Rent Start Date"," MD$LUD",bean.getApplication_date(),"Request Date"); 
//			if (chkFldErrMsg != null) { addFieldError("bean.rent_start_date_s",chkFldErrMsg);
//							found = true;
//							}
// Priyanka Added as per instruction of subhabrata da @ 21.03.2013 : starts //
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}*/ //Commented by Soumita on 02.04.2013 as per instructions by Suman Da
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLocation_code(),"Land Type","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.location_code",chkFldErrMsg);
				found = true;
			}
			if(pageName.equals("add"))
			{
				if(!bean.getParty_code().equalsIgnoreCase(""))
				{
					Object ret = null;		
					ret = objLocalRemote.returnAccountNoAndBankNameStatus(bean);
					if(ret.toString()!=null)
					{
						if(!ret.toString().equalsIgnoreCase("Y"))
						{
							try {
								ControllerUtil.setPageErrorMessage(request, "Agent Account Number Or Agent Bank Name is Not present. Please contact Admin People for information updation for this Agent...");
							} catch (Exception e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}			
							found = true;
						}
					}
				}
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRent_start_date(),"Required For","PI#10"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.rent_start_date",chkFldErrMsg);
				found = true;
			}

			// Added by Soumita on 29.03.2013 as per cago_mom_3 //
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_code(),"Cargo","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.cargo_code",chkFldErrMsg);
				found = true;
			}
			// Soumita : Adding Ends //
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRequested_area(),"Area","MPF#14,5"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.requested_area",chkFldErrMsg);
				found = true;
			}
			
			/* Added By Soumita on 06.09.2013 against Issue ID - CR16JUL13_0024 */
			else{
					String[] area = getMaxMinArea(bean.getLocation_code());
					if(Integer.parseInt(bean.getRequested_area())<Integer.parseInt(area[0]) || Integer.parseInt(bean.getRequested_area())>Integer.parseInt(area[1]))
						{
							addFieldError("bean.requested_area","Area must be between "+area[0]+" and "+area[1]);
							found=true;
						}
				}
			/* Adding Ends : Soumita */
			
			/********************* License/BG Date Validation : Soumita ******************************/
			if (bean.getParty_code() != null && bean.getParty_code().length() > 0) {				
				String isPresent = objLocalRemote.isLicenseOrBGDateAvailable(bean.getParty_code(),bean.getAgent_category());
				if (isPresent != null || isPresent.length()>0 ) {
					if(!isPresent.equals("Y")){
						if(isPresent.equals("N")){
							addFieldError("bean.party_code",
								"Licence Date or BG Date or both are expired");
							found = true;
						}
						else{
							addFieldError("bean.party_code",isPresent);
							found = true;
						}
					}	
				}
			}
			/********************* License/BG Date Validation : Soumita ******************************/
			
// Priyanka Added as per instruction of subhabrata da @ 21.03.2013 : Ends //
// Priyanka Commented as per instruction of subhabrata da @ 21.03.2013 : starts //
			
//			if (bean.getRent_end_date_s() == null || bean.getRent_end_date_s().length() <= 0) {
//				addFieldError("bean.rent_end_date_s","Rent End Date  is Required.");
//				found = true;
//			}
			
//			if (bean.getNo_of_periods() == null || bean.getNo_of_periods().length() <= 0) {
//				addFieldError("bean.no_of_periods","No Of Days is Required.");
//				found = true;
//			}
			
//			if (bean.getQuantity() == null || bean.getQuantity().length() <= 0) {
//				//addFieldError("bean.quantity","Quantiy is Required.");
//				addFieldError("bean.quantity", "Quantity is Required");
//				found = true;
				
//			}System.out.println("Quantity =  "+ bean.getQuantity());
//			
//			if (bean.getUom() == null || bean.getUom().length() <= 0) {
//				addFieldError("bean.uom","UOM is Required.");
//				found = true;
//			}
			//'UOM' Field Validation Ends
		 

//			if (bean.getPackage_type_code() == null || bean.getPackage_type_code().length() <= 0) {
//				addFieldError("bean.package_type_code","Package Type is Required.");
//				found = true;
//			}
//			
//			if (bean.getVcn() == null || bean.getVcn().length() <= 0) {
//				addFieldError("bean.vcn","VCN is Required.");
//				found = true;
//			}
			
			//'Routed To' Field Validation Starts
			/*if (bean.getRouted_to() == null || bean.getRouted_to().length() <= 0) {
				addFieldError("bean.routed_to","Routed To is Required.");
				found = true;
			}*/
			//'Routed To' Field Validation Ends
		
			
			
			/* Date field Mandatory validation starts 
			if (bean.getValid_from()== null || bean.getValid_from_s()== null || bean.getValid_from_s().trim().length() <= 0) {
				addFieldError("bean.valid_from_s","Valid From Date is Required.");
				found = true;
			}
			if (bean.getValid_till()== null || bean.getValid_till_s()== null || bean.getValid_till_s().trim().length() <= 0) {
				addFieldError("bean.valid_till_s","Valid Till Date is Required.");
				found = true;
			}
			if (bean.getApplication_date()== null || bean.getApplication_date_s()== null || bean.getApplication_date_s().trim().length() <= 0) {
				addFieldError("bean.application_date_s","Application Date is Required.");
				found = true;
			}
			 Date field Mandatory validation ends */
			
			 //'Rent Start Date & Rent End Date' field validation starts 
			
//			String s= ModelUtil.dateYYYYToString(new Date());			
						
			//if(bean.getApplication_date().before(new Date())) {
		/*	if(bean.getApplication_date().compareTo(new Date()) > 0) {
			addFieldError("bean.application_date_s","Application Date should be before Current Date");
			found = true;
			}*/
			
//				if (bean.getRent_start_date()!= null && bean.getRent_end_date()!= null ){
//					if(bean.getRent_start_date().after(bean.getRent_end_date()))
//					{
//						addFieldError("bean.rent_start_date_s","Rent Start Date should be before Rent End Date");
//						found = true;
//					}
				
					
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getRent_end_date(),"Rent End Date","MD$GUD",bean.getRent_start_date(),"Rent Start Date"); 
//					if (chkFldErrMsg != null)
//						{ 
//							addFieldError("bean.rent_end_date_s",chkFldErrMsg);
//							found = true;
//							}
					
				
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getRent_end_date(),"Rent End Date"," MD$LUD",bean.getApplication_date(),"Application Date"); 
//			if (chkFldErrMsg != null) { addFieldError("bean.rent_end_date_s",chkFldErrMsg);
//							found = true;
//							}
				/*if( bean.getRent_start_date_s().equals(s)){
				System.out.println(bean.getRent_start_date_s());
				}*/
				/*else if (bean.getRent_start_date().before(new Date()) ) {
				addFieldError("bean.rent_start_date_s","Rent Start Date should not be before the Current Date");
				found = true;*/
//				else if(bean.getRent_start_date().before(bean.getApplication_date())) {
//					addFieldError("bean.rent_start_date_s","Rent Start Date should not be before Application Date");
//					found = true;
//				}
//				else if(bean.getRent_end_date().before(bean.getApplication_date())) {
//					addFieldError("bean.rent_end_date_s","Rent End Date should not be before Application Date");
//					found = true;
//				}
//			}
			
			 //'Expected Date & Time of Departure' field validation ends 
							
			
			 /****************************************
			 * Mandatory Field Validation Ends 		 *
			 * **************************************/ 
			
			/****************************************
			 * Numeric Field Validation Starts 		 *
			 * **************************************/ 
			
			//Number Field Validation Starts
			 //'No Of Periods' Field validation Starts
//			nan = false;
//			if(bean.getNo_of_periods() != null && bean.getNo_of_periods().trim().length() >0) {
//				try {
//					Long var = Long.parseLong(bean.getNo_of_periods());
//					if(var < 0)
//					{
//						addFieldError("bean.no_of_periods", "Please Enter positive value for No Of Periods");
//						found = true;
//					}
//				}
//				catch(Exception e) {
//					addFieldError("bean.no_of_periods","Enter A Number");
//					found = true;
//				}
//			}
			//'No Of Periods' Field validation Ends	
			
			//'Quantity' Field Validation Starts	
//	        if( bean.getQuantity() != null && bean.getQuantity().trim().length() > 0  )  //|| !bean.getExpected_draft().equals("")
//			{
//	        	try {
//					Long var = Long.parseLong(bean.getQuantity());
//					if(var < 0)
//					{
//						addFieldError("bean.quantity", "Please Enter positive value for Area");
//						found = true;
//					}
//					else if(bean.getQuantity().length() > 9)
//					{
//						addFieldError("bean.quantity", "Please Enter maximum 9 digits for Numeric value For Area");
//						found = true;
//					}
//	        	}
//				catch(Exception e){	
//		        try {
//					Double expDouble = Double.parseDouble(bean.getQuantity());
//					if(expDouble < 0.0)
//					{
//						addFieldError("bean.quantity", "Please Enter positive value for Quantity");
//						found = true;
//					}
//					else
//					{
//						String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
//						CharSequence inputStr = bean.getQuantity().toString();
//				        //CharSequence inputStr = "write your input string that need to be validated";
//				        Pattern pattern = Pattern.compile(rgString);
//				        Matcher matcher = null;
//				        matcher = pattern.matcher(inputStr);
//			        
//				        if (matcher.matches()) {
//			            System.out.println("Matched");
//				        } else {
//			            System.out.println("Not Matched");
//			            
//			            addFieldError("bean.quantity","Please enter in \"xxxxxxxxx.xxxxx\" Format for Decimal value");
//						found = true;				
//			        	}
//					}
//					
//				}catch(NumberFormatException ex)
//					{
//						addFieldError("bean.quantity", "Please Enter a Numeric value for Quantity");
//						found = true;
//					}
//				}	
//			}
	         //'Quantity' Field validation ends 	  
// Priyanka Commented as per instruction of subhabrata da @ 21.03.2013 : ends //	        
	        /****************************************
			 * Numeric Field Validation Ends 		 *
			 * **************************************/ 
		}
	       			
		if (found)
		{		
//			String[] gridId={"CalinfDetail_grid_id"};
//			String[] ebeanClassName={CALINFDetailEBean.class.getName()};
			
			try {
				//ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
				System.out.println(found);
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			
			return (Object) new Object[] {pageName,getFieldErrors() };
		} 
		else
		{
			return null;
		}
		

		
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
		
//		String applicationNO= request.getParameter("application_no_rs");
//		String applicationDate= request.getParameter("application_date_s_rs");
//		String applicantName= request.getParameter("applicant_name_rs");
//		String partyCode= request.getParameter("party_code_rs");
//		String rentStartDate= request.getParameter("rent_start_date_s_rs");
//		String rentEndDate= request.getParameter("rent_end_date_s_rs");
//		String noOfPeriods= request.getParameter("no_of_periods_rs");
//		String statusFlag= request.getParameter("statusFlagDesc_rs");
//		String routedTo = request.getParameter("routed_to_rs");
		
		String rentReqNo= request.getParameter("rent_req_document_no_rs");
		String applicationDate= request.getParameter("application_date_s_rs");
		String partyCode= request.getParameter("party_code_rs");
		String rentStartDate= request.getParameter("rent_start_date_rs");
		String landType= request.getParameter("location_name_rs");
		String rentBasis= request.getParameter("rentBasisDesc_rs");
		String area= request.getParameter("requested_area_rs");
		String allot_no= request.getParameter("allotment_order_no_rs");
	
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(rentReqNo == null)
		{
			rentReqNo = "";
		}
		if(applicationDate == null)
		{
			applicationDate = "";
		}		
		if(partyCode == null)
		{
			partyCode = "";
		}
		if(rentStartDate == null)
		{
			rentStartDate = "";
		}
		
		String[] obArry = {
				rentReqNo,
				applicationDate,
				partyCode,
				rentStartDate,
				landType,
				rentBasis,
				area,
				allot_no,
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
	
	@SuppressWarnings("unchecked")
	public String lookUpParty(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		System.out.print("lookUpParty");
		ArrayList<Party2VwEBean> ret = (ArrayList<Party2VwEBean>) objLocalRemote.lookUpParty(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, Party2VwEBean.class.getName());
		
			} catch (Exception e) {
				e.printStackTrace();
			}
		request.setAttribute(ControllerUtil.Lookup_Disable_Value,"3###Bank A/C not Found");
		return "lookup"; 				// Forward name
	}
	
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
				public String lookUpAutoAgent(HttpServletRequest request,
						HttpServletResponse response, Object actn) throws Exception {
				
					ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoAgent(new String[]{"agent_nm","%"+request.getParameter("term")+"%"}));
					return "ajaxReturn";
				}
	 // Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//
	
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
		
	
 // Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
			public String lookUpAutoCargo(HttpServletRequest request,
					HttpServletResponse response, Object actn) throws Exception {
			
				ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoCargo(new String[]{"cargo_cd_desc","%"+request.getParameter("term")+"%"}));
				return "ajaxReturn";
			}
 // Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//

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
	* Method Name:			lookUpPackType
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	public String lookUpPackType(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpPackType(null);
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, PackageTypeVW182EBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	public String lookUpVcn(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVcn(null);
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, CalinvVcnVW183EBean.class.getName());
				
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
	
	// Priyanka Added as per instruction of subhabrata da @ 21.03.2013 : starts //
	
	/*********************************************************************
	*
	* Method Name:			lookupVesselNo
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	@SuppressWarnings("rawtypes")
	public String lookupVesselNo(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		String params=request.getParameter("paramLists");
		ArrayList ret = (ArrayList) objLocalRemote.lookupVesselNo(new Object[] {params,zone});
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, CalinvVcnVW183EBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
	}
	
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
		public String lookUpAutoVesselNo(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
		
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
			
			ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoVesselNo(new String[]{"vessel_no","%"+request.getParameter("term")+"%","zone",zoneId}));
			return "ajaxReturn";
		}
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//
	
	/*********************************************************************
	*
	* Method Name:			lookupLandType
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	@SuppressWarnings("rawtypes")
	public String lookupLandType(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		String params=request.getParameter("paramLists");
		ArrayList ret = (ArrayList) objLocalRemote.lookupLandType(new Object[] {params,zone});
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, LandTypeViewEBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
	}
	
// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
	public String lookUpAutoLandType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoLandType(new String[]{"location_name","%"+request.getParameter("term")+"%","zone",zoneId,"open_close",request.getParameter("bean.OpenClosedFlag")}));
		return "ajaxReturn";
	}
// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//
	
// Priyanka Added as per instruction of subhabrata da @ 21.03.2013 : ends //
	public ArrayList<CntCombo> getOpenClosedFlagDesc() {
		return OpenClosedFlagDesc;
	}
	public void setOpenClosedFlagDesc(ArrayList<CntCombo> openClosedFlagDesc) {
		OpenClosedFlagDesc = openClosedFlagDesc;
	}
	
	/* Added by Soumita on 06.09.2013 as per Issue ID - CR16JUL13_0024 */
	public String[] getMaxMinArea(String loc_cd) {
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" select nvl(short_name,0) min_area,nvl(remarks,999999) max_area "+
					" from po_m_tabdet_pcs "+
					" where TABTYPE='AREA' "+
					" and DESCRIPT= '"+loc_cd+"' ";
		
		String minArea="";
		String maxArea="";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
			
			while(rs1!=null && rs1.next()){
				minArea = rs1.getString(1);
				maxArea = rs1.getString(2);
				}
			
			rs1.close();
			stmt1.close();
			pstmt.close();
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		return new String[] {minArea,maxArea};
	}
	/* Adding Ends : Soumita */
}
