package controller.portOperation.transaction.demurrageEndorsement;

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
import model.portOperation.transaction.demurrageEndorsement.DemurrageEndorsementActualDtlEBean;
import model.portOperation.transaction.demurrageEndorsement.DemurrageEndorsementAssessDtlEBean;
import model.portOperation.transaction.demurrageEndorsement.DemurrageEndorsementHdrEBean;
import model.portOperation.transaction.demurrageEndorsement.IDemurrageEndorsementSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.PortAssessmentCargoContainerViewEBean;
import model.view.PortAssessmentLocationTypeViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;
import model.view.TransitEndorsementVwEBean;
import controller.common.pageControl.CntCombo;
import controller.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class DemurrageEndorsementAction extends CommonActionHandler {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IDemurrageEndorsementSBeanGeneric  objLocalRemote = null;
	
	private DemurrageEndorsementHdrEBean bean;
	private DemurrageEndorsementActualDtlEBean actDetailBean;
	private DemurrageEndorsementAssessDtlEBean assDetailBean;
	
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Transit Endorsement.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Transit Endorsement.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Transit Endorsement.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Transit Endorsement.Show";
	

	private ArrayList<CntCombo> ddCashChequeDesc;
	private ArrayList<CntCombo> actDdCashChequeDesc;
	private ArrayList<CntCombo> rfndDdCashChequeDesc;
	private ArrayList<CntCombo> statusDesc;
	
	public DemurrageEndorsementHdrEBean getBean() {
		return bean;
	}

	public void setBean(DemurrageEndorsementHdrEBean bean) {
		this.bean = bean;
	}

	public DemurrageEndorsementActualDtlEBean getActDetailBean() {
		return actDetailBean;
	}

	public void setActDetailBean(DemurrageEndorsementActualDtlEBean actDetailBean) {
		this.actDetailBean = actDetailBean;
	}

	public DemurrageEndorsementAssessDtlEBean getAssDetailBean() {
		return assDetailBean;
	}

	public void setAssDetailBean(DemurrageEndorsementAssessDtlEBean assDetailBean) {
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

	public DemurrageEndorsementAction() 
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
		//applicationNameDesc = new ArrayList<CntCombo>();
		ddCashChequeDesc = new ArrayList<CntCombo>();
		actDdCashChequeDesc = new ArrayList<CntCombo>();
		rfndDdCashChequeDesc = new ArrayList<CntCombo>();
		statusDesc = new ArrayList<CntCombo>();
//		tradeTypeDesc = new ArrayList<CntCombo>();
//		cargoCatagoryDesc = new ArrayList<CntCombo>();
//		hazardoiusDesc = new ArrayList<CntCombo>();
		
//		applicationNameDesc.add(new CntCombo("IA_EA", "Import/Export Application")); 
//		applicationNameDesc.add(new CntCombo("REQCOC", "Wharfage Charges"));
		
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
		
		/*tradeTypeDesc.add(new CntCombo("F", "Foreign")); 
		tradeTypeDesc.add(new CntCombo("C", "Costal"));
		
		cargoCatagoryDesc.add(new CntCombo("D", "Dry Bulk")); 
		cargoCatagoryDesc.add(new CntCombo("B", "Break Bulk"));
		cargoCatagoryDesc.add(new CntCombo("L", "Liquid Bulk"));
		
		hazardoiusDesc.add(new CntCombo("Y", "Yes")); 
		hazardoiusDesc.add(new CntCombo("N", "No"));*/
		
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
	
	private IDemurrageEndorsementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DemurrageEndorsementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDemurrageEndorsementSBeanGeneric) obj;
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
		
		/*  Commented by Soumita on 20.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
		/*bean = new DemurrageEndorsementHdrEBean();
		
		String bill_no = objLocalRemote.getBillNo();
		System.out.println(bill_no);
		bean.setBill_no(bill_no);
		bean.setAppl_name("IA_EA");
		bean.setApplNameDesc("Import/Export Application");
		bean.setService_code("S/27");
		bean.setService_code_name("TRANSIT");*/
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		this.getSession(zone);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. **************
	}	
	
	/*  Added by Soumita on 20.05.2013 as per new spec sent by Subhabrata da
	 * 
	 */
	/*********************************************************************
	*
	* Method Name:			populateDetail
	* Date of Creation:		20-MAY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public Object populateDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((DemurrageEndorsementAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		this.deleteDraft();
		
		Object[] retr=(Object[])  objLocalRemote.populateDetail(bean);
		ArrayList ret = (ArrayList) retr[0];
		String msg=retr[1].toString();
		
		ArrayList<DemurrageEndorsementHdrEBean> headerlist=(ArrayList<DemurrageEndorsementHdrEBean>) ret;
		
		if(headerlist.get(0).getRef_assess_amt()!=null)
			bean.setRef_assess_amt(headerlist.get(0).getRef_assess_amt().toString());
		if(headerlist.get(0).getRef_actual_amt()!=null)
			bean.setRef_actual_amt(headerlist.get(0).getRef_actual_amt().toString());
		if(headerlist.get(0).getRef_refund_amt()!=null)
			bean.setRef_refund_amt(headerlist.get(0).getRef_refund_amt().toString());
		
		if(headerlist.get(0).getRef_assess_st()!=null)
			bean.setRef_assess_st(headerlist.get(0).getRef_assess_st().toString());
		if(headerlist.get(0).getRef_actual_st()!=null)
			bean.setRef_actual_st(headerlist.get(0).getRef_actual_st().toString());
		if(headerlist.get(0).getRef_refund_st()!=null)
			bean.setRef_refund_st(headerlist.get(0).getRef_refund_st().toString());
		
		if(headerlist.get(0).getRef_assess_edu_cess()!=null)
			bean.setRef_assess_edu_cess(headerlist.get(0).getRef_assess_edu_cess().toString());
		if(headerlist.get(0).getRef_actual_edu_cess()!=null)
			bean.setRef_actual_edu_cess(headerlist.get(0).getRef_actual_edu_cess().toString());
		if(headerlist.get(0).getRef_refund_edu_cess()!=null)
			bean.setRef_refund_edu_cess(headerlist.get(0).getRef_refund_edu_cess().toString());
		
		if(headerlist.get(0).getRef_assess_h_edu_cess()!=null)
			bean.setRef_assess_h_edu_cess(headerlist.get(0).getRef_assess_h_edu_cess().toString());
		if(headerlist.get(0).getRef_actual_h_edu_cess()!=null)
			bean.setRef_actual_h_edu_cess(headerlist.get(0).getRef_actual_h_edu_cess().toString());
		if(headerlist.get(0).getRef_refund_h_edu_cess()!=null)
			bean.setRef_refund_h_edu_cess(headerlist.get(0).getRef_refund_h_edu_cess().toString());
		
		if(headerlist.get(0).getRef_assess_tds()!=null)
			bean.setRef_assess_tds(headerlist.get(0).getRef_assess_tds().toString());
		if(headerlist.get(0).getRef_actual_tds()!=null)
			bean.setRef_actual_tds(headerlist.get(0).getRef_actual_tds().toString());
		if(headerlist.get(0).getRef_refund_tds()!=null)
			bean.setRef_refund_tds(headerlist.get(0).getRef_refund_tds().toString());
		
		if(headerlist.get(0).getRef_assess_tot_amt()!=null)
			bean.setRef_assess_tot_amt(headerlist.get(0).getRef_assess_tot_amt().toString());
		if(headerlist.get(0).getRef_actual_tot_amt()!=null)
			bean.setRef_actual_tot_amt(headerlist.get(0).getRef_actual_tot_amt().toString());
		if(headerlist.get(0).getRef_refund_tot_amt()!=null)
			bean.setRef_refund_tot_amt(headerlist.get(0).getRef_refund_tot_amt().toString());
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		ControllerUtil.setPageErrorMessage(request, msg);
		return "add";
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

	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


   		/*  Commented by Soumita on 20.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
		/*if (actn != null) {
			bean = ((DemurrageEndorsementAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		this.deleteDraft();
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
			//ControllerUtil.setPageSuccessMessage(request,"Demurrage Endorsement Added Successfully");
			
			String msg = procedureCall(bean,((String[])ret)[1]);
			if(msg.equals("success")){
				String id = ((String[])ret)[1];
				//ControllerUtil.setPageSuccessMessage(request,"Transit Endorsement Added Successfully -  <b><font color='navy'>"+id+"</font></b>");
			}
			else
				ControllerUtil.setPageErrorMessage(request, "Error: "+ "Procedure Call Failed");
			ControllerUtil.multiEntryClean(request);// M.E. ************************
			
//			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			bean.setRef_endorsement_no(((String[])ret)[1]);
			((DemurrageEndorsementAction) actn).setBean(bean);
			
//			request.setAttribute("ref_endr_no",((String[])ret)[1] );
//			return show(request,response,actn);	
			return edit(request,response,actn);//"add"; // Forward name
			
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
			
			try {
				
				String gridIds[]={"ACTUAL_DETAIL_GRID,ASSESSMENT_DETAIL_GRID"};
				String ebeanClassName[]={DemurrageEndorsementActualDtlEBean.class.getName(),DemurrageEndorsementAssessDtlEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return show(request,response,actn);//"add"; // Forward name
		}*/
		/* Soumita : Commenting Ends */
		
		/*  Added by Soumita on 20.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
		bean = ((DemurrageEndorsementAction) actn).getBean();
		
		String bill_no = objLocalRemote.getBillNo();
		System.out.println(bill_no);
		bean.setBill_no(bill_no);
		bean.setAppl_name("IA_EA");
		bean.setApplNameDesc("Import/Export Application");
		bean.setService_code("S/27");
		bean.setService_code_name("TRANSIT");
		
		ControllerUtil.setAuditInfo(request, bean);
		
		bean.setStatus_flag("S");
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Transit Endorsement Added Successfully-  <b><font color='navy'>"+((String[])ret)[1]+"</font></b>");
		} else {
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return add(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			deleteDraft
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private void deleteDraft()
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		/*String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";*/
		//bean = (LicenseRentDemandNoteGenerationEBean) obj;
		String sql="delete from PO_TH_DEMU_ENDORSEMENT where status_flag='D'" ;
		
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			Statement stmt1 = conn.createStatement();

			pstmt.executeQuery(sql);
			/*while(rs1!=null && rs1.next()){
				party_cd = rs1.getString(1);
			}
			rs1.close();*/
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
//		return party_cd;
	}// End of Method.
	

		/*  Commented by Soumita on 20.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
	/*public String procedureCall(Object obj,String Pk){
		Connection conn = null;
		CallableStatement cs = null;
		
		try {
			DemurrageEndorsementHdrEBean header=(DemurrageEndorsementHdrEBean) obj;
			String currentDate = ModelUtil.dateYYYYToString(new Date());
			
			conn = ModelUtil.getDSConnection();
			//cs = conn.prepareCall("{call PO_PROCESS_PKG.proc_wharfage_assessment(?,?,?,?,?)}");
			
			cs = conn.prepareCall("{call PO_PROCESS_PKG.PROC_DEMURRAGE_ENDORSEMENT(?,?,?,?,?,?,?,?)}");
			
			//cs.setString(1, header.getRef_endorsement_no());
			cs.setString(1, Pk);
			//cs.setString(2, header.getRef_endorsement_date_s());
			cs.setString(2, currentDate);
			//cs.setString(3, pk);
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
			
			 Added by Soumita for Error handling 
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			 Adding Ends : Soumita 
			
			return null;
		}
		
	}*/
	

		/*  Commented by Soumita on 20.05.2013 as per new spec sent by Subhabrata da
	 * 
	 */
	/*private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
       
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }*/
	
	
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
		
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(param);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,PortAssessmentHeaderEBean.class.getName());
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
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		//this.getSession(zone);
		
		String endorseNo =(String) request.getParameter("ref_endorsement_no_rs");
		String applNo =(String) request.getParameter("appl_no_rs");
		String vcn =(String) request.getParameter("vcn_rs");
		String vesselNo =(String) request.getParameter("vessel_no_rs");
		String vesselName =(String) request.getParameter("vessel_name_rs");
		String agent =(String) request.getParameter("agent_customer_name_rs");
		String billToParty =(String) request.getParameter("bill_to_party_name_rs");
		String status =(String) request.getParameter("statusDesc_rs");
		
		if(endorseNo==null)
			endorseNo="";
		if(applNo==null)
			applNo="";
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
		
		String[] param={endorseNo,applNo,vcn,vesselNo,vesselName,agent,billToParty,status,zone};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,DemurrageEndorsementHdrEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	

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
//		String ref_endr = request.getAttribute("ref_endr_no").toString();
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		this.getSession(zone);
		
		if (actn != null)
        {
			bean = ((DemurrageEndorsementAction) actn).getBean();
		}
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		DemurrageEndorsementHdrEBean ret = new DemurrageEndorsementHdrEBean();
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
			ret = (DemurrageEndorsementHdrEBean) objLocalRemote.getByPK(pkValArry[0]);
		}

			if(strPKs=="") {
				String pk_endr=bean.getRef_endorsement_no();
				ret = (DemurrageEndorsementHdrEBean) objLocalRemote.getByPK(pk_endr);
       }
		
		
		ret.setAppl_name("IA_EA");
		ret.setApplNameDesc("Import/Export Application");
		ret.setService_code("S/27");
		ret.setService_code_name("TRANSIT");
		
		if (actn != null)
			((DemurrageEndorsementAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Detail Tabs
		ArrayList actualDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getActualDetailEBean().toArray(), DemurrageEndorsementActualDtlEBean.class.getName());
		
		ArrayList assesmntDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAssessmentDetailEBean().toArray(), DemurrageEndorsementAssessDtlEBean.class.getName());
		
		ret.setActualDetailEBean(null);
		ret.setAssessmentDetailEBean(null);
		
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "ACTUAL_DETAIL_GRID",actualDtlList,DemurrageEndorsementActualDtlEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "ASSESSMENT_DETAIL_GRID",assesmntDtlList,DemurrageEndorsementAssessDtlEBean.class.getName());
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
			bean = ((DemurrageEndorsementAction) actn).getBean();
		}
		
		String pk = bean.getRef_endorsement_no();
		DemurrageEndorsementHdrEBean oldBean = (DemurrageEndorsementHdrEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		oldBean.setStatus_flag(bean.getStatus_flag());
		oldBean.setModified_by(bean.getModified_by());
		oldBean.setModified_on(bean.getModified_on());
		
		
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
//		bean.setZone_id(zoneID);
		
		
		Object ret = objLocalRemote.edit(oldBean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Transit Endorsement Updated Successfully ");
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		04-DEC-2012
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
		if (actn != null)
        {
			bean = ((DemurrageEndorsementAction) actn).getBean();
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
		
	
		if(pkValArry[1].equals("S"))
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
				al.add("Transit Endorsement Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			}
			else if (((String[])ret)[0].equals("success")) {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Transit Endorsement Deleted Successfully");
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
				bean = ((DemurrageEndorsementAction) actn).getBean();
			}
			boolean found = false;
			String chkFldErrMsg = null;
			/*String chkFldErrMsg = ValidateUtil.chkFld(bean.getAppl_no(),"Application No.", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.appl_no", chkFldErrMsg);
				addFieldError("bean.vessel_no", "Vessel No is required.");
				addFieldError("bean.vcn", "VCN is required.");
				addFieldError("bean.vessel_name", "Vessel Name is required.");
				addFieldError("bean.appl_type", "Application Type is required.");
				addFieldError("bean.agent_customer_name", "Agent/Customer No is required.");
				found = true;
			}*/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAppl_no(),"Application Number", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.appl_no", chkFldErrMsg);
				found = true;
			}
			
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAppl_type(),"Application Type", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.appl_no", chkFldErrMsg);
				bean.setAppl_no("");
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_amt(),"Assessed Amount", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.appl_no", "Use Tab button after selecting the Application Number for Transit Endorsement to process");
				bean.setAppl_no("");
				found = true;
			}
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_cont_type_name(),"Cargo/Container Type", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.cargo_cont_type_name", chkFldErrMsg);
				found = true;
			}*/
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getBill_no(), "Bill No","M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.bill_no", chkFldErrMsg);
				found = true;
			}*/
// Blocked by Ayan @ 16/01/2013			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getPayment_mode_desc(),"Payment Mode", "M");
//			if (chkFldErrMsg != null) {
//				addFieldError("bean.payment_mode_desc", chkFldErrMsg);
//				found = true;
//			}
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getBill_to_party_name(),"Bill To Party", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.bill_to_party_name", chkFldErrMsg);
				found = true;
			}*/
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getLocation_type_name(),"Location Type", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.location_type_name", chkFldErrMsg);
				found = true;
			}
			*/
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
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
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
			actDetailBean = ((DemurrageEndorsementAction) actn).getActDetailBean();
			
			/*String otherGrid[]={"ASSESSMENT_DETAIL_GRID"};
			String otherEbean[]={DemurrageEndorsementAssessDtlEBean.class.getName()}*/;
			
			ControllerUtil.multiEntryAddEdit(actn,actDetailBean,"ACTUAL_DETAIL_GRID",request,
					DemurrageEndorsementActualDtlEBean.class.getName(),null,null,null);	// M.E.
							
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
			ControllerUtil.multiEntryGet(actn, ((DemurrageEndorsementAction)actn).getActDetailBean(), "ACTUAL_DETAIL_GRID", "bean", "actDetailBean", request);
			
			ControllerUtil.setActiveTag(request, "2");
			
						
			String otherGrid[]={"ASSESSMENT_DETAIL_GRID"};
			String otherEbean[]={DemurrageEndorsementAssessDtlEBean.class.getName()};
			
			// Added for View-mode 			
			DemurrageEndorsementHdrEBean act = (DemurrageEndorsementHdrEBean)((DemurrageEndorsementAction)actn).getBean();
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
			
			
			/*try {
				ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}*/
			
			//return ControllerUtil.multiEntryGetForward(request);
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
		ControllerUtil.multiEntryDelete(actn, DemurrageEndorsementActualDtlEBean.class, "ACTUAL_DETAIL_GRID", "bean", request);	//M.E.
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
//			ControllerUtil.setPageSuccessMessage(request,
//					"Vessel details of Vessel Assesment of Charge Application Deleted Successfully");
		} 
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Vessel Assesment of Charge Application");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
//		String gridIds[]={"vesselAssesmentDetail_grid_id"};
//		String ebeanClassName[]={VesselAssesmentOfChargeDtlEBean.class.getName()};			
//		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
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
		assDetailBean = ((DemurrageEndorsementAction) actn).getAssDetailBean();
		
		ControllerUtil.multiEntryAddEdit(actn,assDetailBean,"ASSESSMENT_DETAIL_GRID",request,
				DemurrageEndorsementAssessDtlEBean.class.getName(),null,null,null);// M.E.
		
				
		((DemurrageEndorsementAction) actn).setAssDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForAssessmentDetail
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************//*	
	
	public String confirm(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		bean = ((DemurrageEndorsementAction) actn).getBean();
		String pk=bean.getRef_endorsement_no();
//		ControllerUtil.multiEntryAddEdit(actn,assDetailBean,"ASSESSMENT_DETAIL_GRID",request,
//				DemurrageEndorsementAssessDtlEBean.class.getName(),null,null,null);// M.E.
		
		DemurrageEndorsementHdrEBean oldBean = (DemurrageEndorsementHdrEBean) objLocalRemote.getByPK(pk);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
//		((DemurrageEndorsementAction) actn).setAssDetailBean(null);
//		ControllerUtil.setActiveTag(request, "1");
		bean.setStatus_flag("S");
		Object ret = objLocalRemote.confirm(oldBean);
		if (((String[])ret)[0].equals("success")) {
			//ControllerUtil.setPageSuccessMessage(request,"Transit Endorsement Updated Successfully ");
			ControllerUtil.setPageSuccessMessage(request,"Transit Endorsement Added Successfully -  <b><font color='navy'>"+pk+"</font></b>");
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
		
		
	}*/
	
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

		ControllerUtil.multiEntryGet(actn, ((DemurrageEndorsementAction)actn).getAssDetailBean(), "ASSESSMENT_DETAIL_GRID", "bean", "assDetailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		/*if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);*/
		
		String otherGrid[]={"ACTUAL_DETAIL_GRID"};
		String otherEbean[]={DemurrageEndorsementActualDtlEBean.class.getName()};
		
		// Added for View-mode 			
		DemurrageEndorsementHdrEBean act = (DemurrageEndorsementHdrEBean)((DemurrageEndorsementAction)actn).getBean();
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
		ControllerUtil.multiEntryDelete(actn, DemurrageEndorsementAssessDtlEBean.class, "ASSESSMENT_DETAIL_GRID", "bean", request);//M.E.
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
		String ebeanClassName[]={DemurrageEndorsementAssessDtlEBean.class.getName()};
		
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
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpApplicationNo(zoneID);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, TransitEndorsementVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAutoIaEaNo
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAutoIaEaNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoIaEaNo(new String[]{"iaEa","%"+request.getParameter("term")+"%","zoneId",zoneId}));
		return "ajaxReturn";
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
	
	// Added by Soumita on 16.07.2013 for Transit Admission Delivery Report //	
	/*********************************************************************
	*
	* Method Name:			reportGenerate
	* Date of Creation:		16-JULY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Transit Admission Delivery report.
	*
	********************************************************************/
	public String reportGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String appl_no = request.getParameter("appl_no").toString();
		
		request.getSession().setAttribute("PARAM", appl_no);
		return "report";
	}

}
