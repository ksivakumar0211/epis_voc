/*********************************************************************
*
* File Name:				GatePassLicenceRateAction.java 
* Date of Creation:		    21-FEB-2013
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

package controller.cargoOperation.master.gatePassLicenceRate;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.cargoOperation.master.gatePassLicenceRate.GatePassLicenceRateEBean;
import model.cargoOperation.master.gatePassLicenceRate.IGatePassLicenceRateSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class GatePassLicenceRateAction extends CommonActionHandler{
	
	private static final String ADD_PAGE_NAME ="Cargo Operation.Master.Gate Pass and Licence Rate master.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Master.Gate Pass and Licence Rate master.Edit";	
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Master.Gate Pass and Licence Rate master.Show";
	private static final long serialVersionUID = 1L;
	
	IGatePassLicenceRateSBeanGeneric objLocalRemote = null;
	
	private GatePassLicenceRateEBean bean;
	
	private ArrayList<CntCombo> passPeriodDesc;
	private ArrayList<CntCombo> passHeadCountDesc;
	private ArrayList<CntCombo> inOutDesc;
	private ArrayList<CntCombo> categoryCdDesc;
	
	public GatePassLicenceRateEBean getBean() {
		return bean;
	}
	public void setBean(GatePassLicenceRateEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getPassPeriodDesc() {
		return passPeriodDesc;
	}
	public void setPassPeriodDesc(ArrayList<CntCombo> passPeriodDesc) {
		this.passPeriodDesc = passPeriodDesc;
	}
	public ArrayList<CntCombo> getPassHeadCountDesc() {
		return passHeadCountDesc;
	}
	public void setPassHeadCountDesc(ArrayList<CntCombo> passHeadCountDesc) {
		this.passHeadCountDesc = passHeadCountDesc;
	}
	
	public ArrayList<CntCombo> getInOutDesc() {
		return inOutDesc;
	}
	public void setInOutDesc(ArrayList<CntCombo> inOutDesc) {
		this.inOutDesc = inOutDesc;
	}
	public ArrayList<CntCombo> getCategoryCdDesc() {
		return categoryCdDesc;
	}
	public void setCategoryCdDesc(ArrayList<CntCombo> categoryCdDesc) {
		this.categoryCdDesc = categoryCdDesc;
	}
	
	// Default Constructor
		public GatePassLicenceRateAction() {
			super();
			populateDropDown();
			objLocalRemote = getSBean();
		}
	
	
		/*********************************************************************
		*
		* Method Name:			populateDropDown
		* Date of Creation:		09-FEB-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		N/A
		* Outputs:				java.lang.String
		* Purpose:				Populates the drop down list
		*
		********************************************************************/
		
		public String populateDropDown() {
			passPeriodDesc = new ArrayList<CntCombo>();
			passHeadCountDesc = new ArrayList<CntCombo>();
			inOutDesc = new ArrayList<CntCombo>();
			categoryCdDesc = new ArrayList<CntCombo>();
			
			passPeriodDesc.add(new CntCombo("D", "Per day"));	
			passPeriodDesc.add(new CntCombo("A", "Per annum"));
			passPeriodDesc.add(new CntCombo("E", "Each"));
			
			passHeadCountDesc.add(new CntCombo("E", "Each"));	
			passHeadCountDesc.add(new CntCombo("H", "Per head"));
			
			inOutDesc.add(new CntCombo("I", "Inside"));
			inOutDesc.add(new CntCombo("O", "Outside"));
			inOutDesc.add(new CntCombo("MI", "Manual In"));
			inOutDesc.add(new CntCombo("MO", "Manual Out"));
			inOutDesc.add(new CntCombo("OT", "Others"));
			
			categoryCdDesc = new ArrayList<CntCombo>();
			categoryCdDesc.add(new CntCombo("I", "Individual"));
			categoryCdDesc.add(new CntCombo("V", "Vehicle"));
			categoryCdDesc.add(new CntCombo("E", "Equipment"));
			
			return null;
		}
	
		
		/*********************************************************************
		*
		* Method Name:			getSBean
		* Date of Creation:		21-FEB-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		N/A
		* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
		* Purpose:				To get the instance of the session bean
		*
		********************************************************************/
		
		private IGatePassLicenceRateSBeanGeneric getSBean() {
			Object obj = null;
			try {
				obj = ControllerUtil.getGenericSessionBean("GatePassLicenceRateSBean");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return (IGatePassLicenceRateSBeanGeneric) obj;
		}
		
		/*********************************************************************
		*
		* Method Name:			show
		* Date of Creation:		21-FEB-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				Show records in show page
		*
		********************************************************************/
		
		public String show(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			
			String userID = sesInfo.getUserInfo().getUser_id();					  
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.show(userID);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,GatePassLicenceRateEBean.class.getName());
			}
			
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);		
			return "show"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			add
		* Date of Creation:		21-FEB-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the add page.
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
		* Method Name:			addSave
		* Date of Creation:		21-FEB-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				Object
		* Purpose:				To add a record in DataBase.
		*
		********************************************************************/
		public String addSave(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			if (actn != null) {
				bean = ((GatePassLicenceRateAction) actn).getBean();			
			}

			ControllerUtil.setAuditInfo(request, bean);

			Object ret = objLocalRemote.add(bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Gate Pass and Licence Rate Added Successfully");
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error: "
						+ ((Object[]) ret)[1]);			
			}
			
			((GatePassLicenceRateAction) actn).setBean(null);
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			
			showForAdd(request, response);		
			return "add"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		21-FEB-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the edit page.
		*
		********************************************************************/
		
		public String edit(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {
	       
			String strPK = (String) request.getParameter("pk");
					
			GatePassLicenceRateEBean ret = (GatePassLicenceRateEBean) objLocalRemote.getByPK(strPK);
			
			if (actn != null)
			{
				((GatePassLicenceRateAction) actn).setBean(ret);			
			}
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
			return "edit";
		}
		
		/*********************************************************************
		*
		* Method Name:			editSave
		* Date of Creation:		21-FEB-2013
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
				bean = ((GatePassLicenceRateAction) actn).getBean();
				
			}
			GatePassLicenceRateEBean oldBean = (GatePassLicenceRateEBean) objLocalRemote.getByPK(bean.getRate_id());
			ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
			
			Object ret = objLocalRemote.edit(bean);
			
			if (((String[])ret)[0].equals("success"))
			{
				ControllerUtil.setPageSuccessMessage(request,
						"Gate Pass and Licence Rate Modified Successfully");
			}
			else
			{		
				ControllerUtil.setPageErrorMessage(request, "Error: "
						+ ((Object[]) ret)[1]);
			}
			
			return show(request, response, actn);
		}
		
		
		/*********************************************************************
		*
		* Method Name:			execute
		* Date of Creation:		21-FEB-2013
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
		* Method Name:			showForAdd
		* Date of Creation:		21-FEB-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				Show records in add page in this session by this User
		*
		********************************************************************/
		private String showForAdd(HttpServletRequest request,
				HttpServletResponse response) throws Exception {

			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			Object[] user = { sesInfo.getUserInfo().getUser_id(),
					 		  sesInfo.getUserInfo().getLastLoginDate() };
			

			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
			
			if (ret != null)
				ControllerUtil.setShowPageGridData(request,null,ret,GatePassLicenceRateEBean.class.getName());
			
			return "add"; // Forward name
		}
	
	
		/*********************************************************************
		*
		* Method Name:			formValidate
		* Date of Creation:		21-FEB-2013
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
				return validateAdd(request, response, actn, "add");
			}
			/* ************** Edit Page ************** */
			if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
			{
				return validateEdit(request, response, actn, "edit");
			}
			
			return null;
		}
	
		
		/*********************************************************************
		*
		* Method Name:			validateAdd
		* Date of Creation:		21-FEB-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				Validate the Add/Edit Page of Country.  
		*
		********************************************************************/
		
		private Object validateAdd(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
			// TODO Auto-generated method stub
			
			boolean found = false;
			String chkFldErrMsg = null;
			
			if (actn != null)
			{
				bean = ((GatePassLicenceRateAction) actn).getBean();
			}
			
			//rate_id
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRate_id(),"Rate Id","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.rate_id",chkFldErrMsg);
					found = true;
					}
			
			//Pass Description
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPass_description(),"Pass Description","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.pass_description",chkFldErrMsg);
					found = true;
					}
			
			//pass_period
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPass_period(),"Pass period","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.pass_period",chkFldErrMsg);
					found = true;
					}
			
			//pass_head_count
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPass_head_count(),"Pass Head Count","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.pass_head_count",chkFldErrMsg);
					found = true;
					}
			
			//pass_rate
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPass_rate(),"Pass Rate","MPF#12,2"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.pass_rate",chkFldErrMsg);
					found = true;
					}
			
			//Pass Description
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGl_code(),"GL Code","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.gl_code",chkFldErrMsg);
					found = true;
					}
					
			Boolean result =  objLocalRemote.checkForDuplicatePK(bean); 
			if(result == true)
			{
				try {
					addFieldError("bean.rate_id","Duplicate Gate Pass and Licence Rate");
					found = true;
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		        
			if (found)
			{	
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
				
				return (Object) new Object[] { pageName, getFieldErrors() };
			} 
			else
			{
				return null;
			}
		}
	
		/*********************************************************************
		*
		* Method Name:			validateEdit
		* Date of Creation:		21-FEB-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				Validate the Add/Edit Page of Country.  
		*
		********************************************************************/
		
		private Object validateEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
			// TODO Auto-generated method stub
			
			boolean found = false;
			String chkFldErrMsg = null;
			
			if (actn != null)
			{
				bean = ((GatePassLicenceRateAction) actn).getBean();
			}
			
			//rate_id
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRate_id(),"Rate Id","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.rate_id",chkFldErrMsg);
					found = true;
					}
			
			//Pass Description
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPass_description(),"Pass Description","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.pass_description",chkFldErrMsg);
					found = true;
					}
			
			//pass_period
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPass_period(),"Pass period","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.pass_period",chkFldErrMsg);
					found = true;
					}
			
			//pass_head_count
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPass_head_count(),"Pass Head Count","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.pass_head_count",chkFldErrMsg);
					found = true;
					}
			
			//pass_rate
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPass_rate(),"Pass Rate","MPF#12,2"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.pass_rate",chkFldErrMsg);
					found = true;
					}
			
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		        
			if (found)
			{	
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
				
				return (Object) new Object[] { pageName, getFieldErrors() };
			} 
			else
			{
				return null;
			}
		}
		
}
