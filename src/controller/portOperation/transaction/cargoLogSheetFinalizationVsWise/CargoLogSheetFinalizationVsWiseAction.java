package controller.portOperation.transaction.cargoLogSheetFinalizationVsWise;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.portOperation.transaction.cargoLogSheetFinalization.ICargoLogSheetFinalizationSBeanGeneric;
import model.portOperation.transaction.cargoLogSheetFinalizationVsWise.ICargoLogSheetFinalizationVsWiseSBeanGeneric;
import model.portOperation.transaction.cargoLogSheetFinalizationVsWise.POLogsheetShowViewEBean;
import model.portOperation.transaction.cargoLogSheetFinalizationVsWise.POLogsheetViewEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoEndorsementViewEBean;

import controller.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterAction;
import controller.portOperation.transaction.cargoLogSheetFinalization.CargoLogSheetFinalizationAction;
import controller.portOperation.transaction.igm.IGMAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CargoLogSheetFinalizationVsWiseAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;

	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Cargo Log Sheet Finalization Vessel Wise.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Cargo Log Sheet Finalization Vessel Wise.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Cargo Log Sheet Finalization Vessel Wise.Show";	

	ICargoLogSheetFinalizationVsWiseSBeanGeneric objLocalRemote = null;
	private CargoLogSheetHdrEBean bean;
	private POLogsheetShowViewEBean logSheetShowViewEBean;
	private POLogsheetViewEBean logSheetViewEBean;
	private ArrayList<CargoLogSheetHdrEBean> detailList;
	
	public CargoLogSheetFinalizationVsWiseAction() 
	{
		super();
		
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		13-FEB-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.transaction.cargoLogSheetFinalizationVsWise.ICargoLogSheetFinalizationVsWiseSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICargoLogSheetFinalizationVsWiseSBeanGeneric getSBean(){
		Object obj = null;
		
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoLogSheetFinalizationVsWiseSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoLogSheetFinalizationVsWiseSBeanGeneric) obj;
	}
		
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-MAY-2012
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
	* Date of Creation:		14-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		
		
		
		String vessel_no=(String) request.getParameter("vessel_no_rs");
		String vessel_name=(String) request.getParameter("vessel_name_rs");
//		String steamer_agent=(String) request.getParameter("steamer_agent_rs");
		String finalize_flag=(String) request.getParameter("finalize_flag_rs");
		String vcn=(String) request.getParameter("vcn_rs");
		String sailed_date_s = (String) request.getParameter("sailed_date_s_rs");;
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		this.getSession(sesInfo.getUserInfo().getSelectedZoneID());
		
		if(vessel_no==null)
			vessel_no="";
		if(vessel_name==null)
			vessel_name="";
//		if(steamer_agent==null)
//			steamer_agent="";
		if(finalize_flag==null)
			finalize_flag="";
		if(vcn==null)
			vcn="";
		if(sailed_date_s==null)
			sailed_date_s=""	;
			
		String[] param={vessel_no,vessel_name,finalize_flag,vcn,sailed_date_s,sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,POLogsheetShowViewEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes" })
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		CargoLogSheetHdrEBean ret = (CargoLogSheetHdrEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((CargoLogSheetFinalizationVsWiseAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";	}
	
	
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
			bean = ((CargoLogSheetFinalizationVsWiseAction) actn).getBean();
		}		
		ArrayList<CargoLogSheetHdrEBean> list = (ArrayList<CargoLogSheetHdrEBean>) objLocalRemote.getHeaderList(bean.getVcn());
		for(int i = 0;i<list.size();i++){
			CargoLogSheetHdrEBean oldBean = (CargoLogSheetHdrEBean)list.get(i);
			ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		}
		Object ret = objLocalRemote.edit(list);
		
		if (ret.equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"All Logsheets with Vessel Name "+ bean.getVessel_name() +" has been finalized Successfully");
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
	* Method Name:			lookUpVesselNo
	* Date of Creation:		14-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpVesselNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselNo(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, POLogsheetViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNo
	* Date of Creation:		14-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpVcn(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVcn(zoneId);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoEndorsementViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String lookAutoUpVcn(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();

		String[] params=new String[]{	"vessel_no","%"+request.getParameter("term")+"%",
										"zoneId",zoneId};
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoVcn(params));
		return "ajaxReturn";
	}
	
	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
		String vTask = (String) request.getParameter("task");
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateAddEdit(request, response, actn,"edit");
		}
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
		if (actn != null)
		{
			bean = ((CargoLogSheetFinalizationVsWiseAction) actn).getBean();
			
		}
	
		if(bean.getVcn()==null || bean.getVcn().length() <= 0)
		{
			addFieldError("bean.vcn", "Please enter the record to be finalized");
			found = true;
		}
		
		if (found)
		{	
			if(pageName.equals("edit"))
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
	
	public String report(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		return "report";
	}
	
	public ICargoLogSheetFinalizationVsWiseSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(
			ICargoLogSheetFinalizationVsWiseSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public CargoLogSheetHdrEBean getBean() {
		return bean;
	}

	public void setBean(CargoLogSheetHdrEBean bean) {
		this.bean = bean;
	}

	public POLogsheetShowViewEBean getLogSheetShowViewEBean() {
		return logSheetShowViewEBean;
	}

	public void setLogSheetShowViewEBean(
			POLogsheetShowViewEBean logSheetShowViewEBean) {
		this.logSheetShowViewEBean = logSheetShowViewEBean;
	}

	public POLogsheetViewEBean getLogSheetViewEBean() {
		return logSheetViewEBean;
	}

	public void setLogSheetViewEBean(POLogsheetViewEBean logSheetViewEBean) {
		this.logSheetViewEBean = logSheetViewEBean;
	}

	public ArrayList<CargoLogSheetHdrEBean> getDetailList() {
		return detailList;
	}

	public void setDetailList(ArrayList<CargoLogSheetHdrEBean> detailList) {
		this.detailList = detailList;
	}

	
}
