package controller.portOperation.transaction.allotmentOrderGeneration;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.vehicleTypeMaster.VSMUOMVWEBean;
import model.portOperation.transaction.allotmentOrderGeneration.AllotmentOrderGenerationEBean;
import model.portOperation.transaction.allotmentOrderGeneration.GroundAllotmentViewEBean;
import model.portOperation.transaction.allotmentOrderGeneration.IAllotmentOrderGenerationSBeanGeneric;
import model.portOperation.transaction.allotmentOrderGeneration.RentRequisitionViewForAllotmentEBean;
import model.portOperation.transaction.allotmentOrderGeneration.StorePositionVwEBean;
import model.portOperation.transaction.allotmentOrderGeneration.VSUOMVwEBean;
import model.portOperation.transaction.rentRequisition.LocMasterVwEBean;
import model.portOperation.transaction.rentRequisition.Party2VwEBean;
import model.portOperation.transaction.rentRequisition.RentRequisitionEBean;
import model.portOperation.transaction.rentRequisition.VSMCargoMst1VwEBean;
import model.portOperation.transaction.rentRequisition.VSMCargoType1VwEBean;
import model.portOperation.transaction.rentRequisition.VSMServices1VwEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class AllotmentOrderGenerationAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	
	IAllotmentOrderGenerationSBeanGeneric objLocalRemote = null;
	
	private RentRequisitionEBean bean;
	private AllotmentOrderGenerationEBean detailBean;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Transaction.Allotment Order Generation.Add";	//added by priyanka as per instruction of subhobrata da
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Allotment Order Generation.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Allotment Order Generation.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Allotment Order Generation.View";
	
	private ArrayList<CntCombo> dangerousCategoryTypeDesc;
	private ArrayList<CntCombo> freshAllotmentDesc;
	private ArrayList<CntCombo> rentBasisDesc;
	private ArrayList<CntCombo> paymentModeDesc;
	private ArrayList<CntCombo> ddChqCshFlagDesc;
	private ArrayList<CntCombo> OpenClosedFlagDesc;

	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}
	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	public ArrayList<CntCombo> getDdChqCshFlagDesc() {
		return ddChqCshFlagDesc;
	}
	public void setDdChqCshFlagDesc(ArrayList<CntCombo> ddChqCshFlagDesc) {
		this.ddChqCshFlagDesc = ddChqCshFlagDesc;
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
	
	public ArrayList<CntCombo> getRentBasisDesc() {
		return rentBasisDesc;
	}
	public void setRentBasisDesc(ArrayList<CntCombo> rentBasisDesc) {
		this.rentBasisDesc = rentBasisDesc;
	}
	
	public RentRequisitionEBean getBean() {
		return bean;
	}
	public void setBean(RentRequisitionEBean bean) {
		this.bean = bean;
	}
	
	public AllotmentOrderGenerationEBean getDetailBean() {
		return detailBean;
	}
	public void setDetailBean(AllotmentOrderGenerationEBean detailBean) {
		this.detailBean = detailBean;
	}
			
	//Default Constructor
	public AllotmentOrderGenerationAction() {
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
		rentBasisDesc = new ArrayList<CntCombo>();
		paymentModeDesc = new ArrayList<CntCombo>();
		ddChqCshFlagDesc = new ArrayList<CntCombo>();
		
		dangerousCategoryTypeDesc.add(new CntCombo("Y", "Yes"));
		dangerousCategoryTypeDesc.add(new CntCombo("N", "No"));
		
		freshAllotmentDesc.add(new CntCombo("Y", "Yes"));
		freshAllotmentDesc.add(new CntCombo("N", "No"));
				
		rentBasisDesc.add(new CntCombo("W", "Weekly"));
		rentBasisDesc.add(new CntCombo("M", "Monthly"));
		
//		paymentModeDesc.add(new CntCombo("P", "PD")); // commented as per instruction of suman da @ 25-04-2013
		paymentModeDesc.add(new CntCombo("P", "PCS")); // added as per instruction of suman da @ 25-04-2013
		paymentModeDesc.add(new CntCombo("E", "EDI"));
//		paymentModeDesc.add(new CntCombo("S", "Counter"));
		
		ddChqCshFlagDesc.add(new CntCombo("C", "Cash"));
		ddChqCshFlagDesc.add(new CntCombo("D", "DD"));
		ddChqCshFlagDesc.add(new CntCombo("Q", "Cheque"));
		
		OpenClosedFlagDesc = new ArrayList<CntCombo>();
		OpenClosedFlagDesc.add(new CntCombo("OPEN", "OPEN"));
		OpenClosedFlagDesc.add(new CntCombo("COVERED", "COVERED"));
		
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
	
	private IAllotmentOrderGenerationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AllotmentOrderGenerationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAllotmentOrderGenerationSBeanGeneric) obj;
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
		String str = strPKs.split(",")[2];
		request.getSession().setAttribute("PARAM",str );
		return "report";
	}
	//added by priyanka as per instruction of subhobrata da :starts
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
	/*	SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId = sesInfo.getUserInfo().getSelectedZoneID();
		this.getSession(zoneId);*/
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception 
		{
			if (actn != null)
			{
				bean = ((AllotmentOrderGenerationAction) actn).getBean();
			}
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneId = sesInfo.getUserInfo().getSelectedZoneID();
			bean.setZone_id(zoneId);
			ControllerUtil.setAuditInfo(request, bean);
			
			Object ret = objLocalRemote.add(bean);
			if(bean.getPayment_mode().equals("E"))
			{
				String edi = this.getEdiNoDate(((String[])ret)[2]);
				StringTokenizer ediValues = new StringTokenizer(edi, ",");
				String[] ediArry = new String[ediValues.countTokens()];
				if(ediArry.length > 0)
				{
					int i = 0;
					while (ediValues.hasMoreTokens())
						ediArry[i++] = ediValues.nextToken();
				}

				if (((String[])ret)[0].equals("success"))
				{
					ControllerUtil.setPageSuccessMessage(request,
							"<br>Allotment Order Generation Added Successfully with Allotment No: <b>"+((String[])ret)[2]+"</b><br>EDI No. : <b>"+ediArry[0]+"</b> & Date : <b>"+ediArry[1]+"</b>");
				}
				else
				{		
					ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
					ControllerUtil.setPageName(request, ADD_PAGE_NAME);
					return "edit";
				}
			}
			else
			{
				if (((String[])ret)[0].equals("success"))
				{
					ControllerUtil.setPageSuccessMessage(request,
							"Allotment Order Generation Added Successfully with Allotment No: <b>"+((String[])ret)[2]+"</b>");
				}
				else
				{		
					ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
					ControllerUtil.setPageName(request, ADD_PAGE_NAME);
					return "edit";
				}
			}
			return show(request, response, actn);
		}	
	//added by priyanka as per instruction of subhobrata da :starts
	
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
				
		String sql="select NVL(FILE_NAME,' ') FILE_NAME,SENT_OUT from GN_T_EDI_MSG where REF_NO='"+allotment_no+"' and rownum=1";
		String edi_no="";
		String edi_dt="";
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
			edi_dt = ModelUtil.dateYYYYToString(rs1.getDate(2));
			}
			query = edi_no+","+edi_dt;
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
	* Method Name:			edit
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
	/*	SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId = sesInfo.getUserInfo().getSelectedZoneID();
		this.getSession(zoneId);*/
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);	// M.E. *************
		RentRequisitionEBean ret = (RentRequisitionEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		@SuppressWarnings("rawtypes")
		ArrayList allotmentOrderGenDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAllotOrderGenEBean().toArray(), AllotmentOrderGenerationEBean.class.getName());
		
		ret.setAllotOrderGenEBean(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"allotmentOrderGeneration_grid_id",allotmentOrderGenDtlList,AllotmentOrderGenerationEBean.class.getName());
			((AllotmentOrderGenerationAction) actn).setBean(ret);
		}
		ControllerUtil.multiEntryArrangeAll("allotmentOrderGeneration_grid_id", request, allotmentOrderGenDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		//added by priyanka as per instruction of subhobrata da :starts
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		ControllerUtil.enableViewMode(request);	
		//added by priyanka as per instruction of subhobrata da :ends
		
		/* Open Edit Page in View Mode Only when		  
		 * Status Flag will be S -> Submit
		 * */
		/*if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}*/
				
		// Added By Ayan.
		
		/*detailBean= new AllotmentOrderGenerationEBean();
		detailBean.setUom("U/150");
		detailBean.setUom_desc("SQUARE METER");*/
		
		// commented by Prosenjit.
		
		
		/** new addition by Prosenjit on 25.01.2013. **/
		if(ret.getDd_chq_csh_flag()!=null){
		if(ret.getDd_chq_csh_flag().equalsIgnoreCase("Q")){
			if(ret.getInstrument_no()!=null){
				ret.setInstrument_no_desc(ret.getInstrument_no());
			}
			if(ret.getInstrument_date()!=null){
				ret.setInstrument_date_s_desc(ModelUtil.dateYYYYToString(ret.getInstrument_date()));
			}
		  }
		}
		/** end of addition **/
		/*try{
		String msg = this.callCautionDepositFunc(ret);
		ret.setCaution_deposit_opbal(msg);
		
		}catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();								
			//return this.getSQLErr(e);
		}*/
		return ControllerUtil.multiEntrySetForward(request, "edit"); // M.E. ************
	}
	
	/******************************************************************
	*
	* Method Name:			callCautionDepositFunc
	* Date of Creation:		28-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	/*private String callCautionDepositFunc (Object ob)
	{
		RentRequisitionEBean headerBean = (RentRequisitionEBean) ob;
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql="SELECT PO_PROCESS_PKG.GET_RENT_AMOUNT('"+ModelUtil.dateYYYYToString(headerBean.getRent_start_date())+"','"+ModelUtil.dateYYYYToString(headerBean.getRent_end_date())+"','"+headerBean.getLocation_code()+"','"+headerBean.getQuantity()+"','"+headerBean.getUom()+"','"+headerBean.getZone_id()+"','"+ModelUtil.dateYYYYToString(headerBean.getAllotment_order_date())+"','"+headerBean.getRent_basis()+"') FROM DUAL";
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
	}// End of Method.
*/	/*private String[] callProcess(Object ob)
	{
			// TODO Auto-generated method stub
		RentRequisitionEBean headerBean = (RentRequisitionEBean) ob;
			try {
				
				try {
					Connection conn = ModelUtil.getDSConnection();
					CallableStatement cs = null;
					cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('DLYSUM')}");
					cs = conn.prepareCall("{call PO_PROCESS_PKG.GET_RENT_AMOUNT('"+headerBean.getRent_start_date()+"','"+headerBean.getRent_end_date()+"','"+headerBean.getLocation_code()+"','"+headerBean.getQuantity()+"','"+headerBean.getUom()+"','"+headerBean.getZone_id()+"','"+headerBean.getAllotment_order_date()+"','"+headerBean.getRent_basis()+"')}");
					cs.execute();
					conn.close();

					return new String[] { "success",""};
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();					
					return new String[] { "err", e.getMessage() };
					//return this.getSQLErr(e);
				}
			} catch (IllegalStateException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
				//return this.getSQLErr(e);
			} catch (SecurityException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
				//return this.getSQLErr(e);
			}
	}*/// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null)
		{
			bean = ((AllotmentOrderGenerationAction) actn).getBean();
		}
		
		RentRequisitionEBean oldBean = (RentRequisitionEBean) objLocalRemote.getByPK(new String[] {bean.getRent_req_document_no(),bean.getRent_req_amend_no()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Allotment Order Generation Detail
		
		@SuppressWarnings("rawtypes")
		ArrayList allotmentOrderGenDtlList = ControllerUtil.multiEntryCollectAll("allotmentOrderGeneration_grid_id",request);// M.E. ************************
		bean.setAllotOrderGenEBean(allotmentOrderGenDtlList);
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Allotment Order Generation Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return "edit";
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
/*		String strPKs = (String) request.getParameter("pk");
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
		
		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Allotment Order Generation Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Allotment Order Generation");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			ArrayList al = new ArrayList();
			al.add("Can't Delete Allotment Order Generation...");
			al.add("Application Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);*/
		return null;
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
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForAllotmentOrderGenerationOnEditPage"))
		{
			return validateAllotmentOrderGenerationForAddEdit(request, response, actn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page.  
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false,nan;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((AllotmentOrderGenerationAction) actn).getBean();
		}
		if (bean != null) {
			
			// Priyanka Added as per instruction of shubhobrata da :starts //
			
			if (bean.getAllotment_order_date_s() == null || bean.getAllotment_order_date_s().length() <= 0) {
				addFieldError("bean.allotment_order_date_s","Allotment Order Date is required.");
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRent_req_document_no(),"Request No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.rent_req_document_no",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGroundLocDesc(),"Plot No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.groundLocDesc",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_qty_mt(),"Cargo Quantity","PI#10");
			if (chkFldErrMsg != null)
			{				
				addFieldError("bean.cargo_qty_mt",chkFldErrMsg);
				found = true;
			}
			
			/*if (bean.getBay_from() == null || bean.getBay_from().equals("") || bean.getBay_from().length() <= 0) 
			{
				addFieldError("bean.bay_from","Bay From is required");
				found = true;
			}else{*/
			/*	if(bean.getBay_from() != null || bean.getBay_from().length() != 0){
					try{
						Integer recordNo = Integer.parseInt(bean.getBay_from().toString());
						if(recordNo < 0)
						{
							addFieldError("bean.bay_from", "Please Enter a positive Bay From");
							found = true;
						}
					}catch(Exception ex)
					{
						addFieldError("bean.bay_from", "Bay From is a Numeric Field");
						found = true;
					}
				}
			
			
			if (bean.getBay_to() == null || bean.getBay_to().equals("") || bean.getBay_to().length() <= 0) 
			{
				addFieldError("bean.bay_to","Bay To is required");
				found = true;
			}else{
				if(bean.getBay_to() != null || bean.getBay_to().length() != 0){
					try{
						Integer recordNo = Integer.parseInt(bean.getBay_to().toString());
						if(recordNo < 0)
						{
							addFieldError("bean.bay_to", "Please Enter a positive Bay To");
							found = true;
						}
					}catch(Exception ex)
					{
						addFieldError("bean.bay_to", "Bay To is a Numeric Field");
						found = true;
					}
				}
			
			
		if (bean.getBay_to() != null && !bean.getBay_to().equals("") && bean.getBay_to().length() != 0 && bean.getBay_from() != null && !bean.getBay_from().equals("") && bean.getBay_from().length() != 0) 
		{
			if(Integer.parseInt(bean.getBay_to()) < Integer.parseInt(bean.getBay_from()))
			{
			 addFieldError("bean.bay_to","Bay To should be greater than or equal to Bay From");
			 found = true;
			}
			
		}*/
			
//			if(bean.getPayment_mode().equalsIgnoreCase("P")){
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getInstrument_no(),"Instrument Number","M");
//				if (chkFldErrMsg != null) {				
//					addFieldError("bean.instrument_no",chkFldErrMsg);
//					found = true;
//				}
//				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getInstrument_date_s(),"Instrument Date","M");
//				if (chkFldErrMsg != null) {				
//					addFieldError("bean.instrument_date_s",chkFldErrMsg);
//					found = true;
//				}
//			}
		
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getAllotment_order_no(),"Allotment No","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.allotment_order_no",chkFldErrMsg);
//				found = true;
//			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getApplication_no(),"Application No","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.application_no",chkFldErrMsg);
//				found = true;
//			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getApplication_date(),"Application Date","MD",null,null);
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.application_date_s",chkFldErrMsg);
//				found = true;
//			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getCaution_deposit_opbal(),"Advance Amount","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.caution_deposit_opbal",chkFldErrMsg);
//				found = true;
//			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getLocation_code(),"Location","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.location_code",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getQuantity(),"Area","MPF#14,5");
//			if (chkFldErrMsg != null)
//			{				
//				addFieldError("bean.quantity",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getParty_code(),"Party","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.party_code",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getRent_end_date(),"Rent End Date","D$GUD",bean.getRent_start_date(),"Rent Start Date"); 
//			if (chkFldErrMsg != null)
//				{ 
//					addFieldError("bean.rent_end_date_s",chkFldErrMsg);
//					found = true;
//					}
//			
//			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getRent_start_date(),"Rent Start Date"," D$LUD",bean.getApplication_date(),"Application Date"); 
//			if (chkFldErrMsg != null) { addFieldError("bean.rent_start_date_s",chkFldErrMsg);
//							found = true;
//							}
//	
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getRent_end_date(),"Rent End Date"," D$LUD",bean.getApplication_date(),"Application Date"); 
//			if (chkFldErrMsg != null) { addFieldError("bean.rent_end_date_s",chkFldErrMsg);
//							found = true;
//							}
//			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_of_periods(),"No Of Days","P#5");
//			if (chkFldErrMsg != null)
//			{				
//				addFieldError("bean.no_of_periods",chkFldErrMsg);
//				found = true;
//			}
			
			// Priyanka Added as per instruction of shubhobrata da :ends //
			
			// Added by Soumita on 15-07-2013 as per Rental_Demu_observations_final_list //
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGround_category(),"Plot/Warehouse","M");
			if (chkFldErrMsg != null)
			{				
				addFieldError("bean.ground_category",chkFldErrMsg);
				found = true;
			}
			/*else{
				if(bean.getGround_category().equals("WAREHOUSE") || (bean.getGroundLocDesc().substring(0, 1)).equals("W"))
				{
					if (bean.getBay_from() == null || bean.getBay_from().equals("") || bean.getBay_from().length() <= 0) 
					{
						addFieldError("bean.bay_from","Bay From is required");
						found = true;
					}
				}
				
					Connection conn = ModelUtil.getDSConnection();
					PreparedStatement pstmt = null;
					Statement stmt1 = null;
					ResultSet rs1 = null;
					String rent_basis = bean.getRent_basis();
					String ground_loc_cd = bean.getGround_location_code();
					int query=0;
					String sql="";
					if(rent_basis.equals("M"))
					{
						sql=" select count(*) from "+
							" PO_T_RENT_REQ_TR "+
							" where  ALLOTMENT_ORDER_NO is not null "+
							" and ALLOTMENT_ORDER_NO not in "+
							" (select REF_ASSESSMENT_NO "+
							" from PO_TH_RENTAL_ENDORSE "+
							" where VACATION_STATUS='Y') "+
							" and GROUND_LOCATION_CODE='"+ground_loc_cd+"'";
					}
					else
					{
						sql=" select count(*) from "+
						    " PO_T_RENT_REQ_TR "+
						    " where RENT_BASIS='M' "+
						    " and ALLOTMENT_ORDER_NO is not null "+
						    " and ALLOTMENT_ORDER_NO not in "+
						    " (select REF_ASSESSMENT_NO "+
						    " from PO_TH_RENTAL_ENDORSE "+
						    " where VACATION_STATUS='Y') "+
						    " and GROUND_LOCATION_CODE='"+ground_loc_cd+"'";
					}
					
					//String query="";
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
							query = Integer.parseInt(rs1.getString(1));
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
					
					if(query > 0)
					{
						found = true;
						@SuppressWarnings("rawtypes")
						ArrayList al = new ArrayList();
						al.add("Plot has Already been Allotted");
						try {
							ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						try {
							ControllerUtil.setPageErrorMessage(request, "<b>Plot has Already been Allotted</b>");
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				}*/
				// Soumita : Adding Ends //
			
		}
			if (found)
			{		
				/*String[] gridIds={"allotmentOrderGeneration_grid_id"};
				String[] ebeanClassName={AllotmentOrderGenerationEBean.class.getName()};*/
				try {
					//ControllerUtil.multiEntryRefreshData(request,gridIds,ebeanClassName);	// M.E.
					//System.out.println(found);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, "");	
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
	* Method Name:			validateAllotmentOrderGenerationForAddEdit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Detail.  
	*
	********************************************************************/
	
	private Object validateAllotmentOrderGenerationForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		if (actn != null)
		{
			detailBean = ((AllotmentOrderGenerationAction) actn).getDetailBean();
		}
		
		if (detailBean != null) {
			
			 /****************************************
			 * Mandatory Field Validation Starts  	 *
			 * ***************************************/ 
			
			 //'Position Id' Field validation Starts 
			if (detailBean.getPosition_id() == null || detailBean.getPosition_id().length() <= 0) {
				addFieldError("detailBean.position_id","Position Id Is Required");
				found = true;
			}
			 //'Position Id' Field validation Ends 
			//'Total Area' Field validation Starts
			if (detailBean.getTotal_area() == null || detailBean.getTotal_area().length() <= 0) {
				addFieldError("detailBean.total_area","Total Area is Required.");
				found = true;
			}
			//'Total Area' Field validation Ends
			//'UOM' Field validation Starts 
			if (detailBean.getUom() == null || detailBean.getUom().length() <= 0) {
				addFieldError("detailBean.uom","UOM Is Required");
				found = true;
			}
			 //'UOM' Field validation Ends 
			//'Start Date' Field validation Starts
			if (detailBean.getStart_date_s() == null || detailBean.getStart_date_s().length() <= 0) {
				addFieldError("detailBean.start_date_s","Start Date is Required.");
				found = true;
			}
			//'Start Date' Field validation End
			//'End Date' Field validation Starts
			if (detailBean.getEnd_date_s() == null || detailBean.getEnd_date_s().length() <= 0) {
				addFieldError("detailBean.end_date_s","End Date is Required.");
				found = true;
			}
			//'End Date' Field validation End
			
			/*Date field Logical validation Starts */
			
			 //'Rent Start Date & Rent End Date' field validation starts 
			
			String s= ModelUtil.dateYYYYToString(new Date());			
						
			/*if(bean.getApplication_date().after(new Date())) {
			addFieldError("bean.application_date_s","Application Date should be before Current Date");
			found = true;
			}*/
			
			if (detailBean.getStart_date()!= null && detailBean.getEnd_date()!= null ){
				if(detailBean.getStart_date().after(detailBean.getEnd_date())) {
					addFieldError("detailBean.start_date_s","Start Date Should Be Before End Date");
					found = true;
				}
			}
			/*Date field Logical validation Ends */
			 /****************************************
			 * Mandatory Field Validation Ends 		 *
			 * **************************************/ 
			
			/****************************************
			 * Numeric Field Validation Ends 		 *
			 * **************************************/ 
			
			//Number Field Validation Starts
			 //'No Of Periods' Field validation Starts
			nan = false;
			/*if(bean.getNo_of_periods() != null && bean.getNo_of_periods().trim().length() >0) {
				try {
					Long var = Long.parseLong(bean.getNo_of_periods());
					if(var < 0)
					{
						addFieldError("bean.no_of_periods", "Please Enter positive value for No Of Periods");
						found = true;
					}
				}
				catch(Exception e) {
					addFieldError("bean.no_of_periods","Enter A Number");
					found = true;
				}
			}*/
			//'No Of Periods' Field validation Ends	
			
			//'Total Area' Field Validation Starts	
	        if( detailBean.getTotal_area() != null && detailBean.getTotal_area().trim().length() > 0  )
			{
	        	try {
					Long var = Long.parseLong(detailBean.getTotal_area());
					if(var < 0)
					{
						addFieldError("detailBean.total_area", "Please Enter positive value for Total Area");
						found = true;
					}
					else if(detailBean.getTotal_area().length() > 9)
					{
						addFieldError("detailBean.total_area", "Please Enter maximum 9 digits for Numeric value");
						found = true;
					}
	        	}
				catch(Exception e){	
		        try {
					Double expDouble = Double.parseDouble(detailBean.getTotal_area());
					if(expDouble < 0.0)
					{
						addFieldError("detailBean.total_area", "Please Enter positive value for Total Area");
						found = true;
					}
					else
					{
						String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
						CharSequence inputStr = detailBean.getTotal_area().toString();
				        //CharSequence inputStr = "write your input string that need to be validated";
				        Pattern pattern = Pattern.compile(rgString);
				        Matcher matcher = null;
				        matcher = pattern.matcher(inputStr);
			        
				        if (matcher.matches()) {
			            System.out.println("Matched");
				        } else {
			            System.out.println("Not Matched");
			            
			            addFieldError("detailBean.total_area","Please enter in \"xxxxxxxxx.xxxxx\" Format for Decimal value");
						found = true;				
			        	}
					}
					}catch(NumberFormatException ex)
					{
						addFieldError("detailBean.total_area", "Please Enter a Numeric value for Total Area");
						found = true;
					}
				}	
			}
	         //'Quantity' Field validation ends 	  
	        
	        /****************************************
			 * Numeric Field Validation Starts 		 *
			 * **************************************/ 
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"allotmentOrderGeneration_grid_id"};
			String[] ebeanClassName={AllotmentOrderGenerationEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request,gridIds,ebeanClassName);	// M.E.
				System.out.println(found);
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, "");	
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
	* Method Name:			onOkClickForAllotmentOrderGenerationOnEditPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForAllotmentOrderGenerationOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForAllotmentOrderGeneration(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAllotmentOrderGeneration
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for OK Click In Grid.
	*
	********************************************************************/
	
	private String onOkClickForAllotmentOrderGeneration(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		detailBean = ((AllotmentOrderGenerationAction) actn).getDetailBean();
		
		// Added By Ayan : Start
//		ArrayList allotmentOrderGenDtlList = ControllerUtil.multiEntryCollectAll("allotmentOrderGeneration_grid_id",request);// M.E. ************************
//		int size=allotmentOrderGenDtlList.size();
//		detailBean.setAllot_order_dtl_no(Integer.toString(size+1));
		// Added By Ayan : End		
		
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"allotmentOrderGeneration_grid_id",request,
				AllotmentOrderGenerationEBean.class.getName(),null,null,null);// M.E.
		
		((AllotmentOrderGenerationAction) actn).setDetailBean(null);
		
		// Added By Ayan : Start
		
		detailBean= new AllotmentOrderGenerationEBean();
		detailBean.setUom("U/150");
		detailBean.setUom_desc("SQUARE METER");
		
		// Added By Ayan : End
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAllotmentOrderGenerationOnEditPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForAllotmentOrderGenerationOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onGridClickForAllotmentOrderGeneration(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAllotmentOrderGeneration
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForAllotmentOrderGeneration(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((AllotmentOrderGenerationAction)actn).getDetailBean(), "allotmentOrderGeneration_grid_id", "bean", "detailBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String docNumber = ((AllotmentOrderGenerationAction)actn).getDetailBean().getRent_req_document_no();
		String ammendmentNo = ((AllotmentOrderGenerationAction)actn).getDetailBean().getRent_req_amend_no();
		
		String[] pkValArry = new String[2];
		pkValArry[0] = docNumber;
		pkValArry[1] = ammendmentNo;
		
		if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
		{
			RentRequisitionEBean ret = (RentRequisitionEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			
			/* Open Edit Page in View Mode Only when		  
			 * Status Flag will be S -> Submit
			 * */
			
			/*if(ret.getStatus_flag().equals("S"))
			{
				ControllerUtil.setPageName(request,VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);				
			}*/
		}
		
		String[] gridIds={"allotmentOrderGeneration_grid_id"};
		String[] ebeanClassName={AllotmentOrderGenerationEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForAllotmentOrderGeneration
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Detail Tab
	*
	********************************************************************/
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridDeleteClickForAllotmentOrderGeneration(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, AllotmentOrderGenerationEBean.class, "allotmentOrderGeneration_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "AllotmentOrderGenerationEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Allotment Order Generation Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Allotment Order Generation");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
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
		
		/* Commented By Soumita on 01.04.2013 as per cargo_mom_3 */
		/*String allotmentNO= request.getParameter("allotment_order_no_rs");
		String rentReqNo= request.getParameter("rent_req_document_no_rs");
		String applicationDate= request.getParameter("application_date_s_rs");
		String partyCode= request.getParameter("party_code_rs");
		String rentStartDate= request.getParameter("rent_start_date_s_rs");
		String landType= request.getParameter("location_name_rs");
		String rentBasis= request.getParameter("rentBasisDesc_rs");
		String area= request.getParameter("quantity_rs");*/
	
		/* Added By Soumita on 01.04.2013 as per cargo_mom_3 */
		String allotmentNO= request.getParameter("allotment_order_no_rs");
		String allotmentDt= request.getParameter("allotment_order_date_s_rs");
		String agent = request.getParameter("party_code_rs");
		String plotNO= request.getParameter("ground_location_code_rs");
		String area= request.getParameter("quantity_rs");
		String advAmount= request.getParameter("caution_deposit_opbal_rs");
		String payRefNo= request.getParameter("instrument_no_rs");
		String payRefDt= request.getParameter("instrument_date_s_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(allotmentNO == null)
		{
			allotmentNO = "";
		}
		/* Commented By Soumita on 01.04.2013 as per cargo_mom_3 */
		/*if(rentReqNo == null)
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
		}*/
		
		/* Added By Soumita on 01.04.2013 as per cargo_mom_3 */
		if(allotmentDt == null)
		{
			allotmentDt = "";
		}
		if(agent == null)
		{
			agent = "";
		}
		if(plotNO == null)
		{
			plotNO = "";
		}
		if(area == null)
		{
			area = "";
		}
		if(advAmount == null)
		{
			advAmount = "";
		}
		if(payRefNo == null)
		{
			payRefNo = "";
		}
		if(payRefDt == null)
		{
			payRefDt = "";
		}
		
		String[] obArry = {
				allotmentNO,
				/* Commented By Soumita on 01.04.2013 as per cargo_mom_3 */
				/*rentReqNo,
				applicationDate,
				partyCode,
				rentStartDate,
				landType,
				rentBasis,*/
				
				/* Added By Soumita on 01.04.2013 as per cargo_mom_3 */
				allotmentDt,
				agent,
				plotNO,
				area,
				advAmount,
				payRefNo,
				payRefDt,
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
		
//		String allotmentNO= request.getParameter("allotment_order_no_rs");
//		String allotmentDate= request.getParameter("allotment_order_date_s_rs");
//		String applicationNO= request.getParameter("application_no_rs");
//		String agent= request.getParameter("agent_nm_rs");
//		String location= request.getParameter("location_name_rs");
//		String quantity= request.getParameter("quantity_rs");
		
//		String applicationDate= request.getParameter("application_date_s_rs");
//		String applicantName= request.getParameter("applicant_name_rs");
//		String rentStartDate= request.getParameter("rent_start_date_s_rs");
//		String rentEndDate= request.getParameter("rent_end_date_s_rs");
//		String noOfPeriods= request.getParameter("no_of_periods_rs");
//		String statusFlag= request.getParameter("statusFlagDesc_rs");
//		String routedTo = request.getParameter("routed_to_rs");
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
//		String[] obArry = {
//				allotmentNO,
//				allotmentDate,
//				applicationNO,
//				agent,
//				location,
//				quantity,
//				applicationDate,
//				applicantName,
//				partyCode,
//				rentStartDate,
//				rentEndDate,
//				noOfPeriods,
//				statusFlag,
//				routedTo,			
//				sesInfo.getUserInfo().getUser_id(),
//				sesInfo.getUserInfo().getSelectedZoneID()
//				  };	
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,RentRequisitionEBean.class.getName());
//		}
//		
//		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
//		return "show"; // Forward name
//
//	}
	
	//Rent Requisition Look Up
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
	
	//Allotment Order Generation Look Up
	
	/*********************************************************************
	*
	* Method Name:			lookUpPosition
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	public String lookUpPosition(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpPosition(null);
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, StorePositionVwEBean.class.getName());
				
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
		
	public String lookUpUomDetail(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpUomDetail(null);
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, VSUOMVwEBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
			
	}
	
	// Priyanka Added as per instruction of subhabrata da @ 23.03.2013 : starts //
	
	/*********************************************************************
	*
	* Method Name:			lookupReqNo
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	public String lookupReqNo(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		String params=request.getParameter("paramLists");
		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookupReqNo(new Object[] {params,zone});
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, RentRequisitionViewForAllotmentEBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
			
	}
	
	// Priyanka Added as per instruction of subhabrata da @ 28.03.2013 : ends //
	
		public String lookupAutoReqNo(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
			ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoReqNo(new String[]{"request_no","%"+request.getParameter("term")+"%","zone",zoneId}));
			return "ajaxReturn";
		}
	
	/*********************************************************************
	*
	* Method Name:			lookupPlotNo
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	public String lookupPlotNo(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {

		String params=request.getParameter("paramLists");
		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookupPlotNo(params);
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, GroundAllotmentViewEBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
			
	}
	// Priyanka Added as per instruction of subhabrata da @ 23.03.2013 : ends //
	
	public String lookupAutoPlotNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoPlotNo(new String[]{"warehouse_desc","%"+request.getParameter("term")+"%","location_code",request.getParameter("bean.location_code")}));
		return "ajaxReturn";
	}
	
	public ArrayList<CntCombo> getOpenClosedFlagDesc() {
		return OpenClosedFlagDesc;
	}
	public void setOpenClosedFlagDesc(ArrayList<CntCombo> openClosedFlagDesc) {
		OpenClosedFlagDesc = openClosedFlagDesc;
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
}
