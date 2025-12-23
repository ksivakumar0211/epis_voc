package controller.portOperation.transaction.wharfageEndorsement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeEBean;
import model.portOperation.transaction.wharfageEndorsement.IWharfageEndorsementSBeanGeneric;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementActualDetailEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementAssDetailEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.PortAssessmentApplicationNoViewEBean;
import model.view.PortAssessmentCargoContainerViewEBean;
import model.view.PortAssessmentLocationTypeViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;
import model.view.PortVesselInfoViewEBean;
import controller.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class WharfageEndorsementAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	IWharfageEndorsementSBeanGeneric objLocalRemote = null;
	private WharfageEndorsementHeaderEBean bean;
	private WharfageEndorsementAssDetailEBean assDetailBean;
	private WharfageEndorsementActualDetailEBean actualDetailBean;
	
	private final String ADD_PAGE = "Port Operation.Transaction.Wharfage Endorsement.Add";
	private final String EDIT_PAGE = "Port Operation.Transaction.Wharfage Endorsement.Edit";
	private final String SHOW_PAGE = "Port Operation.Transaction.Wharfage Endorsement.Show";
	
	
	private ArrayList<CntCombo> applicationNameDesc;
	private ArrayList<CntCombo> ddCashChequeDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> tradeTypeDesc;
	private ArrayList<CntCombo> cargoCatagoryDesc;
	private ArrayList<CntCombo> hazardoiusDesc;
	private String cleanDocNo;
	
	public WharfageEndorsementAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	public WharfageEndorsementHeaderEBean getBean() {
		return bean;
	}
	public void setBean(WharfageEndorsementHeaderEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/


	public String populateDropDown() {
		applicationNameDesc = new ArrayList<CntCombo>();
		ddCashChequeDesc = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();
		tradeTypeDesc = new ArrayList<CntCombo>();
		cargoCatagoryDesc = new ArrayList<CntCombo>();
		hazardoiusDesc = new ArrayList<CntCombo>();
		
		applicationNameDesc.add(new CntCombo("IA_EA", "Import/Export Application")); 
		applicationNameDesc.add(new CntCombo("REQCOC", "Wharfage Charges"));
		
		ddCashChequeDesc.add(new CntCombo("D", "DD")); 
		ddCashChequeDesc.add(new CntCombo("C", "Cash"));
		ddCashChequeDesc.add(new CntCombo("Q", "Cheque"));
		
		statusFlagDesc.add(new CntCombo("D", "Draft")); 
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		tradeTypeDesc.add(new CntCombo("F", "Foreign")); 
		tradeTypeDesc.add(new CntCombo("C", "Costal"));
		
		cargoCatagoryDesc.add(new CntCombo("D", "Dry Bulk")); 
		cargoCatagoryDesc.add(new CntCombo("B", "Break Bulk"));
		cargoCatagoryDesc.add(new CntCombo("L", "Liquid Bulk"));
		
		hazardoiusDesc.add(new CntCombo("Y", "Yes")); 
		hazardoiusDesc.add(new CntCombo("N", "No"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentSBean
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/

	private IWharfageEndorsementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WharfageEndorsementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWharfageEndorsementSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setPageName(request, SHOW_PAGE);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		// Commented by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
		//ControllerUtil.multiEntryClean(request);// M.E. ************************
		/*bean = new WharfageEndorsementHeaderEBean();
		bean.setService_code("S/26");
		bean.setService_code_name("WHARFAGE");*/
		
		//Added by Soumita on 03.05.2013 for Zone filtration 
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String zone = sesInfo.getUserInfo().getSelectedZoneID();
//		
//		this.getSession(zone);
//		SessionZoneFilter.setSessionUserZoneFilter(zone, sesInfo.getUserInfo().getUser_id());
		/* Soumita : Adding Ends */
		
		ControllerUtil.setPageName(request, ADD_PAGE);
		return ControllerUtil.multiEntrySetForward(request, "add");
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((WharfageEndorsementAction) actn).getBean();
		}

		// Set the Selected Zone ID - Start 
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
//		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		
		bean.setZone_id(zoneID);
		 //Set the Selected Zone ID - End 	
		
		ControllerUtil.setAuditInfo(request, bean);
		
		// Commented by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
		 /*// Detail Part: Collecting detail values from Corresponding Grid
		
		ArrayList assessDetailList = ControllerUtil.multiEntryCollectAll("ASSESSMENT_DETAIL_GRID",request);// M.E. ************************
		ArrayList actualDetailList = ControllerUtil.multiEntryCollectAll("ACTUAL_DETAIL_GRID",request);// M.E. ************************
		
		// Detail Part: Setting values in Corresponding ArrayList declareed in header entity bean
		bean.setAssessmentDetail(assessDetailList);
		bean.setActualDetail(actualDetailList);*/
		
		bean.setService_code("S/26");
		bean.setService_code_name("WHARFAGE");
		bean.setStatus_flag("S");
		
		if(Double.parseDouble(bean.getRef_actual_tot_amt())<=Double.parseDouble(bean.getRef_assess_tot_amt())){//Added by Soumita on 12-09-2018
		Object ret = objLocalRemote.add(bean);

			/* Commented By Soumita on 24.04.2013 as instructed by Suman da  
			//ControllerUtil.setPageSuccessMessage(request,"Wharfage Endorsement Added Successfully - <b>"+((String[])ret)[1]+"</b>");
			ControllerUtil.multiEntryClean(request);// M.E. ************************
			
//			ControllerUtil.setPageName(request, SHOW_PAGE);
			ControllerUtil.setPageName(request, EDIT_PAGE);
			bean.setRef_endorsement_no(((String[])ret)[1]);
			((WharfageEndorsementAction) actn).setBean(bean);
//			return show(request,response,actn);//"add"; // Forward name
			return edit(request,response,actn);//"add"; // Forward name
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"ASSESSMENT_DETAIL_GRID","ACTUAL_DETAIL_GRID"};
				String ebeanClassName[]={WharfageEndorsementAssDetailEBean.class.getName(),WharfageEndorsementActualDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return show(request,response,actn);//"add"; // Forward name
		}*/
		
		/*  Added by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
		String endrNo =  ((String[])ret)[1];
		bean.setRef_endorsement_no(endrNo);
		String endrDt =  ((String[])ret)[2];
		bean.setRef_endorsement_date_s(endrDt);
			if (((String[])ret)[0].equals("success")) {
				ControllerUtil.setPageSuccessMessage(request,"Wharfage Endorsement Added Successfully - <b>"+((String[])ret)[1]+"</b> on <b>"+endrDt+"</b>");
			} else {
				ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
			}
		
		
		
		}
		//Added by Soumita on 12-09-2018
		else{
			//ControllerUtil.setPageErrorMessage(request, "Actual Total cannot be greater than Assess Total");
			ArrayList al = new ArrayList();
		    al.add("Actual Total cannot be greater than Assess Total!");
			request.getSession().setAttribute("POPUP_CONFIRM_BOX", "_STEP_BOX");
			request.getSession().setAttribute("TASK", "validate");
			request.getSession().setAttribute("_BEAN", bean);
			request.getSession().setAttribute("_POPUPFLAG", "true");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);	
		}
		//Adding Ends Soumita on 12-09-2018
		
		String vesselNo=bean.getVessel_no();
		String vesselName=bean.getVessel_name();
		String vcn=bean.getVcn();
		((WharfageEndorsementAction) actn).setBean(null);
		((WharfageEndorsementAction) actn).setActualDetailBean(null);
		((WharfageEndorsementAction) actn).setAssDetailBean(null);
		bean=new WharfageEndorsementHeaderEBean();
		bean.setVessel_no(vesselNo);
		bean.setVessel_name(vesselName);
		bean.setVcn(vcn);
		
			ControllerUtil.setPageName(request, ADD_PAGE);
			
			return add(request,response,actn);
			
		}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		//Added by Soumita on 03.05.2013 for Zone filtration 
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
//		this.getSession(zone);
//		SessionZoneFilter.setSessionUserZoneFilter(zone, sesInfo.getUserInfo().getUser_id());
		/* Soumita : Addingn Ends */
		
		if (actn != null)
        {
			bean = ((WharfageEndorsementAction) actn).getBean();
		}
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		WharfageEndorsementHeaderEBean ret = new WharfageEndorsementHeaderEBean();
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
			ret = (WharfageEndorsementHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		}
		if(strPKs=="") {
			String pk_endr=bean.getRef_endorsement_no();
			ret = (WharfageEndorsementHeaderEBean) objLocalRemote.getByPK(pk_endr);
		}
			
		
		ret.setService_code("S/26");
		ret.setService_code_name("WHARFAGE");
		//--------------------------------------------------------------------------------------------
		String key = ret.getReqcoc_document_number();
		if(key != null) {
			key = key.replace("-", "").replace("/", "");
		} else {
			key = "";
		}
		setCleanDocNo(key);
		if(ret.getIgmsbdDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getIgmsbdDoc(),
											ret.getIgmsbd(),
											key,request);
		}
		else
		{
			ret.setIgmsbdDoc_msg("No File Found");
		}
		//--------------------------------------------------------------------------------------------		
		if(ret.getBoeleodDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getBoeleodDoc(),
											ret.getBoeleod(),
											key,request);
		}
		else
		{
			ret.setBoeleodDoc_msg("No File Found");
		}
		
		//--------------------------------------------------------------------------------------------		
		if(ret.getInvodDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getInvodDoc(),
											ret.getInvod(),
											key,request);
		}
		else
		{
			ret.setInvodDoc_msg("No File Found");
		}
		//--------------------------------------------------------------------------------------------		
		if(ret.getPldDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getPldDoc(),
											ret.getPld(),
											key,request);
		}
		else
		{
			ret.setPldDoc_msg("No File Found");
		}
		//--------------------------------------------------------------------------------------------		
		if(ret.getAodDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getAodDoc(),
											ret.getAod(),
											key,request);
		}
		else
		{
			ret.setAodDoc_msg("No File Found");
		}
		if (actn != null)
		{
			((WharfageEndorsementAction) actn).setBean(ret);
			if(ret.getActualDetail().size() != 0)
			((WharfageEndorsementAction) actn).setActualDetailBean(ret.getActualDetail().get(0));
			if(ret.getAssessmentDetail().size() != 0)
			((WharfageEndorsementAction) actn).setAssDetailBean(ret.getAssessmentDetail().get(0));
			
		}
		ControllerUtil.multiEntryClean(request);
		
		// Detail Tab
		/*		ArrayList assessDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAssessmentDetail().toArray(), WharfageEndorsementAssDetailEBean.class.getName());
		ret.setAssessmentDetail(null);
		
		ArrayList actualDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getActualDetail().toArray(), WharfageEndorsementActualDetailEBean.class.getName());
		ret.setActualDetail(null);
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "ASSESSMENT_DETAIL_GRID",assessDetailList,WharfageEndorsementAssDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "ACTUAL_DETAIL_GRID",actualDetailList,WharfageEndorsementActualDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("ASSESSMENT_DETAIL_GRID", request, assessDetailList,actn);
		ControllerUtil.multiEntryArrangeAll("ACTUAL_DETAIL_GRID", request, actualDetailList,actn);*/
		
		if(ret.getStatus_flag().equals("S"))
			ControllerUtil.enableViewMode(request);
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	//Added by Soumita on 03.05.2013 for Zone filtration 
	public void getSession(String zone_id) {
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" DELETE FROM GN_ACTIVE_SESSION ";
		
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
					
			rs1.close();
			stmt1.close();
			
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
		
		Connection conn1 = ModelUtil.getDSConnection();
		PreparedStatement pstmt2 = null;
		Statement stmt2 = null;
		ResultSet rs2 = null;
		
		String sql=" INSERT INTO GN_ACTIVE_SESSION VALUES ('"+zone_id+"')";
		
		try 
		{
			pstmt2 = conn1.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt2 = conn1.createStatement();
			rs2 = pstmt2.executeQuery(sql);
		
			rs2.close();
			stmt2.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ArrayList assessDetailList = ControllerUtil.multiEntryCollectAll("ASSESSMENT_DETAIL_GRID",request);
		if(assessDetailList.isEmpty() == false)
			bean.setAssessmentDetail(assessDetailList);
		ArrayList actualDetailList = ControllerUtil.multiEntryCollectAll("ACTUAL_DETAIL_GRID",request);
		if(actualDetailList.isEmpty() == false)
			bean.setActualDetail(actualDetailList);
		
		if (actn != null){
			bean = ((WharfageEndorsementAction) actn).getBean();
		}
		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
//		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		
		bean.setZone_id(zoneID);
		/* Set the Selected Zone ID - End */	
		
		ControllerUtil.setAuditInfo(request, bean);
		
		WharfageEndorsementHeaderEBean oldBean = (WharfageEndorsementHeaderEBean) objLocalRemote.getByPK(bean.getRef_endorsement_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,"Wharfage Endorsement Modified Successfully");
		}
		else{		
//			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""
					+ ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		
		return show(request,response,actn);
	}
	
	/*  Added by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
	 * 
	 */ 
	/*********************************************************************
	*
	* Method Name:			confirm
	* Date of Creation:		26-FEB-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************//*	
	
	public String confirm(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		bean = ((WharfageEndorsementAction) actn).getBean();
		
//		ControllerUtil.multiEntryAddEdit(actn,assDetailBean,"ASSESSMENT_DETAIL_GRID",request,
//				DemurrageEndorsementAssessDtlEBean.class.getName(),null,null,null);// M.E.
		
				
//		((DemurrageEndorsementAction) actn).setAssDetailBean(null);
//		ControllerUtil.setActiveTag(request, "1");
		bean.setStatus_flag("S");
		Object ret = objLocalRemote.confirm(bean);
		if (((String[])ret)[0].equals("success")) {
			 Commented by Soumita on 24.04.2013 as per cargo_observation_23042013 
			//ControllerUtil.setPageSuccessMessage(request,"Wharfage Endorsement Updated Successfully ");
			
			 Added by Soumita on 24.04.2013 as per cargo_observation_23042013
			ControllerUtil.setPageSuccessMessage(request,"Wharfage Endorsement Added Successfully - <b>"+((String[])ret)[1]+"</b>");
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE);
		
		return show(request,response,actn);
		
		
	}*/
	
	// Added by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
	/*********************************************************************
	*
	* Method Name:			populateDetail
	* Date of Creation:		26-FEB-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public Object populateDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null)
		{
			bean = ((WharfageEndorsementAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneId);
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object[] obList=(Object[])objLocalRemote.populateDetail(bean);
		
		/* Header fields are populated */
		ArrayList<WharfageEndorsementHeaderEBean> headerlist=(ArrayList<WharfageEndorsementHeaderEBean>) obList[0];
		bean.setRef_endorsement_no(headerlist.get(0).getRef_endorsement_no().toString());
		bean.setRef_endorsement_date(headerlist.get(0).getRef_endorsement_date());
		bean.setRef_endorsement_date_s(ModelUtil.dateTimeYYYYToString(headerlist.get(0).getRef_endorsement_date()));
		if(headerlist.get(0).getCfs_no()!=null)
			bean.setCfs_no(headerlist.get(0).getCfs_no().toString());
		if(headerlist.get(0).getCfs_date_s()!=null)
			bean.setCfs_date_s(headerlist.get(0).getCfs_date_s().toString());
		if(headerlist.get(0).getConsignee()!=null)
			bean.setConsignee(headerlist.get(0).getConsignee().toString());
		if(headerlist.get(0).getOrigin_dest()!=null)
			bean.setOrigin_dest(headerlist.get(0).getOrigin_dest().toString());
		if(headerlist.get(0).getIgm_no()!=null)
			bean.setIgm_no(headerlist.get(0).getIgm_no().toString());
		if(headerlist.get(0).getIgm_dt_s()!=null)
			bean.setIgm_dt_s(headerlist.get(0).getIgm_dt_s().toString());
		if(headerlist.get(0).getSb_no()!=null)
			bean.setSb_no(headerlist.get(0).getSb_no().toString());
		if(headerlist.get(0).getSb_dt_s()!=null)
			bean.setSb_dt_s(headerlist.get(0).getSb_dt_s().toString());
		if(headerlist.get(0).getForeign_coastal()!=null)
			bean.setForeign_coastal(headerlist.get(0).getForeign_coastal().toString());
		if(headerlist.get(0).getCargo()!=null)
			bean.setCargo(headerlist.get(0).getCargo().toString());
		if(headerlist.get(0).getShip_store_flag()!=null)
			bean.setShip_store_flag(headerlist.get(0).getShip_store_flag().toString());
		
		
		if(headerlist.get(0).getAss_st_inc_cess()!=null)
			bean.setAss_st_inc_cess(headerlist.get(0).getAss_st_inc_cess().toString());
		if(headerlist.get(0).getAct_st_inc_cess()!=null)
			bean.setAct_st_inc_cess(headerlist.get(0).getAct_st_inc_cess().toString());
		if(headerlist.get(0).getRef_assess_tot_amt()!=null)
			bean.setRef_assess_tot_amt(headerlist.get(0).getRef_assess_tot_amt().toString());
		if(headerlist.get(0).getRef_actual_tot_amt()!=null)
			bean.setRef_actual_tot_amt(headerlist.get(0).getRef_actual_tot_amt().toString());
		if(headerlist.get(0).getRefund_qty_tons()!=null)
			bean.setRefund_qty_tons(headerlist.get(0).getRefund_qty_tons().toString());
		if(headerlist.get(0).getRefund_quantity_weight()!=null)
			bean.setRefund_quantity_weight(headerlist.get(0).getRefund_quantity_weight().toString());
		if(headerlist.get(0).getRefund_quantityUomDesc()!=null)
			bean.setRefund_quantityUomDesc(headerlist.get(0).getRefund_quantityUomDesc().toString());
		if(headerlist.get(0).getRefund_quantity_uom()!=null)
			bean.setRefund_quantity_uom(headerlist.get(0).getRefund_quantity_uom().toString());
		if(headerlist.get(0).getRefund_fob_cif()!=null)
			bean.setRefund_fob_cif(headerlist.get(0).getRefund_fob_cif().toString());
		if(headerlist.get(0).getRefund_rate()!=null)
			bean.setRefund_rate(headerlist.get(0).getRefund_rate().toString());
		if(headerlist.get(0).getRefund_amount()!=null)
			bean.setRefund_amount(headerlist.get(0).getRefund_amount().toString());
		if(headerlist.get(0).getRef_st_inc_cess()!=null)
			bean.setRef_st_inc_cess(headerlist.get(0).getRef_st_inc_cess().toString());
		if(headerlist.get(0).getRef_total()!=null)
			bean.setRef_total(headerlist.get(0).getRef_total().toString());
		if(headerlist.get(0).getRef_assessment_no()!=null)
			bean.setRef_assessment_no(headerlist.get(0).getRef_assessment_no().toString());
		if(headerlist.get(0).getRef_refund_no()!=null)
			bean.setRef_refund_no(headerlist.get(0).getRef_refund_no().toString());
		if(headerlist.get(0).getRef_refund_date()!=null)
			bean.setRef_refund_date(headerlist.get(0).getRef_refund_date());
		if(headerlist.get(0).getBill_no()!=null)
			bean.setBill_no(headerlist.get(0).getBill_no().toString());
		if(headerlist.get(0).getRef_assess_amt()!=null)
			bean.setRef_assess_amt(headerlist.get(0).getRef_assess_amt().toString());
		if(headerlist.get(0).getRef_assess_st()!=null)
			bean.setRef_assess_st(headerlist.get(0).getRef_assess_st().toString());
		if(headerlist.get(0).getRef_assess_edu_cess()!=null)
			bean.setRef_assess_edu_cess(headerlist.get(0).getRef_assess_edu_cess().toString());
		if(headerlist.get(0).getRef_assess_h_edu_cess()!=null)
			bean.setRef_assess_h_edu_cess(headerlist.get(0).getRef_assess_h_edu_cess().toString());
		if(headerlist.get(0).getRef_assess_tds()!=null)
			bean.setRef_assess_tds(headerlist.get(0).getRef_assess_tds().toString());
		
		if(headerlist.get(0).getRef_actual_amt()!=null)
			bean.setRef_actual_amt(headerlist.get(0).getRef_actual_amt().toString());
		if(headerlist.get(0).getRef_actual_st()!=null)
			bean.setRef_actual_st(headerlist.get(0).getRef_actual_st().toString());
		if(headerlist.get(0).getRef_actual_edu_cess()!=null)
			bean.setRef_actual_edu_cess(headerlist.get(0).getRef_actual_edu_cess().toString());
		if(headerlist.get(0).getRef_actual_h_edu_cess()!=null)
			bean.setRef_actual_h_edu_cess(headerlist.get(0).getRef_actual_h_edu_cess().toString());
		if(headerlist.get(0).getRef_actual_tds()!=null)
			bean.setRef_actual_tds(headerlist.get(0).getRef_actual_tds().toString());
		
		if(headerlist.get(0).getRef_refund_amt()!=null)
			bean.setRef_refund_amt(headerlist.get(0).getRef_refund_amt().toString());
		if(headerlist.get(0).getRef_refund_st()!=null)
			bean.setRef_refund_st(headerlist.get(0).getRef_refund_st().toString());
		if(headerlist.get(0).getRef_refund_edu_cess()!=null)
			bean.setRef_refund_edu_cess(headerlist.get(0).getRef_refund_edu_cess().toString());
		if(headerlist.get(0).getRef_refund_h_edu_cess()!=null)
			bean.setRef_refund_h_edu_cess(headerlist.get(0).getRef_refund_h_edu_cess().toString());
		if(headerlist.get(0).getRef_refund_tds()!=null)
			bean.setRef_refund_tds(headerlist.get(0).getRef_refund_tds().toString());
		
		if(headerlist.get(0).getRef_refund_tot_amt()!=null)
			bean.setRef_refund_tot_amt(headerlist.get(0).getRef_refund_tot_amt().toString());
		if(headerlist.get(0).getGl_code()!=null)
			bean.setGl_code(headerlist.get(0).getGl_code().toString());
		if(headerlist.get(0).getType_of_transaction()!=null)
			bean.setType_of_transaction(headerlist.get(0).getType_of_transaction().toString());
		if(headerlist.get(0).getIgmsbd()!=null)
			bean.setIgmsbd(headerlist.get(0).getIgmsbd().toString());
		if(headerlist.get(0).getBoeleod()!=null)
			bean.setBoeleod(headerlist.get(0).getBoeleod().toString());
		if(headerlist.get(0).getInvod()!=null)
			bean.setInvod(headerlist.get(0).getInvod().toString());
		if(headerlist.get(0).getPld()!=null)
			bean.setPld(headerlist.get(0).getPld().toString());
		if(headerlist.get(0).getAod()!=null)
			bean.setAod(headerlist.get(0).getAod().toString());
		if(headerlist.get(0).getReqcoc_document_number()!=null)
			bean.setReqcoc_document_number(headerlist.get(0).getReqcoc_document_number().toString());
		if(headerlist.get(0).getIgmsbdDoc()!=null)
			bean.setIgmsbdDoc(headerlist.get(0).getIgmsbdDoc());
		if(headerlist.get(0).getBoeleodDoc()!=null)
			bean.setBoeleodDoc(headerlist.get(0).getBoeleodDoc());
		if(headerlist.get(0).getInvodDoc()!=null)
			bean.setInvodDoc(headerlist.get(0).getInvodDoc());
		if(headerlist.get(0).getPldDoc()!=null)
			bean.setPldDoc(headerlist.get(0).getPldDoc());
		if(headerlist.get(0).getAodDoc()!=null)
			bean.setPldDoc(headerlist.get(0).getAodDoc());
		if(headerlist.get(0).getAodDoc()!=null)
			bean.setAodDoc(headerlist.get(0).getAodDoc());
		
		String key = bean.getReqcoc_document_number();
		if(key != null) {
			key = key.replace("-", "").replace("/", "");
		} else {
			key = "";
		}
		setCleanDocNo(key);
		System.out.println("key"+key+"getIgmsbdDoc"+bean.getIgmsbdDoc()+"bean.getIgmsbd"+bean.getIgmsbd());
		if(bean.getIgmsbdDoc()!=null){
			ControllerUtil.setFileToDownload(bean.getIgmsbdDoc(),
					bean.getIgmsbd(),
											key,request);
		}
		else
		{
			bean.setIgmsbdDoc_msg("No File Found");
		}
		//--------------------------------------------------------------------------------------------		
		if(bean.getBoeleodDoc()!=null){
			ControllerUtil.setFileToDownload(bean.getBoeleodDoc(),
					bean.getBoeleod(),
											key,request);
		}
		else
		{
			bean.setBoeleodDoc_msg("No File Found");
		}
		
		//--------------------------------------------------------------------------------------------		
		if(bean.getInvodDoc()!=null){
			ControllerUtil.setFileToDownload(bean.getInvodDoc(),
					bean.getInvod(),
											key,request);
		}
		else
		{
			bean.setInvodDoc_msg("No File Found");
		}
		//--------------------------------------------------------------------------------------------		
		if(bean.getPldDoc()!=null){
			ControllerUtil.setFileToDownload(bean.getPldDoc(),
					bean.getPld(),
											key,request);
		}
		else
		{
			bean.setPldDoc_msg("No File Found");
		}
		//--------------------------------------------------------------------------------------------		
		if(bean.getAodDoc()!=null){
			ControllerUtil.setFileToDownload(bean.getAodDoc(),
					bean.getAod(),
											key,request);
		}
		else
		{
			bean.setAodDoc_msg("No File Found");
		}
		
		/* Actual Detail Fields are populated */
		ArrayList<WharfageEndorsementActualDetailEBean> actlist=(ArrayList<WharfageEndorsementActualDetailEBean>) obList[1];
		if (actlist.size() > 0) 
		{
			if (actlist.get(0).getQty_tons() != null)
				actualDetailBean.setQty_tons(actlist.get(0).getQty_tons()
						.toString());
			if (actlist.get(0).getQuantity_weight() != null)
				actualDetailBean.setQuantity_weight(actlist.get(0)
						.getQuantity_weight().toString());
			if (actlist.get(0).getQuantityUomDesc() != null)
				actualDetailBean.setQuantityUomDesc(actlist.get(0)
						.getQuantityUomDesc().toString());
			if (actlist.get(0).getQuantity_uom() != null)
				actualDetailBean.setQuantity_uom(actlist.get(0)
						.getQuantity_uom().toString());
			if (actlist.get(0).getFob_cif() != null)
				actualDetailBean.setFob_cif(actlist.get(0).getFob_cif()
						.toString());
			if (actlist.get(0).getAssess_rate() != null)
				actualDetailBean.setAssess_rate(actlist.get(0).getAssess_rate()
						.toString());
			if (actlist.get(0).getAssess_amt() != null)
				actualDetailBean.setAssess_amt(actlist.get(0).getAssess_amt()
						.toString());
		}
		/* Assessed Detail Fields are populated */
		ArrayList<WharfageEndorsementAssDetailEBean> assesslist=(ArrayList<WharfageEndorsementAssDetailEBean>) obList[2];
		if (assesslist.size() > 0) {
			if (assesslist.get(0).getQty_tons() != null)
				assDetailBean.setQty_tons(assesslist.get(0).getQty_tons()
						.toString());
			if (assesslist.get(0).getQuantity_weight() != null)
				assDetailBean.setQuantity_weight(assesslist.get(0)
						.getQuantity_weight().toString());
			if (assesslist.get(0).getQuantityUomDesc() != null)
				assDetailBean.setQuantityUomDesc(assesslist.get(0)
						.getQuantityUomDesc().toString());
			if (assesslist.get(0).getQuantity_uom() != null)
				assDetailBean.setQuantity_uom(assesslist.get(0)
						.getQuantity_uom().toString());
			if (assesslist.get(0).getFob_cif() != null)
				assDetailBean.setFob_cif(assesslist.get(0).getFob_cif()
						.toString());
			if (assesslist.get(0).getAssess_rate() != null)
				assDetailBean.setAssess_rate(assesslist.get(0).getAssess_rate()
						.toString());
			if (assesslist.get(0).getAssess_amt() != null)
				assDetailBean.setAssess_amt(assesslist.get(0).getAssess_amt()
						.toString());
		}
		ControllerUtil.setPageName(request, ADD_PAGE);
		
		return "add";
		
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		31-OCTOBER-2012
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
	* Date of Creation:		31-OCTOBER-2012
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
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Equipment Usage Rate.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		
		
		if (actn != null)
		{
			bean = ((WharfageEndorsementAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */	
			
			/* 'Application Number' Field validation Starts */
			if (bean.getAppl_no() == null || bean.getAppl_no().length() <= 0) {
				addFieldError("bean.appl_no","Application Number is required.");
				found = true;
			}				
			/* 'Application Number' Field validation Starts */

			/* 'Application Name' Field validation Starts */
			if (bean.getAppl_name() == null || bean.getAppl_name().length() <= 0) {
				addFieldError("bean.appl_name","Application Name is required.");
				found = true;
			}				
			/* 'Application Name' Field validation Ends */
			
			/* 'Application Type' Field validation Starts */
			if (bean.getAppl_type() == null || bean.getAppl_type().length() <= 0) {
				addFieldError("bean.appl_type","Application Type is required.");
				found = true;
			}				
			/* 'Application Type' Field validation Ends */
			
			/* 'VCN' Field validation Starts */
			if (bean.getVcn() == null || bean.getVcn().length() <= 0) {
				addFieldError("bean.vcn","VCN is required.");
				found = true;
			}				
			/* 'VCN' Field validation Ends */
			
			/* 'Vessel No' Field validation Starts */
			if (bean.getVessel_no() == null || bean.getVessel_no().length() <= 0) {
				addFieldError("bean.vessel_no","Vessel No is required.");
				found = true;
			}				
			/* 'Vessel No' Field validation Ends */
			
			/* 'Vessel Name' Field validation Starts */
			if (bean.getVessel_name() == null || bean.getVessel_name().length() <= 0) {
				addFieldError("bean.vessel_name","Vessel Name is required.");
				found = true;
			}				
			/* 'Vessel Name' Field validation Ends */
			
			/*  Commented by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
			 * 
			 */
			/*
			 'Agent/Customer' Field validation Starts 
			if (bean.getAgent_customer_name() == null || bean.getAgent_customer_name().length() <= 0) {
				addFieldError("bean.agent_customer_name","Agent/Customer is required.");
				found = true;
			}				
			 'Agent/Customer' Field validation Ends */
			
			/* 'Location Type' Field validation Starts 
			if (bean.getLocation_type() == null || bean.getLocation_type().length() <= 0) {
				addFieldError("bean.location_type_name","Location Type is required.");
				found = true;
			}				
			 'Location Type' Field validation Ends */
			
			/* 'Cargo/Container Type' Field validation Starts 
			if (bean.getCargo_cont_type() == null || bean.getCargo_cont_type().length() <= 0) {
				addFieldError("bean.cargo_cont_type_name","Cargo/Container Type is required.");
				found = true;
			}				
			 'Cargo/Container Type' Field validation Ends 
			*/
			/* 'Payment Mode' Field validation Starts 
			if (bean.getPayment_mode() == null || bean.getPayment_mode().length() <= 0) {
				addFieldError("bean.payment_mode_desc","Payment Mode is required.");
				found = true;
			}				
			 'Payment Mode' Field validation Ends */
			
			/* 'Bill To Party' Field validation Starts 
			if (bean.getBill_to_party_id() == null || bean.getBill_to_party_id().length() <= 0) {
				addFieldError("bean.bill_to_party_name","Bill To Party is required.");
				found = true;
			}*/				
			/* 'Bill To Party' Field validation Ends */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			/* ***********************************
			 * Numeric Field Validation Starts 
			 * *********************************** */
			
//			nan = false; // Re-initialized flag variables to false.
			
			/* 'No of Period' Field validation Starts */
//			if( bean.getNo_of_period().isEmpty() == false || bean.getNo_of_period().length() > 0)
//			{
//				/* If 'No of Period' is not an empty Field... */
//				try
//				{					
//					int noOfPeriod = Integer.parseInt(bean.getNo_of_period());
//					if(noOfPeriod <= 0)
//					{
//						addFieldError("bean.no_of_period", "Please Enter a positive 'No of Period'");
//						found = true;
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}
//				if(nan)
//				{
//					addFieldError("bean.no_of_period","No of Period should be numeric.");
//					found = true;			
//				}
//			}// End Of If Block.
			/* 'No of Period' Field validation Ends */	
			
			/* ***********************************
			 * Numeric Field Validation Ends 
			 * *********************************** */
//			nan = false;
			
	}		
		
		
		if (found)
		{	
//			try {
//				showForAdd(request, response);
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
			String[] gridId={"ASSESSMENT_DETAIL_GRID","ACTUAL_DETAIL_GRID"};
			String[] ebeanClassName={WharfageEndorsementAssDetailEBean.class.getName(),WharfageEndorsementActualDetailEBean.class.getName()};
			try {
				ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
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
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//Added by Soumita on 03.05.2013 for Zone filtration 
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		this.getSession(zone);
		/* Soumita : Adding Ends */
		
		String refEndorsementNo = request.getParameter("ref_endorsement_no_rs");		
		String refEndorsementDate = request.getParameter("ref_endorsement_date_s_rs");
		String refAssessTotAmt = request.getParameter("ref_assess_tot_amt_rs");
		String refActualTotAmt = request.getParameter("ref_actual_tot_amt_rs");
		String refRefundTotAmt = request.getParameter("ref_refund_tot_amt_rs");
		//String carCon = request.getParameter("cargo_cont_type_name_rs");
		//String paymentMode = request.getParameter("payment_mode_desc_rs");
		String agent = request.getParameter("agent_customer_name_rs");
		String cargo = request.getParameter("cargo_rs");
		String status = request.getParameter("status_flag_desc_rs");
		String vesselNo = request.getParameter("vessel_no_rs");
		String vesselName = request.getParameter("vessel_name_rs");
		String billNo= request.getParameter("bill_no_rs");
		if(refEndorsementNo == null)
		{
			refEndorsementNo = "";
		}		
		if(refEndorsementDate == null)
		{
			refEndorsementDate = "";
		}
		if(refAssessTotAmt == null)
		{
			refAssessTotAmt = "";
		}
		if(refActualTotAmt == null)
		{
			refActualTotAmt = "";
		}
		if(refRefundTotAmt == null)
		{
			refRefundTotAmt = "";
		}
		
		if(agent == null)
		{
			agent = "";
		}
		if(cargo == null)
		{
			cargo = "";
		}
		if(status == null)
		{
			status = "";
		}
		if(vesselNo == null)
		{
			vesselNo = "";
		}
		if(vesselName == null)
		{
			vesselName = "";
		}
		if(billNo == null)
		{
			billNo = "";
		}
		//SessionInfo sesInfo = ControllerUtil.getSessionInfo(request); // Added By Ayan for zone filtering @26/04/2013
		//String zoneId=sesInfo.getUserInfo().getSelectedZoneID();// Added By Ayan for zone filtering @26/04/2013
		
		String[] obArry = {
				refEndorsementNo,
				refEndorsementDate,
				refAssessTotAmt,
				refActualTotAmt,
				refRefundTotAmt,agent,cargo,status,zone,vesselNo,vesselName,billNo// Added By Ayan for zone filtering @26/04/2013
		};
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,WharfageEndorsementHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		
		return "show"; // Forward name

	}
		
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null)
        {
			bean = ((WharfageEndorsementAction) actn).getBean();
		}
		String strPKs = (String) request.getParameter("pk");
		if(strPKs=="") {
			strPKs=bean.getRef_endorsement_no()+",D";
		}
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
				al.add("Cannot Delete Submitted Record");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickAssessmentDetail
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid 
	*
	********************************************************************/
	
	public String onGridClickAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((WharfageEndorsementAction)actn).getAssDetailBean(), "ASSESSMENT_DETAIL_GRID", "bean", "assDetailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String[] gridId={"ASSESSMENT_DETAIL_GRID","ACTUAL_DETAIL_GRID"};
		String[] ebeanClassName={WharfageEndorsementAssDetailEBean.class.getName(),WharfageEndorsementActualDetailEBean.class.getName()};
		try {
			ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if(bean.getStatus_flag()==null){
			ControllerUtil.enableViewMode(request);
			bean.setStatus_flag("S");
		}
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickActualDetail
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid 
	*
	********************************************************************/
	
	public String onGridClickActualDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((WharfageEndorsementAction)actn).getActualDetailBean(), "ACTUAL_DETAIL_GRID", "bean", "actualDetailBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String[] gridId={"ASSESSMENT_DETAIL_GRID","ACTUAL_DETAIL_GRID"};
		String[] ebeanClassName={WharfageEndorsementAssDetailEBean.class.getName(),WharfageEndorsementActualDetailEBean.class.getName()};
		try {
			ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if(bean.getStatus_flag()==null){
			ControllerUtil.enableViewMode(request);
			bean.setStatus_flag("S");
		}
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteAssessmentDetail
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid 
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, WharfageEndorsementAssDetailEBean.class, "ASSESSMENT_DETAIL_GRID", "bean", request);//M.E.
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
		String ebeanClassName[]={WharfageEndorsementAssDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE);
		}
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteActualDetail
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid 
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteActualDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, WharfageEndorsementActualDetailEBean.class, "ACTUAL_DETAIL_GRID", "bean", request);//M.E.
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
		
		String gridIds[]={"ACTUAL_DETAIL_GRID"};
		String ebeanClassName[]={WharfageEndorsementActualDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE);
		}
		
		return ControllerUtil.multiEntryGetForward(request);
	}

	/*********************************************************************
	*
	* Method Name:			lookUpVessel
	* Date of Creation:		31-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVessel(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVessel(new Object[]{params,zoneId});
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortVesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String lookUpAutoVessel(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoVessel(new String[]{"vesselNo","%"+request.getParameter("term")+"%","zone",zoneId}));
		return "ajaxReturn";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpApplicationNo
	* Date of Creation:		31-OCTOBER-2012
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
			ControllerUtil.setLookupResult(request, response, ret, PortAssessmentApplicationNoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.setAttribute(ControllerUtil.Lookup_Disable_Value,"10###Payment not Realized");
		return "lookup"; // Forward name
	}
	
	public String lookUpAutoApplicationNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoApplicationNo(new String[]{"applNo","%"+request.getParameter("term")+"%","vcn",request.getParameter("bean.vcn")}));
		return "ajaxReturn";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocationType
	* Date of Creation:		31-OCTOBER-2012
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
	* Date of Creation:		31-OCTOBER-2012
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
	* Date of Creation:		31-OCTOBER-2012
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
	* Date of Creation:		31-OCTOBER-2012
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
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		03-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		request.getSession().setAttribute("PARAM", strPKs.split(",")[0]);
		return "bill";
	}

	public ArrayList<CntCombo> getApplicationNameDesc() {
		return applicationNameDesc;
	}

	public void setApplicationNameDesc(ArrayList<CntCombo> applicationNameDesc) {
		this.applicationNameDesc = applicationNameDesc;
	}

	public ArrayList<CntCombo> getDdCashChequeDesc() {
		return ddCashChequeDesc;
	}

	public void setDdCashChequeDesc(ArrayList<CntCombo> ddCashChequeDesc) {
		this.ddCashChequeDesc = ddCashChequeDesc;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ArrayList<CntCombo> getTradeTypeDesc() {
		return tradeTypeDesc;
	}

	public void setTradeTypeDesc(ArrayList<CntCombo> tradeTypeDesc) {
		this.tradeTypeDesc = tradeTypeDesc;
	}

	public ArrayList<CntCombo> getCargoCatagoryDesc() {
		return cargoCatagoryDesc;
	}

	public void setCargoCatagoryDesc(ArrayList<CntCombo> cargoCatagoryDesc) {
		this.cargoCatagoryDesc = cargoCatagoryDesc;
	}

	public ArrayList<CntCombo> getHazardoiusDesc() {
		return hazardoiusDesc;
	}

	public void setHazardoiusDesc(ArrayList<CntCombo> hazardoiusDesc) {
		this.hazardoiusDesc = hazardoiusDesc;
	}

	public WharfageEndorsementAssDetailEBean getAssDetailBean() {
		return assDetailBean;
	}

	public void setAssDetailBean(WharfageEndorsementAssDetailEBean assDetailBean) {
		this.assDetailBean = assDetailBean;
	}

	public WharfageEndorsementActualDetailEBean getActualDetailBean() {
		return actualDetailBean;
	}

	public void setActualDetailBean(
			WharfageEndorsementActualDetailEBean actualDetailBean) {
		this.actualDetailBean = actualDetailBean;
	}
	
	
	//Added by Soumita on 12-09-2018 for Actual Amount less than Assess Amount Validation
	public Object validate(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((WharfageEndorsementAction) actn).getBean();			
		}
		//Object flag="";
		if(bean==null)
		{
			 bean = (WharfageEndorsementHeaderEBean) request.getSession().getAttribute("_BEAN");	
			 //flag = request.getSession().getAttribute("_POPUPFLAG");	
		}
			System.out.println("Endorsement Number---"+bean.getRef_endorsement_no());
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			
			try {
				cs = conn.prepareCall("{call PO_WHARFAGE_ENDR_DEL_PROC(?)}");
				cs.setString(1,bean.getRef_endorsement_no());
				cs.executeUpdate();	
				cs.close();
				conn.close();
				
				String vesselNo=bean.getVessel_no();
				String vesselName=bean.getVessel_name();
				String vcn=bean.getVcn();
				((WharfageEndorsementAction) actn).setBean(null);
				((WharfageEndorsementAction) actn).setActualDetailBean(null);
				((WharfageEndorsementAction) actn).setAssDetailBean(null);
				bean=new WharfageEndorsementHeaderEBean();
				bean.setVessel_no(vesselNo);
				bean.setVessel_name(vesselName);
				bean.setVcn(vcn);
				
				return "add";
			} catch (Exception ex) {
				ex.printStackTrace();
				return new String(ex.toString());
			} finally {
				try {
					cs.close();
					conn.close();
				} catch (Exception ignore) {
					ignore.printStackTrace();
				}

				try {
					conn.close();
				} catch (Exception ignore) {
					ignore.printStackTrace();
				}
			}
			
			
		}

	public String getCleanDocNo() {
		return cleanDocNo;
	}

	public void setCleanDocNo(String cleanDocNo) {
		this.cleanDocNo = cleanDocNo;
	}
}
