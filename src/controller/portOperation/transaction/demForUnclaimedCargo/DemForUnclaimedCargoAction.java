package controller.portOperation.transaction.demForUnclaimedCargo;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.demForUnclaimedCargo.DemForUnclaimedCargoActualDetEBean;
import model.portOperation.transaction.demForUnclaimedCargo.DemForUnclaimedCargoAssessDetEBean;
import model.portOperation.transaction.demForUnclaimedCargo.DemForUnclaimedCargoHdrEBean;
import model.portOperation.transaction.demForUnclaimedCargo.IDemForUnclaimedCargoSBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.DemForUnclaimedCargoViewEBean;

import model.view.PortAssessmentCargoContainerViewEBean;
import model.view.PortAssessmentLocationTypeViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;
import controller.common.pageControl.CntCombo;
import controller.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class DemForUnclaimedCargoAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	IDemForUnclaimedCargoSBean  objLocalRemote = null;
	
	private DemForUnclaimedCargoHdrEBean bean;
	private DemForUnclaimedCargoActualDetEBean actDetailBean;
	private DemForUnclaimedCargoAssessDetEBean assDetailBean;
	
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Demurrage For Unclaimed Cargo.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Demurrage For Unclaimed Cargo.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Demurrage For Unclaimed Cargo.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Demurrage For Unclaimed Cargo.Show";
	
	private ArrayList<CntCombo> ddCashChequeDesc;
	private ArrayList<CntCombo> actDdCashChequeDesc;
	private ArrayList<CntCombo> rfndDdCashChequeDesc;
	private ArrayList<CntCombo> statusDesc;
	
	public DemForUnclaimedCargoHdrEBean getBean() {
		return bean;
	}

	public void setBean(DemForUnclaimedCargoHdrEBean bean) {
		this.bean = bean;
	}

	public DemForUnclaimedCargoActualDetEBean getActDetailBean() {
		return actDetailBean;
	}

	public void setActDetailBean(DemForUnclaimedCargoActualDetEBean actDetailBean) {
		this.actDetailBean = actDetailBean;
	}

	public DemForUnclaimedCargoAssessDetEBean getAssDetailBean() {
		return assDetailBean;
	}

	public void setAssDetailBean(DemForUnclaimedCargoAssessDetEBean assDetailBean) {
		this.assDetailBean = assDetailBean;
	}

	public ArrayList<CntCombo> getDdCashChequeDesc() {
		return ddCashChequeDesc;
	}

	public void setDdCashChequeDesc(ArrayList<CntCombo> ddCashChequeDesc) {
		this.ddCashChequeDesc = ddCashChequeDesc;
	}

	public ArrayList<CntCombo> getActDdCashChequeDesc() {
		return actDdCashChequeDesc;
	}

	public void setActDdCashChequeDesc(ArrayList<CntCombo> actDdCashChequeDesc) {
		this.actDdCashChequeDesc = actDdCashChequeDesc;
	}

	public ArrayList<CntCombo> getRfndDdCashChequeDesc() {
		return rfndDdCashChequeDesc;
	}

	public void setRfndDdCashChequeDesc(ArrayList<CntCombo> rfndDdCashChequeDesc) {
		this.rfndDdCashChequeDesc = rfndDdCashChequeDesc;
	}

	public ArrayList<CntCombo> getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
		this.statusDesc = statusDesc;
	}

	public DemForUnclaimedCargoAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		ddCashChequeDesc = new ArrayList<CntCombo>();
		actDdCashChequeDesc = new ArrayList<CntCombo>();
		rfndDdCashChequeDesc = new ArrayList<CntCombo>();
		statusDesc = new ArrayList<CntCombo>();
		
		ddCashChequeDesc.add(new CntCombo("D", "DD")); 
		ddCashChequeDesc.add(new CntCombo("C", "Cash"));
		ddCashChequeDesc.add(new CntCombo("Q", "Cheque"));
		
		actDdCashChequeDesc.add(new CntCombo("D", "DD")); 
		actDdCashChequeDesc.add(new CntCombo("C", "Cash"));
		actDdCashChequeDesc.add(new CntCombo("Q", "Cheque"));
		
		
		rfndDdCashChequeDesc.add(new CntCombo("C", "Cash"));
		rfndDdCashChequeDesc.add(new CntCombo("D", "DD")); 
		rfndDdCashChequeDesc.add(new CntCombo("Q", "Cheque"));
		
		statusDesc.add(new CntCombo("D", "Draft")); 
		statusDesc.add(new CntCombo("S", "Submit"));
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				 model.portOperation.transaction.cargologsheet.ICargoLodSheetSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IDemForUnclaimedCargoSBean getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DemForUnclaimedCargoSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDemForUnclaimedCargoSBean) obj;
	}

	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		28-SEP-2012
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
	* Method Name:			add
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);		// M.E. *************
		bean = new DemForUnclaimedCargoHdrEBean();
		
		String bill_no = objLocalRemote.getBillNo();
		System.out.println(bill_no);
		bean.setBill_no(bill_no);
		bean.setAppl_name("IA_EA");
		bean.setApplNameDesc("Import/Export Application");
		bean.setService_code("S/27");
		bean.setService_code_name("DEMURRAGE");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. **************
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		if (actn != null) {
			bean = ((DemForUnclaimedCargoAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
		// Actual Detail Part: Collecting detail values from Corresponding Grid
		@SuppressWarnings("rawtypes")
		ArrayList actDtl = ControllerUtil.multiEntryCollectAll("ACTUAL_DETAIL_GRID",request);// M.E. ************************
		
		// Detail Part: Setting values in Corresponding ArrayList decleared in header entity bean
		bean.setActualDetailEBean(actDtl);
		
		
		// Assessment Detail Part: Collecting detail values from Corresponding Grid
		@SuppressWarnings("rawtypes")
		ArrayList assmntDtl = ControllerUtil.multiEntryCollectAll("ASSESSMENT_DETAIL_GRID",request);// M.E. ************************
				
		// Detail Part: Setting values in Corresponding ArrayList decleared in header entity bean
		bean.setAssessmentDetailEBean(assmntDtl);
		
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success")) {
			String msg = procedureCall(bean,((String[])ret)[1]);
			if(msg.equals("success"))
				ControllerUtil.setPageSuccessMessage(request,"Demurrage For Unclaimed Cargo Added Successfully");
			else
				ControllerUtil.setPageErrorMessage(request, "Error: "+ "Procedure Call Failed");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"ACTUAL_DETAIL_GRID,ASSESSMENT_DETAIL_GRID"};
				String ebeanClassName[]={DemForUnclaimedCargoActualDetEBean.class.getName(),DemForUnclaimedCargoAssessDetEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		((DemForUnclaimedCargoAction) actn).setBean(null);
		return show(request,response,actn);	//"add"; // Forward name
	}
	
	public String procedureCall(Object obj,String Pk){
		Connection conn = null;
		CallableStatement cs = null;
		
		try {
			DemForUnclaimedCargoHdrEBean header=(DemForUnclaimedCargoHdrEBean) obj;
			String currentDate = ModelUtil.dateYYYYToString(new Date());
			
			conn = ModelUtil.getDSConnection();
			cs = conn.prepareCall("{call PO_PROCESS_PKG.PROC_DEMURRAGE_ENDORSEMENT(?,?,?,?,?,?,?,?)}");
			cs.setString(1, Pk);
			cs.setString(2, currentDate);
			cs.setString(3, header.getBill_to_party_id());
			cs.setString(4, header.getZone_id());
			cs.setString(5, "D");
			cs.setString(6, header.getAppl_no());
			cs.setString(7, header.getAppl_type());
			cs.setString(8, header.getCreated_by());
			cs.execute();
			cs.close();
			conn.close();
			return ("success");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			try {
				cs.close();
				conn.close();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			
			/* Added by Soumita for Error handling */
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			/* Adding Ends : Soumita */
			
			return null;
		}
		
	}
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
       
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-SEP-2012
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
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String appName =(String) request.getParameter("applNameDesc_rs");
		String vcn =(String) request.getParameter("vcn_rs");
		String vesselNo =(String) request.getParameter("vessel_no_rs");
		String vesselName =(String) request.getParameter("vessel_name_rs");
		String agent =(String) request.getParameter("agent_customer_name_rs");
		String billToParty =(String) request.getParameter("bill_to_party_name_rs");
		String status =(String) request.getParameter("statusDesc_rs");
		
		if(appName==null)
			appName="";
		if(vcn==null)
			vcn="";
		if(vesselNo==null)
			vesselNo="";
		if(vesselName==null)
			vesselName="";
		if(agent==null)
			agent="";
		if(billToParty==null)
			billToParty="";
		if(status==null)
			status="";
		
		String[] param={appName,vcn,vesselNo,vesselName,agent,billToParty,status};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,DemForUnclaimedCargoHdrEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes" })
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		DemForUnclaimedCargoHdrEBean ret = (DemForUnclaimedCargoHdrEBean) objLocalRemote.getByPK(pkValArry[0]);
		
		ret.setAppl_name("IA_EA");
		ret.setApplNameDesc("Import/Export Application");
		ret.setService_code("S/27");
		ret.setService_code_name("DEMURRAGE");
		
		if (actn != null)
			((DemForUnclaimedCargoAction)actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Detail Tabs
		ArrayList actualDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getActualDetailEBean().toArray(), DemForUnclaimedCargoActualDetEBean.class.getName());
		
		ArrayList assesmntDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAssessmentDetailEBean().toArray(), DemForUnclaimedCargoAssessDetEBean.class.getName());
		
		ret.setActualDetailEBean(null);
		ret.setAssessmentDetailEBean(null);
		
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "ACTUAL_DETAIL_GRID",actualDtlList,DemForUnclaimedCargoActualDetEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "ASSESSMENT_DETAIL_GRID",assesmntDtlList,DemForUnclaimedCargoAssessDetEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("ACTUAL_DETAIL_GRID", request, actualDtlList,actn);
		ControllerUtil.multiEntryArrangeAll("ASSESSMENT_DETAIL_GRID", request, assesmntDtlList,actn);
		
		
		if(ret.getStatus_flag().equals("S"))
			ControllerUtil.enableViewMode(request);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ArrayList actDtlList =ControllerUtil.multiEntryCollectAll("ACTUAL_DETAIL_GRID",request);
		bean.setActualDetailEBean(actDtlList);
		
		ArrayList assDtlList =ControllerUtil.multiEntryCollectAll("ASSESSMENT_DETAIL_GRID",request);
		bean.setAssessmentDetailEBean(assDtlList);
		
		if (actn != null) {
			bean = ((DemForUnclaimedCargoAction) actn).getBean();
		}
		
		String pk = bean.getRef_endorsement_no();
		DemForUnclaimedCargoHdrEBean oldBean = (DemForUnclaimedCargoHdrEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		oldBean.setStatus_flag(bean.getStatus_flag());
		oldBean.setModified_by(bean.getModified_by());
		oldBean.setModified_on(bean.getModified_on());
		
		
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
//		bean.setZone_id(zoneID);
		
		
		Object ret = objLocalRemote.edit(oldBean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Demurrage Endorsement Updated Successfully ");
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		String strPKs = (String) request.getParameter("pk");
		Object ret =null;
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		if(pkValArry[0].equals("S"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Only Draft Records can be Deleted");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else
		{
			ret = objLocalRemote.delete(pkValArry[0]);
			
			if(ret==null){
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Demurrage For Unclaimed Cargo Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			}
			else if (((String[])ret)[0].equals("success")) {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Demurrage For Unclaimed Cargo Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {
	
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Cannot Deleted Record");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		}
		
		return show(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		if (vTask.equals("addSave")) 
		{
			if (actn != null) {
				bean = ((DemForUnclaimedCargoAction) actn).getBean();
			}
			boolean found = false;
			String chkFldErrMsg = null;
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAppl_no(),"Application Number", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.appl_no", chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_cont_type_name(),"Cargo/Container Type", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.cargo_cont_type_name", chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPayment_mode_desc(),"Payment Mode", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.payment_mode_desc", chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getBill_to_party_name(),"Bill To Party", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.bill_to_party_name", chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLocation_type_name(),"Location Type", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.location_type_name", chkFldErrMsg);
				found = true;
			}
			
			if(bean.getRef_refund_dd_cash_chq_flg() != null){
			if(bean.getRef_refund_dd_cash_chq_flg().equals("Q"))
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_refund_inst_no(),"Instrument No.", "M");
				if (chkFldErrMsg != null) {
					addFieldError("bean.ref_assess_inst_no", chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_refund_inst_date(),"Instrument Date", "M", null,null);
				if (chkFldErrMsg != null) {
					addFieldError("bean.ref_assess_inst_date_s", chkFldErrMsg);
					found = true;
				}
			}
			}
			
			if (found)
			{	
				return (Object) new Object[] { "add", getFieldErrors() };
			} 
			else
			{
				return null;
			}

		}
		return null;
	}	
	
	
	//For Actual Details Page starts
	
		/*********************************************************************
		*
		* Method Name:			okClickForAddActualDetail
		* Date of Creation:		07-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
		*
		********************************************************************/	
		
		public String okClickForAddActualDetail(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception 
		{
			ControllerUtil.multiEntrySetForward(request,"add");
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			String ret = okClickForActualDetail(request,response,actn);
			return ret;
			
		}
		
		/*********************************************************************
		*
		* Method Name:			okClickForEditActualDetail
		* Date of Creation:		07-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				OK button clicked on Conventional Edit Page
		*
		********************************************************************/	
		
		public String okClickForEditActualDetail(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"edit");
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			String ret = okClickForActualDetail(request,response,actn);
			return ret;
			
		}
		
		/*********************************************************************
		*
		* Method Name:			okClickForActualDetail
		* Date of Creation:		07-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				
		*
		********************************************************************/	
		
		private String okClickForActualDetail(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception 
		{
			actDetailBean = ((DemForUnclaimedCargoAction) actn).getActDetailBean();
			
			String otherGrid[]={"ASSESSMENT_DETAIL_GRID"};
			String otherEbean[]={DemForUnclaimedCargoAssessDetEBean.class.getName()};
			
			ControllerUtil.multiEntryAddEdit(actn,actDetailBean,"ACTUAL_DETAIL_GRID",request,
					DemForUnclaimedCargoActualDetEBean.class.getName(),null,null,null);	// M.E.
							
			((VesselAssesmentOfChargeAction) actn).setVesselDetailBean(null);
			ControllerUtil.setActiveTag(request, "1");
			
			return ControllerUtil.multiEntryGetForward(request);	//M.E.
		}	
		
		/*********************************************************************
		*
		* Method Name:			onGridClickForActualDetail
		* Date of Creation:		07-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When data selected from grid on CargoList page
		*
		********************************************************************/
		public String onGridClickForActualDetail(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception 
		{
			ControllerUtil.multiEntryGet(actn, ((DemForUnclaimedCargoAction)actn).getActDetailBean(), "ACTUAL_DETAIL_GRID", "bean", "actDetailBean", request);
			
			ControllerUtil.setActiveTag(request, "2");
			
						
			String otherGrid[]={"ASSESSMENT_DETAIL_GRID"};
			String otherEbean[]={DemForUnclaimedCargoAssessDetEBean.class.getName()};
			
			// Added for View-mode 			
			DemForUnclaimedCargoHdrEBean act = (DemForUnclaimedCargoHdrEBean)((DemForUnclaimedCargoAction)actn).getBean();
			if( act.getStatus_flag()!= null  )
			{
				if(act.getStatus_flag().equalsIgnoreCase("D")){
					ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
					ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);				
				}
				return ControllerUtil.multiEntryGetForward(request);
			}else{			
				//vsl.setStatus_flag("S");
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);	
				ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
				return ControllerUtil.multiEntrySetForward(request, "edit");
				
			}// Added for View-mode 	
		}
		
			
		/*********************************************************************
		*
		* Method Name:			onGridDeleteClickForVesselDetail
		* Date of Creation:		07-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				OK button clicked on Cargo Edit Page
		*
		********************************************************************/	
		@SuppressWarnings("unchecked")
		public String onGridDeleteClickForActualDetail(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception 
		{
		ControllerUtil.multiEntryDelete(actn, DemForUnclaimedCargoActualDetEBean.class, "ACTUAL_DETAIL_GRID", "bean", request);	//M.E.
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();					
			pkValArry[i] = "DemurrageEndorsementActualDtlEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Vessel Assesment of Charge Application Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Vessel Assesment of Charge Application");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
		}
		//For Actual Detail Page ends
	
	
	/********************************
	 * Assessment Detail : Start
	 ********************************/
		
	/*********************************************************************
	*
	* Method Name:			okClickForAssessmentDetail
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		assDetailBean = ((DemForUnclaimedCargoAction) actn).getAssDetailBean();
		
		ControllerUtil.multiEntryAddEdit(actn,assDetailBean,"ASSESSMENT_DETAIL_GRID",request,
				DemForUnclaimedCargoAssessDetEBean.class.getName(),null,null,null);// M.E.
		
				
		((DemForUnclaimedCargoAction) actn).setAssDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddAssessmentDetail
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForAssessmentDetail(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditAssessmentDetail
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForAssessmentDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickAssessmentDetail
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((DemForUnclaimedCargoAction)actn).getAssDetailBean(), "ASSESSMENT_DETAIL_GRID", "bean", "assDetailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		String otherGrid[]={"ACTUAL_DETAIL_GRID"};
		String otherEbean[]={DemForUnclaimedCargoActualDetEBean.class.getName()};
		
		// Added for View-mode 			
		DemForUnclaimedCargoHdrEBean act = (DemForUnclaimedCargoHdrEBean)((DemForUnclaimedCargoAction)actn).getBean();
		if( act.getStatus_flag()!= null  )
		{
			if(act.getStatus_flag().equalsIgnoreCase("D")){
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);				
			}
			return ControllerUtil.multiEntryGetForward(request);
		}else{			
			//vsl.setStatus_flag("S");
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);	
			ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
			return ControllerUtil.multiEntrySetForward(request, "edit");
			
		}// Added for View-mode 
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteAssessmentDetail
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, DemForUnclaimedCargoAssessDetEBean.class, "ASSESSMENT_DETAIL_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteAssessmentDetail(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"ASSESSMENT_DETAIL_GRID"};
		String ebeanClassName[]={DemForUnclaimedCargoAssessDetEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		return ControllerUtil.multiEntryGetForward(request);

	}

	
	/********************************
	 * Cargo Detail : End
	 ********************************/
	
	/*********************************************************************
	*
	* Method Name:			lookUpApplicationNo
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpApplicationNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpApplicationNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, DemForUnclaimedCargoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocationType
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpLocationType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLocationType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortAssessmentLocationTypeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoContainerType
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCargoContainerType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoContainerType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortAssessmentCargoContainerViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPaymentMode
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpPaymentMode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPaymentMode(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortAssessmentPaymentModeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpBillToPArty
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpBillToParty(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpBillToParty(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}



}
