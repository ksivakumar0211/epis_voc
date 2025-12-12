package controller.chlp.transaction.berthWiseGangAllotment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.chlp.application.agentIndent.CHLPAgentInfoDetailEBean;
import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.designation.CHLPDesignationVWEBean;
import model.chlp.master.employee.CHLPEmployeeEBean;
import model.chlp.master.shift.CHLPShiftEBean;
import model.chlp.transaction.berthWiseGangAllotment.BerthWiseGangAllotmentHeaderEBean;
import model.chlp.transaction.berthWiseGangAllotment.BerthWiseGangAllotmetRoleEBean;
import model.chlp.transaction.berthWiseGangAllotment.BerthWiseGangRelRoleEBean;
import model.chlp.transaction.berthWiseGangAllotment.GangEmployeeRankComparator;
import model.chlp.transaction.berthWiseGangAllotment.IBerthWiseGangAllotmentSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.CHLPNonAllocatedEmployeeViewEBean;
import model.view.CHLPNonAllocatedReliverStageViewEBean;
import model.view.CHLPNonAllocatedReliverViewEBean;
import model.view.CHLPNotAssignedGangViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class BerthWiseGangAllotmentAction extends CommonActionHandler 
{
	private static final long serialVersionUID = 1L;
	IBerthWiseGangAllotmentSBeanGeneric objLocalRemote = null;
	private BerthWiseGangAllotmentHeaderEBean bean;
	
	private static final String  ADD_PAGE_NAME="CHD-Call Point Operation.Transaction.Berth Wise Gang Allotment.Add";
	private static final String EDIT_PAGE_NAME="CHD-Call Point Operation.Transaction.Berth Wise Gang Allotment.Edit";
	private static final String SHOW_PAGE_NAME="CHD-Call Point Operation.Transaction.Berth Wise Gang Allotment.Show";
	private static final String MANUAL_ADD_PAGE_NAME="CHD-Call Point Operation.Transaction.Manual Gang Add.Add";
	private static final String MANUAL_REL_ADD_PAGE_NAME="CHD-Call Point Operation.Transaction.Manual Reliver Add.Add";
	private static final String NON_ALLOCATED_EMPLOYEE_PAGE_NAME="CHD-Call Point Operation.Transaction.Non Allocated Employee List.Show";
	private static final String ALLOCATED_GANG_MEMBERS_PAGE_NAME="CHD-Call Point Operation.Transaction.Allocated Gang Members List.Show";
	
	private ArrayList<CntCombo> dustAllowDesc;
	private ArrayList<CntCombo> craneAllowDesc;
	private ArrayList<CntCombo> activeFlagDesc;
	private ArrayList<CntCombo> isReliverDesc;
	
	public BerthWiseGangAllotmentAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	public String populateDropDown() 
	{	
		dustAllowDesc = new ArrayList<CntCombo>();
		craneAllowDesc = new ArrayList<CntCombo>();
		activeFlagDesc = new ArrayList<CntCombo>();
		isReliverDesc = new ArrayList<CntCombo>();
		
		dustAllowDesc.add(new CntCombo("N", "No")); 
		dustAllowDesc.add(new CntCombo("Y", "Yes"));
		
		craneAllowDesc.add(new CntCombo("N", "No")); 
		craneAllowDesc.add(new CntCombo("Y", "Yes"));
		
		activeFlagDesc.add(new CntCombo("Y", "Yes"));
		activeFlagDesc.add(new CntCombo("N", "No")); 
				
		isReliverDesc.add(new CntCombo("N", "No")); 
		isReliverDesc.add(new CntCombo("Y", "Yes"));
		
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
	
	private IBerthWiseGangAllotmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BerthWiseGangAllotmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBerthWiseGangAllotmentSBeanGeneric) obj;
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
			return validateAddSave(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("manualAddSave")) 
		{
			return validateAddEdit(request, response, actn, "manualAdd");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddGangAllotment")) 
		{
			return validateGang(request, response, actn, "manualAdd");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditGangAllotment")) 
		{
			return validateGang(request, response, actn, "edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddReliverAllotment")) 
		{
			return validateRel(request, response, actn, "manualRelAdd");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("manualRelAddSave")) 
		{
			return validateRelSave(request, response, actn, "manualRelAdd");
		}
		return null;
	}	
	
	private Object validateAddSave(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		if (actn != null)
		{
			bean = ((BerthWiseGangAllotmentAction) actn).getBean();
		}
		if (bean.getShift_name() == null || bean.getShift_name().equals("") || bean.getShift_name().length() <= 0) 
		{
			addFieldError("bean.shift_name","Shift Name is required");
			found = true;
		}
		
		Date runDate=null;
		@SuppressWarnings("unused")
		boolean ls=false;
		if (bean.getRun_date_s() == null || bean.getRun_date_s().equals("") || bean.getRun_date_s().length() <= 0) 
		{
			addFieldError("bean.run_date_s","Date of Allotment Date is required");
			found = true;
			
		}
		else
		{
			runDate=bean.getRun_date();
			boolean pastCheck=runDate.after(new Date());
			if(pastCheck)
			{
				addFieldError("bean.run_date_s","Date of Allotment should be less than System Date");
				found = true;
			}
		
		}
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		if (found)
		{	
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	private Object validateRelSave(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		ArrayList relRoleList =ControllerUtil.multiEntryCollectAll("REL_ALLOTMENT_GRID",request);
		
		if(relRoleList.size()==0)
		{
			try {
				ControllerUtil.setPageErrorMessage(request, "Atleast One Reliver Detail Must be Added");
				found=true;
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		ControllerUtil.setPageName(request, MANUAL_REL_ADD_PAGE_NAME);
		if (found)
		{	
			try {
				String gridIds[]={"REL_ALLOTMENT_GRID"};
				String ebeanClassName[]={BerthWiseGangAllotmetRoleEBean.class.getName()};
				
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

	private Object validateRel(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		if (actn != null)
		{
			gangBean = ((BerthWiseGangAllotmentAction) actn).getGangBean();
		}
		if (gangBean.getVcn() == null || gangBean.getVcn().equals("") || gangBean.getVcn().length() <= 0) 
		{
			addFieldError("gangBean.vcn","VCN is required");
			found = true;
		}
		if (gangBean.getEmployee_roll() == null || gangBean.getEmployee_roll().equals("") || gangBean.getEmployee_roll().length() <= 0) 
		{
			addFieldError("gangBean.employee_roll","Employee Roll is required");
			found = true;
		}
		if (gangBean.getDesig_id_actual_name() == null || gangBean.getDesig_id_actual_name().equals("") || gangBean.getDesig_id_actual_name().length() <= 0) 
		{
			addFieldError("gangBean.desig_id_actual_name","Actual Designation is required");
			found = true;
		}
		if (gangBean.getDesig_id_in_operation_name() == null || gangBean.getDesig_id_in_operation_name().equals("") || gangBean.getDesig_id_in_operation_name().length() <= 0) 
		{
			addFieldError("gangBean.desig_id_in_operation_name","Designation in Operation is required");
			found = true;
		}
		
		ControllerUtil.setPageName(request, MANUAL_REL_ADD_PAGE_NAME);
		if (found)
		{	
			try {
				String gridIds[]={"REL_ALLOTMENT_GRID"};
				String ebeanClassName[]={BerthWiseGangAllotmetRoleEBean.class.getName()};
				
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

	private Object validateGang(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		if (actn != null)
		{
			gangBean = ((BerthWiseGangAllotmentAction) actn).getGangBean();
		}
		
		if (gangBean.getEmployee_roll() == null || gangBean.getEmployee_roll().equals("") || gangBean.getEmployee_roll().length() <= 0) 
		{
			addFieldError("gangBean.employee_roll","Employee Roll is required");
			found = true;
		}
		if (gangBean.getDesig_id_actual_name() == null || gangBean.getDesig_id_actual_name().equals("") || gangBean.getDesig_id_actual_name().length() <= 0) 
		{
			addFieldError("gangBean.desig_id_actual_name","Actual Designation is required");
			found = true;
		}
		if (gangBean.getDesig_id_in_operation_name() == null || gangBean.getDesig_id_in_operation_name().equals("") || gangBean.getDesig_id_in_operation_name().length() <= 0) 
		{
			addFieldError("gangBean.desig_id_in_operation_name","Designation in Operation is required");
			found = true;
		}
		ControllerUtil.setPageName(request, MANUAL_ADD_PAGE_NAME);
		ControllerUtil.setActiveTag(request, "1");
		if (found)
		{	
			try {
				String gridIds[]={"GANG_ALLOTMENT_GRID"};
				String ebeanClassName[]={BerthWiseGangAllotmetRoleEBean.class.getName()};
				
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

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		if (actn != null)
		{
			bean = ((BerthWiseGangAllotmentAction) actn).getBean();
		}
		
		if (bean.getIndent_code() == null || bean.getIndent_code().equals("") || bean.getIndent_code().length() <= 0) 
		{
			addFieldError("bean.indent_code","Indent Code is required");
			found = true;
		}
		
		if(pageName.equals("edit"))
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if(pageName.equals("manualAdd"))
			ControllerUtil.setPageName(request, MANUAL_ADD_PAGE_NAME);
		
		if (found)
		{	
			try {
				String gridIds[]={"GANG_ALLOTMENT_GRID"};
				String ebeanClassName[]={BerthWiseGangAllotmetRoleEBean.class.getName()};
				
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
	* Method Name:			nonAllocatedEmployee
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String nonAllocatedEmployee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, NON_ALLOCATED_EMPLOYEE_PAGE_NAME);
		return "nonAllocatedEmployee";
	}
	
	/*********************************************************************
	*
	* Method Name:			allocatedGangMembers
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String allocatedGangMembers(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, ALLOCATED_GANG_MEMBERS_PAGE_NAME);
		return "allocatedGangMembers";
	}

	/*********************************************************************
	*
	* Method Name:			showNonAllocatedEmployeeList
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String showNonAllocatedEmployeeList(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String employee_roll=request.getParameter("roll_no_rs"); 
		String priority_srl=request.getParameter("priority_srl_rs"); 
		String designation_name=request.getParameter("designation_name_rs"); 
		
		Object[] ob={employee_roll,priority_srl,designation_name};
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showNonAllocatedEmployeeList(ob);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPNonAllocatedEmployeeViewEBean.class.getName());
		ControllerUtil.setPageName(request, NON_ALLOCATED_EMPLOYEE_PAGE_NAME);
		return "nonAllocatedEmployee";
	}
	
	/*********************************************************************
	*
	* Method Name:			showBerthWiseGangAllotmentList
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String showBerthWiseGangAllotmentList(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String employee_roll=request.getParameter("roll_no_rs"); 
		String designation_name=request.getParameter("desig_id_actual_name_rs"); 
		
		Object[] ob={employee_roll,designation_name};
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showBerthWiseGangAllotmentList(ob);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,BerthWiseGangAllotmetRoleEBean.class.getName());
		ControllerUtil.setPageName(request, ALLOCATED_GANG_MEMBERS_PAGE_NAME);
		return "allocatedGangMembers";
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		14-MAY-2012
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
//			ControllerUtil.setShowPageGridData(request,null,ret,BerthWiseGangAllotmentHeaderEBean.class.getName());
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
		
		String gangNumber= request.getParameter("gang_number_rs");
		String indentCd= request.getParameter("indent_code_rs");
		String typeOfIndent= request.getParameter("type_of_indent_rs");
		String modeOfOp= request.getParameter("mode_of_operation_name_rs");
		String berthNm= request.getParameter("berth_name_rs");
		String dtOfAllot= request.getParameter("date_of_allotment_s_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				gangNumber,
				indentCd,
				typeOfIndent,
				modeOfOp,
				berthNm,
				dtOfAllot,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getAgent_cd(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,BerthWiseGangAllotmentHeaderEBean.class.getName());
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
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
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
	
	public String manualAdd(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, MANUAL_ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "manualAdd"); // M.E. ************************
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
	
	public String manualReliverAdd(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, MANUAL_REL_ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "manualRelAdd"); // M.E. ************************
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

	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		if (actn != null) {
			bean = ((BerthWiseGangAllotmentAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
				
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((BerthWiseGangAllotmentAction) actn).setBean(null);
		return show(request,response,actn);
		//return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			manualAddSave
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String manualAddSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		ArrayList gangRoleList =ControllerUtil.multiEntryCollectAll("GANG_ALLOTMENT_GRID",request);
		//ArrayList relRoleList =ControllerUtil.multiEntryCollectAll("REL_ALLOTMENT_GRID",request);
		
		if (actn != null) {
			bean = ((BerthWiseGangAllotmentAction) actn).getBean();
		}
		
		String pk = bean.getBerth_gang_allot_id();
		StringTokenizer stPkValues = new StringTokenizer(pk, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		
		
		
		ControllerUtil.setAuditInfo(request, bean);
		
		bean.setGangRole(gangRoleList);
//		bean.setRelRole(relRoleList);
		
		Object ret = objLocalRemote.manualAdd(bean);
		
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
	* Method Name:			manualRelAddSave
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	@SuppressWarnings({ "rawtypes" })
	public String manualRelAddSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		ArrayList relRoleList =ControllerUtil.multiEntryCollectAll("REL_ALLOTMENT_GRID",request);
		
		if (actn != null) {
			bean = ((BerthWiseGangAllotmentAction) actn).getBean();
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		//bean.setGangRole(relRoleList);
		Object ret = objLocalRemote.manualRelAdd(relRoleList);
		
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
		
		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		BerthWiseGangAllotmentHeaderEBean ret = (BerthWiseGangAllotmentHeaderEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
			((BerthWiseGangAllotmentAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Gang Allocation Tab
		ArrayList gangAllotmentList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getGangRole().toArray(), BerthWiseGangAllotmetRoleEBean.class.getName());
		ret.setGangRole(null);
		GangEmployeeRankComparator comparator = new GangEmployeeRankComparator();
		Collections.sort(gangAllotmentList, comparator);
		// Rel Tab
//		ArrayList relList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getRelRole().toArray(), BerthWiseGangRelRoleEBean.class.getName());
//		ret.setRelRole(null);

		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "GANG_ALLOTMENT_GRID",gangAllotmentList,BerthWiseGangAllotmetRoleEBean.class.getName());
//			ControllerUtil.setShowPageGridData(request, "GANG_REL_GRID",relList,BerthWiseGangRelRoleEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("GANG_ALLOTMENT_GRID", request, gangAllotmentList,actn);
//		ControllerUtil.multiEntryArrangeAll("GANG_REL_GRID", request, relList,actn);
		
		
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		// The view mode variable is set in order to get the status in Correspinding DOD Action
		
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
		ArrayList gangRoleList =ControllerUtil.multiEntryCollectAll("GANG_ALLOTMENT_GRID",request);
		//ArrayList relRoleList =ControllerUtil.multiEntryCollectAll("REL_ALLOTMENT_GRID",request);
		
		if (actn != null) {
			bean = ((BerthWiseGangAllotmentAction) actn).getBean();
		}
		
		String pk = bean.getBerth_gang_allot_id();
		StringTokenizer stPkValues = new StringTokenizer(pk, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		
		BerthWiseGangAllotmentHeaderEBean oldBean = (BerthWiseGangAllotmentHeaderEBean) objLocalRemote.getByPK(pkValArry);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		bean.setIs_dust_allow(bean.getIs_dust_allow());
		bean.setIs_crane_allow(bean.getIs_crane_allow());
		
		bean.setGangRole(gangRoleList);
//		bean.setRelRole(relRoleList);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
	}
	
	/***************************
	 * Gang Allotment : Start
	 ******************************/
	
	private BerthWiseGangAllotmetRoleEBean gangBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForGangAllotment
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForGangAllotment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		gangBean = ((BerthWiseGangAllotmentAction) actn).getGangBean();
		
		String otherGrid[]={"GANG_REL_GRID"};
		String otherEbean[]={BerthWiseGangRelRoleEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,gangBean,"GANG_ALLOTMENT_GRID",request,
				BerthWiseGangAllotmetRoleEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((BerthWiseGangAllotmentAction) actn).setGangBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddGangAllotment
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddGangAllotment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"manualAdd");
		ControllerUtil.setPageName(request, MANUAL_ADD_PAGE_NAME);
		String ret = okClickForGangAllotment(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditGangAllotment
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditGangAllotment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForGangAllotment(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickGangAllotment
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickGangAllotment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((BerthWiseGangAllotmentAction)actn).getGangBean(), "GANG_ALLOTMENT_GRID", "bean", "gangBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGrid[]={"GANG_REL_GRID"};
		String otherEbean[]={BerthWiseGangRelRoleEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		if(ControllerUtil.multiEntryGetForward(request).equals("manualAdd"))
		{
			ControllerUtil.setPageName(request, MANUAL_ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteGangAllotment
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteGangAllotment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, BerthWiseGangAllotmetRoleEBean.class, "GANG_ALLOTMENT_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>1){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteGangAllotment(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		
		String gridIds[]={"GANG_ALLOTMENT_GRID","GANG_REL_GRID"};
		String ebeanClassName[]={BerthWiseGangAllotmetRoleEBean.class.getName(),
				BerthWiseGangRelRoleEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("manualAdd"))
		{
			ControllerUtil.setPageName(request, MANUAL_ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		return ControllerUtil.multiEntryGetForward(request);

	}
	
	/***************************
	 * Gang Allotment : End
	 ******************************/
	
	/******************************
	 * Gang Rel Role : Start
	 ********************************/
	private BerthWiseGangRelRoleEBean relBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForRel
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForRel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		relBean = ((BerthWiseGangAllotmentAction) actn).getRelBean();
		
		String otherGrid[]={"GANG_ALLOTMENT_GRID"};
		String otherEbean[]={BerthWiseGangAllotmetRoleEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,relBean,"GANG_REL_GRID",request,
				BerthWiseGangRelRoleEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((BerthWiseGangAllotmentAction) actn).setRelBean(null);
		ControllerUtil.setActiveTag(request, "2");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddRel
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddRel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForRel(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditRel
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditRel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForRel(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickRel
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickRel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((BerthWiseGangAllotmentAction)actn).getRelBean(), "GANG_REL_GRID", "bean", "relBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGrid[]={"GANG_ALLOTMENT_GRID"};
		String otherEbean[]={BerthWiseGangAllotmetRoleEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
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
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteRel
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteRel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, BerthWiseGangRelRoleEBean.class, "GANG_REL_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteRel(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"GANG_ALLOTMENT_GRID","GANG_REL_GRID"};
		String ebeanClassName[]={BerthWiseGangAllotmetRoleEBean.class.getName(),
				BerthWiseGangRelRoleEBean.class.getName()};
		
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
	
	/******************************
	 * Gang Rel Role : End
	 ********************************/
	
	/********************************
	 * Manual Reliver : Start
	 ********************************/
	
	/*********************************************************************
	*
	* Method Name:			okClickForReliverAllotment
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForReliverAllotment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		gangBean = ((BerthWiseGangAllotmentAction) actn).getGangBean();
		
		String otherGrid[]=null;
		String otherEbean[]=null;
		
		ControllerUtil.multiEntryAddEdit(actn,gangBean,"REL_ALLOTMENT_GRID",request,
				BerthWiseGangAllotmetRoleEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((BerthWiseGangAllotmentAction) actn).setGangBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddReliverAllotment
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddReliverAllotment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"manualRelAdd");
		ControllerUtil.setPageName(request, MANUAL_REL_ADD_PAGE_NAME);
		String ret = okClickForReliverAllotment(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditReliverAllotment
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditReliverAllotment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForReliverAllotment(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickReliverAllotment
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickReliverAllotment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((BerthWiseGangAllotmentAction)actn).getGangBean(), "REL_ALLOTMENT_GRID", "bean", "gangBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGrid[]={"GANG_REL_GRID"};
		String otherEbean[]={BerthWiseGangRelRoleEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		if(ControllerUtil.multiEntryGetForward(request).equals("manualAdd"))
		{
			ControllerUtil.setPageName(request, MANUAL_REL_ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteReliverAllotment
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteReliverAllotment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, BerthWiseGangAllotmetRoleEBean.class, "REL_ALLOTMENT_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>1){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteGangAllotment(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		
		String gridIds[]={"GANG_ALLOTMENT_GRID","GANG_REL_GRID"};
		String ebeanClassName[]={BerthWiseGangAllotmetRoleEBean.class.getName(),
				BerthWiseGangRelRoleEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("manualAdd"))
		{
			ControllerUtil.setPageName(request, MANUAL_ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		return ControllerUtil.multiEntryGetForward(request);

	}
	
	/*********************************
	 * Manual Reliver : End
	 *********************************/
	
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpShift
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpShift(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpShift(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPShiftEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpDesignation
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpDesignation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpDesignation(params);
		if (ret != null)
		try {
//			ControllerUtil.setLookupResult(request, response, ret, CHLPDesignationEBean.class.getName());
			ControllerUtil.setLookupResult(request, response, ret, CHLPDesignationVWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpEmployee
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpEmployee(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpEmployee(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPEmployeeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookUpAgentIndentDetail
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpAgentIndentDetail(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		//params="IND/000003,2";
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgentIndentDetail(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPAgentInfoDetailEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	
	/*********************************************************************
	*
	* Method Name:			lookUpIndentCode
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpIndentCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpIndentCode(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPNotAssignedGangViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpIndentCode
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpEmployeeRollActualDesignation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params="";//request.getParameter("paramLists");
		ArrayList gangRoleList =ControllerUtil.multiEntryCollectAll("GANG_ALLOTMENT_GRID",request);
		for(int i=0;i<gangRoleList.size();i++)
		{
			BerthWiseGangAllotmetRoleEBean detail=(BerthWiseGangAllotmetRoleEBean) gangRoleList.get(i);
			if(params.equals(""))
				params="'"+detail.getEmployee_roll()+"'";
			else
				params=params+",'"+detail.getEmployee_roll()+"'";
		}
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpEmployeeRollActualDesignation(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPNonAllocatedEmployeeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcnForReliver
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVcnForReliver(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVcnForReliver(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPNonAllocatedReliverViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcnForReliverSt
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVcnForReliverSt(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVcnForReliverSt(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPNonAllocatedReliverStageViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	
	
	
	public BerthWiseGangAllotmentHeaderEBean getBean() {
		return bean;
	}

	public void setBean(BerthWiseGangAllotmentHeaderEBean bean) {
		this.bean = bean;
	}

	public BerthWiseGangAllotmetRoleEBean getGangBean() {
		return gangBean;
	}

	public void setGangBean(BerthWiseGangAllotmetRoleEBean gangBean) {
		this.gangBean = gangBean;
	}

	public BerthWiseGangRelRoleEBean getRelBean() {
		return relBean;
	}

	public void setRelBean(BerthWiseGangRelRoleEBean relBean) {
		this.relBean = relBean;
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

	public ArrayList<CntCombo> getActiveFlagDesc() {
		return activeFlagDesc;
	}

	public void setActiveFlagDesc(ArrayList<CntCombo> activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}

	public ArrayList<CntCombo> getIsReliverDesc() {
		return isReliverDesc;
	}

	public void setIsReliverDesc(ArrayList<CntCombo> isReliverDesc) {
		this.isReliverDesc = isReliverDesc;
	}
	

}
