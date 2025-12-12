package controller.portOperation.master.pcsCargoTransportType;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.pcsCargoTransportType.IPCSCargoTransportTypeSBeanGeneric;
import model.portOperation.master.pcsCargoTransportType.PCSCargoTransportTypeEBean;
import model.util.SessionInfo;



import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PCSCargoTransportTypeAction  extends CommonActionHandler{

	IPCSCargoTransportTypeSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;
	private PCSCargoTransportTypeEBean bean;
	private boolean flag = false;
	
	

	public PCSCargoTransportTypeAction() {
		super();
		System.out.println("PCSCargoTransportTypeAction");
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		System.out.println("populateDropDown");
		delFlagDesc = new ArrayList<CntCombo>();
		
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No")); 
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.master.pcsCargoTransportType.IPCSCargoTransportTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPCSCargoTransportTypeSBeanGeneric getSBean() {
		System.out.println("IPCSCargoTransportTypeSBeanGeneric");
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PCSCargoTransportTypeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPCSCargoTransportTypeSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		System.out.println("add");
		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Port Operation.Master.PCS Cargo Transportation Type.Add");		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		System.out.println("showForAdd");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { //sesInfo.getUserInfo().getUser_id(),
				/* Hard Code Start */
				"A0001",
				/* Hard Code Start */
				
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,PCSCargoTransportTypeEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		System.out.println("addSave");
		if (actn != null) {
			bean = ((PCSCargoTransportTypeAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();

		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());
		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Cargo Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((PCSCargoTransportTypeAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Port Operation.Master.PCS Cargo Transportation Type.Add");
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		System.out.println("show");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
//
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PCSCargoTransportTypeEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Master.PCS Cargo Transportation Type.Show");
		return "show"; // Forward name

	}
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		System.out.println("execute");
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		System.out.println("formValidate");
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
			this.setFlag(true);
			return validateAddEdit(request, response, actn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Cargo.  
	*
	********************************************************************/
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		System.out.println("validateAddEdit");
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((PCSCargoTransportTypeAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'PCS Cargo Transportation Type' Field validation Starts */
			if(this.flag == false){ // Validation Happens only during AddSave
				
				if (bean.getCargo_trans_type_id() == null || bean.getCargo_trans_type_id().length() <= 0) {
					addFieldError("bean.cargo_trans_type_id","PCS Cargo Transportation Type is required.");
					found = true;
				}else{				
					Boolean dupPKYes = objLocalRemote.duplicatePK(bean);
					if (dupPKYes){					
						addFieldError("bean.cargo_trans_type_id","PCS Cargo Transportation Type already exists.");
						found = true;
					}
				}
				
			}
			/* 'PCS Cargo Transportation Type' Field validation Ends */
			
			/* 'PCS Cargo Transportation Type Description' Field validation Starts */
			if (bean.getCargo_trans_type_desc() == null || bean.getCargo_trans_type_desc().length() <= 0) {
				addFieldError("bean.cargo_trans_type_desc","PCS Cargo Transportation Type Description is required.");
				found = true;
			}
			/* 'PCS Cargo Transportation Type Description' Field validation Ends */
			
			/* 'Priority Sequence' Field validation Ends */
			if(!bean.getCmb_srl_no().equals("")){
				if(bean.getCmb_srl_no() != null || bean.getCmb_srl_no().length() != 0){
					try
					{
						Integer srlNo = Integer.parseInt(bean.getCmb_srl_no().toString());
						if(srlNo < 0)
						{
							addFieldError("bean.cmb_srl_no", "Please Enter a positive Priority Sequence number");
							found = true;
						}
					}
					catch(Exception ex)
					{
						addFieldError("bean.cmb_srl_no", "Priority Sequence is a Numeric Field");
						found = true;
					}
				}
			}
			/* 'Priority Sequence' Field validation Ends */
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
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
	* Method Name:			edit
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		System.out.println("edit");
		String strPK = (String) request.getParameter("pk");
				
		PCSCargoTransportTypeEBean ret = (PCSCargoTransportTypeEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((PCSCargoTransportTypeAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "Port Operation.Master.PCS Cargo Transportation Type.Edit");
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		System.out.println("editSave");
		if (actn != null)
		{
			bean = ((PCSCargoTransportTypeAction) actn).getBean();
		}
		PCSCargoTransportTypeEBean oldBean = (PCSCargoTransportTypeEBean) objLocalRemote.getByPK(bean.getCargo_trans_type_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Cargo Transport Type Modified Successfully");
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
	* Method Name:			delete
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		System.out.println("delete");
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
		
		String[] pk = {pkValArry[0]};
		
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				
				ArrayList al = new ArrayList();
				al.add("Cargo Transport Type Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Cargo Transport Type");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		
		
		return show(request,response,actn);
		
	}
	
	public IPCSCargoTransportTypeSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IPCSCargoTransportTypeSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public PCSCargoTransportTypeEBean getBean() {
		return bean;
	}

	public void setBean(PCSCargoTransportTypeEBean bean) {
		this.bean = bean;
	}
	public boolean isFlag() {
		return flag;
	}

	public void setFlag(boolean flag) {
		this.flag = flag;
	}
}
