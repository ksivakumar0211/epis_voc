package controller.portOperation.application.importExportApplicationApproval;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationDODEBean;
import model.portOperation.application.importExportApplicationApproval.IImportExportApplicationApprovalSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ImportExportApplicationDODApprovalAction extends CommonActionHandler{
	private static final long serialVersionUID = 2191344865294699997L;
	IImportExportApplicationApprovalSBeanGeneric objLocalRemote = null;
	
	private ImportExportApplicationContainerDetailEBean bean;
	private ImportExportApplicationDODEBean containerDODBean;

	private static final String  DOD_PAGE_NAME="Port Operation.Application.Import Export Application.Container Detail";
	private ArrayList<CntCombo> applicationTypeDesc;
	private ArrayList<CntCombo> manifestCargoTypeDesc;
	private ArrayList<CntCombo> exemptedDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> hazardousCargoDesc;
	private ArrayList<CntCombo> containerTypeDesc;
	private ArrayList<CntCombo> statusOfGoodsDesc;
	private ArrayList<CntCombo> containerStatusDesc;
	private ArrayList<CntCombo> containerCatagoryDesc;
	
	
	public ImportExportApplicationDODApprovalAction() {
		super();
		populateDropDown();
		objLocalRemote= getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		applicationTypeDesc = new ArrayList<CntCombo>();
		manifestCargoTypeDesc = new ArrayList<CntCombo>();
		exemptedDesc = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();
		hazardousCargoDesc = new ArrayList<CntCombo>();
		containerTypeDesc = new ArrayList<CntCombo>();
		statusOfGoodsDesc = new ArrayList<CntCombo>();
		containerStatusDesc = new ArrayList<CntCombo>();
		containerCatagoryDesc = new ArrayList<CntCombo>();
		
		applicationTypeDesc.add(new CntCombo("I", "Import"));
		applicationTypeDesc.add(new CntCombo("E", "Export")); 
		
		manifestCargoTypeDesc.add(new CntCombo("CON", "Conventional"));
		manifestCargoTypeDesc.add(new CntCombo("CNT", "Container")); 
		manifestCargoTypeDesc.add(new CntCombo("COM", "Combi")); 
		
		exemptedDesc.add(new CntCombo("Y", "Yes"));
		exemptedDesc.add(new CntCombo("N", "No")); 
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit")); 
		statusFlagDesc.add(new CntCombo("A", "Amend"));
		
		hazardousCargoDesc.add(new CntCombo("Y", "Yes"));
		hazardousCargoDesc.add(new CntCombo("N", "No")); 
		
		containerTypeDesc.add(new CntCombo("Y", "Yes"));
		containerTypeDesc.add(new CntCombo("N", "No")); 
		
		statusOfGoodsDesc.add(new CntCombo("GP", "GP"));
		statusOfGoodsDesc.add(new CntCombo("DG", "DG")); 
		
		containerStatusDesc.add(new CntCombo("F", "Full"));
		containerStatusDesc.add(new CntCombo("L", "Load")); 
		containerStatusDesc.add(new CntCombo("E", "Empty"));
		
		containerCatagoryDesc.add(new CntCombo("OWC", "OWC"));
		containerCatagoryDesc.add(new CntCombo("SOC", "SOC")); 
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IImportExportApplicationApprovalSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ImportExportApplicationApprovalSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IImportExportApplicationApprovalSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		03-MAY-2012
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
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForContainerDOD")) 
		{
			return validateDOD(request, response, actn, "edit");
		}
		
		
		return null;
	}
	
	private Object validateDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		
		boolean found = false;
		
		if (actn != null)
		{
			containerDODBean = ((ImportExportApplicationDODApprovalAction) actn).getContainerDODBean();
		}
		
		if (containerDODBean.getCargo_name()== null || containerDODBean.getCargo_name().equals("") || containerDODBean.getCargo_name().length() <= 0) 
		{
			addFieldError("containerDODBean.cargo_name","Cargo is required");
			found = true;
		}
		
		if (containerDODBean.getDescription_of_goods()== null || containerDODBean.getDescription_of_goods().equals("") || containerDODBean.getDescription_of_goods().length() <= 0) 
		{
			addFieldError("containerDODBean.description_of_goods","Description of Goods is required");
			found = true;
		}
		
		if (containerDODBean.getConsignor_name()== null || containerDODBean.getConsignor_name().equals("") || containerDODBean.getConsignor_name().length() <= 0) 
		{
			addFieldError("containerDODBean.consignor_name","Consignor Name is required");
			found = true;
		}
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CONTAINER_DOD_GRID"};
				String ebeanClassName[]={ImportExportApplicationDODEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "1");
			ControllerUtil.setPageName(request, DOD_PAGE_NAME);
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	/*********************************************************************
	*
	* Method Name:			openDofD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open DOD page
	*
	********************************************************************/

	
	public String openDofD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		bean = (ImportExportApplicationContainerDetailEBean) ControllerUtil.multiEntryOpenDofD(request,
				ImportExportApplicationContainerDetailEBean.class.getName(), bean, actn, "CONTAINER_GRID",
				"CONTAINER_DOD_GRID");
		((ImportExportApplicationDODApprovalAction) actn).setBean(bean);

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
/************************************************************ DOD PART BLOCKED *************************************************************
		if (bean.getContainerDOD() != null) 
		{
			ArrayList sub_list = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(bean.getContainerDOD()
							.toArray(), ImportExportApplicationDODEBean.class.getName());
			
			ControllerUtil.setShowPageGridData(request,"CONTAINER_DOD_GRID",bean.getContainerDOD().toArray(),ImportExportApplicationDODEBean.class.getName());
			
			ControllerUtil.multiEntryArrangeAll("CONTAINER_DOD_GRID", request,
					sub_list, actn);// M.E. ************************
		}
*********************************************************************************************************************************************/
		
		//ControllerUtil.enableViewMode(request);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForContainerDOD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForContainerDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		containerDODBean = ((ImportExportApplicationDODApprovalAction) actn).getContainerDODBean();
		
		ControllerUtil.multiEntryAddEdit(actn, containerDODBean,"CONTAINER_DOD_GRID", request,
				null,null,null,null);// M.E.
		
		
		((ImportExportApplicationDODApprovalAction) actn).setContainerDODBean(null);
		ControllerUtil.setActiveTag(request, "1");

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		return "edit";
	}

	/*********************************************************************
	*
	* Method Name:			onGridClickContainerDOD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Container DOD page
	*
	********************************************************************/

	public String onGridClickContainerDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((ImportExportApplicationDODApprovalAction) actn).getContainerDODBean(), "CONTAINER_DOD_GRID", "bean",
				"containerDODBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		return "edit";// ME
	}
	
	/*********************************************************************
	*
	* Method Name:			done
	* Date of Creation:		08--2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add/edit a record in DataBase.
	*
	********************************************************************/
	
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryCloseDofD("CONTAINER_GRID", "CONTAINER_DOD_GRID",
				ImportExportApplicationContainerDetailEBean.class.getName(), ImportExportApplicationDODEBean.class.getName(),
				"containerDOD", request);
		return "parent";
	}
	
	
	public ImportExportApplicationContainerDetailEBean getBean() {
		return bean;
	}

	public void setBean(ImportExportApplicationContainerDetailEBean bean) {
		this.bean = bean;
	}

	public ImportExportApplicationDODEBean getContainerDODBean() {
		return containerDODBean;
	}

	public void setContainerDODBean(ImportExportApplicationDODEBean containerDODBean) {
		this.containerDODBean = containerDODBean;
	}

	public ArrayList<CntCombo> getHazardousCargoDesc() {
		return hazardousCargoDesc;
	}

	public void setHazardousCargoDesc(ArrayList<CntCombo> hazardousCargoDesc) {
		this.hazardousCargoDesc = hazardousCargoDesc;
	}

	public IImportExportApplicationApprovalSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(
			IImportExportApplicationApprovalSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ArrayList<CntCombo> getApplicationTypeDesc() {
		return applicationTypeDesc;
	}

	public void setApplicationTypeDesc(ArrayList<CntCombo> applicationTypeDesc) {
		this.applicationTypeDesc = applicationTypeDesc;
	}

	public ArrayList<CntCombo> getManifestCargoTypeDesc() {
		return manifestCargoTypeDesc;
	}

	public void setManifestCargoTypeDesc(ArrayList<CntCombo> manifestCargoTypeDesc) {
		this.manifestCargoTypeDesc = manifestCargoTypeDesc;
	}

	public ArrayList<CntCombo> getExemptedDesc() {
		return exemptedDesc;
	}

	public void setExemptedDesc(ArrayList<CntCombo> exemptedDesc) {
		this.exemptedDesc = exemptedDesc;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ArrayList<CntCombo> getContainerTypeDesc() {
		return containerTypeDesc;
	}

	public void setContainerTypeDesc(ArrayList<CntCombo> containerTypeDesc) {
		this.containerTypeDesc = containerTypeDesc;
	}

	public ArrayList<CntCombo> getStatusOfGoodsDesc() {
		return statusOfGoodsDesc;
	}

	public void setStatusOfGoodsDesc(ArrayList<CntCombo> statusOfGoodsDesc) {
		this.statusOfGoodsDesc = statusOfGoodsDesc;
	}

	public ArrayList<CntCombo> getContainerStatusDesc() {
		return containerStatusDesc;
	}

	public void setContainerStatusDesc(ArrayList<CntCombo> containerStatusDesc) {
		this.containerStatusDesc = containerStatusDesc;
	}

	public ArrayList<CntCombo> getContainerCatagoryDesc() {
		return containerCatagoryDesc;
	}

	public void setContainerCatagoryDesc(ArrayList<CntCombo> containerCatagoryDesc) {
		this.containerCatagoryDesc = containerCatagoryDesc;
	}
	
}
