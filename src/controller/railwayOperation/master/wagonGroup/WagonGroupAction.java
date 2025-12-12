package controller.railwayOperation.master.wagonGroup;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.railwayOperation.master.wagonGroup.IWagonGroupSBeanGeneric;
import model.railwayOperation.master.wagonGroup.WagonGroupEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class WagonGroupAction  extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	private static final String ADD_PAGE_NAME="Railway Operation.Master.Wagon Group.Add";
	private static final String EDIT_PAGE_NAME="Railway Operation.Master.Wagon Group.Edit";
	private static final String SHOW_PAGE_NAME="Railway Operation.Master.Wagon Group.Show";
	
	IWagonGroupSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;
	private WagonGroupEBean bean;
	
	public WagonGroupAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		delFlagDesc = new ArrayList<CntCombo>();
		
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IWagonGroupSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WagonGroupSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWagonGroupSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id(),
//					sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,WagonGroupEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-APR-2012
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
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public WagonGroupEBean getBean() {
		return bean;
	}
	public void setBean(WagonGroupEBean bean) {
		this.bean = bean;
	}
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((WagonGroupAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Wagon Group Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((WagonGroupAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		WagonGroupEBean ret = (WagonGroupEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((WagonGroupAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		20-APR-2012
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
			bean = ((WagonGroupAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		WagonGroupEBean oldBean = (WagonGroupEBean) objLocalRemote.getByPK(bean.getWagon_group());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Wagon Group Modified Successfully");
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
	* Method Name:			execute
	* Date of Creation:		20-APR-2012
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
	* Method Name:			formValidate
	* Date of Creation:		20-APR-2012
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
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() 
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,WagonGroupEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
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
		boolean wrongFormat =false;
		boolean nan =false;	
		
		if (actn != null)
		{
			bean = ((WagonGroupAction) actn).getBean();
		}

		if (bean != null) {
			
			if(pageName.equals("add"))
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getWagon_group(),"Wagon Group","M");
				if (chkFldErrMsg != null)
				{				
					addFieldError("bean.wagon_group",chkFldErrMsg);
					found = true;
				}
				else //Duplicate check of Wagon Group starts: //
				{	
					Boolean wagonGroup=(Boolean)objLocalRemote.chkDuplicateWagonGroup(bean.getWagon_group());
					if(!wagonGroup)
					{
						String str = ValidateUtil.getValidateErrorMessage(bean.getWagon_group(), "Wagon Group", "UNIQUE");
						addFieldError("bean.wagon_group",str);
						found = true;
					}
				//Duplicate check of Wagon Group ends: //
					else if(bean.getWagon_group() != null && bean.getWagon_group().trim().length() != 0 && !bean.getWagon_group().equals("") )//ALPHA NUMERIC CHK:starts
					{
						try
						{
							int size = bean.getWagon_group().length();
							for(int i=0;i<size;i++)
							{
								if(((int)(bean.getWagon_group().charAt(i))>=32 && (int)(bean.getWagon_group().charAt(i))<=47) || ((int)(bean.getWagon_group().charAt(i))>=58 && (int)(bean.getWagon_group().charAt(i))<=64 )||((int)(bean.getWagon_group().charAt(i))>=91 && (int)(bean.getWagon_group().charAt(i))<=96)||((int)(bean.getWagon_group().charAt(i))>=123 && (int)(bean.getWagon_group().charAt(i))<=126))
								{
									wrongFormat = true;
								}
							}
						}
						catch(Exception ne)
						{
							nan = true;
						}
						if(wrongFormat)
						{
							ControllerUtil.setActiveTag(request, "1");
							addFieldError("bean.wagon_group","Wagon Group should be in proper format(no special charecters are allowed)");
							found = true;
						}
					}//ALPHA NUMERIC CHK:ends
				}
			}
			
			if(pageName.equals("add"))
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getWagon_group_desc(),"Wagon Group Description","M");
				if (chkFldErrMsg != null)
				{				
					addFieldError("bean.wagon_group_desc",chkFldErrMsg);
					found = true;
				}
				else //Duplicate check of Wagon Group Desc starts: //
				{	
					Boolean wagonGroupDesc=(Boolean)objLocalRemote.chkDuplicateWagonGroupDesc(bean.getWagon_group_desc());
					if(!wagonGroupDesc)
					{
						String str = ValidateUtil.getValidateErrorMessage(bean.getWagon_group_desc(), "Wagon Group Description", "UNIQUE");
						addFieldError("bean.wagon_group_desc",str);
						found = true;
					}
				} //Duplicate check of Wagon Group Desc ends: //
			}
			
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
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
	
}// End of Class.


