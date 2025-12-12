/*********************************************************************
*
* File Name:				CALINFAction.java 
* Date of Creation:		    07-MAY-2012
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


package controller.portOperation.transaction.calinf;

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
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.configuration.TabDetPCSEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.portOperation.transaction.calinf.CALINFDetailEBean;
import model.portOperation.transaction.calinf.CALINFHeaderEBean;
import model.portOperation.transaction.calinf.CALINFVessTypeViewEBean;
import model.portOperation.transaction.calinf.ICALINFSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CALINFAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Application.CALINF.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Application.CALINF.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Application.CALINF.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Application.CALINF.View";
	private static final String UPLOAD_PAGE_NAME="Port Operation.Application.CALINF.Upload";
	
	ICALINFSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusDesc;
	private ArrayList<CntCombo> voyageTypeDesc;
	private ArrayList<CntCombo> voyageStatusDesc;
	private ArrayList<CntCombo> ballastDesc;	
	private ArrayList<CntCombo> oilCessPaidDesc;
	private ArrayList<CntCombo> doubleBankingDesc;
	private ArrayList<CntCombo> dumbVesselDesc;
	private ArrayList<CntCombo> tradeChangeDesc;
	// Drop-down field added on 08.10.2012 by Prosenjit,as instructed by Suvashis da.
	private ArrayList<CntCombo> shipOpTypeDesc;
	
	/* Achintya Start - 01022013, as per mail request by Samya 
	 * Type of Change: 'Terminal Op. Code/ Dock Code' should have a drop-down with the following values: 'INTUT1', 'PSA SICAL'. */
	private ArrayList<CntCombo> terminalOpCodeDesc;
	/* Achintya End - 01022013 */ 

	private CALINFHeaderEBean bean;
	private CALINFDetailEBean detailBean;
	
	
	public ArrayList<CntCombo> getOilCessPaidDesc() {
		return oilCessPaidDesc;
	}
	public void setOilCessPaidDesc(ArrayList<CntCombo> oilCessPaidDesc) {
		this.oilCessPaidDesc = oilCessPaidDesc;
	}
	public ArrayList<CntCombo> getDoubleBankingDesc() {
		return doubleBankingDesc;
	}
	public void setDoubleBankingDesc(ArrayList<CntCombo> doubleBankingDesc) {
		this.doubleBankingDesc = doubleBankingDesc;
	}
	public ArrayList<CntCombo> getDumbVesselDesc() {
		return dumbVesselDesc;
	}
	public void setDumbVesselDesc(ArrayList<CntCombo> dumbVesselDesc) {
		this.dumbVesselDesc = dumbVesselDesc;
	}
	public ArrayList<CntCombo> getVoyageTypeDesc() {
		return voyageTypeDesc;
	}
	public void setVoyageTypeDesc(ArrayList<CntCombo> voyageTypeDesc) {
		this.voyageTypeDesc = voyageTypeDesc;
	}
	public ArrayList<CntCombo> getVoyageStatusDesc() {
		return voyageStatusDesc;
	}
	public void setVoyageStatusDesc(ArrayList<CntCombo> voyageStatusDesc) {
		this.voyageStatusDesc = voyageStatusDesc;
	}
	public ArrayList<CntCombo> getBallastDesc() {
		return ballastDesc;
	}
	public void setBallastDesc(ArrayList<CntCombo> ballastDesc) {
		this.ballastDesc = ballastDesc;
	}
	public ArrayList<CntCombo> getStatusDesc() {
		return statusDesc;
	}
	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
		this.statusDesc = statusDesc;
	}
	public CALINFHeaderEBean getBean() {
		return bean;
	}
	public void setBean(CALINFHeaderEBean bean) {
		this.bean = bean;
	}
	public CALINFDetailEBean getDetailBean() {
		return detailBean;
	}
	public void setDetailBean(CALINFDetailEBean detailBean) {
		this.detailBean = detailBean;
	}	
	public ArrayList<CntCombo> getTradeChangeDesc() {
		return tradeChangeDesc;
	}
	public void setTradeChangeDesc(ArrayList<CntCombo> tradeChangeDesc) {
		this.tradeChangeDesc = tradeChangeDesc;
	}
	
	
	
	public ArrayList<CntCombo> getShipOpTypeDesc() {
		return shipOpTypeDesc;
	}
	public void setShipOpTypeDesc(ArrayList<CntCombo> shipOpTypeDesc) {
		this.shipOpTypeDesc = shipOpTypeDesc;
	}
	// Default Constructor
	public CALINFAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		07-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		statusDesc = new ArrayList<CntCombo>();
		voyageTypeDesc = new ArrayList<CntCombo>();
		voyageStatusDesc = new ArrayList<CntCombo>();
		ballastDesc = new ArrayList<CntCombo>(); 
		oilCessPaidDesc = new ArrayList<CntCombo>();
		doubleBankingDesc = new ArrayList<CntCombo>();
		dumbVesselDesc = new ArrayList<CntCombo>();
		tradeChangeDesc = new ArrayList<CntCombo>();
		//Drop-down field added on 08.10.2012 by Prosenjit,as instructed by Suvashis da.
		shipOpTypeDesc = new ArrayList<CntCombo>();
		
		/* Achintya Start - 01022013, as per mail request by Samya 
		 * Type of Change: 'Terminal Op. Code/ Dock Code' should have a drop-down with the following values: 'INTUT1', 'PSA SICAL'. */
		terminalOpCodeDesc = new ArrayList<CntCombo>();
		
		terminalOpCodeDesc.add(new CntCombo("INTUT1", "INTUT1"));
		terminalOpCodeDesc.add(new CntCombo("PSA SICAL", "PSA SICAL"));
		
		/* Achintya End - 01022013 */
		//Priyanka commented as per instruction of suvashis da
//		statusDesc.add(new CntCombo("D", "Draft"));
//		statusDesc.add(new CntCombo("S", "Submit"));
		
		//Priyanka added as per instruction of suvashis da
		
		statusDesc.add(new CntCombo("S", "Submit"));
		statusDesc.add(new CntCombo("D", "Draft"));
		
		
		voyageTypeDesc.add(new CntCombo("L", "Liner"));
		voyageTypeDesc.add(new CntCombo("C", "Charter"));
		voyageTypeDesc.add(new CntCombo("T", "Tramp"));
		
		voyageStatusDesc.add(new CntCombo("F", "Foreign"));
		voyageStatusDesc.add(new CntCombo("C", "Coastal"));
		
		//Priyanka commented as per instruction of suvashis da
//		ballastDesc.add(new CntCombo("B", "Ballast"));
//		ballastDesc.add(new CntCombo("C", "Cargo"));
		
		//Priyanka added as per instruction of suvashis da
		
		ballastDesc.add(new CntCombo("C", "Cargo"));
		ballastDesc.add(new CntCombo("B", "Ballast"));
		
		oilCessPaidDesc.add(new CntCombo("N", "No"));
		oilCessPaidDesc.add(new CntCombo("Y", "Yes"));
		
		doubleBankingDesc.add(new CntCombo("N", "No"));
		doubleBankingDesc.add(new CntCombo("Y", "Yes"));
		
		dumbVesselDesc.add(new CntCombo("N", "No"));
		dumbVesselDesc.add(new CntCombo("Y", "Yes"));
		
		//tradeChangeDesc.add(new CntCombo("S", "Select"));
		tradeChangeDesc.add(new CntCombo("N", "No"));
		tradeChangeDesc.add(new CntCombo("Y", "Yes"));
		
		
		shipOpTypeDesc.add(new CntCombo("L", "Loading"));
		shipOpTypeDesc.add(new CntCombo("U", "Unloading"));
		shipOpTypeDesc.add(new CntCombo("LU", "Loading Unloading"));
				
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		07-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICALINFSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CALINFSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICALINFSBeanGeneric) obj;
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
	* Author Name:			Prosenjit Dutta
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
       
		ControllerUtil.multiEntryClean(request);	// M.E. *************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		bean=new CALINFHeaderEBean();
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		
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
			bean = ((CALINFAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		///Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
        
		 
        //  Detail Part
		@SuppressWarnings("rawtypes")
		ArrayList detailList = ControllerUtil.multiEntryCollectAll("CalinfDetail_grid_id",request); 	// M.E. *******
		
		bean.setCalinfDetailEBean(detailList);		
		
		
		// Duplicate checking starts of Functional Keys in the table for Manual Entry 
		Object ret = null;
		String rtn = duplicateEntryCheck(bean);
		
		if(rtn.equalsIgnoreCase("Y")){
			ControllerUtil.setPageErrorMessage(request, "CALINF Record is already Exist");
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "add");
		}
		else if(rtn.equalsIgnoreCase("N")){
			ret = objLocalRemote.add(bean);
		}
		// Duplicate checking ends of Functional Keys in the table for Manual Entry 
		
		
		if (((String[])ret)[0].equals("success"))
		{	
//			ControllerUtil.setPageSuccessMessage(request,
//					"CALINF Added Successfully"); //Priyanka Commented as per instruction of suvashis da
			ControllerUtil.setPageSuccessMessage(request,
					"CALINF Added Successfully with VCN : "+((String[])ret)[2]); //Priyanka added as per instruction of suvashis da
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
		}
		
		ControllerUtil.multiEntryClean(request);
		((CALINFAction) actn).setBean(null);
		
		return show(request,response,actn); // Forward name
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
		
		CALINFHeaderEBean ret = (CALINFHeaderEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		if (actn != null)
		{
			((CALINFAction) actn).setBean(ret);
		}
		
		@SuppressWarnings("rawtypes")
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getCalinfDetailEBean().toArray(), CALINFDetailEBean.class.getName());
				
		ret.setCalinfDetailEBean(null);
				
		if (ret != null) {
						
			ControllerUtil.setShowPageGridData(request,"CalinfDetail_grid_id",detailList,CALINFDetailEBean.class.getName());			
		}
		
		ControllerUtil.multiEntryArrangeAll("CalinfDetail_grid_id", request, detailList,actn); // M.E. *******
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when
		 * CALINF Approval Status will be either any of the following
		 * S ->Submit
		 * D ->Draft
		 * */
		
		if( ret.getVessel_no()!=null && ret.getVessel_no().length()>0 )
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
			bean = ((CALINFAction) actn).getBean();
		}
		CALINFHeaderEBean oldBean = (CALINFHeaderEBean) objLocalRemote.getByPK(new String[]{bean.getCalinf_document_number(),bean.getCalinf_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		///Added for ZONE-Id
		ControllerUtil.setAuditInfo(request, bean);
	
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);		
		///End
		 
		 
		@SuppressWarnings("rawtypes")
		ArrayList detailList = ControllerUtil.multiEntryCollectAll("CalinfDetail_grid_id",request); // M.E. ******
		bean.setCalinfDetailEBean(detailList);
			
		Object ret = objLocalRemote.edit(bean);
				
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"CALINF Modified Successfully");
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
	* Method Name:			upload
	* Date of Creation:		01-JUN-2012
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
	* Date of Creation:		08-JUN-2012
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
			bean = ((CALINFAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);		 
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();		 
		 bean.setZone_id(zoneID);			// commented on 11.10.2012 due to 404error while blank upload
		
		Object ret = objLocalRemote.upload(bean);		
		
		if (((String[])ret)[0].equals("success")) {
			//Procedure Call
//			Object ret1 = procCall();
			if (((String[])ret)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
				ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully ");
			}else {
				ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
				ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
				return "upload";
			}
			//Procedure Call Complete
			
			//ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
			return "upload";
		}
		
		((CALINFAction) actn).setBean(null);
		return show(request,response,actn);
	}
	

	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		08-JUN-2012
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
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CALINF')}");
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
		CALINFHeaderEBean obj = (CALINFHeaderEBean)ob;
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql="SELECT PO_COMMON_UTILITY_PKG.DUP_CHK_IN_TAB_FN('PO_TH_CALINF_PCS','"+obj.getVoyage_number()+obj.getImo_number()+obj.getCall_sign()+"') FROM DUAL";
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
	* Method Name:			okClickForAddCalinf
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on CALINF Application Detail Tab of Add Page.
	*
	********************************************************************/	
	public String okClickForAddCalinf(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		
		String ret = onOkClickForCalinfDetail(request,response,actn);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ret;
		
	}	
	
	/*********************************************************************
	*
	* Method Name:			okClickForEditCalinf
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Cfs Application Detail  Tab of Edit Page.
	*
	********************************************************************/	
	public String okClickForEditCalinf(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		
		String ret = onOkClickForCalinfDetail(request,response,actn);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ret;
		
	}
	/*********************************************************************
	*
	* Method Name:			onOkClickForCalinfDetail
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForCfsDetailOnAddPage() and onOkClickForCfsDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/	
	private String onOkClickForCalinfDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		detailBean = ((CALINFAction) actn).getDetailBean();
		
		String[] otherGridIds = null;
		String[] otherEBeans = null;
			
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"CalinfDetail_grid_id",request,
				CALINFDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
		
		((CALINFAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForCalinfDetail
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/		
	public String onGridClickForCalinfDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((CALINFAction)actn).getDetailBean(), "CalinfDetail_grid_id", "bean", "detailBean", request);//AB:ME
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGrid[]= null;
		String otherEbean[]= null;
		
		// for view 
//		String strPKs = (String) request.getParameter("pk");
//		if(strPKs.equals(","))
//			{
//				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//				return ControllerUtil.multiEntryGetForward(request);//M.E.
//			}
//		else{
//			StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//			String[] pkValArry = new String[stPkValues.countTokens()];
//			if(pkValArry.length > 0)
//			{
//				int i = 0;
//				while (stPkValues.hasMoreTokens())
//					pkValArry[i++] = stPkValues.nextToken();
//			}
			
			//CALINFHeaderEBean ret = (CALINFHeaderEBean)objLocalRemote.getByPK(pkValArry[0]);
			//CALINFHeaderEBean ret = (CALINFHeaderEBean)objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		
		// Added for View-mode 
		CALINFHeaderEBean ret = (CALINFHeaderEBean)((CALINFAction)actn).getBean();
			/*if(ret.getStatus_flag().equals("S") )
				{
					ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
					ControllerUtil.enableViewMode(request);			
					ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
					return ControllerUtil.multiEntrySetForward(request, "edit");
				}// Added for View-mode 
			else{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				}
			ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
			return ControllerUtil.multiEntryGetForward(request);*///M.E.
		if( ret.getStatus_flag()!= null  )
		{
			if(ret.getStatus_flag().equalsIgnoreCase("D")){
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
			
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForCalinfDetail
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Cfs Application Detail Tab
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public String onGridDeleteClickForCalinfDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, CALINFDetailEBean.class, "CalinfDetail_grid_id", "bean", request);	//M.E.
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
						
			pkValArry[i] = "CALINFDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{									
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("CALINF Detail Deleted Successfully");
			System.out.println(al);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			ControllerUtil.setPageSuccessMessage(request,
//					"CALINF Application Detail Deleted Successfully");
		} 
		else
		{				
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted CALINF Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);	
		}
		
		ControllerUtil.setActiveTag(request, "1");				
		
		//Added to refresh grid and set Page-name.
		String gridIds[]={"CalinfDetail_grid_id"};
		String ebeanClassName[]={CALINFDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		//end of addition.
		return ControllerUtil.multiEntryGetForward(request);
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
		
		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("CALINF Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//				ControllerUtil.setPageSuccessMessage(request,
//								"CALINF Application Deleted Successfully");
			} 
			else {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("CALINF Application");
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
			al.add("Can't Delete CALINF...");
			al.add("the Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
			
			
		return show(request,response,actn);
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpIMONumber
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
	public String lookUpIMONumber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateIMONumberLookUp(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, CALINFVessTypeViewEBean.class.getName());
		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselType
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	
//	public String lookUpVesselType(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//		
////		String paramLists = (String) request.getParameter("paramLists");
//
//		 @SuppressWarnings("rawtypes")
//		 ArrayList ret = (ArrayList) objLocalRemote.populateVesselTypeLookup(null);
//		
//		if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret, VesselTypeEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgentCode
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpAgentCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		//String params=request.getParameter("paramLists");
		
		@SuppressWarnings(value = "rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateAgentCodeLookUp(null);
		//ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateAgentCodeLookUp(params);
		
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
	* Method Name:			lookUpMLOCode
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpMLOCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateMLOCodeLookUp(null);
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
	* Method Name:			lookUpPort
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	public String lookUpPort(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePortLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	public String lookupPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupPort(null));
		return "ajaxReturn";
	}

	/*********************************************************************
	*
	* Method Name:			lookUpPortDept
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	public String lookUpPortDept(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		String params=request.getParameter("paramLists");
		ArrayList ret = (ArrayList) objLocalRemote.populatePortDeptLookUp(params);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String lookUpAutoPortDept(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populateAutoPortDeptLookUp(new String[]{"port_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	public String lookUpAutoPortDept1(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populateAutoPortDeptLookUp1(new String[]{"port_cd",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}

	/*********************************************************************
	*
	* Method Name:			lookUpPortLast
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	public String lookUpPortLast(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		String params=request.getParameter("paramLists");
		ArrayList ret = (ArrayList) objLocalRemote.populatePortLastLookUp(params);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	public String lookUpAutoPortLast(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populateAutoPortLastLookUp(new String[]{"port_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	public String lookUpAutoPortLast1(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populateAutoPortLastLookUp1(new String[]{"port_cd",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	/*********************************************************************
	*
	* Method Name:			lookUpVisitPurpose
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpVisitPurpose(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVisitPurposeLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, TabDetPCSEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpBerthingType
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpBerthingType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateBerthingTypeLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, TabDetPCSEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookUpBerthingType
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpPortOilCess(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		String params=request.getParameter("paramLists");
		ArrayList ret = (ArrayList) objLocalRemote.populatePortOilCessLookUp(params);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	public String lookUpAutoPortOilCess(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populateAutoPortOilCessLookUp(new String[]{"port_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//
	public String lookUpAutoPortOilCess1(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populateAutoPortOilCessLookUp1(new String[]{"port_cd",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	/*********************************************************************
	*
	* Method Name:			lookUpCargoType
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpCargoType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateCargoTypeLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookUpIECode
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpIECode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateIETypeLookUp(null);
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
	* Method Name:			formValidate
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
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
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("okClickForAddCalinf")) 
		{
			return validateCalinfDetailAddEdit(request, response, actn, "add");
		}
		
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("okClickForEditCalinf")) 
		{
		return validateCalinfDetailAddEdit(request, response, actn, "edit");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		08-MAY-2012
	* Author Name:			Prosenjit Dutta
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
			bean = ((CALINFAction) actn).getBean();
		}
		
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Voyage Number' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVoyage_number(),"Voyage Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.voyage_number",chkFldErrMsg);
				found = true;
			}
			/* 'Voyage Number' Field validation Ends */
			
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getImo_number(),"IMO Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.imo_number",chkFldErrMsg);
				found = true;
			}
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_type(),"Type of Vessel","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.vessel_type",chkFldErrMsg);
//				found = true;
//			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCall_sign(),"Call Sign","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.call_sign",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent_code(),"Shipping Agent","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.agent_code",chkFldErrMsg);
				found = true;
			}
			
			 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			if(zoneID.equalsIgnoreCase("ZONE/1"))
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getLine_mlo_code(),"Line/ MLO Code","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.line_mlo_code","Line / MLO Code is required for Zone A");
					found = true;
				}
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTerminal_dock_code(),"Terminal Op. Code/ Dock Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.terminal_dock_code",chkFldErrMsg);
				found = true;
			}
			/* Achintya Start - 01022013 
			 * Type of Change: It should not be mandatory, as per mail request recvd from Samya */			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getPort_code(),"Port Name","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.port_code",chkFldErrMsg);
				found = true;
			}*/
			/* Achintya End - 01022013 */
		
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_desc(),"Cargo Description","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.cargo_desc",chkFldErrMsg);
				found = true;
			}
			
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDeparture_port(),"Original Port of Dept.","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.portName2",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLast_port(),"Last port of Call","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.portName3",chkFldErrMsg);
				found = true;
			}
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getExpected_draft(),"Expected Draft","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.expected_draft",chkFldErrMsg);
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPurpose_of_visit(),"Purpose of Visit","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.purpose_of_visit",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDumb_vsl_barge_tug(),"Dumb vessel with Barge","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.dumb_vsl_barge_tug",chkFldErrMsg);
				found = true;
			}			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			
			/* 'Expected Date & Time of Arrival' field validation starts */
			/*if (bean.getExpected_arrival_date()== null || bean.getExpected_arrival_date_s()== null || bean.getExpected_arrival_date_s().trim().length() <= 0) {
				addFieldError("bean.expected_arrival_date_s","Expected Date & Time of Arrival is Required.");
				found = true;
			}*/
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getEffect_to_dt(),"Effect To Date","D$GEUD",bean.getEffect_from_dt(), "Effect From Date"); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.effect_to_dt_s",chkFldErrMsg);
				found = true;
			}*/
			/* 'Expected Date & Time of Arrival' field validation ends */
			
			/* 'Expected Date & Time of Departure' field validation starts */
			
			/*String s= ModelUtil.dateTimeYYYYToString(new Date());			
			
			
			if (bean.getExpected_departure_date()== null || bean.getExpected_departure_date_s()== null || bean.getExpected_departure_date_s().trim().length() <= 0) {
				addFieldError("bean.expected_departure_date_s","Expected Date & Time of Departure is Required.");
				found = true;
			}
			
			if (bean.getExpected_arrival_date()!= null && bean.getExpected_departure_date()!= null ){
				if(bean.getExpected_arrival_date().after(bean.getExpected_departure_date()))
				{
				addFieldError("bean.expected_arrival_date_s","Expected Date & Time of Arrival should be before Expected Date & Time of Departure");
				found = true;
				}
				if( bean.getExpected_arrival_date_s().equals(s)){
				System.out.println(bean.getExpected_arrival_date_s());
				}
				else if (bean.getExpected_arrival_date().before(new Date()) ) {
				//addFieldError("bean.expected_arrival_date_s","Expected Date & Time of Arrival should not be before the System Date");
				addFieldError("bean.expected_arrival_date_s","Expected Date & Time of Arrival should be greater than or equal to Current Date & Time");
				found = true;
				}
			}*/
			/** Expected Arrival/Departure Date start **/
			//Priyanka un-Commented for resolving bug
			chkFldErrMsg = ValidateUtil.chkFld(bean.getExpected_arrival_date(),"Expected Date & Time of Arrival","MDT$GECDT",null, null); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.expected_arrival_date_s",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getExpected_departure_date(),"Expected Date & Time of Departure","MDT$GEUDT",bean.getExpected_arrival_date(), "Expected Date & Time of Arrival"); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.expected_departure_date_s",chkFldErrMsg);
				found = true;
			}
			/** Expected Arrival/Departure Date end **/
			/*String s= ModelUtil.dateTimeYYYYToString(new Date());		
			if (bean.getExpected_departure_date()!= null && bean.getExpected_departure_date_s().trim().length() <= 0 ){
				if( bean.getExpected_arrival_date_s().equals(s)){
					System.out.println(bean.getExpected_arrival_date_s());
					}
				else if (bean.getExpected_arrival_date().before(new Date()) ) {
				//addFieldError("bean.expected_departure_date_s","Expected Date & Time of Departure should not be before the System Date");
				addFieldError("bean.expected_departure_date_s","Expected Date & Time of Departure should be greater than or equal to Current Date & Time");
				found = true;
				}				
			}	*/
			
			/* 'Expected Date & Time of Departure' field validation ends */
			
			/** 'Oil Cess Paid' mandatory Field validation Starts **/
        	if(bean.getOil_cess_paid().equalsIgnoreCase("Y")){
        		if(bean.getOil_cess_paid_date()==null || bean.getOil_cess_paid_date_s()==null && bean.getOil_cess_paid_date_s().trim().length()<=0){
        			addFieldError("bean.oil_cess_paid_date_s","Oil Cess Paid Date is required when Oil Cess Paid is \'Yes\'.");
					found = true;
					//bean.setOil_cess_paid("N");
        		}else if (bean.getOil_cess_paid_date() != null ) {
    	        	chkFldErrMsg = ValidateUtil.chkFld(bean.getOil_cess_paid_date(),"Oil Cess Paid Date","D$LECD",null, null); 
    				if (chkFldErrMsg != null) { 
    					addFieldError("bean.oil_cess_paid_date_s",chkFldErrMsg);
    					found = true;
    				}
    			}	
        		if(bean.getOil_cess_valid_date()==null || bean.getOil_cess_valid_date_s()==null && bean.getOil_cess_valid_date_s().trim().length()<=0){
        			addFieldError("bean.oil_cess_valid_date_s","Oil Cess Validity Date is required when Oil Cess Paid is \'Yes\'.");
					found = true;
					//bean.setOil_cess_paid("N");
        		}else if (bean.getOil_cess_valid_date() != null ) {
				/*if( bean.getOil_cess_valid_date_s().equals(s)){
					System.out.println(bean.getOil_cess_valid_date_s());
				}
				else if(bean.getOil_cess_valid_date().before(new Date())){
				//addFieldError("bean.oil_cess_valid_date_s","Oil Cess Validity Date should not be before the System Date.");
				addFieldError("bean.oil_cess_valid_date_s","Oil Cess Validity Date should be greater than or equal to Current Date");
				found = true;
				}	*/
				chkFldErrMsg = ValidateUtil.chkFld(bean.getOil_cess_valid_date(),"Oil Cess Validity Date","D$GECD",null, null); 
				if (chkFldErrMsg != null) { 
					addFieldError("bean.oil_cess_valid_date_s",chkFldErrMsg);
					found = true;
				}
        		}
        	}else if(bean.getOil_cess_paid().equalsIgnoreCase("N")){
        		if(bean.getOil_cess_paid_date()!=null){
        			addFieldError("bean.oil_cess_paid_date_s","Oil Cess Paid Date is not required when Oil Cess Paid is \'No\'.");
					found = true;
        		}
        		if(bean.getOil_cess_valid_date()!=null){
        			addFieldError("bean.oil_cess_valid_date_s","Oil Cess Valid Date is not required when Oil Cess Paid is \'No\'.");
					found = true;
        		}
        	}
        	/** 'Oil Cess Paid' mandatory Field validation Ends **/
			
        	/* 'Oil Cess Paid Date' comparison with CURRENT date Starts */
			/*if ( bean.getOil_cess_paid_date() != null ){
				if( bean.getOil_cess_paid_date_s().equals(s) ){
					System.out.println(bean.getOil_cess_paid_date_s());
				}
				else if( bean.getOil_cess_paid_date().after(new Date()) ){
				//addFieldError("bean.oil_cess_paid_date_s","Oil Cess Paid Date should not be After the System Date.");
				addFieldError("bean.oil_cess_paid_date_s","Oil Cess Paid Date should  be less than or equal to Current Date");
				found = true;
				}
			}*/
        	
			
//			if (bean.getOil_cess_paid_date() != null && bean.getOil_cess_paid_date().before(new Date()) ) {
//				addFieldError("bean.oil_cess_paid_date_s","Oil Cess Paid Date should not be before the System Date.");
//				found = true;
//			}
//			if ( bean.getOil_cess_paid_date() != null ){
    				
			
			/* 'Oil Cess Paid Date' comparison with System date ends */
			
			
			
						
			/** Numeric Field validation Start **/
			
        	// Cargo Tonnage field validation added on 8.10.2012 by Prosenjit,as instructed by Suvashis da.
        	chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_tonnage(),"Cargo Tonnage","MPF#13,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.cargo_tonnage",chkFldErrMsg);
				found = true;
			}
        	
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTot_num_20_ft_import(),"Total number of 20 feet Container (I)","PI#5");
			if (chkFldErrMsg != null) {
				addFieldError("bean.tot_num_20_ft_import",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTot_num_20_ft_import(),"Total number of 40 feet & above Container (I)","PI#5");
			if (chkFldErrMsg != null) {
				addFieldError("bean.tot_num_40_ft_import",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTot_num_20_ft_export(),"Total number of 20 feet Container (E)","PI#5");
			if (chkFldErrMsg != null) {
				addFieldError("bean.tot_num_20_ft_export",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTot_num_40_ft_export(),"Total number of 40 feet Container (E)","PI#5");
			if (chkFldErrMsg != null) {
				addFieldError("bean.tot_num_40_ft_export",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTot_container_tonnage(),"Total number of 20 feet Container (I)","PI#10");
			if (chkFldErrMsg != null) {
				addFieldError("bean.tot_container_tonnage",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getFenders_num(),"No. of Fenders","PI#2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.fenders_num",chkFldErrMsg);
				found = true;
			}
			
			// Name has been modified on 08.10.2012 by Prosenjit,as instructed by Suvashis da.
			// Size has been modified on 16.10.2012 by Prosenjit,as instructed by Suvashis da.
			chkFldErrMsg = ValidateUtil.chkFld(bean.getExpected_draft(),"Arrival/Sailing Draft","MPF#4,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.expected_draft",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDeck_cargo_tonnage(),"Deck Cargo (Tonnage)","PF#8,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.deck_cargo_tonnage",chkFldErrMsg);
				found = true;
			}
			if(pageName.equals("add"))
			{
				if (bean.getVoyage_number()!= null ||  bean.getVoyage_number().trim().length() > 0) {
					Object[] param ={bean.getImo_number(),bean.getVoyage_number()};
					Boolean flag=(Boolean)objLocalRemote.checkDuplicate(param);
					if(flag){
							addFieldError("bean.voyage_number","This Voyage Number exist with respect to this IMO number");
							found = true;
						}
				}
			}	
					
	        /** Numeric Field validation End **/
	        
	        
			
		
		}
	       			
		if (found)
		{		
			String[] gridId={"CalinfDetail_grid_id"};
			String[] ebeanClassName={CALINFDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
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
	* Method Name:			validateCalinfDetailAddEdit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/	
	private Object validateCalinfDetailAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			detailBean = ((CALINFAction) actn).getDetailBean();
		}
				
		if (detailBean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/*if (detailBean.getCargo_type()== null || detailBean.getCargo_type().length() <= 0) {
				addFieldError("detailBean.cargo_type","Cargo Type is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getCargo_type(),"Cargo Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("detailBean.cargo_type",chkFldErrMsg);
				found = true;
			}
						
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridId={"CalinfDetail_grid_id"};
			String[] ebeanClassName={CALINFDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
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
		
		String vcn= request.getParameter("vcn_rs");
		String imoNO= request.getParameter("imo_number_rs");
		String vesselName= request.getParameter("vslName_rs");
		String vesselType= request.getParameter("vslTypeName_rs");
		String agentName= request.getParameter("agentName_rs");
		String expectedArrivalDate= request.getParameter("expected_arrival_date_s_rs");
	//	String purposeOfVisit = request.getParameter("descript_rs");
		String statusFlag= request.getParameter("statusDesc_rs");
		//String delFlagDesc= request.getParameter("delFlagDesc_rs");
		String vslNo= request.getParameter("vessel_no_rs"); //Priyanka added for resolving a bug as per in struction of suvashis da @ 02-04-2013
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(vcn == null)
		{
			vcn = "";
		}
		if(imoNO == null)
		{
			imoNO = "";
		}
		if(vesselName == null)
		{
			vesselName = "";
		}	
		if(vesselType == null)
		{
			vesselType = "";
		}		
		if(agentName == null)
		{
			agentName = "";
		}
		if(expectedArrivalDate == null)
		{
			expectedArrivalDate = "";
		}
//		if(purposeOfVisit == null)
//		{
//			purposeOfVisit = "";
//		}
		if(statusFlag == null)
		{
			statusFlag = "";
		}
		//Priyanka added for resolving a bug as per in struction of suvashis da @ 02-04-2013 :starts
		if(vslNo == null)
		{
			vslNo = "";
		}	
		//Priyanka added for resolving a bug as per in struction of suvashis da @ 02-04-2013:ends
		
		String[] obArry = {
				vcn,
				imoNO,
				vesselName,
				vesselType,
				agentName,
				expectedArrivalDate,
				//purposeOfVisit,
				statusFlag,
				//delFlagDesc,
				vslNo,//Priyanka added for resolving a bug as per in struction of suvashis da @ 02-04-2013
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CALINFHeaderEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	public ArrayList<CntCombo> getTerminalOpCodeDesc() {
		return terminalOpCodeDesc;
	}
	public void setTerminalOpCodeDesc(ArrayList<CntCombo> terminalOpCodeDesc) {
		this.terminalOpCodeDesc = terminalOpCodeDesc;
	}

//Priyanka added as per instruction of suvashis da //

	/*********************************************************************
	*
	* Method Name:			lookupCargo
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookupCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupCargo(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
}