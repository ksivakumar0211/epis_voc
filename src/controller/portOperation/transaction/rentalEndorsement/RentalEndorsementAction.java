package controller.portOperation.transaction.rentalEndorsement;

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
import model.portOperation.transaction.rentalEndorsement.IRentalEndorsementSBeanGeneric;
import model.portOperation.transaction.rentalEndorsement.RentalAssessEndorseDetailEBean;
import model.portOperation.transaction.rentalEndorsement.RentalEndorseDetailEBean;
import model.portOperation.transaction.rentalEndorsement.RentalEndorseHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.AllotmentOrderVacationVwEBean;
import model.view.PortAssessmentApplicationNoViewEBean;
import model.view.PortAssessmentCargoContainerViewEBean;
import model.view.PortAssessmentLocationTypeViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;
import controller.common.pageControl.CntCombo;
import controller.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class RentalEndorsementAction extends CommonActionHandler{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IRentalEndorsementSBeanGeneric  objLocalRemote = null;
	
	private RentalEndorseHeaderEBean bean;
	private RentalEndorseDetailEBean actDetailBean;
	private RentalAssessEndorseDetailEBean assDetailBean;
	
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Rent Vacation.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Rent Vacation.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Rent Vacation.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Rent Vacation.Show";
	
	
	private ArrayList<CntCombo> ddCashChequeDesc;
	private ArrayList<CntCombo> actDdCashChequeDesc;
	private ArrayList<CntCombo> rfndDdCashChequeDesc;
	private ArrayList<CntCombo> statusDesc;
	private ArrayList<CntCombo> adjustDesc;
	

	public IRentalEndorsementSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IRentalEndorsementSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public RentalEndorseHeaderEBean getBean() {
		return bean;
	}

	public void setBean(RentalEndorseHeaderEBean bean) {
		this.bean = bean;
	}

	public RentalEndorseDetailEBean getActDetailBean() {
		return actDetailBean;
	}

	public void setActDetailBean(RentalEndorseDetailEBean actDetailBean) {
		this.actDetailBean = actDetailBean;
	}

	public RentalAssessEndorseDetailEBean getAssDetailBean() {
		return assDetailBean;
	}

	public void setAssDetailBean(RentalAssessEndorseDetailEBean assDetailBean) {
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

	
	public RentalEndorsementAction() 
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
		adjustDesc = new ArrayList<CntCombo>();
	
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
		
		adjustDesc.add(new CntCombo("Y", "Yes")); 
		adjustDesc.add(new CntCombo("N", "No"));
		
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
	
	private IRentalEndorsementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RentalEndorsementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRentalEndorsementSBeanGeneric) obj;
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
		/*  Commented by Soumita on 07.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
		/*bean = new RentalEndorseHeaderEBean();
		
		String bill_no = objLocalRemote.getBillNo();
		System.out.println(bill_no);
		bean.setBill_no(bill_no);
		bean.setAppl_name("IA_EA");
		bean.setApplNameDesc("Import/Export Application");
		bean.setService_code("S/106");
		bean.setService_code_name("Rental");*/
		/* Soumita : Commenting Ends */
		
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		this.getSession(zone);*/
		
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

	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		/*  Commented by Soumita on 07.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
		
		/*if (actn != null) {
			bean = ((RentalEndorsementAction) actn).getBean();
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
			
			
			String msg = procedureCall(bean,((String[])ret)[1]);
			if(msg.equals("success")){
				//String id = ((String[])ret)[1];
				//ControllerUtil.setPageSuccessMessage(request,"Rent Vacation Added Successfully-  <b><font color='navy'>"+id+"</font></b>");
			}
			else
				ControllerUtil.setPageErrorMessage(request, "Error: "+ "Procedure Call Failed");
			ControllerUtil.multiEntryClean(request);// M.E. ************************
			
//			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			bean.setRef_endorsement_no(((String[])ret)[1]);
			((RentalEndorsementAction) actn).setBean(bean);
//			return show(request,response,actn);	//"add"; // Forward name
			return edit(request,response,actn); // Forward name
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
			
			try {
				
				String gridIds[]={"ACTUAL_DETAIL_GRID,ASSESSMENT_DETAIL_GRID"};
				String ebeanClassName[]={RentalEndorseDetailEBean.class.getName(),RentalAssessEndorseDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return show(request,response,actn);//"add"; // Forward name
*/	
	/* Commenting Ends : Soumita */
		
		bean = ((RentalEndorsementAction) actn).getBean();
		
		String bill_no = objLocalRemote.getBillNo();
		System.out.println(bill_no);
		bean.setBill_no(bill_no);
		bean.setAppl_name("IA_EA");
		bean.setApplNameDesc("Import/Export Application");
		bean.setService_code("S/106");
		/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
		bean.setType_of_transaction("E");
		bean.setVacation_status("Y");
		bean.setVacationStatusDesc("Vacant");
		
		/*  Commented by Soumita on 07.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
		//bean.setService_code_name("Rental");
	//	String pk=bean.getRef_endorsement_no();
/*
		RentalEndorseHeaderEBean oldBean = (RentalEndorseHeaderEBean) objLocalRemote.getByPK(pk);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	*/
		/* Commenting Ends : Soumita */
		
		/*  Added by Soumita on 07.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
		ControllerUtil.setAuditInfo(request, bean);
		
		
		String cfsNo = this.getAllotNo(bean.getAppl_no());
		if(cfsNo.equals("")){
			bean.setStatus_flag("S");
			Object ret = objLocalRemote.add(bean);
			if(bean.getPayment_mode().equals("E"))
			{
				//String edi = this.getEdiNoDate(((String[])ret)[2]);
				/*StringTokenizer ediValues = new StringTokenizer(edi, ",");
				String[] ediArry = new String[ediValues.countTokens()];
				if(ediArry.length > 0)
				{
					int i = 0;
					while (ediValues.hasMoreTokens())
						ediArry[i++] = ediValues.nextToken();
				}*/
	
				if (((String[])ret)[0].equals("success"))
				{
					/*ControllerUtil.setPageSuccessMessage(request,
							"<br>Rent Vacation Added Successfully with: <b>"+((String[])ret)[1]+"</b><br>File Name : <b>"+edi+"</b> ");*/
					
					ControllerUtil.setPageSuccessMessage(request,
							"<br>Rent Vacation Added Successfully with: <b>"+((String[])ret)[1]+"</b> ");
				}
				else
				{		
					ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
				}
			}
			else{
				if (((String[])ret)[0].equals("success")) {
					ControllerUtil.setPageSuccessMessage(request,"Rent Vacation Added Successfully-  <b><font color='navy'>"+((String[])ret)[1]+"</font></b>");
				} else {
					ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
				}
			}
		}
		else
			ControllerUtil.setPageErrorMessage(request, "Rent Vacation already done for this Allotment No.");
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			
			return add(request,response,actn);
		
	}
	
	/* Soumita : Adding Ends */
	
	/*  Commented by Soumita on 07.05.2013 as per new spec sent by Subhabrata da
	 * 
	 */
	/*public String procedureCall(Object obj,String Pk){
		Connection conn = null;
		CallableStatement cs = null;
		
		try {
			RentalEndorseHeaderEBean header=(RentalEndorseHeaderEBean) obj;
			//String currentDate = ModelUtil.dateYYYYToString(new Date());
			
			conn = ModelUtil.getDSConnection();
			//cs = conn.prepareCall("{call PO_PROCESS_PKG.proc_wharfage_assessment(?,?,?,?,?)}");
			
			cs = conn.prepareCall("{call PO_PROCESS_PKG.proc_rental_vacation(?,?,?,?,?,?)}");
			
			//cs.setString(1, header.getRef_endorsement_no());
			cs.setString(1, Pk);
			//cs.setString(2, header.getRef_endorsement_date_s());
			cs.setString(2, header.getRef_endorsement_date_s());
			//cs.setString(3, pk);
//			cs.setString(3, header.getBill_to_party_id());
			cs.setString(3, header.getZone_id());
			cs.setString(4, "R");
			cs.setString(5, header.getAppl_no());
//			cs.setString(7, header.getAppl_type());
			cs.setString(6, header.getCreated_by()); 
//			cs.setString(9, header.getAdjust_flag()); 
			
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
	
	/* Commenting Ends : Soumita */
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
	
		/* Commented by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
/*//		String appName =(String) request.getParameter("applNameDesc_rs");
		String vcn =(String) request.getParameter("vcn_rs");
		String vesselNo =(String) request.getParameter("vessel_no_rs");
		String vesselName =(String) request.getParameter("vessel_name_rs");
		String agent =(String) request.getParameter("agent_customer_name_rs");
//		String billToParty =(String) request.getParameter("bill_to_party_name_rs");
		String status =(String) request.getParameter("statusDesc_rs");
		
//		if(appName==null)
//			appName="";
		if(vcn==null)
			vcn="";
		if(vesselNo==null)
			vesselNo="";
		if(vesselName==null)
			vesselName="";
		if(agent==null)
			agent="";
//		if(billToParty==null)
//			billToParty="";
		if(status==null)
			status="";
		
		String[] param={vcn,vesselNo,vesselName,agent,status};*/
		/* Commenting ends : Soumita */
		
		/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
		String appl_no = (String) request.getParameter("appl_no_rs");
		String ref_endorsement_no = (String) request.getParameter("ref_endorsement_no_rs");//Added by Soumita on 27.01.2014 against CR17JAN14_0173
		String vacation_date_s = (String) request.getParameter("vacation_date_s_rs");
		String allotment_order_date = (String) request.getParameter("allotment_order_date_rs");
		String agent_customer_name = (String) request.getParameter("agent_customer_name_rs");
		String category = (String) request.getParameter("category_rs");
		String plot = (String) request.getParameter("plot_rs");
		String vacationStatusDesc = (String) request.getParameter("vacationStatusDesc_rs");
		String ref_refund_no = (String) request.getParameter("ref_refund_no_rs");
		String ref_refund_tot_amt = (String) request.getParameter("ref_refund_tot_amt_rs");//Added by Soumita on 30.09.2013
		String msg_file_name = (String) request.getParameter("msg_file_name_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		if(appl_no==null)
			appl_no="";
		if(ref_endorsement_no==null)
			ref_endorsement_no="";//Added by Soumita on 27.01.2014 against CR17JAN14_0173
		if(vacation_date_s==null)
			vacation_date_s="";
		if(allotment_order_date==null)
			allotment_order_date="";
		if(agent_customer_name==null)
			agent_customer_name="";
		if(category==null)
			category="";
		if(plot==null)
			plot="";
		if(vacationStatusDesc==null)
			vacationStatusDesc="";
		if(ref_refund_no==null)
			ref_refund_no="";
		if(ref_refund_tot_amt==null)//Added by Soumita on 30.09.2013
			ref_refund_tot_amt="";
		if(msg_file_name==null)
			msg_file_name="";
		
		String[] param={appl_no,ref_endorsement_no,vacation_date_s,allotment_order_date,agent_customer_name,category,plot,vacationStatusDesc,ref_refund_no,ref_refund_tot_amt,msg_file_name,zone};
		/* Adding Ends : Soumita */
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,RentalEndorseHeaderEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	

	/*public void getSession(String zone_id) {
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
	}*/
	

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
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		this.getSession(zone);*/
		
		if (actn != null)
        {
			bean = ((RentalEndorsementAction) actn).getBean();
		}
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		RentalEndorseHeaderEBean ret = new RentalEndorseHeaderEBean();
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
				ret = (RentalEndorseHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		}
		
		if(strPKs=="") {
			String pk_endr=bean.getRef_endorsement_no();
			ret = (RentalEndorseHeaderEBean) objLocalRemote.getByPK(pk_endr);
		}
	
		/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
		double ref_actual_tot_amt=0,ref_assess_tot_amt=0,rdnRaised=0,rdnPay=0;
		
		if(ret.getRef_actual_tot_amt()!=null)
		{
		ref_actual_tot_amt = Double.parseDouble(ret.getRef_actual_tot_amt().toString());
		}
		if(ret.getRef_assess_tot_amt()!=null)
		{
		ref_assess_tot_amt = Double.parseDouble(ret.getRef_assess_tot_amt().toString());
		}
		
		if((ref_actual_tot_amt - ref_assess_tot_amt) >0)
		{
			ret.setRdn_to_be_raised("Yes");
		}
		else
			ret.setRdn_to_be_raised("No");
		
		if(ret.getRef_assess_tot_amt()!=null)
		{
			ret.setRdn_raised(ret.getRef_assess_tot_amt());
		}

		String rdnPaid = getRDNPaid(ret.getAppl_no());
		
		if(rdnPaid!=null){
			ret.setRdn_paid(rdnPaid);
		rdnPay = Double.parseDouble(rdnPaid);
		}
		
		if(ret.getRef_assess_tot_amt()!=null)
		{
			rdnRaised = Double.parseDouble(ret.getRef_assess_tot_amt().toString());
		}
		
		
		double rdnPending = rdnRaised - rdnPay;
		
		if(rdnPending!=0)
			ret.setRdn_pending(""+rdnPending);
		/* Adding Ends : Soumita */
		
		ret.setAppl_name("IA_EA");
		ret.setApplNameDesc("Import/Export Application");
		ret.setService_code("S/106");
		ret.setService_code_name("Rental");
		
		if (actn != null)
			((RentalEndorsementAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Detail Tabs
		ArrayList actualDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getActualDetailEBean().toArray(), RentalEndorseDetailEBean.class.getName());
		
		ArrayList assesmntDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAssessmentDetailEBean().toArray(), RentalAssessEndorseDetailEBean.class.getName());
		
		ret.setActualDetailEBean(null);
		ret.setAssessmentDetailEBean(null);
		
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "ACTUAL_DETAIL_GRID",actualDtlList,RentalEndorseDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "ASSESSMENT_DETAIL_GRID",assesmntDtlList,RentalAssessEndorseDetailEBean.class.getName());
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
			bean = ((RentalEndorsementAction) actn).getBean();
		}
		
		String pk = bean.getRef_endorsement_no();
		RentalEndorseHeaderEBean oldBean = (RentalEndorseHeaderEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		oldBean.setStatus_flag(bean.getStatus_flag());
		oldBean.setModified_by(bean.getModified_by());
		oldBean.setModified_on(bean.getModified_on());

		
		Object ret = objLocalRemote.edit(oldBean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Rent Vacation Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	// Added by Soumita on 07.05.2013 as per new spec sent by Subhabrata da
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
		
		@SuppressWarnings({ "unchecked", "rawtypes" })
		public Object populateDetail(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception 
		{
			if (actn != null) {
				bean = ((RentalEndorsementAction) actn).getBean();
			}
			ControllerUtil.setAuditInfo(request, bean);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			bean.setZone_id(zoneID);
			this.deleteDraft();
			
			/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
			
			double ref_actual_tot_amt=0,ref_assess_tot_amt=0,rdnRaised=0,rdnPay=0;
			
			ref_assess_tot_amt = getRefAssessTot(bean.getAppl_no());
			
			ArrayList ret = (ArrayList) objLocalRemote.populateDetail(bean);
			
			ArrayList<RentalEndorseHeaderEBean> headerlist=(ArrayList<RentalEndorseHeaderEBean>) ret;
			
			if(headerlist.get(0).getRef_actual_tot_amt()!=null)
			{
			ref_actual_tot_amt = Double.parseDouble(headerlist.get(0).getRef_actual_tot_amt().toString());
			}
			/*if(headerlist.get(0).getRef_assess_tot_amt()!=null)
			{
			ref_assess_tot_amt = Integer.parseInt(headerlist.get(0).getRef_assess_tot_amt().toString());
			}*/
			
			
			
			if((ref_actual_tot_amt - ref_assess_tot_amt) >1)
			{
				bean.setRdn_to_be_raised("Yes");
			}
			else
				bean.setRdn_to_be_raised("No");
			
			/*if(headerlist.get(0).getRef_assess_tot_amt()!=null)
			{
				bean.setRdn_raised(headerlist.get(0).getRef_assess_tot_amt());
			}*/
		
			
			int ref_assess_tot_amt_int = (int)ref_assess_tot_amt;
			bean.setRdn_raised(""+ref_assess_tot_amt_int);
			
			bean.setVacation_status(" ");
			bean.setVacationStatusDesc("Occupied");
			
			String rdnPaid = getRDNPaid(bean.getAppl_no());
			
			if(rdnPaid!=null){
			bean.setRdn_paid(rdnPaid);
			rdnPay = Double.parseDouble(rdnPaid);
			}
			
			/*if(headerlist.get(0).getRef_assess_tot_amt()!=null)
			{
				rdnRaised = Integer.parseInt(headerlist.get(0).getRef_assess_tot_amt().toString());
			}*/
			
			rdnRaised = ref_assess_tot_amt;
			
			int rdnPending = (int) (rdnRaised - rdnPay);
			
			if(rdnPending!=0)
			bean.setRdn_pending(""+rdnPending);
			else
				bean.setRdn_pending("0");
			// Adding Ends : Soumita 
			
			/* Commented by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
			/*bean.setService_code_name("Rental");
			//bean.setRef_endorsement_no(headerlist.get(0).getRef_endorsement_no().toString());
			bean.setGl_code(headerlist.get(0).getGl_code().toString());
			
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
			
			//procedureCall(bean,bean.getRef_endorsement_no());
*/			
			/* Commenting Ends : Soumita */
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			
			return "add";
		}
		
		/* Soumita : Adding Ends */
		
		/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
		public double getRefAssessTot(String allotment_no) {
			Connection conn = ModelUtil.getDSConnection();
			PreparedStatement pstmt = null;
			Statement stmt1 = null;
			ResultSet rs1 = null;
			
			/*String sql1=" select sum(nvl(GRAND_TOTAL_AMT,0)) "+
						" from PO_DEMAND_NOTE_DATA "+
						" where STATUS_FLAG='S' "+
						" and ALLOTMENT_ORDER_NO='"+allotment_no+"'";*/
			
			String sql1=" select sum(nvl(RENT_AMOUNT,0))+po_process_pkg.PO_GET_ST_VALUE(sum(nvl(RENT_AMOUNT,0))) "+ 
						" from PO_DEMAND_NOTE_DATA  "+
						" where STATUS_FLAG='S' "+
						" and ALLOTMENT_ORDER_NO='"+allotment_no+"'";
			
			String query="";
			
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
					query = rs1.getString(1);
					}
				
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
			if(query!=null){
			double s = Double.parseDouble(query);
			return s;
			}
			else
				return 0;
			
		}
		/* Adding Ends : Soumita */
		
		/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
		public String getRDNPaid(String allotment_no) {
			Connection conn = ModelUtil.getDSConnection();
			PreparedStatement pstmt = null;
			Statement stmt1 = null;
			ResultSet rs1 = null;
			
/*			String sql1=" select sum(GRAND_TOTAL_AMT) "+
						" from PO_DEMAND_NOTE_DATA "+
						" where ALLOTMENT_ORDER_NO='"+allotment_no+"'"+
						" and DEMAND_NOTE_ID in "+
						"(select demand_note_id from "+
						" CT_T_ASSESS_DEMAND_NOTE "+
						" where cfs_no in "+
						" (select ref_cfs_no from gn_th_invoice "+
						" where PAYMENT_REALISED_FLAG='Y')) ";*/
			
			String sql1=" select sum(nvl(RENT_AMOUNT,0))+po_process_pkg.PO_GET_ST_VALUE(sum(nvl(RENT_AMOUNT,0))) "+
					" from PO_DEMAND_NOTE_DATA "+
					" where ALLOTMENT_ORDER_NO='"+allotment_no+"'"+
					" and DEMAND_NOTE_ID in "+
					"(select demand_note_id from "+
					" CT_T_ASSESS_DEMAND_NOTE "+
					" where cfs_no in "+
					" (select ref_cfs_no from gn_th_invoice "+
					" where PAYMENT_REALISED_FLAG='Y')) ";
			
			String query="";
			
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
					query = rs1.getString(1);
					}
				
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
			
			return query;
		}
		/* Adding Ends : Soumita */
		
		/******************************************************************
		*
		* Method Name:			getEdiNoDate
		* Date of Creation:		28-JAN-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		String, String
		* Outputs:				String
		* Purpose:				To get the Query.
		*
		********************************************************************/
		private String getEdiNoDate (String allotment_no)
		{
			Connection conn = ModelUtil.getDSConnection();
			PreparedStatement pstmt = null;
			Statement stmt1 = null;
			ResultSet rs1 = null;
					
			String sql="select NVL(MSG_FILE_NAME,' ') MSG_FILE_NAME from GN_TH_INVOICE where REF_CFS_NO='"+allotment_no+"' and TYPE_OF_TRANSACTION='E' and rownum=1";
			String edi_no="";
			//String edi_dt="";
			String query="";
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
				stmt1 = conn.createStatement();
				rs1 = pstmt.executeQuery(sql);
				
				while(rs1!=null && rs1.next()){
				edi_no = rs1.getString(1);
				//edi_dt = ModelUtil.dateYYYYToString(rs1.getDate(2));
				}
				//query = edi_no+","+edi_dt;
				query = edi_no;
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
			
			return query;
		}// End of Method.
		
		
		/******************************************************************
		*
		* Method Name:			getAllotNo
		* Date of Creation:		05-JUN-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		String, String
		* Outputs:				String
		* Purpose:				To get the Query.
		*
		********************************************************************/
		private String getAllotNo (String allotment_no)
		{
			Connection conn = ModelUtil.getDSConnection();
			PreparedStatement pstmt = null;
			Statement stmt1 = null;
			ResultSet rs1 = null;
					
			String sql="select APPL_NO from PO_TH_RENTAL_ENDORSE where APPL_NO='"+allotment_no+"'"+
					   "and STATUS_FLAG='S'";
			String cfsNo="";
			//String edi_dt="";
			String query="";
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
				stmt1 = conn.createStatement();
				rs1 = pstmt.executeQuery(sql);
				
				while(rs1!=null && rs1.next()){
					cfsNo = rs1.getString(1);
				//edi_dt = ModelUtil.dateYYYYToString(rs1.getDate(2));
				}
				//query = edi_no+","+edi_dt;
				if(cfsNo!=null)
				query = cfsNo;
				else
					query = "";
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
			
			return query;
		}// End of Method.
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
			bean = ((RentalEndorsementAction) actn).getBean();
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
				al.add("Rent Vacation Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			}
			else if (((String[])ret)[0].equals("success")) {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Rent Vacation Deleted Successfully");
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
	
	/*  Commented by Soumita on 07.05.2013 as per new spec sent by Subhabrata da
	 * 
	 */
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
		bean = ((RentalEndorsementAction) actn).getBean();
		String pk=bean.getRef_endorsement_no();
//		ControllerUtil.multiEntryAddEdit(actn,assDetailBean,"ASSESSMENT_DETAIL_GRID",request,
//				DemurrageEndorsementAssessDtlEBean.class.getName(),null,null,null);// M.E.
		RentalEndorseHeaderEBean oldBean = (RentalEndorseHeaderEBean) objLocalRemote.getByPK(pk);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
				
//		((DemurrageEndorsementAction) actn).setAssDetailBean(null);
//		ControllerUtil.setActiveTag(request, "1");
		bean.setStatus_flag("S");
		Object ret = objLocalRemote.confirm(oldBean);
		if (((String[])ret)[0].equals("success")) {
			//ControllerUtil.setPageSuccessMessage(request,"Rent Vacation Updated Successfully ");
			ControllerUtil.setPageSuccessMessage(request,"Rent Vacation Added Successfully-  <b><font color='navy'>"+pk+"</font></b>");
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
		
		
	}*/
	/* Soumita : Commenting Ends */
	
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
		String sql="delete from PO_TH_RENTAL_ENDORSE where status_flag='D'" ;
		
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
	
	@SuppressWarnings("unchecked")
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		if (vTask.equals("addSave")) 
		{
			if (actn != null) {
				bean = ((RentalEndorsementAction) actn).getBean();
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
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAppl_no(),"Allotment Order No.", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.appl_no", chkFldErrMsg);
				found = true;
			}
			
			/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVacation_date(),"Vacation Date", "MD",null,null);
			if (chkFldErrMsg != null) {
				addFieldError("bean.vacation_date_s", chkFldErrMsg);
				found = true;
			}
			//bean.ref_assess_tot_amt
			//bean.ref_actual_tot_amt
			/*try {
				Double assessTotalAmount=Double.parseDouble(bean.getRef_assess_tot_amt());
				Double actualTotalAmount=Double.parseDouble(bean.getRef_actual_tot_amt());
				
				if(actualTotalAmount-assessTotalAmount > 0)
				{
					try {
						ControllerUtil.setPageErrorMessage(request,"More Demand Note Pending For This Allotment No.");
						return (Object) new Object[] { "add", getFieldErrors() };
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			} catch (NumberFormatException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}*/
			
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

// BLOCKED BY AYAN 16/01/2013
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getPayment_mode_desc(),"Payment Mode", "M");
//			if (chkFldErrMsg != null) {
//				addFieldError("bean.payment_mode_desc", chkFldErrMsg);
//				found = true;
//			}
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getBill_to_party_name(),"Bill To Party", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.bill_to_party_name", chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLocation_type_name(),"Location Type", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.location_type_name", chkFldErrMsg);
				found = true;
			}*/
// BLOCKED BY AYAN 16/01/2013			
//			if(bean.getRef_refund_dd_cash_chq_flg() != null){
//			if(bean.getRef_refund_dd_cash_chq_flg().equals("Q"))
//			{
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_refund_inst_no(),"Instrument No.", "M");
//				if (chkFldErrMsg != null) {
//					addFieldError("bean.ref_assess_inst_no", chkFldErrMsg);
//					found = true;
//				}
//				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_refund_inst_date(),"Instrument Date", "M", null,null);
//				if (chkFldErrMsg != null) {
//					addFieldError("bean.ref_assess_inst_date_s", chkFldErrMsg);
//					found = true;
//				}
//			}
//			}
			
			/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
			if(!bean.getRdn_to_be_raised().equals("") && bean.getRdn_to_be_raised().equals("Yes"))
			{
				found = true;
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Still there is pending RDN to be raised");
				try {
					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			else
			{
				if(!bean.getRdn_pending().equals("") && Integer.parseInt(bean.getRdn_pending().toString())>0)
				{
					found = true;
					@SuppressWarnings("rawtypes")
					ArrayList al = new ArrayList();
					al.add("Still there is some RDN to be paid");
					try {
						ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
			/* Adding Ends : Soumita */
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
			actDetailBean = ((RentalEndorsementAction) actn).getActDetailBean();
			
			/*String otherGrid[]={"ASSESSMENT_DETAIL_GRID"};
			String otherEbean[]={RentalAssessEndorseDetailEBean.class.getName()};*/
			
			ControllerUtil.multiEntryAddEdit(actn,actDetailBean,"ACTUAL_DETAIL_GRID",request,
					RentalEndorseDetailEBean.class.getName(),null,null,null);	// M.E.
							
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
			ControllerUtil.multiEntryGet(actn, ((RentalEndorsementAction)actn).getActDetailBean(), "ACTUAL_DETAIL_GRID", "bean", "actDetailBean", request);
			
			ControllerUtil.setActiveTag(request, "2");
			
						
			String otherGrid[]={"ASSESSMENT_DETAIL_GRID"};
			String otherEbean[]={RentalAssessEndorseDetailEBean.class.getName()};
			
			// Added for View-mode 			
			RentalEndorseHeaderEBean act = (RentalEndorseHeaderEBean)((RentalEndorsementAction)actn).getBean();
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
		ControllerUtil.multiEntryDelete(actn, RentalEndorseDetailEBean.class, "ACTUAL_DETAIL_GRID", "bean", request);	//M.E.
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
		assDetailBean = ((RentalEndorsementAction) actn).getAssDetailBean();
		
		ControllerUtil.multiEntryAddEdit(actn,assDetailBean,"ASSESSMENT_DETAIL_GRID",request,
				RentalAssessEndorseDetailEBean.class.getName(),null,null,null);// M.E.
		
				
		((RentalEndorsementAction) actn).setAssDetailBean(null);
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

		ControllerUtil.multiEntryGet(actn, ((RentalEndorsementAction)actn).getAssDetailBean(), "ASSESSMENT_DETAIL_GRID", "bean", "assDetailBean", request);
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
		String otherEbean[]={RentalEndorseDetailEBean.class.getName()};
		
		// Added for View-mode 			
		RentalEndorseHeaderEBean act = (RentalEndorseHeaderEBean)((RentalEndorsementAction)actn).getBean();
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
		ControllerUtil.multiEntryDelete(actn, RentalAssessEndorseDetailEBean.class, "ASSESSMENT_DETAIL_GRID", "bean", request);//M.E.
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
		String ebeanClassName[]={RentalAssessEndorseDetailEBean.class.getName()};
		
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
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpApplicationNo(new Object[]{params,zone});
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortAssessmentApplicationNoViewEBean.class.getName());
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

	public ArrayList<CntCombo> getAdjustDesc() {
		return adjustDesc;
	}

	public void setAdjustDesc(ArrayList<CntCombo> adjustDesc) {
		this.adjustDesc = adjustDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		03-December-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		String str = strPKs.split(",")[2];
		request.getSession().setAttribute("PARAM",str );
		return "bill";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAllotmentOrderNo
	* Date of Creation:		28-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpAllotmentOrderNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAllotmentOrderNo(new Object[] {params,zone});
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AllotmentOrderVacationVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.setAttribute(ControllerUtil.Lookup_Disable_Value,"14###Payment not Realized"); //added by Sumoy
		return "lookup"; // Forward name
	}

	public Object lookUpAutoAllotmentOrderNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoAllotmentOrderNo(new String[]{"allot","%"+request.getParameter("term")+"%",
																										"zoneId",zoneID}));
		return "ajaxReturn";
	}

	
}
