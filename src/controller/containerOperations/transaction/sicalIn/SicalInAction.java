package controller.containerOperations.transaction.sicalIn;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.transaction.sicalIn.ISicalInSBeanGeneric;
import model.containerOperations.transaction.sicalIn.SicalInEBean;
import model.containerOperations.transaction.sicalOut.SicalOutEBean;
import model.util.ModelUtil;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class SicalInAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	ISicalInSBeanGeneric objLocalRemote = null;
	private SicalInEBean bean;
	private static final String  ADD_PAGE_NAME="Container Operation.Transaction.Sical In.Add";
	private static final String  SHOW_PAGE_NAME="Container Operation.Transaction.Sical In.Show";
	private static final String  EDIT_PAGE_NAME="Container Operation.Transaction.Sical In.Edit";
	
	/* Achintya Start - 14012013 
	 * Reason: Operator Drop Down is required as per Susim Da */
	private ArrayList<CntCombo> terminalOperatorDesc;
	/* Achintya Start - 14012013 */ 
	
	/* Achintya Start - 15012013 */
	private SicalOutEBean sicalOutEBean;
	/* Achintya End - 15012013 */
	
	public SicalInAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.master.cargo.ICargoSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ISicalInSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("SicalInSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ISicalInSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		/* Achintya Start - 15012013 */
		terminalOperatorDesc = new ArrayList<CntCombo>();
		
		terminalOperatorDesc.add(new CntCombo("SICAL", "TCT(PSA SICAL)"));
		terminalOperatorDesc.add(new CntCombo("DBGT", "DBGT"));
		
		/* Achintya End - 15012013 */
		
		return null;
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
		
		/* Achintya Start - 17012013 
		 * Reason: Following code is blocked and re-write it as per requirement given by Susim Da. */
//		boolean found = false;
		String vTask = (String) request.getParameter("task");
		
		/*if(vTask.equals("uploadSave"))
		{
			if (actn != null) {
				bean = ((SicalInAction) actn).getBean();
				
				
				if (bean == null) 
				{
					addFieldError("bean.path","File Name is Required.");
					found = true;
				}
				else if(!bean.getPathFileName().endsWith("cti"))
				{
					addFieldError("bean.path","Please Upload .cti File Only");
					found = true;
				}
				
			}
			
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			if (found)
			{	
				return (Object) new Object[] { "add", getFieldErrors() };
			} 
			else
			{
				return null;
			}
		}
		else
		{
			return null;
		}*/
		if (vTask != null && vTask.length() > 0 && vTask.equals("uploadSave")) 
		{
			return validateUpload(request, response, actn, "add");
		}
		
		return null;
		/* Achintya End - 17012013 */
	}
	
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		31-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		/* Achintya Start - 15012013 */
		Object ret = objLocalRemote.getMaxDate(null);
		
		SicalInEBean sicalInEBean = new SicalInEBean();
		
		sicalInEBean.setSical_in_date_s(ret.toString());
		
		if (actn != null)
		{
			//bean.setSical_in_date_time_s(ret.toString());
			((SicalInAction) actn).setBean(sicalInEBean);			
		}
		/* Achintya End - 15012013 */
		
		//Priyanka Starts-21.01.2013 //
			Date currentDt=new Date();
			String currentDate_s=ModelUtil.dateYYYYToString(currentDt);
			Date sysDt=ModelUtil.stringToDateYYYY(currentDate_s);
			String sicalInDt_s=bean.getSical_in_date_s();
			Date sicalInDt=ModelUtil.stringToDateYYYY(sicalInDt_s);
			
			if (sicalInDt!=null) 
			{
				if (sysDt.compareTo(sicalInDt)==0) {
					request.getSession().setAttribute("dtPicker", "show");
				} else {
					request.getSession().setAttribute("dtPicker", "hide");
				}
			}
		//Priyanka Ends-21.01.2013//
		
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				print various error messages on the screen.
	*
	********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((SicalInAction) actn).getBean();
			
			/* Achintya Start - 15012013 
			 * Reason: Make CTI & CTO from same page. */
			sicalOutEBean = ((SicalInAction) actn).getSicalOutEBean();
			/* Achintya End - 15012013 */
		}
		
		/* Achintya Start - 15012013 */
		Object obj[] = {bean,sicalOutEBean};
		
//		Object ret = objLocalRemote.upload(bean);
		Object ret = objLocalRemote.upload(obj);
		
		/* Achintya End - 15012013 */
		if (((String[])ret)[0].equals("success")) {
			/* Achintya Start - 17012013 */			
//			ControllerUtil.setPageSuccessMessage(request, ((String[])ret)[2]+" Container Data Added Successfully");
			ControllerUtil.setPageSuccessMessage(request, ((String[])ret)[2]+" Data Added Successfully");			
			ControllerUtil.setPageErrorMessage(request,((String[])ret)[1]);
//			ControllerUtil.setPageName(request, SHOW_PAGE_NAME); 			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME); 
			/* Achintya End - 17012013 */			
		} 
		else 
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME); 
			return "add";
		}
				
//		((SicalInAction) actn).setBean(null);
		/* Achintya Start - 17012013 */
		Object res = objLocalRemote.getMaxDate(null);
		
		SicalInEBean sicalInEBean = new SicalInEBean();
		
		sicalInEBean.setSical_in_date_s(res.toString());
		
		if (actn != null)
		{
			//bean.setSical_in_date_time_s(ret.toString());
			((SicalInAction) actn).setBean(sicalInEBean);			
		}
		/* Achintya End - 17012013 */
		return "add";
//		return show(request,response,actn);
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
		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(null);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,SicalInEBean.class.getName());
//		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String transactionDate =  ControllerUtil.getFieldValueFrmFilteredSearch("tran_date_s",request);
		String containerNo =  ControllerUtil.getFieldValueFrmFilteredSearch("container_no",request);
		String containerSize =  ControllerUtil.getFieldValueFrmFilteredSearch("container_size",request);
		String loadingStatus =  ControllerUtil.getFieldValueFrmFilteredSearch("loading_status",request);		
		String inDateTime =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_in_date_time_s",request);
		String lineCode =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_line_code",request);
		String lineName =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_line_name",request);
		String agentCode =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_agent_code",request);
		String agentName =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_agent_name",request);
		
		String[] obArry = {transactionDate,containerNo,containerSize,loadingStatus,inDateTime,lineCode,lineName,agentCode,agentName};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,SicalInEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		SicalInEBean ret = (SicalInEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((SicalInAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	
	
	public SicalInEBean getBean() {
		return bean;
	}
	public void setBean(SicalInEBean bean) {
		this.bean = bean;
	}

	/* Achintya Start - 17012013 */
	public ArrayList<CntCombo> getTerminalOperatorDesc() {
		return terminalOperatorDesc;
	}

	public void setTerminalOperatorDesc(ArrayList<CntCombo> terminalOperatorDesc) {
		this.terminalOperatorDesc = terminalOperatorDesc;
	}

	public SicalOutEBean getSicalOutEBean() {
		return sicalOutEBean;
	}

	public void setSicalOutEBean(SicalOutEBean sicalOutEBean) {
		this.sicalOutEBean = sicalOutEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateUpload
	* Date of Creation:		17-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Upload Page of CTI/CTO.  
	*
	********************************************************************/
	
	private Object validateUpload(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((SicalInAction) actn).getBean();
			sicalOutEBean = ((SicalInAction) actn).getSicalOutEBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'CTI File' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPathFileName(),"CTI File","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.path",chkFldErrMsg);
				found = true;
			}			
			else
			{
				String sicalDate = bean.getSical_in_date_s();
				String sicalDtPart = sicalDate.substring(0, 10);
				System.out.println("sicalDate : "+sicalDate);
				System.out.println("sicalDtPart : "+sicalDtPart);
				if(!bean.getPathFileName().endsWith("cti"))
				{
					addFieldError("bean.path","Please Upload .cti File Only");
					found = true;
				}
				//else if(!bean.getPathFileName().startsWith(bean.getSical_in_date_s().replace("-", "")))
				else if(!bean.getPathFileName().startsWith(sicalDtPart.replace("-", "")))
				{
					//addFieldError("bean.path","Please Upload a File for date " + bean.getSical_in_date_s());
					addFieldError("bean.path","Please Upload a File for date " + sicalDtPart);
					found = true;
				}
			}
			/* 'CTI File' Field validation Ends */
			
		}
		if(sicalOutEBean != null)
		{
			/* 'CTO File' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(sicalOutEBean.getPathFileName(),"CTO File","M");
			if (chkFldErrMsg != null) {				
				addFieldError("sicalOutEBean.path",chkFldErrMsg);
				found = true;
			}			
			else
			{
				String sicalDate = bean.getSical_in_date_s();
				String sicalDtPart = sicalDate.substring(0, 10);
				System.out.println("sicalDate : "+sicalDate);
				System.out.println("sicalDtPart : "+sicalDtPart);
				
				if(!sicalOutEBean.getPathFileName().endsWith("cto"))
				{
					addFieldError("sicalOutEBean.path","Please Upload .cto File Only");
					found = true;
				}
				//else if(!sicalOutEBean.getPathFileName().startsWith(bean.getSical_in_date_s().replace("-", "")))
				else if(!sicalOutEBean.getPathFileName().startsWith(sicalDtPart.replace("-", "")))
				{
					//addFieldError("sicalOutEBean.path","Please Upload a File for date " + bean.getSical_in_date_s());
					addFieldError("sicalOutEBean.path","Please Upload a File for date " + sicalDtPart);
					found = true;
				}
			}				
			/* 'CTO File' Field validation Ends */	
		}
		if (found)
		{				
			ControllerUtil.setPageName(request, "Vessel.Master.Country.Add");		
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	/* Achintya End - 17012013 */
}
