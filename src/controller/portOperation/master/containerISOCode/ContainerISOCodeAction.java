package controller.portOperation.master.containerISOCode;


import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.portOperation.master.containerISOCode.ContainerISOCodeEBean;
import model.portOperation.master.containerISOCode.IContainerISOCodeSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ContainerISOCodeAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;

	IContainerISOCodeSBeanGeneric objLocalRemote = null;
	private ContainerISOCodeEBean bean;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Master.Container ISO code.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Master.Container ISO code.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Master.Container ISO code.Show";	
	
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> containerLengthList;
	
	public ArrayList<CntCombo> getContainerLengthList() {
		return containerLengthList;
	}

	public void setContainerLengthList(ArrayList<CntCombo> containerLengthList) {
		this.containerLengthList = containerLengthList;
	}

	public ContainerISOCodeAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		delFlagDesc = new ArrayList<CntCombo>();
		
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No")); 
		
		containerLengthList = new ArrayList<CntCombo>();
		containerLengthList.add(new CntCombo("20", "20"));
		containerLengthList.add(new CntCombo("40", "40"));
		containerLengthList.add(new CntCombo("45", "45"));
		containerLengthList.add(new CntCombo("48", "48"));
		containerLengthList.add(new CntCombo("53", "53"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IContainerISOCodeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ContainerISOCodeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IContainerISOCodeSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		26-APR-2012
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
	* Date of Creation:		26-APR-2012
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
	* Method Name:			validateAddEdit
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of POS Cargo Type Master Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((ContainerISOCodeAction) actn).getBean();
		}

		if (actn != null)
		{
			bean = ((ContainerISOCodeAction) actn).getBean();
		}
//		
//		String validatationString=	"bean.ctr_iso_cd,10,R,S,Container ISO Code|" +
//									"bean.ctr_ht,10,R,S,Container Height|" +
//									"bean.ctr_width,10,R,S,Container Width|" +
//									"bean.ctr_size,10,R,I,Container Size|" +
//									"bean.ctr_type,10,R,S,Container Type" ;
//
//			if(pageName.equals("add")){
//			try {
//			showForAdd(request, response);
//			} catch (Exception e) {
//			e.printStackTrace();
//			}
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//				return validate(request,response,validatationString,ContainerISOCodeEBean.class.getName(),bean,pageName) ;
//			}
//			else
//			{
//				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//				return validate(request,response,validatationString,ContainerISOCodeEBean.class.getName(),bean,pageName) ;
//			}
//			
			

		if (bean != null) 
		{
			String pk="";
			if (bean.getCtr_iso_cd() == null || bean.getCtr_iso_cd().equals("") || bean.getCtr_iso_cd().length() <= 0) 
			{
				addFieldError("bean.ctr_iso_cd","Container ISO Code ID is required");
				found = true;
			}
			else
				pk=bean.getCtr_iso_cd();
			
			String chkFldErrMsg=ValidateUtil.chkFld(bean.getCtr_ht(), "Container Height", "MPF#4,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.ctr_ht",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getCtr_width(), "Container Width", "MPF#4,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.ctr_width",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getCtr_size(), "Container Size", "MPF#4,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.ctr_size",chkFldErrMsg);
				found = true;
			}
			
			
			if (bean.getCtr_type() == null || bean.getCtr_type().equals("") || bean.getCtr_type().length() <= 0) 
			{
				addFieldError("bean.ctr_type","Container Type is required");
				found = true;
			}
			
			if (bean.getPcs_ctr_iso_cd() == null || bean.getPcs_ctr_iso_cd().equals("") || bean.getPcs_ctr_iso_cd().length() <= 0) 
			{
				addFieldError("bean.pcs_ctr_iso_cd","PCS Container ISO Code is required");
				found = true;
			}
			
			if(bean.getCtr_desc().length() > 0)
			{
				
				Boolean ret = (Boolean) objLocalRemote.checkDuplicateDescription(new Object[]{pk,bean.getCtr_desc()});
				if(ret)
				{
					addFieldError("bean.ctr_desc","Container Description Already exist");
					found = true;
				}
			}
			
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
	
	@SuppressWarnings("unused")
	private Object validate(HttpServletRequest request,
			HttpServletResponse response,String validationString,String className,Object dataset,String pageName) 
	{
		StringTokenizer token = new StringTokenizer(validationString, "|");
		String[] array = new String[token.countTokens()];
		int j = 0;
		while (token.hasMoreTokens())
			array[j++] = token.nextToken();

		
		boolean found = false;
		Class cls = null;
		Method m = null;
		Object data=null;
		Object fieldData=null;
		try {
			cls = Class.forName(className);
		} 
		catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		data=cls.cast(dataset);

		for(int i=0;i<array.length;i++)
		{
			String[] valField=array[i].split(",");
			String name=valField[0];
			int size=Integer.parseInt(valField[1]);
			String required=valField[2];
			String type=valField[3];
			String fieldName=valField[4];
						
			StringTokenizer nameToken = new StringTokenizer(name, ".");
			String[] splitName = new String[nameToken.countTokens()];
			int k = 0;
			while (nameToken.hasMoreTokens())
				splitName[k++] = nameToken.nextToken();
			

			String methodName="get"+splitName[1].substring(0,1).toUpperCase() + splitName[1].substring(1);
			try {
				m = cls.getMethod(methodName, new Class[] {});
			} catch (SecurityException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (NoSuchMethodException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			try {
				fieldData=m.invoke(data, new Object[] {});
			} catch (IllegalArgumentException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (InvocationTargetException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if(required.equals("R"))
			{
				if(fieldData==null || fieldData.toString().equals("") ||fieldData.toString().length() <= 0)
				{
					addFieldError(name, fieldName+" is required");
					found = true;
			
				}
				else
				{
					if(type.equals("I"))
					{
						try
						{
							int numCheck=Integer.parseInt(fieldData.toString());
						}
						catch(Exception ex)
						{
							addFieldError(name, fieldName+" is Numeric Field");
							found = true;
						}
					}
					if(type.equals("D"))
					{
						Double doubleValue;
						try
						{
							doubleValue=Double.parseDouble(fieldData.toString());
							Double maxVal=(double) Math.pow(10, size);//(10^size);
							if(doubleValue<=0 || doubleValue>maxVal)
							{
								addFieldError(name, fieldName+" value should be between 0 and "+maxVal.toString());
								found = true;
							}
							
						}
						catch(Exception ex)
						{
							addFieldError(name, fieldName+" is Numeric Field");
							found = true;
						}
					}
				}
			}
			else
			{
				if(type.equals("I"))
				{
					if(fieldData.toString().length() > 0)
					{
						try
						{
							int numCheck=Integer.parseInt(fieldData.toString());
						}
						catch(Exception ex)
						{
							addFieldError(name, fieldName+" is Numeric Field");
							found = true;
						}
					}
				}
				if(type.equals("D"))
				{
					Double doubleValue;
					if(fieldData.toString().length() > 0)
					{
						try
						{
							
							doubleValue=Double.parseDouble(fieldData.toString());
							Double maxVal=(double) Math.pow(10, size);//(10^size);
							if(doubleValue<=0 || doubleValue>maxVal)
							{
								addFieldError(name, fieldName+" value should be between 0 and "+maxVal.toString());
								found = true;
							}
							
						}
						catch(Exception ex)
						{
							addFieldError(name, fieldName+" is Numeric Field");
							found = true;
						}
					}
				}
			}
			
		}
		
		
		if (found)
		{	
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { //sesInfo.getUserInfo().getUser_id(),
				/* Hard Code Start */
				"A0001",
				/* Hard Code Start */
				
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerISOCodeEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception 
	{	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null){ 
			bean = ((ContainerISOCodeAction) actn).getBean();
		}
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		ControllerUtil.setAuditInfo(request, bean);

		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"Container ISO code Master Application Added Successfully");
		} 
		else 
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		((ContainerISOCodeAction) actn).setBean(null);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception 
	{
       
		String strPK = (String) request.getParameter("pk");
				
		ContainerISOCodeEBean ret = (ContainerISOCodeEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((ContainerISOCodeAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		26-APR-2012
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
			bean = ((ContainerISOCodeAction) actn).getBean();
		}
		ContainerISOCodeEBean oldBean = (ContainerISOCodeEBean) objLocalRemote.getByPK(bean.getCtr_iso_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Container ISO code Master Application Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		@SuppressWarnings("unused")
		String[] obArry = {sesInfo.getUserInfo().getUser_id()};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
//
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerISOCodeEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookupContainerType
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupContainerType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupContainerType(params);

		if (ret != null)
		try {
//			ControllerUtil.setLookupResult(request, response, ret, ContainerTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; 
	}

	
	public ContainerISOCodeEBean getBean() {
		return bean;
	}

	public void setBean(ContainerISOCodeEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
}
