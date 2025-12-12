package controller.portOperation.application.vesselAssesmentOfCharge;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.vesselAssesmentOfCharge.BermanIGMViewEBean;
import model.portOperation.application.vesselAssesmentOfCharge.IVesselAssesmentOfChargeSBeanGeneric;
import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeDtlEBean;
import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeDtlRouteEBean;
import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeHdrEBean;
import model.portOperation.master.partyFunctionCode.PartyFunctionCodeEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.uom.UOMEBean;
import model.vessel.transaction.noticeToVacateBerth.NoticeToVacateBerthPojo;
import model.view.VesselCalinvVCNViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class VesselAssesmentOfChargeAction extends CommonActionHandler  {
	
	/**
	 * 
	 */
		
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Application.Vessel Assessment of Charge.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Application.Vessel Assessment of Charge.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Application.Vessel Assessment of Charge.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Application.Vessel Assessment of Charge.View";
	private static final String UPLOAD_PAGE_NAME="Port Operation.Application.Vessel Assessment of Charge.Upload";
	
	IVesselAssesmentOfChargeSBeanGeneric objLocalRemote = null;
	//private ArrayList<CntCombo> serviceCategoryDesc;(commented by Nivedita on 27/7/2012)
	private ArrayList<CntCombo> tradeTypeDesc;
	private ArrayList<CntCombo> tradeStatusDesc;
	private ArrayList<CntCombo> tdsDeductedDesc;
	
	//private ArrayList<CntCombo> paymentModeDesc;		//commented on 15.10.2012
	
	private ArrayList<CntCombo> entryBallastDesc;
	private ArrayList<CntCombo> tugDesc;
	private ArrayList<CntCombo> portDockDesc;
	private ArrayList<CntCombo> bargeDesc;
	private ArrayList<CntCombo> statusDesc;
	private ArrayList<CntCombo> serviceTypeDesc;
	
	
	
	private VesselAssesmentOfChargeHdrEBean bean; 				
	private VesselAssesmentOfChargeDtlEBean vesselDetailBean;  		
	private VesselAssesmentOfChargeDtlRouteEBean routeDetailBean; 
	
	//Getter and Setter Methods created
		public IVesselAssesmentOfChargeSBeanGeneric getObjLocalRemote() {
			return objLocalRemote;
		}

		public void setObjLocalRemote(IVesselAssesmentOfChargeSBeanGeneric objLocalRemote) {
			this.objLocalRemote = objLocalRemote;
		}

					
/*	public ArrayList<CntCombo> getServiceCategoryDesc() {
		return serviceCategoryDesc;
	}

	public void setServiceCategoryDesc(ArrayList<CntCombo> serviceCategoryDesc) {
		this.serviceCategoryDesc = serviceCategoryDesc;
	}*/

	public ArrayList<CntCombo> getTradeTypeDesc() {
		return tradeTypeDesc;
	}

	public void setTradeTypeDesc(ArrayList<CntCombo> tradeTypeDesc) {
		this.tradeTypeDesc = tradeTypeDesc;
	}

	public ArrayList<CntCombo> getTradeStatusDesc() {
		return tradeStatusDesc;
	}

	public void setTradeStatusDesc(ArrayList<CntCombo> tradeStatusDesc) {
		this.tradeStatusDesc = tradeStatusDesc;
	}

	public ArrayList<CntCombo> getTdsDeductedDesc() {
		return tdsDeductedDesc;
	}

	public void setTdsDeductedDesc(ArrayList<CntCombo> tdsDeductedDesc) {
		this.tdsDeductedDesc = tdsDeductedDesc;
	}

	/*public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}

	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}*/

	public ArrayList<CntCombo> getEntryBallastDesc() {
		return entryBallastDesc;
	}

	public void setEntryBallastDesc(ArrayList<CntCombo> entryBallastDesc) {
		this.entryBallastDesc = entryBallastDesc;
	}

	public ArrayList<CntCombo> getTugDesc() {
		return tugDesc;
	}

	public void setTugDesc(ArrayList<CntCombo> tugDesc) {
		this.tugDesc = tugDesc;
	}

	public ArrayList<CntCombo> getPortDockDesc() {
		return portDockDesc;
	}

	public void setPortDockDesc(ArrayList<CntCombo> portDockDesc) {
		this.portDockDesc = portDockDesc;
	}

	public ArrayList<CntCombo> getBargeDesc() {
		return bargeDesc;
	}

	public void setBargeDesc(ArrayList<CntCombo> bargeDesc) {
		this.bargeDesc = bargeDesc;
	}

	public ArrayList<CntCombo> getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
		this.statusDesc = statusDesc;
	}

	public VesselAssesmentOfChargeDtlEBean getVesselDetailBean() {
		return vesselDetailBean;
	}

	public void setVesselDetailBean(VesselAssesmentOfChargeDtlEBean vesselDetailBean) {
		this.vesselDetailBean = vesselDetailBean;
	}

	public VesselAssesmentOfChargeDtlRouteEBean getRouteDetailBean() {
		return routeDetailBean;
	}

	public void setRouteDetailBean(
			VesselAssesmentOfChargeDtlRouteEBean routeDetailBean) {
		this.routeDetailBean = routeDetailBean;
	}

	public VesselAssesmentOfChargeHdrEBean getBean() {
		return bean;
	}

	public void setBean(VesselAssesmentOfChargeHdrEBean bean) {
		this.bean = bean;
	}
	
	public ArrayList<CntCombo> getServiceTypeDesc() {
		return serviceTypeDesc;
	}

	public void setServiceTypeDesc(ArrayList<CntCombo> serviceTypeDesc) {
		this.serviceTypeDesc = serviceTypeDesc;
	}
	//Getter and Setter Methods created

	//Action Constructor
	public VesselAssesmentOfChargeAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {
		
		/////Header Detail Drop-downs/////
		
		//serviceCategoryDesc = new ArrayList<CntCombo>();			//commented on 27.07.2012
		tradeTypeDesc = new ArrayList<CntCombo>();
		tradeStatusDesc = new ArrayList<CntCombo>();
		tdsDeductedDesc = new ArrayList<CntCombo>();
		//paymentModeDesc = new ArrayList<CntCombo>();				//commented on 15.10.2012
		entryBallastDesc = new ArrayList<CntCombo>();
		statusDesc = new ArrayList<CntCombo>();
		serviceTypeDesc = new ArrayList<CntCombo>();
		
		/////Vessel Detail Drop-downs/////
		
		tugDesc = new ArrayList<CntCombo>();
		portDockDesc = new ArrayList<CntCombo>();
		bargeDesc = new ArrayList<CntCombo>();
		
		statusDesc.add(new CntCombo("S", "Submit"));
		statusDesc.add(new CntCombo("D", "Draft"));
		
		
/*		serviceCategoryDesc.add(new CntCombo("I", "Import"));
		serviceCategoryDesc.add(new CntCombo("E", "Export"));
		serviceCategoryDesc.add(new CntCombo("B", "Both"));
		serviceCategoryDesc.add(new CntCombo("T", "Transhipment"));*/
		
		/*tradeTypeDesc.add(new CntCombo("F", "Foriegn"));
		tradeTypeDesc.add(new CntCombo("C", "Coastal"));
		tradeTypeDesc.add(new CntCombo("I", "IWT"));*/
				
		tradeStatusDesc.add(new CntCombo("N", "No"));
		tradeStatusDesc.add(new CntCombo("Y", "Yes"));
				
		tdsDeductedDesc.add(new CntCombo("N", "No"));
		tdsDeductedDesc.add(new CntCombo("Y", "Yes"));
		
		/*paymentModeDesc.add(new CntCombo("S", "--Select--"));
		paymentModeDesc.add(new CntCombo("E", "E-Payment"));
		paymentModeDesc.add(new CntCombo("P", "PD-Account"));*/
				
		entryBallastDesc.add(new CntCombo("N", "No"));
		entryBallastDesc.add(new CntCombo("Y", "Yes"));
		
		tugDesc.add(new CntCombo("N", "No"));
		tugDesc.add(new CntCombo("Y", "Yes"));
		 
		portDockDesc.add(new CntCombo("N", "No"));
		portDockDesc.add(new CntCombo("Y", "Yes"));
		
		bargeDesc.add(new CntCombo("N", "No"));
		bargeDesc.add(new CntCombo("Y", "Yes"));
		 
		serviceTypeDesc.add(new CntCombo("P", "P"));
		serviceTypeDesc.add(new CntCombo("D", "D"));
		serviceTypeDesc.add(new CntCombo("I", "I"));
		serviceTypeDesc.add(new CntCombo("M", "M"));
		
		return null;
	}

	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.transaction.igm.IIGMSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselAssesmentOfChargeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselAssesmentOfChargeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselAssesmentOfChargeSBeanGeneric) obj;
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
		System.out.println("100010001");
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] param = {sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getAgent_cd(),
				sesInfo.getUserInfo().getSelectedZoneID()
				};
				
		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselAssesmentOfChargeHdrEBean.class.getName());
		*/
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
		
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);			// M.E. 
		
		VesselAssesmentOfChargeDtlEBean vesselDetailEBean = new VesselAssesmentOfChargeDtlEBean();
	//	String record_number = (String)objLocalRemote.getMaxRecord("VesselAssesmentOfChargeDtlEBean", "record_number");
		
		@SuppressWarnings("rawtypes")
		ArrayList vslDtl = ControllerUtil.multiEntryCollectAll("vesselAssesmentDetail_grid_id",request); //M.E
		
		int result =vslDtl.size();
		result=result+1;

		vesselDetailEBean.setRecord_number(Integer.toString(result));
		((VesselAssesmentOfChargeAction) actn).setVesselDetailBean(vesselDetailEBean);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E.
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null)
			bean = ((VesselAssesmentOfChargeAction) actn).getBean();
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		
//		String[] param = {sesInfo.getUserInfo().getUser_id(),
//				sesInfo.getUserInfo().getAgent_cd(),
//				sesInfo.getUserInfo().getSelectedZoneID()
//				};
		
		
		ControllerUtil.setAuditInfo(request, bean);
						
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);

		/* Hard Code Start */
		//bean.setCreated_by("A0001");
		//bean.setCreated_on(new Date());
		/* Hard Code End */
		
		//  Vessel Detail
		@SuppressWarnings("rawtypes")
		ArrayList vslDtl = ControllerUtil.multiEntryCollectAll("vesselAssesmentDetail_grid_id",request); //M.E
		bean.setVesselDetailLstEBean(vslDtl);
		
		// Route Detail
		@SuppressWarnings("rawtypes")
		ArrayList route = ControllerUtil.multiEntryCollectAll("routeDetailGrid",request); 	//M.E
		bean.setRouteDetailLstEBean(route);
		
		//Object ret = objLocalRemote.add(bean);
		
		
		// Duplicate checking starts of Functional Keys in the table for Manual Entry 
				Object ret = null;
				String rtn = duplicateEntryCheck(bean);
				
				if(rtn.equalsIgnoreCase("Y")){
					ControllerUtil.setPageErrorMessage(request, "Vessel Assessment of Charge Record is already Exist");
					ControllerUtil.setPageName(request, ADD_PAGE_NAME);
					return ControllerUtil.multiEntrySetForward(request, "add");
				}
				else if(rtn.equalsIgnoreCase("N")){
					ret = objLocalRemote.add(bean);
				}
		// Duplicate checking ends of Functional Keys in the table for Manual Entry 
		
		
		if (((String[])ret)[0].equals("success"))
		{
			((VesselAssesmentOfChargeAction) actn).setBean(null);
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Assessment of Charge Application Added Successfully "+((String[])ret)[1]);
		}
		else
		{
			//ControllerUtil.setPageErrorMessage(request, "Error ");
			ControllerUtil.setPageErrorMessage(request, "Error :"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
		}

		
		//return "add";
		//ControllerUtil.setPageName(request, "SHOW_PAGE_NAME");
		ControllerUtil.multiEntryClean(request);
		((VesselAssesmentOfChargeAction) actn).setBean(null);
		
		return show(request,response,actn);
	}

	/*********************************************************************
	*
	* Method Name:			duplicateXMLCheck
	* Date of Creation:		20-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Function Call To Check duplicate data from Main table.
	*
	********************************************************************/
	private String duplicateEntryCheck (Object ob)
	{
		VesselAssesmentOfChargeHdrEBean obj = (VesselAssesmentOfChargeHdrEBean)ob;
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql="SELECT PO_COMMON_UTILITY_PKG.DUP_CHK_IN_TAB_FN('PO_TH_REQVAC_PCS','"+obj.getVcn()+obj.getIgm_no()+obj.getIgm_date()+obj.getRotation_number()+obj.getRotation_date()+obj.getAgency_code()+"') FROM DUAL";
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
	//XML Upload ends

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);		// M.E. ***********
		
		//VesselAssesmentOfChargeHdrEBean vslHdr = (VesselAssesmentOfChargeHdrEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		VesselAssesmentOfChargeHdrEBean vslHdr = (VesselAssesmentOfChargeHdrEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
		{
			((VesselAssesmentOfChargeAction) actn).setBean(vslHdr);
		}
		
		ControllerUtil.multiEntryClean(request);
		/* Detail Part - Record Fetching Start. */
		
		@SuppressWarnings("rawtypes")
		ArrayList vslDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(vslHdr.getVesselDetailLstEBean().toArray(), VesselAssesmentOfChargeDtlEBean.class.getName());
		//ArrayList agentDeliveryOrderDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAgentDeliveryOrderDtl().toArray(), AgentDeliveryOrderDetailEBean.class.getName());
		@SuppressWarnings("rawtypes")
		ArrayList routeDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(vslHdr.getRouteDetailLstEBean().toArray(), VesselAssesmentOfChargeDtlRouteEBean.class.getName());
		
		vslHdr.setVesselDetailLstEBean(null);
		vslHdr.setRouteDetailLstEBean(null);
		
		if (vslHdr != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"vesselAssesmentDetail_grid_id",vslDtlList,VesselAssesmentOfChargeDtlEBean.class.getName());	
			ControllerUtil.setShowPageGridData(request,"routeDetailGrid",routeDtlList,VesselAssesmentOfChargeDtlRouteEBean.class.getName());
			//((VesselAssesmentOfChargeAction) actn).setBean(vslHdr);
		}
		ControllerUtil.multiEntryArrangeAll("vesselAssesmentDetail_grid_id", request, vslDtlList,actn);  // M.E. ***********
		ControllerUtil.multiEntryArrangeAll("routeDetailGrid", request, routeDtlList,actn); 	// M.E. ***********
		
		
		/* Detail Part - Record Fetching End. */		
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		/* Open Edit Page in View Mode Only when
		 * Status will be either any of the following
		 * S ->Submit
		 * D ->Draft
		 * */
		
		if(vslHdr.getStatus_flag().equalsIgnoreCase("S") )
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
		if( vslHdr.getReqvac_activity() != null){
			if(vslHdr.getReqvac_activity().equalsIgnoreCase("Y"))		
			{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);		
			}
		}
		
		return ControllerUtil.multiEntrySetForward(request, "edit"); 	// M.E. **************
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
			bean = ((VesselAssesmentOfChargeAction) actn).getBean();
		}		
		
		VesselAssesmentOfChargeHdrEBean oldBean = (VesselAssesmentOfChargeHdrEBean) objLocalRemote.getByPK(new String[]{bean.getReqvac_document_number(),bean.getReqvac_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		///Added for ZONE-Id
		ControllerUtil.setAuditInfo(request, bean);
		
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		///End		
		 
		// Vessel Details
		@SuppressWarnings("rawtypes")
		ArrayList vslDtlList = ControllerUtil.multiEntryCollectAll("vesselAssesmentDetail_grid_id",request);	// M.E. *************
		bean.setVesselDetailLstEBean(vslDtlList);

		// Container  Details
		@SuppressWarnings("rawtypes")
		ArrayList routeDtlList = ControllerUtil.multiEntryCollectAll("routeDetailGrid",request);	// M.E. *************
		bean.setRouteDetailLstEBean(routeDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Assessment of Charge Application Modified Successfully");			
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return edit(request, response, actn);
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request, response, actn);
	}
	

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		09-MAY-2012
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
		
		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{				
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Vessel Assesment of Charge Application Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//				ControllerUtil.setPageSuccessMessage(request,
//						"Vessel Assesment of Charge Application Deleted Successfully");
			} else {

				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Vessel Assesment of Charge ");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//				ControllerUtil.setPageErrorMessage(request, "Error:"
//						+ ((Object[]) ret)[1]);	
			}
		}
		else
		{
//			ControllerUtil.setPageErrorMessage(request, "Can not Delete this Vessel Assesment, the Application Status is not in Draft mode...");
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Can't Delete Vessel Assesment of Charge Application...");
			al.add("Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);		// M.E. *************
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); 		// M.E. ***************
	}	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				xml UPLOAD
	*
	********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((VesselAssesmentOfChargeAction) actn).getBean();
		}
		//Added new for Created_by, Created_on & Zone_id
		ControllerUtil.setAuditInfo(request, bean);
		
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);		 
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();	
		 bean.setZone_id(zoneID);				// commented on 11.10.2012 due to 404error while blank upload
		//Added new for Created_by, Created_on & Zone_id
		 
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			
			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
				ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully");
			}else {
				ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret1)[1]);
				ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
				return "upload";
			}
			//Procedure Call Complete
			
			//ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
			return "upload";
		}
		
		((VesselAssesmentOfChargeAction) actn).setBean(null);
		
		return show(request,response,actn);
		//return ControllerUtil.multiEntrySetForward(request, "add");
	}
	
	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		06-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	*
	********************************************************************/
	
	public Object procCall() {
		// TODO Auto-generated method stub
		try {
			
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('REQVAC')}");
				cs.execute();
				conn.close();
									
				return new String[] { "success",""};
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();				
				return new String[] { "err", e.getMessage() };
				
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
		}
	}// End of Method.
	//XML Upload ends
	
	
	
	
	
	//For Vessel Details Lookup Page starts
	
	/*********************************************************************
	*
	* Method Name:			okClickForAddVesselAssesment
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForAddVesselAssesment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForVesselDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForEditVesselAssesment
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickForEditVesselAssesment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = okClickForVesselDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForVesselDetail
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForVesselDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		vesselDetailBean = ((VesselAssesmentOfChargeAction) actn).getVesselDetailBean();
		
		String otherGrid[]={"routeDetailGrid"};
		String otherEbean[]={VesselAssesmentOfChargeDtlRouteEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,vesselDetailBean,"vesselAssesmentDetail_grid_id",request,
				VesselAssesmentOfChargeDtlEBean .class.getName(),null,otherGrid,otherEbean);	// M.E.
		
		
		VesselAssesmentOfChargeDtlEBean vesselDetailEBean = new VesselAssesmentOfChargeDtlEBean();
		@SuppressWarnings("rawtypes")
		ArrayList vslDtl = ControllerUtil.multiEntryCollectAll("vesselAssesmentDetail_grid_id",request); //M.E
		
		int result =vslDtl.size();
		result=result+1;
		vesselDetailEBean.setRecord_number(Integer.toString(result));
		((VesselAssesmentOfChargeAction) actn).setVesselDetailBean(null);
		((VesselAssesmentOfChargeAction) actn).setVesselDetailBean(vesselDetailEBean);

						
	//	((VesselAssesmentOfChargeAction) actn).setVesselDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		
		return ControllerUtil.multiEntryGetForward(request);	//M.E.
	}	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForVesselAssesmentDetail
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on CargoList page
	*
	********************************************************************/
	public String onGridClickForVesselAssesmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((VesselAssesmentOfChargeAction)actn).getVesselDetailBean(), "vesselAssesmentDetail_grid_id", "bean", "vesselDetailBean", request);
		
		ControllerUtil.setActiveTag(request, "1");
		
		//ADD
		/*String docNumber = ((VesselAssesmentOfChargeAction)actn).getVesselDetailBean().getReqvac_document_number();
		String ammendmentNo = ((VesselAssesmentOfChargeAction)actn).getVesselDetailBean().getReqvac_amendment_number();
		
		String[] pkValArry = new String[2];
		pkValArry[0] = docNumber;
		pkValArry[1] = ammendmentNo;
		
		if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
		{
			VesselAssesmentOfChargeHdrEBean ret = (VesselAssesmentOfChargeHdrEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			
			 Open Edit Page in View Mode Only when		  
			 * Status Flag will be S -> Submit
			 * 
			
			if(ret.getStatus_flag().equals("S"))
			{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);				
			}
		}*/
		//ADD
		
		String otherGrid[]={"routeDetailGrid"};
		String otherEbean[]={VesselAssesmentOfChargeDtlRouteEBean.class.getName()};
		
		// Added for View-mode 
		
		VesselAssesmentOfChargeHdrEBean vsl = (VesselAssesmentOfChargeHdrEBean)((VesselAssesmentOfChargeAction)actn).getBean();
		if( vsl.getStatus_flag()!= null  )
		{
			if(vsl.getStatus_flag().equalsIgnoreCase("D")){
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
	public String onGridDeleteClickForVesselDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
	ControllerUtil.multiEntryDelete(actn, VesselAssesmentOfChargeDtlEBean.class, "vesselAssesmentDetail_grid_id", "bean", request);	//M.E.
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
		pkValArry[i] = "VesselAssesmentOfChargeDtlEBean";
		
		ret = objLocalRemote.delete(pkValArry);
	}
	
	if (ret == null || ((String[])ret)[0].equals("success"))
	{
		@SuppressWarnings("rawtypes")
		ArrayList al = new ArrayList();
		al.add("Vessel Assesment of Charge Application Details Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//		ControllerUtil.setPageSuccessMessage(request,
//				"Vessel details of Vessel Assesment of Charge Application Deleted Successfully");
	} 
	else
	{
		@SuppressWarnings("rawtypes")
		ArrayList al = new ArrayList();
		al.add("Cannot Delete Vessel Assesment of Charge Application");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//		ControllerUtil.setPageErrorMessage(request, "Error:"
//				+ ((Object[]) ret)[1]);
	}
	
	ControllerUtil.setActiveTag(request, "1");
	
//	String gridIds[]={"vesselAssesmentDetail_grid_id"};
//	String ebeanClassName[]={VesselAssesmentOfChargeDtlEBean.class.getName()};			
//	ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
	
	return ControllerUtil.multiEntryGetForward(request);
	}
	
	//For Vessel Detail Page ends
	
	//For Route Detail starts
	
	/*********************************************************************
	*
	* Method Name:			okClickForAddRouteDetail
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForAddRouteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForRouteDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForEditRouteDetail
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Container Edit Page
	*
	********************************************************************/	
	
	public String okClickForEditRouteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = okClickForRouteDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForRouteDetail
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForRouteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		routeDetailBean = ((VesselAssesmentOfChargeAction) actn).getRouteDetailBean();
		
		String otherGrid[]={"vesselAssesmentDetail_grid_id"};
		String otherEbean[]={VesselAssesmentOfChargeDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,routeDetailBean,"routeDetailGrid",request,
				VesselAssesmentOfChargeDtlRouteEBean .class.getName(),null,otherGrid,otherEbean);	// M.E.
						
		((VesselAssesmentOfChargeAction) actn).setRouteDetailBean(null);
		ControllerUtil.setActiveTag(request, "2");
		
		return ControllerUtil.multiEntryGetForward(request);	//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForRouteDetail
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on ContainerList page
	*
	********************************************************************/
	public String onGridClickForRouteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((VesselAssesmentOfChargeAction)actn).getRouteDetailBean(), "routeDetailGrid", "bean", "routeDetailBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGrid[]={"vesselAssesmentDetail_grid_id"};//routeDetailGrid
		String otherEbean[]={VesselAssesmentOfChargeDtlEBean.class.getName()};
		
		// Added for View-mode 
		VesselAssesmentOfChargeHdrEBean vsl = (VesselAssesmentOfChargeHdrEBean)((VesselAssesmentOfChargeAction)actn).getBean();
		if( vsl.getStatus_flag()!= null  )
		{
			if(vsl.getStatus_flag().equalsIgnoreCase("D")){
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
			
		}
		//return ControllerUtil.multiEntryGetForward(request);
	}
			
	/*********************************************************************
	*
	* Method Name:			onGridDeleteRouteDetail
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Container Edit Page
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	public String onGridDeleteRouteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
	ControllerUtil.multiEntryDelete(actn, VesselAssesmentOfChargeDtlRouteEBean.class, "routeDetailGrid", "bean", request);//M.E.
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
		pkValArry[i] = "VesselAssesmentOfChargeDtlRouteEBean";
		
		ret = objLocalRemote.delete(pkValArry);
	}
	
	if (ret == null || ((String[])ret)[0].equals("success"))
	{
		@SuppressWarnings("rawtypes")
		ArrayList al = new ArrayList();
		al.add("Route details of Vessel Assesment of Charge Application Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//		ControllerUtil.setPageSuccessMessage(request,
//				"Route details of Vessel Assesment of Charge Application Deleted Successfully");
	} 
	else
	{
		@SuppressWarnings("rawtypes")
		ArrayList al = new ArrayList();
		al.add("Cannot Delete Container Details");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);	
//		ControllerUtil.setPageErrorMessage(request, "Error:"
//				+ ((Object[]) ret)[1]);
	}
	
	ControllerUtil.setActiveTag(request, "2");
	
	//added
	String gridIds[]={"routeDetailGrid","vesselAssesmentDetail_grid_id"};
	String ebeanClassName[]={VesselAssesmentOfChargeDtlRouteEBean.class.getName(),
			VesselAssesmentOfChargeDtlEBean.class.getName()};
	ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
	//added
	
	
	return ControllerUtil.multiEntryGetForward(request);
	}
	//For Route ends
	
	//Lookup starts
	
	//For Header starts	
	/*********************************************************************
	*
	* Method Name:			lookPartyFuncCode
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	
	public String lookPartyFuncCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//String paramLists = (String) request.getParameter("paramLists");
//		
//		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		 String[] parama = {paramLists,sesInfo.getUserInfo().getSelected_port_cd()};
		 
		 @SuppressWarnings("rawtypes")
		 ArrayList ret = (ArrayList) objLocalRemote.populatePartyFuncCodeLookup(null);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PartyFunctionCodeEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgencyCode
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/
	/* method commented due to rework on 10.10.2012,as said by Suvashis da. */
	
//	public String lookUpAgencyCode(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//		
//		//String paramLists = (String) request.getParameter("paramLists");
////		
////		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
////		 String[] parama = {paramLists,sesInfo.getUserInfo().getSelected_port_cd()};
//		 
//		 @SuppressWarnings("rawtypes")
//		 ArrayList ret = (ArrayList) objLocalRemote.populateAgencyCodeLookup(null);
//		
//		if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPartyCode
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	
	public String lookUpPartyCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//String paramLists = (String) request.getParameter("paramLists");
//		
//		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		 String[] parama = {paramLists,sesInfo.getUserInfo().getSelected_port_cd()};
		 
		 @SuppressWarnings("rawtypes")
		 ArrayList ret = (ArrayList) objLocalRemote.populatePartyCodeLookup(null);
		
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
	* Method Name:			lookUpUOM
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	
	public String lookUpUOM(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//String paramLists = (String) request.getParameter("paramLists");
//		
//		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		 String[] parama = {paramLists,sesInfo.getUserInfo().getSelected_port_cd()};
		 
		 @SuppressWarnings("rawtypes")
		 ArrayList ret = (ArrayList) objLocalRemote.populateUOMLookup(null);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUOM
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	
	public String lookUpUOM2(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//String paramLists = (String) request.getParameter("paramLists");
//		
//		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		 String[] parama = {paramLists,sesInfo.getUserInfo().getSelected_port_cd()};
		 
		 @SuppressWarnings("rawtypes")
		 ArrayList ret = (ArrayList) objLocalRemote.populateUOM2Lookup(null);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocation
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	
	public String lookUpLocationFrom(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//String paramLists = (String) request.getParameter("paramLists");
//		
//		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		 String[] parama = {paramLists,sesInfo.getUserInfo().getSelected_port_cd()};
		 
		 @SuppressWarnings("rawtypes")
		 ArrayList ret = (ArrayList) objLocalRemote.populateLocationFromLookup(null);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookUpLocation
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	
	public String lookUpLocationTo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//String paramLists = (String) request.getParameter("paramLists");
//		
//		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		 String[] parama = {paramLists,sesInfo.getUserInfo().getSelected_port_cd()};
		 
		 @SuppressWarnings("rawtypes")
		 ArrayList ret = (ArrayList) objLocalRemote.populateLocationToLookup(null);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	
	// method modified due to rework on 10.10.2012,as said by Suvashis da.
	public String lookUpVcn(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*************addition of pagination by ananya as per solmon id:8000001407 as instructed by Ratul da*******************/
		
		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ HANDLING PAGINATION- Added on 24-04-2015 @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//
		  String[] retn =(String[])ControllerUtil.lookupPaginationParam( request,  response, actn);
		  String index =retn[0];	
		  String searchfld=retn[1];	
		  String searchVal=retn[2];
		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ HANDLING PAGINATION @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//	
	
		String params=request.getParameter("paramLists");
		
		/********************************/
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String zoneId = sesInfo.getUserInfo().getSelectedZoneID();
		Object param[] ={zoneId,index,searchfld,searchVal};
			
		 @SuppressWarnings("rawtypes")
		 //ArrayList ret = (ArrayList) objLocalRemote.populateVcnLookup(zoneId);//original code commented by Ananya
		 
		 /**********Added by Ananya****************/
		 ArrayList<VesselCalinvVCNViewEBean> ret = (ArrayList<VesselCalinvVCNViewEBean>) objLocalRemote.populateVcnLookup(param);
		
		 if (ret != null)
			try {
				//ControllerUtil.setLookupResult(request, response, ret, VesselCalinvVCNViewEBean.class.getName()); //original code commented by Ananya
				ControllerUtil.setLookupResult(request, response, ret, VesselCalinvVCNViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	// New method added due to rework on 10.10.2012,as said by Suvashis da.
	public String lookUpIgmView(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		 @SuppressWarnings("rawtypes")
		 ArrayList ret = (ArrayList) objLocalRemote.populateIgmViewLookup(null);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, BermanIGMViewEBean.class.getName());				
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	

	/*********************************************************************
	*
	* Method Name:			lookUpService
	* Date of Creation:		12-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	 
	
	public String lookUpService(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		
//		@SuppressWarnings("unchecked")
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateServiceLookUp(null);
		
	    SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String zoneId = sesInfo.getUserInfo().getSelectedZoneID();
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateServiceLookUp(zoneId);
		
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ServiceEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookUpSubService
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
//	public String lookUpSubService(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
//	{
//		//String params=request.getParameter("paramLists");
//		
//		@SuppressWarnings("unchecked")
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateSubServiceLookUp(null);
//		if (ret != null)
//		try {
//			ControllerUtil.setLookupResult(request, response, ret, ServiceEBean.class.getName());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return "lookup"; // Forward name
//	}
	
	//Lookup Ends

	// Form Validation starts.
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		08-MAY-2012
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
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateAddEdit(request, response, actn,"add");
		}
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForAddVesselAssesment")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateVesselAddEdit(request, response, actn,"add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForAddRouteDetail")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateRouteAddEdit(request, response, actn,"add");
		}
		
		
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateAddEdit(request, response, actn,"edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForEditVesselAssesment")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateVesselAddEdit(request, response, actn,"edit");
		}		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForEditRouteDetail")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateRouteAddEdit(request, response, actn,"edit");
		}
		
		/* ************** XML Upload Page ************** */
		/*if (vTask != null && vTask.length() > 0 && vTask.equals("uploadSave")) {
			ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
			return validateAddEdit(request, response, actn,"upload");
		}*/
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((VesselAssesmentOfChargeAction) actn).getBean();
			
		}
		
		if(bean !=null)
		{
					chkFldErrMsg = ValidateUtil.chkFld(bean.getPcs_ref_no_of_calinf(),"CALINF Ref No.","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.pcs_ref_no_of_calinf",chkFldErrMsg);
						found = true;
					}
					
		
					chkFldErrMsg = ValidateUtil.chkFld(bean.getAgency_qualifier_code(),"Agency Type Qualifier Code","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.agency_qualifier_code",chkFldErrMsg);
						found = true;
					}
				
					chkFldErrMsg = ValidateUtil.chkFld(bean.getAgency_code(),"Agent","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.agency_code",chkFldErrMsg);
						found = true;
					}
					
				
					chkFldErrMsg = ValidateUtil.chkFld(bean.getTrade_status(),"Trade Status Change","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.trade_status",chkFldErrMsg);
						found = true;
					}
					
					/** this VCN validation has been added on 10.10.2012 due to re-work given by Suvashis da. **/
					chkFldErrMsg = ValidateUtil.chkFld(bean.getVcn(),"VCN","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.vcn",chkFldErrMsg);
						found = true;
					}
				
					chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_no(),"IGM No.","PI#7");
					if (chkFldErrMsg != null) {
						addFieldError("bean.igm_no",chkFldErrMsg);
						found = true;
					}
					
					chkFldErrMsg = ValidateUtil.chkFld(bean.getRotation_number(),"Rotation No.","PI#7");
					if (chkFldErrMsg != null) {
						addFieldError("bean.rotation_number",chkFldErrMsg);
						found = true;
					}
				
				
					chkFldErrMsg = ValidateUtil.chkFld(bean.getExpect_stay_of_vessel(),"Expected Stay of Vessel at Berth","PF#7,2");
					if (chkFldErrMsg != null) {
						addFieldError("bean.expect_stay_of_vessel",chkFldErrMsg);
						found = true;
					}
					/* 'Expect Stay Of Vessel' Decimal Field validation Ends */
					
					/* 'Tonnage on Deck' Decimal Field validation Starts */
					chkFldErrMsg = ValidateUtil.chkFld(bean.getTonnage_on_deck(),"Tonnage on Deck","PF#10,2");
					if (chkFldErrMsg != null) {
						addFieldError("bean.tonnage_on_deck",chkFldErrMsg);
						found = true;
					}
		
					/* 'Tonnage on Deck' Decimal Field validation Starts */
						if(bean.getPayment_mode() != null){
							if(bean.getPayment_mode().equalsIgnoreCase("P")){
								if(bean.getPd_account_no() == null || bean.getPd_account_no().trim().length()<=0){
									addFieldError("bean.pd_account_no","PD Account Number is required while select This in Payment Mode");
									found = true;
									bean.setPayment_mode("S");
								}
							}
						}
					
						chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_date(),"IGM Date","D$LECD",null, null); 
						if (chkFldErrMsg != null) { 
							addFieldError("bean.igm_date_s",chkFldErrMsg);
							found = true;
						}
						
		
					
						chkFldErrMsg = ValidateUtil.chkFld(bean.getRotation_date(),"Rotation Date","D$LECD",null, null); 
						if (chkFldErrMsg != null) { 
							addFieldError("bean.rotation_date_s",chkFldErrMsg);
							found = true;
						}
			
					chkFldErrMsg = ValidateUtil.chkFld(bean.getExpct_status_change_date(),"Expected Status Change Date","D$GECD",null, null); 
					if (chkFldErrMsg != null) { 
						addFieldError("bean.expct_status_change_date_s",chkFldErrMsg);
						found = true;
					}
					
				
					chkFldErrMsg = ValidateUtil.chkFld(bean.getDate_of_last_visit_vessel(),"Vessel Last Visit Date","D$LECD",null, null); 
					if (chkFldErrMsg != null) { 
						addFieldError("bean.date_of_last_visit_vessel_s",chkFldErrMsg);
						found = true;
					}
					
					@SuppressWarnings("rawtypes")
					ArrayList vslDtlList = ControllerUtil.multiEntryCollectAll("vesselAssesmentDetail_grid_id",request);	// M.E. *************	
					if(vslDtlList.size()==0)
					{
						try {
							ControllerUtil.setPageErrorMessage(request,"Can't save , atleast one Vessel Detail entry in Vessel Details tab is required ");
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					    found = true;
					}
		}
		
					
		  		
		
		if (found)
		{	
			try {
				String gridIds[]={"routeDetailGrid","vesselAssesmentDetail_grid_id"};
				String ebeanClassName[]={VesselAssesmentOfChargeDtlRouteEBean.class.getName(),
						VesselAssesmentOfChargeDtlEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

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
			//ControllerUtil.setActiveTag(request, "1");
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
	
	}
	
	/*********************************************************************
	*
	* Method Name:			validateCargoAdd
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateVesselAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn,String pageName) 
	{
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			vesselDetailBean = ((VesselAssesmentOfChargeAction) actn).getVesselDetailBean();
		}
		
		
		/* ***************************************
		* Mandatory Field Validation Starts 
		* *************************************** */
		/*if(vesselDetailBean.getRecord_number() == null || vesselDetailBean.getRecord_number().trim().length() <= 0 )
		{
			addFieldError("vesselDetailBean.record_number", "Record Number is required");
			found = true;
		}*/
		chkFldErrMsg = ValidateUtil.chkFld(vesselDetailBean.getRecord_number(),"Record Number","M");
		if (chkFldErrMsg != null) {				
			addFieldError("vesselDetailBean.record_number",chkFldErrMsg);
			found = true;
		}
//		if(vesselDetailBean.getService_type()== null || vesselDetailBean.getService_type().trim().length() <= 0)
//		{
//			addFieldError("vesselDetailBean.service_type", "Service Type is required");
//			found = true;
//		}	
		/*if(vesselDetailBean.getSub_service_type() == null || vesselDetailBean.getSub_service_type().trim().length() <= 0)
		{
			addFieldError("vesselDetailBean.sub_service_type", "Sub Service Type is required");
			found = true;
		}
		if(vesselDetailBean.getQuantity_1() == null || vesselDetailBean.getQuantity_1().trim().length() <= 0)
		{
			addFieldError("vesselDetailBean.quantity_1", "Quantity is required");
			found = true;
		}
		if(vesselDetailBean.getUom_uqc_1() == null || vesselDetailBean.getUom_uqc_1().trim().length() <= 0)
		{
			addFieldError("vesselDetailBean.uom_uqc_1", "Unit of Measurement is required");
			found = true;
		}*/
		chkFldErrMsg = ValidateUtil.chkFld(vesselDetailBean.getService_type(),"Service Type","M");
		if (chkFldErrMsg != null) {				
			addFieldError("vesselDetailBean.service_type",chkFldErrMsg);
			found = true;
		}
		/*chkFldErrMsg = ValidateUtil.chkFld(vesselDetailBean.getSub_service_type(),"Sub Service Type","M");
		if (chkFldErrMsg != null) {				
			addFieldError("vesselDetailBean.sub_service_type",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg = ValidateUtil.chkFld(vesselDetailBean.getQuantity_1(),"Quantity 1","M");
		if (chkFldErrMsg != null) {				
			addFieldError("vesselDetailBean.quantity_1",chkFldErrMsg);
			found = true;
		}*/
		chkFldErrMsg = ValidateUtil.chkFld(vesselDetailBean.getUom_uqc_1(),"Unit of Measurement 1","M");
		if (chkFldErrMsg != null) {				
			addFieldError("vesselDetailBean.uom_uqc_1",chkFldErrMsg);
			found = true;
		}
		/* ***************************************
		* Mandatory Field Validation Ends 
		* *************************************** */
		
		
		/* ***************************************
		 * Numeric Field Validation Starts 
		 * *************************************** */

			/*if(vesselDetailBean.getRecord_number() != null && vesselDetailBean.getRecord_number().trim().length() > 0){
				try{
					Integer srlNo = Integer.parseInt(vesselDetailBean.getRecord_number().toString());
					if(srlNo < 0)
					{
						addFieldError("vesselDetailBean.record_number", "Please Enter a positive Number for Record Number");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("vesselDetailBean.record_number", "Please enter a Numeric value for Record Number");
					found = true;
				}
			}*/
		chkFldErrMsg = ValidateUtil.chkFld(vesselDetailBean.getRecord_number(),"Record Number","PI#6");
		if (chkFldErrMsg != null) {
			addFieldError("vesselDetailBean.record_number",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg = ValidateUtil.chkFld(vesselDetailBean.getSub_service_type(),"Sub Service Type","MPI#6");
		if (chkFldErrMsg != null) {
			addFieldError("vesselDetailBean.sub_service_type",chkFldErrMsg);
			found = true;
		}	
			/*if(vesselDetailBean.getSub_service_type() != null && vesselDetailBean.getSub_service_type().trim().length() > 0){
				try{
					Integer srlNo = Integer.parseInt(vesselDetailBean.getSub_service_type().toString());
					if(srlNo < 0)
					{
						addFieldError("vesselDetailBean.sub_service_type", "Please Enter a positive Number for Sub Service Type");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("vesselDetailBean.sub_service_type", "Please enter a Numeric value for Sub Service Type");
					found = true;
				}
			}*/
		chkFldErrMsg = ValidateUtil.chkFld(vesselDetailBean.getQuantity_1(),"Quantity 1","MPF#14,3");
		if (chkFldErrMsg != null) {
			addFieldError("vesselDetailBean.quantity_1",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg = ValidateUtil.chkFld(vesselDetailBean.getQuentity_2(),"Quantity 2","PI#8");
		if (chkFldErrMsg != null) {
			addFieldError("vesselDetailBean.quentity_2",chkFldErrMsg);
			found = true;
		}
			/*if(vesselDetailBean.getQuentity_2() != null && vesselDetailBean.getQuentity_2().trim().length() > 0 ){
				try{
					Long lng = Long.parseLong(vesselDetailBean.getQuentity_2().toString());
					if(lng < 0)
					{
						addFieldError("vesselDetailBean.quentity_2", "Please Enter a positive Number for Quantity 2");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("vesselDetailBean.quentity_2", "Please enter a Numeric value for Quantity 2");
					found = true;
				}
			}*/
			
			/* 'Quantity 1' Decimal Field validation Starts */
			/*if( vesselDetailBean.getQuantity_1() != null && vesselDetailBean.getQuantity_1().trim().length() > 0 )
			{
	        	try {
					Long var = Long.parseLong(vesselDetailBean.getQuantity_1());
					if(var < 0)
					{
						addFieldError("vesselDetailBean.quantity_1", "Please Enter positive value for Quantity 1");
						found = true;
					}
					else if(vesselDetailBean.getQuantity_1().length() > 11)
					{
						//addFieldError("vesselDetailBean.quantity_1", "Please Enter maximum 11 digits for Numeric value");
						addFieldError("vesselDetailBean.quantity_1","Quantity 1 Value should be between 0 to 99999999999.99");
						found = true;
					}
	        	}
				catch(Exception e){
		        try {
					Double expDouble = Double.parseDouble(vesselDetailBean.getQuantity_1());
					if(expDouble < 0.0)
					{
						addFieldError("vesselDetailBean.quantity_1", "Please Enter positive value for Quantity 1");
						found = true;
					}
					else
					{
						String rgString = "^[0-9]{1,11}+(\\.[0-9]{1,3})?$";
						CharSequence inputStr = vesselDetailBean.getQuantity_1().toString();
				        Pattern pattern = Pattern.compile(rgString);
				        Matcher matcher = null;
				        matcher = pattern.matcher(inputStr);
			        
			        if (matcher.matches()) {
			            System.out.println("Matched");
			        } else {
			            //System.out.println("Not Matched");
			            //addFieldError("vesselDetailBean.quantity_1","Please enter in \"xxxxxxxxxxx.xxx\" Format for Decimal value");
			        	addFieldError("vesselDetailBean.quantity_1","Quantity 1 Value should be between 0 to 99999999999.99");
			        	found = true;				
			        		}
						}
					}
					catch(NumberFormatException ex)
					{
						addFieldError("vesselDetailBean.quantity_1","Please Enter a Decimal value for Quantity 1");
						found = true;
					}
				}	
			}*/
			/* 'Quantity 1' Decimal Field validation Ends */
			
			
			/* ***************************************
			 * Numeric Field Validation Ends 
			 * *************************************** */
		
		
		if (found)
		{	
			ControllerUtil.setActiveTag(request, "1");
			
			try {
				String gridIds[]={"routeDetailGrid","vesselAssesmentDetail_grid_id"};
				String ebeanClassName[]={VesselAssesmentOfChargeDtlRouteEBean.class.getName(),
						VesselAssesmentOfChargeDtlEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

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
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
		
	
	}
	
	/*********************************************************************
	*
	* Method Name:			validateContainerAdd
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateRouteAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			routeDetailBean = ((VesselAssesmentOfChargeAction) actn).getRouteDetailBean();
		}
		
		/* ***************************************
		* Mandatory Field Validation Starts 
		* *************************************** */
		/*if(routeDetailBean.getRecord_number() == null || routeDetailBean.getRecord_number().trim().length() <= 0 )
		{
			addFieldError("routeDetailBean.record_number", "Record Number is required");
			found = true;
		}else if(routeDetailBean.getRecord_number() != null && routeDetailBean.getRecord_number().trim().length() > 0 ){
			try{
				Integer srlNo = Integer.parseInt(routeDetailBean.getRecord_number().toString());
				if(srlNo < 0)
				{
					addFieldError("routeDetailBean.record_number", "Please Enter a positive Number for Record Number");
					found = true;
				}
			}catch(Exception ex)
			{
				addFieldError("routeDetailBean.record_number", "Please enter a Numeric value for Record Number");
				found = true;
			}
		}*/
		chkFldErrMsg = ValidateUtil.chkFld(routeDetailBean.getRecord_number(),"Record Number","MPI#6");
		if (chkFldErrMsg != null) {
			addFieldError("routeDetailBean.record_number",chkFldErrMsg);
			found = true;
		}
		
		/* ***************************************
		* Mandatory Field Validation Ends 
		* *************************************** */
		
		
		/* ***************************************
		 * Numeric Field Validation Starts 
		 * *************************************** */		
		/*if(routeDetailBean.getRoute_no() != null && routeDetailBean.getRoute_no().trim().length() > 0 ){
			try{
				Integer srlNo = Integer.parseInt(routeDetailBean.getRoute_no().toString());
				if(srlNo < 0)
				{
					addFieldError("routeDetailBean.route_no", "Please Enter a positive Number for Route Number");
					found = true;
				}
			}catch(Exception ex)
			{
				addFieldError("routeDetailBean.route_no", "Please enter a Numeric value for Route Number");
				found = true;
			}
		}*/
		chkFldErrMsg = ValidateUtil.chkFld(routeDetailBean.getRoute_no(),"Route Number","PI#2");
		if (chkFldErrMsg != null) {
			addFieldError("routeDetailBean.route_no",chkFldErrMsg);
			found = true;
		}
		/* ***************************************
		 * Numeric Field Validation Ends 
		 * *************************************** */
		
		
		if (found)
		{	
			ControllerUtil.setActiveTag(request, "2");
			
			try {
				String gridIds[]={"routeDetailGrid","vesselAssesmentDetail_grid_id"};
				String ebeanClassName[]={VesselAssesmentOfChargeDtlRouteEBean.class.getName(),
						VesselAssesmentOfChargeDtlEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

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
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		String pcsRefNoCalinf = request.getParameter("pcs_ref_no_of_calinf_rs");
		String vessel_no = request.getParameter("vessel_no_rs");
		String vesselName = request.getParameter("vessel_name_rs");
		String vcn = request.getParameter("vcn_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(vessel_no == null)
		{
			vessel_no = "";
		}
		if(vcn == null)
		{
			vcn = "";
		}
		if(pcsRefNoCalinf == null)
		{
			pcsRefNoCalinf = "";
		}
		if(vesselName == null)
		{
			vesselName = "";
		}		
		
		String[] obArry = {
				pcsRefNoCalinf,
				vesselName,
				vessel_no,
				vcn,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(ControllerUtil.getShowPageRangeParam(obArry,request));
		ControllerUtil.setPagination(ret, request);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,VesselAssesmentOfChargeHdrEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	//Priyanka added as per instruction of suvashis da
	/*********************************************************************
	*
	* Method Name:			populateAgent
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo detail according to vcn
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String populateAgent(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((VesselAssesmentOfChargeAction) actn).getBean();
		}
		
		ArrayList<Object> agentDtl=(ArrayList<Object>) objLocalRemote.populateAgent(bean.getVcn());
		
		if (agentDtl.size() > 0) 
		{
			VesselAssesmentOfChargeHdrEBean obj= (VesselAssesmentOfChargeHdrEBean) agentDtl.get(0);
					
			
				bean.setAgency_code(obj.getAgency_code().toString());
				bean.setAgentNm(obj.getAgentNm().toString());
				
				bean.setPcsPartyCode(obj.getPcsPartyCode().toString());
		}	
	
	
		String pageNm = (String) request.getParameter("pageName");
		
		if(pageNm.equalsIgnoreCase("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return "add";
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return "edit";
		}
		
	}
	
	
		/*********************************************************************
		*
		* Method Name:			populateService
		* Date of Creation:		23-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				populate cargo detail according to vcn
		*
		********************************************************************/
		
		@SuppressWarnings("unchecked")
		public String populateService(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
			
			if (actn != null)
			{
				vesselDetailBean = ((VesselAssesmentOfChargeAction) actn).getVesselDetailBean();
			}
			
			if (actn != null)
			{
				bean = ((VesselAssesmentOfChargeAction) actn).getBean();
			}
			
			String servicetype=vesselDetailBean.getService_type();
			String subServicetype=vesselDetailBean.getSub_service_type();
			
			if((servicetype.equals("P") && subServicetype.equals("51") ) || (servicetype.equals("P") && subServicetype.equals("34") ) || (servicetype.equals("P") && subServicetype.equals("2") )
					|| (servicetype.equals("P") && subServicetype.equals("91")) || (servicetype.equals("P") && subServicetype.equals("92")) ||
					(servicetype.equals("P") && subServicetype.equals("93")) ||(servicetype.equals("P") && subServicetype.equals("94")) ||
					(servicetype.equals("P") && subServicetype.equals("95")) || (servicetype.equals("P") && subServicetype.equals("96")) ||
					(servicetype.equals("P") && subServicetype.equals("97")) || (servicetype.equals("P") && subServicetype.equals("98")) ||
					(servicetype.equals("P") && subServicetype.equals("99")))
				
			{
					ArrayList<Object> serviceDtl=(ArrayList<Object>) objLocalRemote.populateService(bean.getVcn());
					
					if (serviceDtl.size() > 0) 
					{
						Object[] obj= (Object[]) serviceDtl.get(0);
					
							if(servicetype.equals("P") && subServicetype.equals("51"))//BerthHire
							{
								if(obj==null ||obj[1]==null)
								vesselDetailBean.setQuantity_1("");
								else
								vesselDetailBean.setQuantity_1(obj[1].toString());	
								vesselDetailBean.setUnitOfMeasure("HOURS");
								vesselDetailBean.setUom_uqc_1("U/6");
							}
							else
								if((servicetype.equals("P") && subServicetype.equals("91")) || (servicetype.equals("P") && subServicetype.equals("92")) ||
										(servicetype.equals("P") && subServicetype.equals("93")) ||(servicetype.equals("P") && subServicetype.equals("94")) ||
										(servicetype.equals("P") && subServicetype.equals("95")) || (servicetype.equals("P") && subServicetype.equals("96")) ||
										(servicetype.equals("P") && subServicetype.equals("97")) || (servicetype.equals("P") && subServicetype.equals("98")) ||
										(servicetype.equals("P") && subServicetype.equals("99")))//MiscBerthHire
								{
									if(obj==null ||obj[1]==null)
									vesselDetailBean.setQuantity_1("");
									else
									vesselDetailBean.setQuantity_1(obj[1].toString());	
									vesselDetailBean.setUnitOfMeasure("HOURS");
									vesselDetailBean.setUom_uqc_1("U/6");
								}
							else if(servicetype.equals("P") && subServicetype.equals("2"))// Pilotage
							{
								if(obj==null ||obj[0]==null)
								vesselDetailBean.setQuantity_1("");
								else
								vesselDetailBean.setQuantity_1(obj[0].toString());	
								
								vesselDetailBean.setUnitOfMeasure("GRT");
								vesselDetailBean.setUom_uqc_1("U/126");
							}
							else if(servicetype.equals("P") && subServicetype.equals("34") )// PortDues
							{
								if(obj==null ||obj[0]==null)
								vesselDetailBean.setQuantity_1("");
								else
								vesselDetailBean.setQuantity_1(obj[0].toString());		
								vesselDetailBean.setUnitOfMeasure("GRT");
								vesselDetailBean.setUom_uqc_1("U/126");
							}
					}			
			}
			
			String pageNm = (String) request.getParameter("pageName");
			
			if(pageNm.equalsIgnoreCase("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				ControllerUtil.setActiveTag(request, "1");
				return "add";
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				ControllerUtil.setActiveTag(request, "1");
				return "edit";
			}
			
		}
	
	
	
}