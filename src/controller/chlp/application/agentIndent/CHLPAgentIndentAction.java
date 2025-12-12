package controller.chlp.application.agentIndent;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.chlp.application.agentIndent.CHLPAgentInfoDetailEBean;
import model.chlp.application.agentIndent.CHLPShiftAskedVWEBean;
import model.chlp.application.agentIndent.ICHLPAgentIndentSBeanGeneric;
import model.chlp.master.datum.CHLPCommodityDatumEBean;
import model.chlp.master.mdop.CHLPModeOfOperationEBean;
import model.chlp.master.spop.CHLPSpecialOperationEBean;
import model.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeVCNForIndentViewEBean;
import model.equipment.application.equipmentRequisition.EquipmentVcnIndentVWEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.location.LocationPositionEBean;
import model.view.CHLPCargoWiseManScaleViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CHLPAgentIndentAction extends CommonActionHandler {
	private static final long serialVersionUID = 1L;
	ICHLPAgentIndentSBeanGeneric objLocalRemote = null;
	private CHLPAgentIndentHeaderEBean bean;
	
	private static final String  ADD_PAGE_NAME="CHD-Call Point Operation.Application.Agent Indent.Add";
	private static final String EDIT_PAGE_NAME="CHD-Call Point Operation.Application.Agent Indent.Edit";
	private static final String VIEW_PAGE_NAME="CHD-Call Point Operation.Application.Agent Indent.View";
	private static final String SHOW_PAGE_NAME="CHD-Call Point Operation.Application.Agent Indent.Show";
	
	private ArrayList<CntCombo> typeOfIndentDesc;
	private ArrayList<CntCombo> isReliverDesc;
	private ArrayList<CntCombo> hookPointDesc;
	private ArrayList<CntCombo> dustAllowDesc;
	private ArrayList<CntCombo> craneAllowDesc;
	
	public CHLPAgentIndentAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	public String populateDropDown() 
	{	
		typeOfIndentDesc = new ArrayList<CntCombo>();
		isReliverDesc = new ArrayList<CntCombo>();
		hookPointDesc = new ArrayList<CntCombo>();
		dustAllowDesc = new ArrayList<CntCombo>();
		craneAllowDesc = new ArrayList<CntCombo>();
		
		typeOfIndentDesc.add(new CntCombo("N", "STEVEDORE")); 
		typeOfIndentDesc.add(new CntCombo("S", "SHORE"));
		
		isReliverDesc.add(new CntCombo("N", "NO")); 
		isReliverDesc.add(new CntCombo("Y", "YES"));
		
		hookPointDesc.add(new CntCombo("", "Select")); 
		hookPointDesc.add(new CntCombo("H", "Hook Point"));
		hookPointDesc.add(new CntCombo("C", "C&F")); 
		
				
		dustAllowDesc.add(new CntCombo("N", "NO"));
		dustAllowDesc.add(new CntCombo("Y", "YES"));		
		
		craneAllowDesc.add(new CntCombo("N", "NO")); 
		craneAllowDesc.add(new CntCombo("Y", "YES"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICHLPAgentIndentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPAgentIndentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHLPAgentIndentSBeanGeneric) obj;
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
String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddDetail")) 
		{
			return validateDetail(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditDetail")) 
		{
			return validateDetail(request, response, actn, "edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("processForIndentDetail")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		return null;
	}	
	
	private Object validateDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		
		if (actn != null)
		{
			detailBean = ((CHLPAgentIndentAction) actn).getDetailBean();
		}
		
//		if (detailBean.getGang_number()== null || detailBean.getGang_number().equals("") || detailBean.getGang_number().length() <= 0) 
//		{
//			addFieldError("bean.no_of_gang_demanded","Please Change Number of Gang Demanded Number and click Process");
//			found = true;
//			
//			if (found)
//			{	
//				try {
//					String gridIds[]={"INDENT_DETAIL_GRID"};
//					String ebeanClassName[]={CHLPAgentInfoDetailEBean.class.getName()};
//					
//					ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
//					
//					
//					
//				} catch (Exception e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//				
//				return (Object) new Object[] { pageName, getFieldErrors() };
//			} 
//			else
//			{
//				return null;
//			}
//		}
//		if(detailBean.getTc().length() > 0)
//		{
//			try {
//				int tcVal=Integer.parseInt(detailBean.getTc());
//				if(tcVal < 1 || tcVal < Integer.parseInt(detailBean.getTcMin()))
//				{
//					addFieldError("detailBean.tc","TC value should be greater than 1 and Minmimum requirment");
//					found = true;
//				}
//			} catch (NumberFormatException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//				addFieldError("detailBean.tc","TC value should be Numaric");
//				found = true;
//			}
//		}
		
//		if (detailBean.getMai()== null || detailBean.getMai().equals("") || detailBean.getMai().length() <= 0) 
//		{
//			addFieldError("detailBean.mai","MAI is required");
//			found = true;
//		}
//		if(detailBean.getMai().length() > 0)
//		{
//			try {
//				int maiVal=Integer.parseInt(detailBean.getMai());
//				if(maiVal < 1 || maiVal < Integer.parseInt(detailBean.getMaiMin()))
//				{
//					addFieldError("detailBean.mai","MAI value should be greater than 1 and Minimum Requirment");
//					found = true;
//				}
//			} catch (NumberFormatException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//				addFieldError("detailBean.mai","MAI value should be Numaric");
//				found = true;
//			}
//		}
		
//		if (detailBean.getWm()== null || detailBean.getWm().equals("") || detailBean.getWm().length() <= 0) 
//		{
//			addFieldError("detailBean.wm","WM is required");
//			found = true;
//		}
//		if(detailBean.getWm().length() > 0)
//		{
//			try {
//				int wmVal=Integer.parseInt(detailBean.getWm());
//				if(wmVal < 1 || wmVal < Integer.parseInt(detailBean.getWmMin()))
//				{
//					addFieldError("detailBean.wm","WM value should be greater than 1 and Minimum Requirment");
//					found = true;
//				}
//			} catch (NumberFormatException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//				addFieldError("detailBean.wm","WM value should be Numaric");
//				found = true;
//			}
//		}
		
//		if (detailBean.getSm()== null || detailBean.getSm().equals("") || detailBean.getSm().length() <= 0) 
//		{
//			addFieldError("detailBean.sm","SM is required");
//			found = true;
//		}
//		if(detailBean.getSm().length() > 0)
//		{
//			try {
//				int smVal=Integer.parseInt(detailBean.getSm());
//				if(smVal < 1 ||  smVal < Integer.parseInt(detailBean.getSmMin()))
//				{
//					addFieldError("detailBean.sm","SM value should be greater than 1 and Minimum Requirment");
//					found = true;
//				}
//			} catch (NumberFormatException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//				addFieldError("detailBean.sm","SM value should be Numaric");
//				found = true;
//			}
//		}
		
//		if (detailBean.getMaz()== null || detailBean.getMaz().equals("") || detailBean.getMaz().length() <= 0) 
//		{
//			addFieldError("detailBean.maz","MAZ is required");
//			found = true;
//		}
//		if(detailBean.getMaz().length() > 0)
//		{
//			try {
//				int mazVal=Integer.parseInt(detailBean.getMaz());
//				if(mazVal < 1 ||  mazVal < Integer.parseInt(detailBean.getMazMin()))
//				{
//					addFieldError("detailBean.maz","MAZ value should be greater than 1 and Minimum Requirment");
//					found = true;
//				}
//			} catch (NumberFormatException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//				addFieldError("detailBean.maz","MAZ value should be Numaric");
//				found = true;
//			}
//		}
		
		if (detailBean.getMode_of_operation_name()== null || detailBean.getMode_of_operation_name().equals("") || detailBean.getMode_of_operation_name().length() <= 0) 
		{
			addFieldError("detailBean.mode_of_operation_name","Mode of Operation is Required");
			found = true;
		}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if (found)
		{	
			try {
				String gridIds[]={"INDENT_DETAIL_GRID"};
				String ebeanClassName[]={CHLPAgentInfoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "1");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((CHLPAgentIndentAction) actn).getBean();
		}
		if (bean.getVcn() == null || bean.getVcn().equals("") || bean.getVcn().length() <= 0) 
		{
			addFieldError("bean.vcn","VCN is required");
			found = true;
		}
		if (bean.getManning_scale_id() == null || bean.getManning_scale_id().equals("") || bean.getManning_scale_id().length() <= 0) 
		{
			addFieldError("bean.manning_scale_id","Type of Cargo is required");
			found = true;
		}
		if (bean.getShift_asked_name() == null || bean.getShift_asked_name().equals("") || bean.getShift_asked_name().length() <= 0) 
		{
			addFieldError("bean.shift_asked_name","Shift Asked is required");
			found = true;
		}
		if (bean.getPosition_name() == null || bean.getPosition_name().equals("") || bean.getPosition_name().length() <= 0) 
		{
			addFieldError("bean.position_name","Position is required");
			found = true;
		}
		if (bean.getWorking_zone_name() == null || bean.getWorking_zone_name().equals("") || bean.getWorking_zone_name().length() <= 0) 
		{
			addFieldError("bean.working_zone_name","Working Zone is required");
			found = true;
		}
		if (bean.getStevedor_agent_name() == null || bean.getStevedor_agent_name().equals("") || bean.getStevedor_agent_name().length() <= 0) 
		{
			addFieldError("bean.stevedor_agent_name","Stevadore Agent is required");
			found = true;
		}
		if (bean.getCommodity_name() == null || bean.getCommodity_name().equals("") || bean.getCommodity_name().length() <= 0) 
		{
			addFieldError("bean.commodity_name","Commodity is required");
			found = true;
		}
		
		if (!bean.getExpected_date_of_work_ss().equals("") || !bean.getExpected_date_of_work_s().equals("")) 
		{
			Date expDate=ModelUtil.stringToDateYYYY(bean.getExpected_date_of_work_ss());
			Date newExpDate=bean.getExpected_date_of_work();
			int diff=newExpDate.compareTo(expDate);
			if(diff<0)
			{
				addFieldError("bean.expected_date_of_work_s","Expect Date of Work should be greater than Applied Date");
				found = true;
			}
		}
		
		
		if (bean.getNo_of_gang_demanded() == null || bean.getNo_of_gang_demanded().equals("") || bean.getNo_of_gang_demanded().trim().length() <= 0) 
		{
			addFieldError("bean.no_of_gang_demanded","Number of Gang Demanded is required");
			found = true;
		}
		else
		{
			try {
				int gangDemanded=Integer.parseInt(bean.getNo_of_gang_demanded());
				if(gangDemanded < 1)
				{
					addFieldError("bean.no_of_gang_demanded","Number of Gang Demanded should be greater than 1");
					found = true;
				}
			} catch (NumberFormatException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				addFieldError("bean.no_of_gang_demanded","Number of Gang Demanded should be Numaric");
				found = true;
			}
		}
		
		if (bean.getType_of_indent() == null || bean.getType_of_indent().equals("") || bean.getType_of_indent().trim().length() <= 0) 
		{
			addFieldError("bean.type_of_indent","Type of Indent is required");
			found = true;
		}
		else
		{
			if (bean.getType_of_indent().equalsIgnoreCase("S")) 
			{
				String hook=bean.getHook();
				
				if (hook.equals("")) {
					if (bean.getHook_point() == null ||  bean.getHook_point().equalsIgnoreCase("")) {
						addFieldError("bean.hook_point",
								"Please Select a Valid Type of Operation");
						found = true;
					}
				}
			}	
			
		}
		
		/********************* License/BG Date Validation : Soumita ******************************/
		//bean = ((ManEntryReqcacAction) actn).getBean();
		if (bean.getStevedor_agent() != null && bean.getStevedor_agent().length() > 0) {				
			String isPresent = objLocalRemote.isLicenseOrBGDateAvailable(bean.getStevedor_agent());
			if (isPresent != null || isPresent.length()>0 ) {
				if(!isPresent.equals("Y")){
					if(isPresent.equals("N")){
						addFieldError("bean.stevedor_agent_name",
							"Licence Date or BG Date or both are expired");
						found = true;
					}
					else{
						addFieldError("bean.stevedor_agent_name",isPresent);
						found = true;
					}
				}	
			}
		}
		/********************* License/BG Date Validation : Soumita ******************************/
		
//		else
//		{
//			try {
//				Integer.parseInt(bean.getNo_of_gang_demanded().trim());
//			} catch (NumberFormatException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//				addFieldError("bean.no_of_gang_demanded","Number of Gang Demanded is a Numaric Field");
//				found = true;
//			}
//		}
//		if (bean.getExpected_date_of_work_s() == null || bean.getExpected_date_of_work_s().equals("") || bean.getExpected_date_of_work_s().length() <= 0) 
//		{
//			addFieldError("bean.expected_date_of_work_s","Expected Date of work is required");
//			found = true;
//		}
		
//		String chkFldErrMsg=ValidateUtil.chkFld(bean.getExpected_date_of_work(), "Expected Date of work","MD$GCD",new Date(),"Current Date");
//		if (chkFldErrMsg != null) {
//			addFieldError("bean.expected_date_of_work_s",chkFldErrMsg);
//			found = true;
//		}
		
		// Detail Validation
		String vTask = (String) request.getParameter("task");
		if(vTask.equals("addSave")){
			@SuppressWarnings("rawtypes")
			ArrayList detailList =ControllerUtil.multiEntryCollectAll("INDENT_DETAIL_GRID",request);
			
			if(detailList.size() == 0)
			{
				try {
					ControllerUtil.setPageErrorMessage(request, "Please click the Process Button to Generate Indent Detail");
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				found = true;
				
			}
			
			for(int i=0;i<detailList.size();i++)
			{
				CHLPAgentInfoDetailEBean detail=(CHLPAgentInfoDetailEBean) detailList.get(i);
				if (detail.getMode_of_operation_name()== null || detail.getMode_of_operation_name().equals("") || detail.getMode_of_operation_name().length() <= 0) 
				{
					try {
						ControllerUtil.setPageErrorMessage(request, "Mode of Operation is required for all Gangs");
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					found = true;
					break;
				}
			}
		}
		
		// Detail Validation
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if (found)
		{	
			try {
				String gridIds[]={"INDENT_DETAIL_GRID"};
				String ebeanClassName[]={CHLPAgentInfoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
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
	* Method Name:			show
	* Date of Creation:		27-JUNE-2012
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
//			ControllerUtil.setShowPageGridData(request,null,ret,CHLPAgentIndentHeaderEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String indentCd= request.getParameter("indent_code_rs");
		String indentDate= request.getParameter("expected_date_of_work_s_rs");
		String shift= request.getParameter("shift_asked_rs");
		String vcn= request.getParameter("vcn_rs");
//		String agentNm= request.getParameter("sa_agent_name_rs");
		String stevedorAgentName=request.getParameter("stevedor_agent_name_rs");
		String typeOfIndentName=request.getParameter("typeOfIndentDesc_rs");
//		String gangDemanded=request.getParameter("no_of_gang_demanded_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				indentCd,indentDate,shift,vcn,stevedorAgentName,typeOfIndentName,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getAgent_cd(),
				sesInfo.getUserInfo().getSelectedZoneID(),
				sesInfo.getUserInfo().getExt_int_flag()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPAgentIndentHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		14-MAY-2012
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
		bean=new CHLPAgentIndentHeaderEBean();
		bean.setWorking_zone("ZONE/1");
		bean.setWorking_zone_name("ZONE A");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		14-MAY-2012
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
			bean = ((CHLPAgentIndentAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		if(bean.getType_of_indent().equalsIgnoreCase("N")){
		if(bean.getPosition_name().equalsIgnoreCase("CJ2")){
			bean.setIs_reliever("N");	
		}else{
			bean.setIs_reliever("Y");
		 }
			bean.setHook_point("");
		}else if(bean.getType_of_indent().equalsIgnoreCase("S")){
			bean.setIs_reliever("N");
		}
		String hook=bean.getHook();
		if(!hook.equals(""))
			bean.setHook_point(hook);
		
		@SuppressWarnings("rawtypes")
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("INDENT_DETAIL_GRID",request);// M.E. ************************
		bean.setIndentDetail(detailList);
		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,"Indent Added Successfully with Indent Code : " + ((Object[]) ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((CHLPAgentIndentAction) actn).setBean(null);
		return show(request,response,actn);
		//return "add"; // Forward name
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
		
//		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		if(pkValArry.length>0){
//		int i = 0;
//		while (stPkValues.hasMoreTokens())
//			pkValArry[i++] = stPkValues.nextToken();
//		}
		CHLPAgentIndentHeaderEBean ret = (CHLPAgentIndentHeaderEBean) objLocalRemote.getByPK(strPK);
		
		
		if (actn != null){
			
			String bargeVessel=ret.getBarge_vessel_flg();
			/* Achintya Start - 20062013
			 * Type of change: Block the following code and rewrite the code as per requirement. 
			 * Reason for change: Null Handled */
			
//			if(bargeVessel.equalsIgnoreCase("Y"))
//				ret.setBarge_vessel_flg("true");
//			else
//				ret.setBarge_vessel_flg("false");
			
			if(bargeVessel == null || bargeVessel.length() < 0) ret.setBarge_vessel_flg("false");else{ if(bargeVessel.equalsIgnoreCase("Y"))	ret.setBarge_vessel_flg("true");else ret.setBarge_vessel_flg("false");}
			/* Achintya End - 20062013 */
			((CHLPAgentIndentAction) actn).setBean(ret);
		}
		ControllerUtil.multiEntryClean(request);
		
		// Indent Detail Tab
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getIndentDetail().toArray(), CHLPAgentInfoDetailEBean.class.getName());
		ret.setIndentDetail(null);

		
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "INDENT_DETAIL_GRID",detailList,CHLPAgentInfoDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("INDENT_DETAIL_GRID", request, detailList,actn);
		
	
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		ControllerUtil.enableViewMode(request);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("INDENT_DETAIL_GRID",request);
		
		if (actn != null) {
			bean = ((CHLPAgentIndentAction) actn).getBean();
		}
		
		String pk = bean.getIndent_code();
//		StringTokenizer stPkValues = new StringTokenizer(pk, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		if(pkValArry.length>0){
//		int i = 0;
//		while (stPkValues.hasMoreTokens())
//			pkValArry[i++] = stPkValues.nextToken();
//		}
		
		CHLPAgentIndentHeaderEBean oldBean = (CHLPAgentIndentHeaderEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		bean.setIndentDetail(detailList);
		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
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
		
		Object ret = objLocalRemote.delete(strPKs);
		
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
			al.add("Cannot Deleted Record");
			//al.add(((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		return show(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String processForIndentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((CHLPAgentIndentAction) actn).getBean();
		}
		Object ret = objLocalRemote.processForIndentDetail(bean);
		@SuppressWarnings("unchecked")
		ArrayList<Object> detailList=(ArrayList<Object>) ret;
		
		((CHLPAgentIndentAction) actn).setDetailBean(null);
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "INDENT_DETAIL_GRID",detailList,CHLPAgentInfoDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("INDENT_DETAIL_GRID", request, detailList,actn);
		
		ControllerUtil.setActiveTag(request, "1");
		return "add";
	}
	
	/************************************************
	 * Detail Start
	 ************************************************/
	private CHLPAgentInfoDetailEBean detailBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		detailBean = ((CHLPAgentIndentAction) actn).getDetailBean();
		
//		try {
//			String obs=detailBean.getObs()!= null ? detailBean.getObs() : "0";
//			String obsReadOnly=detailBean.getObsReadOnly();
//			String obsDisplay=obs+"-"+obsReadOnly;
//			detailBean.setObsDisplay(obsDisplay);
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		try {
			String tcMax=detailBean.getTc() != null ? detailBean.getTc() : "0";
			String tcMin=detailBean.getTcMin();
			String tcDisplay=tcMin+"-"+tcMax;
			detailBean.setTcDisplay(tcDisplay);
			detailBean.setTcMax(tcMax);
			detailBean.setTc(tcMax);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			String maiMax=detailBean.getMai() != null ? detailBean.getMai() : "0";
			String maiMin=detailBean.getMaiMin();
			String maiDisplay=maiMin+"-"+maiMax;
			detailBean.setMaiDisplay(maiDisplay);
//			detailBean.setMaiMax(maiMax);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		try {
			String wmMax = detailBean.getWm()!= null ? detailBean.getWm() : "0";
			String wmMin=detailBean.getWmMin();
			String wmDisplay=wmMin+"-"+wmMax;
			detailBean.setWmDisplay(wmDisplay);
			detailBean.setWmMax(wmMax);
			detailBean.setWm(wmMax);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			String smMax=detailBean.getSm() != null ? detailBean.getSm() : "0";
			String smMin=detailBean.getSmMin();
			String smDisplay=smMin+"-"+smMax;
			detailBean.setSmDisplay(smDisplay);
			detailBean.setSmMax(smMax);
			detailBean.setSm(smMax);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			String mazMax=detailBean.getMaz() != null ? detailBean.getMaz() : "0";
			String mazMin=detailBean.getMazMin();
			String mazDisplay=mazMin+"-"+mazMax;
			detailBean.setMazDisplay(mazDisplay);
			detailBean.setMazMax(mazMax);
			detailBean.setMaz(mazMax);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		String otherGrid[]=null;
		String otherEbean[]=null;
		
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"INDENT_DETAIL_GRID",request,
				CHLPAgentInfoDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((CHLPAgentIndentAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForDetail(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((CHLPAgentIndentAction)actn).getDetailBean(), "INDENT_DETAIL_GRID", "bean", "detailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGridIds[]=null;
		String otherEbeanClassName[]=null;
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CHLPAgentInfoDetailEBean.class, "INDENT_DETAIL_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteDetail(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) 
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
		
		String gridIds[]={"INDENT_DETAIL_GRID"};
		String ebeanClassName[]={CHLPAgentInfoDetailEBean.class.getName()};
		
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
	
	/************************************************
	 * Detail End
	 ************************************************/
	
	/*********************************************************************
	*
	* Method Name:			lookUpShiftAsked
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpShiftAsked(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateShiftAskedLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPShiftAskedVWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVcn(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateVCNLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, EquipmentVcnIndentVWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		StringTokenizer stPkValues = new StringTokenizer(params, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		ArrayList<Hashtable<String, String>> ret =  null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();		
		ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCargoManningScaleLookup(pkValArry);
		}
		
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCargoManningScaleLookup(pkValArry);
		if (ret != null)
		try {
//			ControllerUtil.setLookupResult(request, response, ret, CHLPCargoManningScaleHeaderEBean.class.getName());
			ControllerUtil.setLookupResult(request, response, ret, CHLPCargoWiseManScaleViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpWorkingZone
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpWorkingZone(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateWorkingZoneLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ZoneEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateAgentLookup(params);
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
	* Method Name:			lookUpWorkingZone
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpBerth(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateBerthLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, LocationPositionEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpModeOfOperation
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpModeOfOperation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateModOfOperationLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPModeOfOperationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpSpecialOperation
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpSpecialOperation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateSpecialLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPSpecialOperationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCommodity
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCommodity(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCommodityLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPCommodityDatumEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVCNForIndent
	* Date of Creation:		19-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVCNForIndent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVCNForIndent(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AdvanceLevyChargeVCNForIndentViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			checkLevy
	* Date of Creation:		07-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String checkLevy(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		bean=((CHLPAgentIndentAction) actn).getBean();
		String vcn=bean.getVcn();
		String stevadore=bean.getStevedor_agent();
		String shippingAgent=bean.getSa_agent();
		String ret = (String) objLocalRemote.checkLevy(new String[]{vcn,stevadore,shippingAgent});
		if(ret.equals(""))
		{
			ControllerUtil.setPageErrorMessage(request, "Levy is not Available. So you can not procced.");
			((CHLPAgentIndentAction) actn).setBean(null);
		}
		return "add"; // Forward name
	}
	public ArrayList<CntCombo> getTypeOfIndentDesc() {
		return typeOfIndentDesc;
	}

	public void setTypeOfIndentDesc(ArrayList<CntCombo> typeOfIndentDesc) {
		this.typeOfIndentDesc = typeOfIndentDesc;
	}

	public CHLPAgentIndentHeaderEBean getBean() {
		return bean;
	}

	public void setBean(CHLPAgentIndentHeaderEBean bean) {
		this.bean = bean;
	}

	public CHLPAgentInfoDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(CHLPAgentInfoDetailEBean detailBean) {
		this.detailBean = detailBean;
	}

	public ArrayList<CntCombo> getIsReliverDesc() {
		return isReliverDesc;
	}

	public void setIsReliverDesc(ArrayList<CntCombo> isReliverDesc) {
		this.isReliverDesc = isReliverDesc;
	}

	public ArrayList<CntCombo> getHookPointDesc() {
		return hookPointDesc;
	}

	public void setHookPointDesc(ArrayList<CntCombo> hookPointDesc) {
		this.hookPointDesc = hookPointDesc;
	}

	public ArrayList<CntCombo> getDustAllowDesc() {
		return dustAllowDesc;
	}

	public void setDustAllowDesc(ArrayList<CntCombo> dustAllowDesc) {
		this.dustAllowDesc = dustAllowDesc;
	}

	public ArrayList<CntCombo> getCraneAllowDesc() {
		return craneAllowDesc;
	}

	public void setCraneAllowDesc(ArrayList<CntCombo> craneAllowDesc) {
		this.craneAllowDesc = craneAllowDesc;
	}

}
