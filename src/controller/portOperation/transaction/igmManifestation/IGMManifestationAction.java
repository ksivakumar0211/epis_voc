package controller.portOperation.transaction.igmManifestation;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.vesselAssesmentOfCharge.CalinvVCNViewEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;

import model.portOperation.transaction.igmManifestation.IGMManifestationCargoDetailEBean;
import model.portOperation.transaction.igmManifestation.IGMManifestationContainerDetailEBean;
import model.portOperation.transaction.igmManifestation.IGMManifestationHeaderEBean;
import model.portOperation.transaction.igmManifestation.IIGMManifestationSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;
import model.vessel.master.vesselType.VesselTypeEBean;
import controller.common.pageControl.CntCombo;
import controller.portOperation.transaction.igm.IGMAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class IGMManifestationAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	IIGMManifestationSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> sameBottomCargoDesc;
	private ArrayList<CntCombo> shipStoresDeclartionDesc;
	private ArrayList<CntCombo> crewListDesc;
	private ArrayList<CntCombo> passengerListDesc;
	private ArrayList<CntCombo> crewEffectDeclarationDesc;
	private ArrayList<CntCombo> maritimeDeclarationDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> socFlagDesc;
	private ArrayList<CntCombo> containerStatusDesc;
	
	private IGMManifestationHeaderEBean bean;
	private IGMManifestationCargoDetailEBean cargoBean;
	private IGMManifestationContainerDetailEBean containerBean;
	
		
	public IGMManifestationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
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
	public String populateDropDown() {
		sameBottomCargoDesc = new ArrayList<CntCombo>();
		shipStoresDeclartionDesc = new ArrayList<CntCombo>();
		crewListDesc = new ArrayList<CntCombo>();
		passengerListDesc = new ArrayList<CntCombo>();
		crewEffectDeclarationDesc = new ArrayList<CntCombo>();
		maritimeDeclarationDesc = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();
		socFlagDesc = new ArrayList<CntCombo>();
		containerStatusDesc = new ArrayList<CntCombo>();
		
		sameBottomCargoDesc.add(new CntCombo("N", "No"));
		sameBottomCargoDesc.add(new CntCombo("Y", "Yes")); 
		
		shipStoresDeclartionDesc.add(new CntCombo("N", "No"));
		shipStoresDeclartionDesc.add(new CntCombo("Y", "Yes")); 
		
		crewListDesc.add(new CntCombo("N", "No"));
		crewListDesc.add(new CntCombo("Y", "Yes")); 
		
		passengerListDesc.add(new CntCombo("N", "No"));
		passengerListDesc.add(new CntCombo("Y", "Yes")); 
		
		crewEffectDeclarationDesc.add(new CntCombo("N", "No"));
		crewEffectDeclarationDesc.add(new CntCombo("Y", "Yes")); 
		
		maritimeDeclarationDesc.add(new CntCombo("N", "No"));
		maritimeDeclarationDesc.add(new CntCombo("Y", "Yes")); 
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit")); 
		
		socFlagDesc.add(new CntCombo("N", "No"));
		socFlagDesc.add(new CntCombo("Y", "Yes")); 
		
		containerStatusDesc.add(new CntCombo("NOR", "Normal"));
		containerStatusDesc.add(new CntCombo("REF", "Reffer"));
		
		return null;
	}

	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.transaction.igm.IIGMSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IIGMManifestationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("IGMManifestationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IIGMManifestationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
	/*	String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
			//ControllerUtil.setShowPageGridData(request,null,ret,IGMManifestationHeaderEBean.class.getName());
			ControllerUtil.setShowPageGridData(request,null,ret,IGMManifestationCargoDetailEBean.class.getName());*/
		ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM Manifestation.Show");
		return "show";
		
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		IGMManifestationHeaderEBean igm = (IGMManifestationHeaderEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		
		if (actn != null)
		{
			((IGMManifestationAction) actn).setBean(igm);
		}
		
		/* Detail Part - Record Fetching Start. */
		ArrayList cargoList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(igm.getCargo().toArray(), IGMManifestationCargoDetailEBean.class.getName());
		ArrayList containerList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(igm.getContainer().toArray(), IGMManifestationContainerDetailEBean.class.getName());
		
		igm.setCargo(null);
		igm.setContainer(null);
		
		if (igm != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"cargoGrid",cargoList,IGMManifestationCargoDetailEBean.class.getName());			
			ControllerUtil.setShowPageGridData(request,"containerGrid",containerList,IGMManifestationContainerDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("cargoGrid", request, cargoList,actn);// M.E. ************************
		ControllerUtil.multiEntryArrangeAll("containerGrid", request, containerList,actn);// M.E. ************************
		
		/* Detail Part - Record Fetching End. */
		ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM Manifestation.Edit");

		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	//For Cargo Page starts
	/*********************************************************************
	*
	* Method Name:			onGridClickForCargo
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on CargoList page
	*
	********************************************************************/
	public String onGridClickForCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((IGMManifestationAction)actn).getCargoBean(), "cargoGrid", "bean", "cargoBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"containerGrid"};
		String ebeanClassName[]={IGMManifestationContainerDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM Manifestation.Edit");
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditCargo
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM Manifestation.Edit");
		String ret = okClickForCargo(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForCargo
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		cargoBean = ((IGMManifestationAction) actn).getCargoBean();
		
		String otherGrid[]={"containerGrid"};
		String otherEbean[]={IGMManifestationContainerDetailEBean.class.getName()};
		
		ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM Manifestation.Edit");
		if(cargoBean.getLine_no() == null || cargoBean.getLine_no().length() == 0 || cargoBean.getLine_no() == ""){
			ControllerUtil.multiEntryAddEdit(actn,cargoBean,"cargoGrid",request,
					IGMManifestationCargoDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
			((IGMManifestationAction) actn).setCargoBean(null);
			ControllerUtil.setPageSuccessMessage(request,"New Records cannot be added.");
			return "edit";
		}else{
			ControllerUtil.multiEntryAddEdit(actn,cargoBean,"cargoGrid",request,
					IGMManifestationCargoDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
			((IGMManifestationAction) actn).setCargoBean(null);
			return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
	}
	//Cargo Ends
	
	//Container Starts
	/*********************************************************************
	*
	* Method Name:			onGridClickForContainer
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on ContainerList page
	*
	********************************************************************/
	public String onGridClickForContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((IGMManifestationAction)actn).getContainerBean(), "containerGrid", "bean", "containerBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String gridIds[]={"cargoGrid"};
		String ebeanClassName[]={IGMManifestationCargoDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM Manifestation.Edit");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditContainer
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM Manifestation.Edit");
		String ret = okClickForContainer(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForContainer
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		containerBean = ((IGMManifestationAction) actn).getContainerBean();
		
		String otherGrid[]={"cargoGrid"};
		String otherEbean[]={IGMManifestationCargoDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,containerBean,"containerGrid",request,
				IGMManifestationContainerDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((IGMManifestationAction) actn).setContainerBean(null);
		ControllerUtil.setActiveTag(request, "2");
		ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM Manifestation.Edit");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	//Container Ends
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		14-MAY-2012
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
			bean = ((IGMManifestationAction) actn).getBean();
		}		
		
		IGMManifestationHeaderEBean oldBean = (IGMManifestationHeaderEBean) objLocalRemote.getByPK(new String[]{bean.getChpoi03_document_number(),bean.getChpoi03_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		
		// Cargo Details
		ArrayList cargoList = ControllerUtil.multiEntryCollectAll("cargoGrid",request);// M.E. ************************
		bean.setCargo(cargoList);

		// Container  Details
		ArrayList containerList = ControllerUtil.multiEntryCollectAll("containerGrid",request);// M.E. ************************
		bean.setContainer(containerList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"IGM Manifestation Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	
	
	public IGMManifestationCargoDetailEBean getCargoBean() {
		return cargoBean;
	}


	public void setCargoBean(IGMManifestationCargoDetailEBean cargoBean) {
		this.cargoBean = cargoBean;
	}


	public IGMManifestationContainerDetailEBean getContainerBean() {
		return containerBean;
	}


	public void setContainerBean(IGMManifestationContainerDetailEBean containerBean) {
		this.containerBean = containerBean;
	}


	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
/*		String vTask = (String) request.getParameter("task");
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Add");
			return validateAddEdit(request, response, actn,"add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddCargo")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Add");
			return validateCargoAdd(request, response, actn,"add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddContainer")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Add");
			return validateContainerAdd(request, response, actn,"add");
		}
		
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Edit");
			return validateAddEdit(request, response, actn,"edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditCargo")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Edit");
			return validateCargoAdd(request, response, actn,"edit");
		}		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditContainer")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Edit");
			return validateContainerAdd(request, response, actn,"edit");
		}*/
		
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
			bean = ((IGMManifestationAction) actn).getBean();
			
		}
		
		/* Manifest Header Validation : Start */
		if(bean.getCustom_house_code()==null || bean.getCustom_house_code().length() <= 0)
		{
			addFieldError("bean.custom_house_code", "Custom house Code is required");
			found = true;
		}
		
		if(bean.getIgm_no()==null || bean.getIgm_no().length()<=0)
		{
			addFieldError("bean.igm_no", "IGM No is required");
			found = true;
		}else{ //if(bean.getIgm_no() != null || bean.getIgm_no().length() != 0){
			try{
				Integer srlNo = Integer.parseInt(bean.getIgm_no().toString());
				if(srlNo < 0)
				{
					addFieldError("bean.igm_no", "Please Enter a positive IGM No");
					found = true;
				}
			}
			catch(Exception ex)
			{
				addFieldError("bean.igm_no", "IGM No is a Numeric Field");
				found = true;
			}
		}
		
		if(bean.getIgm_date_s()==null || bean.getIgm_date_s().length()<=0)
		{
			addFieldError("bean.igm_date_s", "IGM Date is required");
			found = true;
		}
		
		if (bean.getIgm_date_s() != null && bean.getIgm_date().after(new Date()) ) {
			addFieldError("bean.igm_date_s","IGM Date should not be After the System Date.");
			found = true;
		}
		
		if(!bean.getTotal_no_of_lines().equals("")){
			if(bean.getTotal_no_of_lines() != null || bean.getTotal_no_of_lines().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(bean.getTotal_no_of_lines().toString());
					if(srlNo < 0)
					{
						addFieldError("bean.total_no_of_lines", "Please Enter a positive Total no. of Lines");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("bean.total_no_of_lines", "Total no. of Lines is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!bean.getLight_house_dues().equals("")){
			if(bean.getLight_house_dues() != null || bean.getLight_house_dues().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(bean.getLight_house_dues().toString());
					if(srlNo < 0)
					{
						addFieldError("bean.light_house_dues", "Please Enter a positive Light house dues");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("bean.light_house_dues", "Light house dues is a Numeric Field");
					found = true;
				}
			}
		}
		/* Manifest Header Validation : End */
		
		if (found)
		{	
			try {
				String gridIds[]={"containerGrid","cargoGrid"};
				String ebeanClassName[]={IGMContainerDetailEBean.class.getName(),
						IGMCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//ControllerUtil.setActiveTag(request, "1");
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
	
	}
	
	/*********************************************************************
	*
	* Method Name:			validateCargoAdd
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateCargoAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn,String page) 
	{
		boolean found = false;
		if (actn != null)
		{
			bean=((IGMManifestationAction) actn).getBean();
			cargoBean = ((IGMManifestationAction) actn).getCargoBean();
		}
		
		if(cargoBean.getLine_no()==null || cargoBean.getLine_no().trim().length() <= 0 )
		{
			addFieldError("cargoBean.line_no", "Line No is required");
			found = true;
		}
		else
		{
			try
			{
				Double line_no = Double.parseDouble(cargoBean.getLine_no().toString());
				if(line_no > 99999.999)
				{
					addFieldError("cargoBean.line_no", "Line No is a Numeric Field");
					found = true;
				}
			}
			catch(Exception ex)
			{
				addFieldError("cargoBean.line_no", "Line No is a Numeric Field");
				found = true;
			}
		}
		
		if(cargoBean.getBl_no()==null || cargoBean.getBl_no().length() <= 0)
		{
			addFieldError("cargoBean.bl_no", "B/L No is required");
			found = true;
		}
		
		if(cargoBean.getBl_date_s()==null || cargoBean.getBl_date_s().length() <= 0)
		{
			addFieldError("cargoBean.bl_date_s", "B/L Date is required");
			found = true;
		}
		
		if(!cargoBean.getBl_date_s().equals("")){
		if (cargoBean.getBl_date() != null && cargoBean.getBl_date().after(new Date()) ) {
			addFieldError("cargoBean.bl_date_s","B/L Date should not be After the System Date.");
			found = true;
		}
		}
		
		if(!cargoBean.getHouse_bl_date_s().equals("")){
			if (cargoBean.getHouse_bl_date() != null && cargoBean.getHouse_bl_date().after(new Date()) ) {
				addFieldError("cargoBean.house_bl_date_s","House B/L Date should not be After the System Date.");
				found = true;
			}
		}
		
		if(!cargoBean.getNumber_of_packages().equals("")){
			if(cargoBean.getNumber_of_packages() != null || cargoBean.getNumber_of_packages().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(cargoBean.getNumber_of_packages().toString());
					if(srlNo < 0)
					{
						addFieldError("cargoBean.number_of_packages", "Please Enter a positive Number of Packages");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("cargoBean.number_of_packages", "Number of Packages is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!cargoBean.getGross_weight().equals("")){
			if(cargoBean.getGross_weight() != null || cargoBean.getGross_weight().length() != 0 ){
				try{
					Integer srlNo = Integer.parseInt(cargoBean.getGross_weight().toString());
					if(srlNo < 0)
					{
						addFieldError("cargoBean.gross_weight", "Please Enter a positive Gross Weight");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("cargoBean.gross_weight", "Gross Weight is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!cargoBean.getGross_volume().equals("")){
			if(cargoBean.getGross_volume() != null || cargoBean.getGross_volume().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(cargoBean.getGross_volume().toString());
					if(srlNo < 0)
					{
						addFieldError("cargoBean.gross_volume", "Please Enter a positive Gross Volume");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("cargoBean.gross_volume", "Gross Volume is a Numeric Field");
					found = true;
				}
			}
		}
		
		
		
		if (found)
		{	
			ControllerUtil.setActiveTag(request, "1");
			
			try {
				String gridIds[]={"containerGrid","cargoGrid"};
				String ebeanClassName[]={IGMContainerDetailEBean.class.getName(),
						IGMCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return (Object) new Object[] { page, getFieldErrors() };
		}
		else
		{
			return null;
		}
		

	}
	
	/*********************************************************************
	*
	* Method Name:			validateContainerAdd
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateContainerAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn,String page) 
	{
		boolean found = false;
		if (actn != null)
		{
			bean=((IGMManifestationAction) actn).getBean();
			containerBean = ((IGMManifestationAction) actn).getContainerBean();
		}
		
		if(containerBean.getLine_no()==null || containerBean.getLine_no().trim().length() <= 0 )
		{
			addFieldError("containerBean.line_no", "Line No is required");
			found = true;
		}
		else
		{
			try
			{
				Double line_no = Double.parseDouble(containerBean.getLine_no().toString());
				if(line_no > 99999.999)
				{
					addFieldError("containerBean.line_no", "Line No is a Numaric Field");
					found = true;
				}
			}
			catch(Exception ex)
			{
				addFieldError("containerBean.line_no", "Line No is a Numaric Field");
				found = true;
			}
		}
		
		if(!containerBean.getSub_line_no().equals("")){
			if(containerBean.getSub_line_no() != null || containerBean.getSub_line_no().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(containerBean.getSub_line_no().toString());
					if(srlNo < 0)
					{
						addFieldError("containerBean.sub_line_no", "Please Enter a positive Sub Line No");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("containerBean.sub_line_no", "Sub Line No is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(containerBean.getContainer_no()==null || containerBean.getContainer_no().length() <= 0)
		{
			addFieldError("containerBean.container_no", "Container no is required");
			found = true;
		}
		
		if(!containerBean.getTotal_no_of_packages_in_cont().equals("")){
			if(containerBean.getTotal_no_of_packages_in_cont() != null || containerBean.getTotal_no_of_packages_in_cont().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(containerBean.getTotal_no_of_packages_in_cont().toString());
					if(srlNo < 0)
					{
						addFieldError("containerBean.total_no_of_packages_in_cont", "Please Enter a positive Tot no. of Pack in Container ");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("containerBean.total_no_of_packages_in_cont", "Tot no. of Pack in Container is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!containerBean.getContainer_weight().equals("")){
			if(containerBean.getContainer_weight() != null || containerBean.getContainer_weight().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(containerBean.getContainer_weight().toString());
					if(srlNo < 0)
					{
						addFieldError("containerBean.container_weight", "Please Enter a positive Container weight ");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("containerBean.container_weight", "Container weight is a Numeric Field");
					found = true;
				}
			}
		}
		
		if (found)
		{	
			ControllerUtil.setActiveTag(request, "2");
			
			try {
				String gridIds[]={"containerGrid","cargoGrid"};
				String ebeanClassName[]={IGMContainerDetailEBean.class.getName(),
						IGMCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return (Object) new Object[] { page, getFieldErrors() };
		}
		else
		{
			return null;
		}
		

	}
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) {
		// TODO Auto-generated method stub
		return null;
	}
	
	//LookUps starts
	/*********************************************************************
	*
	* Method Name:			lookUpShippingAgent
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpShippingAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpShippingAgent(null);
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
	* Method Name:			lookUpPortOfArrival
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpPortOfArrival(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPortOfArrival(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLastPortCalled
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpLastPortCalled(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLastPortCalled(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPcpl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpPcpl(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPcpl(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpPcpllpc
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpPcpllpc(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPcpllpc(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselType
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpVesselType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselType(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLoadPort
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpLoadPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLoadPort(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpDestPort
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpDestPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpDestPort(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpDestPort
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargoNature(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoNature(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargo(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVCN
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the VCN lookup table.
	*
	********************************************************************/
	
	public String lookupVCN(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVCNLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CalinvVCNViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	//LookUps ends
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String line_no = request.getParameter("line_no_rs");
		String igm_no = request.getParameter("igm_no_rs");
		String igm_date_s = request.getParameter("igm_date_s_rs");
		String marks_of_numbers = request.getParameter("marks_of_numbers_rs");
		String goods_description = request.getParameter("goods_description_rs");
		
		if(line_no == null)
		{
			line_no = "";
		}
		if(igm_no == null)
		{
			igm_no = "";
		}
		if(igm_date_s == null)
		{
			igm_date_s = "";
		}
		if(marks_of_numbers == null)
		{
			marks_of_numbers = "";
		}
		if(goods_description == null)
		{
			goods_description = "";
		}
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				line_no,
				igm_no,
				igm_date_s,
				marks_of_numbers,
				goods_description,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,IGMManifestationCargoDetailEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Transaction.IGMManifestation.Show");
		
		return "show"; // Forward name

	}
	
	public IIGMManifestationSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IIGMManifestationSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ArrayList<CntCombo> getSameBottomCargoDesc() {
		return sameBottomCargoDesc;
	}

	public void setSameBottomCargoDesc(ArrayList<CntCombo> sameBottomCargoDesc) {
		this.sameBottomCargoDesc = sameBottomCargoDesc;
	}

	public ArrayList<CntCombo> getShipStoresDeclartionDesc() {
		return shipStoresDeclartionDesc;
	}

	public void setShipStoresDeclartionDesc(
			ArrayList<CntCombo> shipStoresDeclartionDesc) {
		this.shipStoresDeclartionDesc = shipStoresDeclartionDesc;
	}

	public ArrayList<CntCombo> getCrewListDesc() {
		return crewListDesc;
	}

	public void setCrewListDesc(ArrayList<CntCombo> crewListDesc) {
		this.crewListDesc = crewListDesc;
	}

	public ArrayList<CntCombo> getPassengerListDesc() {
		return passengerListDesc;
	}

	public void setPassengerListDesc(ArrayList<CntCombo> passengerListDesc) {
		this.passengerListDesc = passengerListDesc;
	}

	public ArrayList<CntCombo> getCrewEffectDeclarationDesc() {
		return crewEffectDeclarationDesc;
	}

	public void setCrewEffectDeclarationDesc(
			ArrayList<CntCombo> crewEffectDeclarationDesc) {
		this.crewEffectDeclarationDesc = crewEffectDeclarationDesc;
	}

	public ArrayList<CntCombo> getMaritimeDeclarationDesc() {
		return maritimeDeclarationDesc;
	}

	public void setMaritimeDeclarationDesc(
			ArrayList<CntCombo> maritimeDeclarationDesc) {
		this.maritimeDeclarationDesc = maritimeDeclarationDesc;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ArrayList<CntCombo> getSocFlagDesc() {
		return socFlagDesc;
	}

	public void setSocFlagDesc(ArrayList<CntCombo> socFlagDesc) {
		this.socFlagDesc = socFlagDesc;
	}


	public IGMManifestationHeaderEBean getBean() {
		return bean;
	}

	public void setBean(IGMManifestationHeaderEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getContainerStatusDesc() {
		return containerStatusDesc;
	}

	public void setContainerStatusDesc(ArrayList<CntCombo> containerStatusDesc) {
		this.containerStatusDesc = containerStatusDesc;
	}
	
}
