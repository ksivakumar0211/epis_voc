package controller.vessel.master.tug;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.master.tug.ITugSBeanGeneric;
import model.vessel.transaction.servicePlan.TugEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class TugAction extends CommonActionHandler  {
	
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Vessel.Master.Tug.Add";
	private static final String EDIT_PAGE_NAME ="Vessel.Master.Tug.Edit";	
	private static final String SHOW_PAGE_NAME ="Vessel.Master.Tug.Show";
	
	ITugSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc; 		// Generate Combo for Active Flag
	private ArrayList<CntCombo> tugTypeDesc;
	
	private TugEBean bean;
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public TugEBean getBean() {
		return bean;
	}

	public void setBean(TugEBean bean) {
		this.bean = bean;
	}
	
	
	//	private ArrayList<CntCombo> countryList; 		// Generate Combo for Country LOV
	//	private ArrayList<CntCombo> transshipCmbList;	// Generate Combo for Port
													// Category
	

	public ArrayList<CntCombo> getTugTypeDesc() {
		return tugTypeDesc;
	}

	public void setTugTypeDesc(ArrayList<CntCombo> tugTypeDesc) {
		this.tugTypeDesc = tugTypeDesc;
	}

	public TugAction() {
		super();
		objLocalRemote = getSBean();
		populateDropDown();
	}

	/*********************************************************************
	 * 
	 * Method Name: 				populateDropDown 
	 * Date of Creation: 			03-MAY-2012 
	 * Author Name:				    Data Core India Pvt. Ltd. 
	 * Inputs Params:				N/A 
	 * Outputs: 					java.lang.String
	 * Purpose: 					Populates the drop down list
	 * 
	 ********************************************************************/

	public String populateDropDown() {
		delFlagDesc = new ArrayList<CntCombo>();
		tugTypeDesc = new ArrayList<CntCombo>();
		
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));
		
// Priyanka Commented as per instruction of Suvashis Da @ 11.04.2013 :starts//
//		tugTypeDesc.add(new CntCombo("S", "--Select--"));
//		tugTypeDesc.add(new CntCombo("MT", "MT"));
//		tugTypeDesc.add(new CntCombo("MB", "MB"));
//		tugTypeDesc.add(new CntCombo("ML", "ML"));
//		tugTypeDesc.add(new CntCombo("FC", "FC"));
// Priyanka Commented as per instruction of Suvashis Da @ 11.04.2013 :ends//
		
// Priyanka Added as per instruction of Suvashis Da @ 11.04.2013 :starts//
		tugTypeDesc.add(new CntCombo("S", "--Select--"));
		tugTypeDesc.add(new CntCombo("TT", "Tractor Tug"));
		tugTypeDesc.add(new CntCombo("PL", "Pilot Launch"));
		tugTypeDesc.add(new CntCombo("MB", "Mooring Boat"));
		tugTypeDesc.add(new CntCombo("PB", "Patrol Boat"));
		tugTypeDesc.add(new CntCombo("CP", "Crane Pontoon"));
		tugTypeDesc.add(new CntCombo("MT", "Mooring Tug"));
		tugTypeDesc.add(new CntCombo("ML", "Mooring Launch"));
		tugTypeDesc.add(new CntCombo("FC", "Floating Craft"));
// Priyanka Commented as per instruction of Suvashis Da @ 11.04.2013 :ends//	
		
//		transshipCmbList = new ArrayList<CntCombo>();
//		transshipCmbList.add(new CntCombo("T", "Transshipment Port"));
//		transshipCmbList.add(new CntCombo("G", "General Port"));

//		countryList = new ArrayList<CntCombo>();
		
		/*@SuppressWarnings("unchecked")
		ArrayList<Object> typeObjArr = (ArrayList<Object>) objLocalRemote
				.getCountryList();
		
		for (Object object : typeObjArr) {
			CountryEBean country = (CountryEBean) object;
			countryList.add(new CntCombo(country.getCountry_name(), country
					.getCountry_name()));
		}*/
		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: 			getSBean 
	 * Date of Creation: 		03-MAY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params: 			N/A 
	 * Outputs: 				model.vessel.master.levy.IPortSBeanGeneric 
	 * Purpose: 				To get the instance  of the session bean
	 * 
	 ********************************************************************/

	private ITugSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("TugSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ITugSBeanGeneric) obj;
	}

	/*********************************************************************
	 * 
	 * Method Name: 			show 
	 * Date of Creation: 		03-MAY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: 				Show records in show page
	 * 
	 ********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		@SuppressWarnings("unused")
		String[] obArry = { sesInfo.getUserInfo().getUser_id() };

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					PortEBean.class.getName());
		}*/
		
		ControllerUtil.setPageName(request,SHOW_PAGE_NAME);
		return "show"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: 			add 
	 * Date of Creation: 		03-MAY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:  		    javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String
	 * Purpose: 				To display the add page.
	 * 
	 ********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return "add";
	}

	/*********************************************************************
	 * 
	 * Method Name: 				addSave 
	 * Date of Creation: 			03-MAY-2012 
	 * Author Name: 				Data Core India Pvt. Ltd. 
	 * Inputs Params:			 	javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 					java.lang.String 
	 * Purpose: 					To add record in DataBase.
	 * 
	 ********************************************************************/

	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((TugAction) actn).getBean();

		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();
		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request, "Tug Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}

		((TugAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);

		showForAdd(request, response);
		return "add"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: 			edit 
	 * Date of Creation: 		20-APR-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String
	 * Purpose: 				To display the edit page.
	 * 
	 ********************************************************************/

	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		TugEBean ret = (TugEBean) objLocalRemote.getByPK(strPK);

		if (actn != null) {
			((TugAction) actn).setBean(ret);
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}

	/*********************************************************************
	 * 
	 * Method Name: 				editSave 
	 * Date of Creation: 			03-MAY-2012 
	 * Author Name: 				Data Core India Pvt. Ltd. 
	 * Inputs Params:				javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 					java.lang.String 
	 * Purpose: 					To edit a record in DataBase.
	 * 
	 ********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((TugAction) actn).getBean();
		}
		TugEBean oldBean = (TugEBean) objLocalRemote.getByPK(bean.getTug_cd());
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		Object ret = objLocalRemote.edit(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request, "Tug Modified Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}

		return show(request, response, actn);

	}

	/*********************************************************************
	 * 
	 * Method Name: 			execute 
	 * Date of Creation: 		03-MAY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse 
	 * Outputs: 				java.lang.String 
	 * Purpose:					executes when no task is specified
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
	 * Method Name: 						formValidate 
	 * Date of Creation: 					03-MAY-2012 
	 * Author Name: 						Data Core India Pvt. Ltd. 
	 * Inputs Params:						javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 							Object 
	 * Purpose: 							To validate the input forms
	 * 
	 ********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub

		String vTask = (String) request.getParameter("task");

		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, actn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			return validateAddEdit(request, response, actn, "edit");
		}

		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: 				showForAdd 
	 * Date of Creation:            03-MAY-2012 
	 * Author Name: 				Data Core India Pvt. Ltd. 
	 * Inputs Params:				javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 					java.lang.String
	 * Purpose: 					Show records in add page in this session by this User
	 * 
	 ********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { 
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);

		if (ret != null)
			ControllerUtil.setShowPageGridData(request, null, ret,
					TugEBean.class.getName());

		return "add"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: 			validateAddEdit 
	 * Date of Creation: 		03-MAY-2012 
	 * Author Name:			    Data Core India Pvt. Ltd. 
	 * Inputs Params: 	 		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String 
	 * Outputs: 				Object			
	 * Purpose: 				Validate the Add/Edit Page of port.
	 * 
	 ********************************************************************/

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub

		boolean found = false;
		String chkFldErrMsg=null;
		
		if (actn != null) {
			bean = ((TugAction) actn).getBean();
		}

		if (bean != null) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * ***************************************
			 */

			/* 'Tug Type' Field validation Starts */			
			if(bean.getTug_type() != null && bean.getTug_type().equalsIgnoreCase("S")){
				addFieldError("bean.tug_type","Tug Type is required.");
				found = true;
			}
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getTug_type(),"Tug Type","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.tug_type",chkFldErrMsg);
			found = true;
			}*/
			/* 'Tug Type' Field validation Ends */

			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTug_nm(),"Tug Name","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.tug_nm",chkFldErrMsg);
			found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTug_breadth(),"Breadth","PI#5");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.tug_breadth",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTug_grt(),"GRT","PI#5");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.tug_grt",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTug_capacity(),"Capacity(Bollard Pull)","PI#5");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.tug_capacity",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTug_length(),"Length","PI#5");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.tug_length",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTug_draught(),"Draugth","PF#5,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.tug_draught",chkFldErrMsg);
				found = true;
			}
		
		}
		if (found) {
			try {
				showForAdd(request, response);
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
			
		} else {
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
		
		String tugCode = request.getParameter("tug_cd_rs");
		String manCode = request.getParameter("man_code_rs");
		String tugType = request.getParameter("tug_type_rs");
		String tugName = request.getParameter("tug_nm_rs");
		String remark = request.getParameter("tug_remarks_rs");
		String delFlag = request.getParameter("delFlagDesc_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(tugCode == null)
		{
			tugCode = "";
		}
		if(manCode == null)
		{
			manCode = "";
		}
		if(tugType == null)
		{
			tugType = "";
		}
		if(tugName == null)
		{
			tugName = "";
		}
		if(remark == null)
		{
			remark = "";
		}
		if(delFlag == null)
		{
			delFlag = "";
		}		
		
		String[] obArry = {
				tugCode,
				manCode,
				tugType,
				tugName,
				remark,
				delFlag,
				
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,TugEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}

}
