package controller.portOperation.agent.application.importExportApplication;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.agent.application.importExportApplication.IImportExportApplicationSBeanGeneric;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationConventionalDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.master.containerISOCode.ContainerISOCodeEBean;
import model.portOperation.master.containerLoad.ContainerLoadEBean;
import model.portOperation.master.exemption.ExemptionEBean;
import model.portOperation.master.pcsPackageType.PCSPackageTypeEBean;
import model.portOperation.master.wharfageRateMaster.WharfageRateMasterEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;
import model.vessel.master.vesselNo.VesselNoEBean;
import model.view.PortVesselInfoViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ImportExportApplicationAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;

	IImportExportApplicationSBeanGeneric objLocalRemote = null;
	private ImportExportApplicationHeaderEBean bean;
	private Date sysDate=new Date();
	
	private static final String  ADD_PAGE_NAME="Port Operation.Application.Import Export Application.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Application.Import Export Application.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Application.Import Export Application.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Application.Import Export Application.Show";	
	private static final String CH_OF_VSL_SHOW_PAGE_NAME="Port Operation.Application.Change of Vessel.Show";	
	private static final String CH_OF_VSL_EDIT_PAGE_NAME="Port Operation.Application.Change of Vessel.Edit";
	
	private ArrayList<CntCombo> applicationTypeDesc;
	private ArrayList<CntCombo> manifestCargoTypeDesc;
	private ArrayList<CntCombo> exemptedDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> hazardousCargoDesc;
	private ArrayList<CntCombo> containerTypeDesc;
	private ArrayList<CntCombo> statusOfGoodsDesc;
	private ArrayList<CntCombo> containerStatusDesc;
	private ArrayList<CntCombo> containerCatagoryDesc;
	private ArrayList<CntCombo> tradeTypeDesc;
	private ArrayList<CntCombo> cargoCategoryDesc;
	private ArrayList<CntCombo> containerLengthList;
	private ArrayList<CntCombo> shipStoreList;
	
	public ImportExportApplicationAction() 
	{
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
		tradeTypeDesc = new ArrayList<CntCombo>();
		cargoCategoryDesc = new ArrayList<CntCombo>();
		containerLengthList = new ArrayList<CntCombo>();
		shipStoreList = new ArrayList<CntCombo>();
		
		applicationTypeDesc.add(new CntCombo("I", "Import"));
		applicationTypeDesc.add(new CntCombo("E", "Export")); 
		applicationTypeDesc.add(new CntCombo("T", "Transhipment")); 
		
		manifestCargoTypeDesc.add(new CntCombo("CON", "Conventional"));
		manifestCargoTypeDesc.add(new CntCombo("CNT", "Container")); 
		//manifestCargoTypeDesc.add(new CntCombo("COM", "Combi")); 
		
		exemptedDesc.add(new CntCombo("N", "No")); 
		exemptedDesc.add(new CntCombo("Y", "Yes"));
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit")); 
		
		hazardousCargoDesc.add(new CntCombo("N", "No")); 
		hazardousCargoDesc.add(new CntCombo("Y", "Yes"));
		
		containerTypeDesc.add(new CntCombo("Y", "Yes"));
		containerTypeDesc.add(new CntCombo("N", "No")); 
		
		statusOfGoodsDesc.add(new CntCombo("GP", "GP"));
		statusOfGoodsDesc.add(new CntCombo("DG", "DG")); 
		
		containerStatusDesc.add(new CntCombo("F", "Full"));
		containerStatusDesc.add(new CntCombo("L", "Load")); 
		containerStatusDesc.add(new CntCombo("E", "Empty"));
		
		containerCatagoryDesc.add(new CntCombo("OWC", "OWC"));
		containerCatagoryDesc.add(new CntCombo("SOC", "SOC")); 
		
		tradeTypeDesc.add(new CntCombo("F", "Foreign"));
		tradeTypeDesc.add(new CntCombo("C", "Costal")); 
		
		cargoCategoryDesc.add(new CntCombo("D", "Dry Bulk"));
		cargoCategoryDesc.add(new CntCombo("B", "Break Bulk")); 
		cargoCategoryDesc.add(new CntCombo("L", "Liquid Bulk"));
		
		containerLengthList.add(new CntCombo("20", "20"));
		containerLengthList.add(new CntCombo("40", "40"));
		containerLengthList.add(new CntCombo("45", "45"));
		containerLengthList.add(new CntCombo("48", "48"));
		containerLengthList.add(new CntCombo("53", "53"));
		
		shipStoreList.add(new CntCombo("N", "No")); 
		shipStoreList.add(new CntCombo("Y", "Yes"));
		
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
	
	private IImportExportApplicationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ImportExportApplicationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IImportExportApplicationSBeanGeneric) obj;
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddConventional")) 
		{
			return validateConventional(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditConventional")) 
		{
			return validateConventional(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddContainer")) 
		{
			return validateContainer(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditContainer")) 
		{
			return validateContainer(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSaveChangeOfVessel")) 
		{
			return validateChangeOfVessel(request, response, actn, "editChangeOfVessel");
		}
		
		return null;
	}

	private Object validateChangeOfVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((ImportExportApplicationAction) actn).getBean();
		}
		
		if (bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().length() <= 0) 
		{
			addFieldError("bean.vessel_no","New Vessel No. is required");
			found = true;
		}
		else
		{
			if(bean.getVessel_no().equals(bean.getOld_vessel_no()))
			{
				addFieldError("bean.vessel_no","New Vessel No. cannot be equal to Old Vessel No.");
				found = true;
			}
		}
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		this.enableChangeOfVesselMode(request);
		if (found)
		{	
			try {
				
				String gridIds[]={"CONVENTIONAL_GRID","CONTAINER_GRID"};
				String ebeanClassName[]={ImportExportApplicationConventionalDetailEBean.class.getName(),
						ImportExportApplicationContainerDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				//  Auto-generated catch block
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
	* Method Name:			validateContainer
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		
		if (actn != null)
		{
			contBean = ((ImportExportApplicationAction) actn).getContBean();
		}
		String chkFldErrMsg=ValidateUtil.chkFld(contBean.getContainer_no(), "Container No", "M");
//		if (chkFldErrMsg != null) {
//			addFieldError("contBean.container_no",chkFldErrMsg);
//			found = true;
//		}
//		else
//		{
//			String ret = (String) objLocalRemote.validateContainer(contBean.getContainer_no());
//			if(ret.equals("0"))
//			{
//				addFieldError("contBean.container_no","Container No. must be of 11 characters");
//				found = true;
//			}
//		}
		
//		chkFldErrMsg=ValidateUtil.chkFld(contBean.getCtr_load_name(), "Loaded container type", "M");
//		if (chkFldErrMsg != null) {
//			addFieldError("contBean.ctr_load_name",chkFldErrMsg);
//			found = true;
//		}
//		if (contBean.getCtr_load_name()== null || contBean.getCtr_load_name().equals("") || contBean.getCtr_load_name().length() <= 0) 
//		{
//			addFieldError("contBean.ctr_load_name","Loaded container type is required");
//			found = true;
//		}
		
//		chkFldErrMsg=ValidateUtil.chkFld(contBean.getContainer_iso_name(), "Container Code", "M");
//		if (chkFldErrMsg != null) {
//			addFieldError("contBean.container_iso_name",chkFldErrMsg);
//			found = true;
//		}
//		if (contBean.getContainer_iso_name()== null || contBean.getContainer_iso_name().equals("") || contBean.getContainer_iso_name().length() <= 0) 
//		{
//			addFieldError("contBean.container_iso_name","Container Code is required");
//			found = true;
//		}
		
		if (contBean.getTrade_type().equals("F")) 
		{
			if (bean.getPurpose().equals("I")) {
				chkFldErrMsg = ValidateUtil.chkFld(contBean.getLine_no(),
						"Line No", "MPI#4");
				if (chkFldErrMsg != null) {
					addFieldError("contBean.line_no", chkFldErrMsg);
					found = true;
				}
			}
			if (bean.getPurpose().equals("I")) {
				chkFldErrMsg = ValidateUtil.chkFld(contBean.getSub_line_no(),
						"Sub Line No", "MPI#4");
				if (chkFldErrMsg != null) {
					addFieldError("contBean.sub_line_no", chkFldErrMsg);
					found = true;
				}
			}
			if (bean.getPurpose().equals("I")) {
				chkFldErrMsg = ValidateUtil.chkFld(contBean.getIgm_no(),
						"IGM No", "MPI#7");
				if (chkFldErrMsg != null) {
					addFieldError("contBean.igm_no", chkFldErrMsg);
					found = true;
				}
			}
			if (bean.getPurpose().equals("I")) {
				chkFldErrMsg = ValidateUtil.chkFld(contBean.getIgm_date(),
						"IGM Date", "MD$LCD", null, null);
				if (chkFldErrMsg != null) {
					addFieldError("contBean.igm_date_s", chkFldErrMsg);
					found = true;
				}
			}
			if (bean.getPurpose().equals("E")) {
				chkFldErrMsg = ValidateUtil.chkFld(contBean.getSb_no(),
						"Shipping Bill No", "MPI#7");
				if (chkFldErrMsg != null) {
					addFieldError("contBean.sb_no", chkFldErrMsg);
					found = true;
				}
			}
			if (bean.getPurpose().equals("E")) {
				chkFldErrMsg = ValidateUtil.chkFld(contBean.getSb_date(),
						"Shipping Bill Date", "MD$LCD", null, null);
				if (chkFldErrMsg != null) {
					addFieldError("contBean.sb_date_s", chkFldErrMsg);
					found = true;
				}
			}
		}
		if (contBean.getTrade_type().equals("C")) 
		{
			chkFldErrMsg=ValidateUtil.chkFld(contBean.getCus_dec_id(), "Custom Declearation Document Id", "M");
			if (chkFldErrMsg != null) {
				addFieldError("contBean.cus_dec_id",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(contBean.getCus_dec_doc_dt(), "Custom Declearation Document Date", "MDT$LCD",null,null);
			if (chkFldErrMsg != null) {
				addFieldError("contBean.cus_dec_doc_dt_s",chkFldErrMsg);
				found = true;
			}
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(contBean.getCnt_len(), "Container Length", "MPI#2");
		if (chkFldErrMsg != null) {
			addFieldError("contBean.cnt_len",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(contBean.getQty_tons(), "Number of Containers", "MP1#7");
		if (chkFldErrMsg != null) {
			addFieldError("contBean.qty_tons",chkFldErrMsg);
			found = true;
		}
		
//		if(contBean.getCnt_len().length() > 0)
//		{
//			try {
//				int i=Integer.parseInt(contBean.getCnt_len());
//				if(i<1 || i>9999)
//				{
//					addFieldError("contBean.cnt_len","Container Length should be between 1 - 99");
//					found = true;
//				}
//			} catch (NumberFormatException e) {
//				addFieldError("contBean.cnt_len","Container Length should be between 1 - 99");
//				found = true;
//			}
//		}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CONTAINER_GRID","CONVENTIONAL_GRID"};
				String ebeanClassName[]={ImportExportApplicationContainerDetailEBean.class.getName(),
						ImportExportApplicationConventionalDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "2");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}

	}

	/*********************************************************************
	*
	* Method Name:			validateConventional
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateConventional(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		
		if (actn != null)
		{
			convBean = ((ImportExportApplicationAction) actn).getConvBean();
		}
		String adveloramFlag="N";
		String chkFldErrMsg=ValidateUtil.chkFld(convBean.getCargo_name(), "Cargo", "M");
		if (chkFldErrMsg != null) {
			addFieldError("convBean.cargo_name",chkFldErrMsg);
			found = true;
		}
		else
		{
			adveloramFlag=(String) objLocalRemote.getAdveloramFlagDesc(convBean.getCargo_cd());
		}
//		if (convBean.getCargo_name()== null || convBean.getCargo_name().equals("") || convBean.getCargo_name().length() <= 0) 
//		{
//			addFieldError("convBean.cargo_name","Cargo is required");
//			found = true;
//		}
		
//		chkFldErrMsg=ValidateUtil.chkFld(convBean.getConsignor_name(), "Consignor Name", "M");
//		if (chkFldErrMsg != null) {
//			addFieldError("convBean.consignor_name",chkFldErrMsg);
//			found = true;
//		}
		
//		if (convBean.getConsignor_name()== null || convBean.getConsignor_name().equals("") || convBean.getConsignor_name().length() <= 0) 
//		{
//			addFieldError("convBean.consignor_name","Consignor Name is required");
//			found = true;
//		}
		
		chkFldErrMsg=ValidateUtil.chkFld(convBean.getQuantity_weight(), "Quantity", "PF#12,3");
		if (chkFldErrMsg != null) {
			addFieldError("convBean.quantity_weight",chkFldErrMsg);
			found = true;
		}
		if(convBean.getQuantity_weight().length() > 0)
		{
			chkFldErrMsg=ValidateUtil.chkFld(convBean.getQuantity_uom_name(), "Quantity UOM", "M");
			if (chkFldErrMsg != null) {
				addFieldError("convBean.quantity_uom_name",chkFldErrMsg);
				found = true;
			}
		}
		
		if(convBean.getQuantity_uom_name().length() > 0)
		{
			chkFldErrMsg=ValidateUtil.chkFld(convBean.getQuantity_weight(), "Quantity", "MPF#12,3");
			if (chkFldErrMsg != null) {
				addFieldError("convBean.quantity_weight",chkFldErrMsg);
				found = true;
			}
		}
		
//		if(convBean.getQuantity_weight().length() > 0)
//		{	
//			try {
//				Double q=Double.parseDouble(convBean.getQuantity_weight());
//				if(q>1000000000 || q<1)
//				{
//					addFieldError("convBean.quantity_weight","Quantity should be between 1 - 999999999.999");
//					found = true;
//				}
//					
//			} catch (NumberFormatException e) {
//				addFieldError("convBean.quantity_weight","Quantity should be between 1 - 999999999.999");
//				found = true;
//			}
//			
//			if (convBean.getQuantity_uom_name()== null || convBean.getQuantity_uom_name().equals("") || convBean.getQuantity_uom_name().length() <= 0) 
//			{
//				addFieldError("convBean.quantity_uom_name","Quantity UOM is required");
//				found = true;
//			}
//		}
		
			
			if (convBean.getCargo_category().equals("B")) 
			{
				chkFldErrMsg = ValidateUtil.chkFld(	convBean.getNo_of_packages(), "No of Packages", "MPF#12,3");
				if (chkFldErrMsg != null) 
				{
					addFieldError("convBean.no_of_packages", chkFldErrMsg);
					found = true;
				}
				chkFldErrMsg=ValidateUtil.chkFld(convBean.getPackage_name(), "Package Name", "M");
				if (chkFldErrMsg != null) {
					addFieldError("convBean.package_name",chkFldErrMsg);
					found = true;
				}
			}
//			try {
//				Double q=Double.parseDouble(convBean.getNo_of_packages());
//				if(q>1000000000 || q<1)
//				{
//					addFieldError("convBean.no_of_packages","No of Packages should be between 1 - 999999999.999");
//					found = true;
//				}
//					
//			} catch (NumberFormatException e) {
//				addFieldError("convBean.no_of_packages","No of Packages should be between 1 - 999999999.999");
//				found = true;
//			}
//		if(convBean.getNo_of_packages().length() > 0)
//		{	
//			chkFldErrMsg=ValidateUtil.chkFld(convBean.getPackage_name(), "Package Name", "M");
//			if (chkFldErrMsg != null) {
//				addFieldError("convBean.package_name",chkFldErrMsg);
//				found = true;
//			}
////			if (convBean.getPackage_name()== null || convBean.getPackage_name().equals("") || convBean.getPackage_name().length() <= 0) 
////			{
////				addFieldError("convBean.package_name","Package Name is required");
////				found = true;
////			}
//		}
		
		if (convBean.getTrade_type().equals("F")) 
		{
			if (bean.getPurpose().equals("I")) {
				chkFldErrMsg = ValidateUtil.chkFld(convBean.getLine_no(),
						"Line No", "PI#4");
				if (chkFldErrMsg != null) {
					addFieldError("convBean.line_no", chkFldErrMsg);
					found = true;
				}
			}
			if (bean.getPurpose().equals("I")) {
				chkFldErrMsg = ValidateUtil.chkFld(convBean.getSub_line_no(),
						"Sub Line No", "PI#4");
				if (chkFldErrMsg != null) {
					addFieldError("convBean.sub_line_no", chkFldErrMsg);
					found = true;
				}
			}
			if (bean.getPurpose().equals("I")) {
				chkFldErrMsg = ValidateUtil.chkFld(convBean.getIgm_no(),
						"IGM No", "PI#7");
				if (chkFldErrMsg != null) {
					addFieldError("convBean.igm_no", chkFldErrMsg);
					found = true;
				}

			}
			if (bean.getPurpose().equals("I")) {
				chkFldErrMsg = ValidateUtil.chkFld(convBean.getIgm_date(),
						"IGM Date", "D$LCD", null, null);
				if (chkFldErrMsg != null) {
					addFieldError("convBean.igm_date_s", chkFldErrMsg);
					found = true;
				}
			}
		
		
			if(bean.getPurpose().equals("E"))
			{
				chkFldErrMsg=ValidateUtil.chkFld(convBean.getSb_no(), "Shipping Bill No", "PI#7");
				if (chkFldErrMsg != null) {
					addFieldError("convBean.sb_no",chkFldErrMsg);
					found = true;
				}
			}
			
			if(bean.getPurpose().equals("E"))
			{
				chkFldErrMsg=ValidateUtil.chkFld(convBean.getSb_date(), "Shipping Date", "DT$LCD",null,null);
				if (chkFldErrMsg != null) {
					addFieldError("convBean.sb_date_s",chkFldErrMsg);
					found = true;
				}
			}
		}
		if (convBean.getTrade_type().equals("C")) 
		{
			chkFldErrMsg=ValidateUtil.chkFld(convBean.getCus_dec_id(), "Custom Declearation Document Id", "M");
			if (chkFldErrMsg != null) {
				addFieldError("convBean.cus_dec_id",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(convBean.getCus_dec_doc_dt(), "Custom Declearation Document Date", "MDT$LCD",null,null);
			if (chkFldErrMsg != null) {
				addFieldError("convBean.cus_dec_doc_dt_s",chkFldErrMsg);
				found = true;
			}
		}
		
		
		if(adveloramFlag.equals("N"))
		{
			chkFldErrMsg=ValidateUtil.chkFld(convBean.getFob_cif(), "FOB/CIF", "PF#12,2");
			if (chkFldErrMsg != null) {
				addFieldError("convBean.fob_cif",chkFldErrMsg);
				found = true;
			}
		}
		else
		{
			chkFldErrMsg=ValidateUtil.chkFld(convBean.getFob_cif(), "FOB/CIF", "MPF#12,2");
			if (chkFldErrMsg != null) {
				addFieldError("convBean.fob_cif",chkFldErrMsg);
				found = true;
			}
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(convBean.getQty_tons(), "Quantity (In Tons)", "PF#14,3");
		if (chkFldErrMsg != null) {
			addFieldError("convBean.qty_tons",chkFldErrMsg);
			found = true;
		}
		
//		if(convBean.getFob_cif().length() > 0)
//		{
//			try {
//				int i=Integer.parseInt(convBean.getFob_cif());
//				if(i<1 || i>99999)
//				{
//					addFieldError("convBean.fob_cif","FOB/CIF value should be between 1 - 99999");
//					found = true;
//				}
//			} catch (NumberFormatException e) {
//				addFieldError("convBean.fob_cif","FOB/CIF value should be between 1 - 99999");
//				found = true;
//			}
//		}
		
		
		
		
			
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CONTAINER_GRID","CONVENTIONAL_GRID"};
				String ebeanClassName[]={ImportExportApplicationContainerDetailEBean.class.getName(),
						ImportExportApplicationConventionalDetailEBean.class.getName()};
				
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
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((ImportExportApplicationAction) actn).getBean();
		}
		
		if (bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().length() <= 0) 
		{
			addFieldError("bean.vessel_no","Vessel No. is required");
			found = true;
		}
		
//		if (bean.getApplication_date_s() == null || bean.getApplication_date_s().equals("") || bean.getApplication_date_s().length() <= 0) 
//		{
//			addFieldError("bean.application_date_s","Application Date is required");
//			found = true;
//		}
//		if (bean.getApplication_date() != null)
//		{
//			Date appDate=bean.getApplication_date();
//			int diff=appDate.compareTo(sysDate);
//			if(diff>0)
//			{
//				addFieldError("bean.application_date_s","Application Date can not be greater than System Date");
//				found = true;
//			}
//		}
		
	
		
		
		
		
//		if (bean.getParty_name() == null || bean.getParty_name().equals("") || bean.getParty_name().length() <= 0) 
//		{
//			addFieldError("bean.party_name","Importer / Exporter Name is required");
//			found = true;
//		}
		
		
		
		
//		if(bean.getShip_store_flag().equals("N"))
//		{
			if (bean.getParty_cd() == null || bean.getParty_cd().length() <= 0) {
				addFieldError("bean.cargo_handling_agent_name","Custom House Agent is Required.");
				found = true;
			}
//		}
		if(bean.getExempted().equals("Y"))
		{
			if (bean.getExem_reason_name() == null || bean.getExem_reason_name().equals("") || bean.getExem_reason_name().length() <= 0) 
			{
				addFieldError("bean.exem_reason_name","Exemption Reason is required");
				found = true;
			}
		}
		
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CONVENTIONAL_GRID","CONTAINER_GRID"};
				String ebeanClassName[]={ImportExportApplicationConventionalDetailEBean.class.getName(),
						ImportExportApplicationContainerDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				//  Auto-generated catch block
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
	* Method Name:			add
	* Date of Creation:		03-MAY-2012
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
		bean= new ImportExportApplicationHeaderEBean();
		bean.setApplication_date(new Date());
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		03-MAY-2012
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
			bean = ((ImportExportApplicationAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		@SuppressWarnings("rawtypes")
		ArrayList convList =ControllerUtil.multiEntryCollectAll("CONVENTIONAL_GRID",request);// M.E. ************************
		@SuppressWarnings("rawtypes")
		ArrayList contList =ControllerUtil.multiEntryCollectAll("CONTAINER_GRID",request);// M.E. ************************
		bean.setConventional(convList);// M.E. ************************
		bean.setContainer(contList);// M.E. ************************

		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Import/Export Application Added Successfully <b>"+((String[])ret)[1]+"</b>");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"CONTAINER_GRID","CONVENTIONAL_GRID"};
				String ebeanClassName[]={ImportExportApplicationContainerDetailEBean.class.getName(),
						ImportExportApplicationConventionalDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		
		((ImportExportApplicationAction) actn).setBean(null);
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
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
	
	@SuppressWarnings( "rawtypes")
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
		ImportExportApplicationHeaderEBean ret = (ImportExportApplicationHeaderEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
			((ImportExportApplicationAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Conventional Tab
		ArrayList conventional = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getConventional().toArray(), ImportExportApplicationConventionalDetailEBean.class.getName());
		ret.setConventional(null);

		// Container Tab
		ArrayList container = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getContainer().toArray(), ImportExportApplicationContainerDetailEBean.class.getName());
		ret.setContainer(null);

/*********************************************************** DOD PART BLOCKED ************************************************************	
		// Container DOD Tab
		if(container != null)
		{
			for(int i = 0; i < container.size(); i++)
			{
				ImportExportApplicationContainerDetailEBean cont = (ImportExportApplicationContainerDetailEBean)container.get(i);
				ArrayList contDODList= (ArrayList)ModelUtil.getArrayListFromPersistanceBag(cont.getContainerDOD().toArray(), ImportExportApplicationDODEBean.class.getName());
				cont.setContainerDOD(contDODList);
			}
		}
*****************************************************************************************************************************************/		
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "CONVENTIONAL_GRID",conventional,ImportExportApplicationConventionalDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "CONTAINER_GRID",container,ImportExportApplicationContainerDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("CONVENTIONAL_GRID", request, conventional,actn);
		ControllerUtil.multiEntryArrangeAll("CONTAINER_GRID", request, container,actn);
		
		if(bean.getStatus_flag().equals("D") || bean.getStatus_flag().equals("B"))
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			// The view mode variable is set in order to get the status in Correspinding DOD Action
//			request.getSession().setAttribute("IE_VIEW_MODE", false);
		}
		else
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			// The view mode variable is set in order to get the status in Correspinding DOD Action
//			request.getSession().setAttribute("IE_VIEW_MODE", true);
			
			statusFlagDesc.add(new CntCombo("A", "Approve"));
			statusFlagDesc.add(new CntCombo("N", "Reject")); 
			statusFlagDesc.add(new CntCombo("B", "Return"));
		}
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
		
		
		ArrayList conv =ControllerUtil.multiEntryCollectAll("CONVENTIONAL_GRID",request);
		ArrayList cont =ControllerUtil.multiEntryCollectAll("CONTAINER_GRID",request);
		
		if (actn != null) {
			bean = ((ImportExportApplicationAction) actn).getBean();
		}
		
		String[] pk = {bean.getIa_ea_no(),bean.getIa_ea_amend_srl_no()};
		ImportExportApplicationHeaderEBean oldBean = (ImportExportApplicationHeaderEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		bean.setConventional(conv);
		bean.setContainer(cont);
		
//			ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-MAY-2012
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
//		ArrayList ret = (ArrayList) objLocalRemote.show(param);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,ImportExportApplicationHeaderEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
				 
		 String iaEaNumber=(String) request.getParameter("ia_ea_no_rs");
		 String vesselName=(String) request.getParameter("vessel_name_rs");
		 String vesselNo=(String) request.getParameter("vessel_no_rs");
		 String cargoType=(String) request.getParameter("manifest_cargo_type_desc_rs");
		 String appDateString=(String) request.getParameter("application_date_s_rs");
		 String party=(String) request.getParameter("party_name_rs");
		 String status=(String) request.getParameter("status_flag_desc_rs");

		 String[] param={iaEaNumber,vesselName,vesselNo,cargoType,appDateString,party,status};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,ImportExportApplicationHeaderEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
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
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		if(pkValArry[2].equals("D"))
			ret = objLocalRemote.delete(pkValArry);
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Only Draft Records can be deleted");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			return show(request,response,actn);
		}
		}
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
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		return show(request,response,actn);
	}
	

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONVENTIONAL DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	private ImportExportApplicationConventionalDetailEBean convBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForConventional
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForConventional(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		convBean = ((ImportExportApplicationAction) actn).getConvBean();
		
		String otherGrid[]={"CONTAINER_GRID"};
		String otherEbean[]={ImportExportApplicationContainerDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,convBean,"CONVENTIONAL_GRID",request,
				ImportExportApplicationConventionalDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((ImportExportApplicationAction) actn).setConvBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddConventional
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddConventional(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForConventional(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditConventional
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditConventional(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForConventional(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickConventional
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickConventional(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((ImportExportApplicationAction)actn).getConvBean(), "CONVENTIONAL_GRID", "bean", "convBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGridIds[]={"CONTAINER_GRID"};
		String otherEbeanClassName[]={ImportExportApplicationContainerDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			if (bean.getStatus_flag() != null) {
				if (bean.getStatus_flag().equals("D")
						|| bean.getStatus_flag().equals("B"))
					ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				else {
					ControllerUtil.enableViewMode(request);
					ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				}
			}
			else {
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteConventional
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteConventional(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, ImportExportApplicationConventionalDetailEBean.class, "CONVENTIONAL_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteConventional(pkValArry);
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
		
		String gridIds[]={"CONVENTIONAL_GRID","CONTAINER_GRID"};
		String ebeanClassName[]={ImportExportApplicationConventionalDetailEBean.class.getName(),
				ImportExportApplicationContainerDetailEBean.class.getName()};
		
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
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONVENTIONAL DETAIL ENTRY EMD
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONTAINER DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	private ImportExportApplicationContainerDetailEBean contBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForContainer
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		contBean = ((ImportExportApplicationAction) actn).getContBean();
		
		String otherGrid[]={"CONVENTIONAL_GRID"};
		String otherEbean[]={ImportExportApplicationConventionalDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,contBean,"CONTAINER_GRID",request,
				ImportExportApplicationContainerDetailEBean.class.getName(),"containerDOD",otherGrid,otherEbean);// M.E.
		
			
		((ImportExportApplicationAction) actn).setContBean(null);
		ControllerUtil.setActiveTag(request, "2");
		return ControllerUtil.multiEntryGetForward(request);//M.E.		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddContainer
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForContainer(request,response,actn);
		ControllerUtil.setActiveTag(request, "2");
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditContainer
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = okClickForContainer(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickContainer
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((ImportExportApplicationAction)actn).getContBean(), "CONTAINER_GRID", "bean", "contBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGridIds[]={"CONVENTIONAL_GRID"};
		String otherEbeanClassName[]={ImportExportApplicationConventionalDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		if (bean.getStatus_flag() != null) {
			if (bean.getStatus_flag().equals("D")
					|| bean.getStatus_flag().equals("B"))
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			else {
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
		}
		else {
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteContainer
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/

	
	@SuppressWarnings("unchecked")
	public String onGridDeleteContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntryDelete(actn, ImportExportApplicationContainerDetailEBean.class, "CONTAINER_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteContainer(pkValArry);
		}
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
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		ControllerUtil.setActiveTag(request, "2");
		
		String gridIds[]={"CONVENTIONAL_GRID","CONTAINER_GRID"};
		String ebeanClassName[]={ImportExportApplicationConventionalDetailEBean.class.getName(),
				ImportExportApplicationContainerDetailEBean.class.getName()};
		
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
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONTAINER DETAIL ENTRY END
	//////////////////////////////////////////////////////////////////////////////////////////////////////

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONTAINER DOD DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////

	/*********************************************************************
	*
	* Method Name:			done
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Parent settings after coming from child link
	*
	********************************************************************/
	
/**************************************************** DOD PART BLOCKED ****************************************************************************	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		Object ob=ControllerUtil.multiEntryGatherDofD("CONTAINER_GRID",request);
		
		Object[] obArr=(Object[])ob;
		ArrayList containerList=(ArrayList)obArr[1];
		ImportExportApplicationHeaderEBean  header = ((ImportExportApplicationAction)obArr[0]).getBean();
		header.setContainer(containerList);
		
		((ImportExportApplicationAction)actn).setBean(header);
		
		
		
		ControllerUtil.multiEntryArrangeAll("CONTAINER_GRID", request, containerList,actn);
		ControllerUtil.setShowPageGridData(request,"CONTAINER_GRID",containerList,ImportExportApplicationContainerDetailEBean.class.getName());
		
		Boolean viewMode = (Boolean)request.getSession().getAttribute("IE_VIEW_MODE");
		if(viewMode != null || viewMode)
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		
		
		String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
		if(forwdName!=null && forwdName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else if(forwdName!=null && forwdName.equals("edit"))
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String gridIds[]={"CONVENTIONAL_GRID","CONTAINER_GRID"};
		String ebeanClassName[]={ImportExportApplicationConventionalDetailEBean.class.getName(),
				ImportExportApplicationContainerDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		ControllerUtil.setActiveTag(request, "2");
		return forwdName;//M.E.
	}
	
****************************************************************************************************************************************************/	
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONTAINER DOD DETAIL ENTRY END
	//////////////////////////////////////////////////////////////////////////////////////////////////////

	/*********************************************************************
	*
	* Method Name:			showChangeOfVessel
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String calculateAmount(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String strPK = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		Object ret = (Object) objLocalRemote.calculateAmount(pkValArry);
		String[] rates=(String[]) ret.toString().split("<P>");
		@SuppressWarnings("rawtypes")
		ArrayList al = new ArrayList();
		
		al.add("<font size=\"3\" face=\"verdana\">Assessed Amount for Application No <b>"+pkValArry[0]+"</b> is :</font>");
		al.add("");
		al.add("<font size=\"2\" face=\"verdana\"><b>"+rates[1]+"</b></font>");
		al.add("<font size=\"2\" face=\"verdana\"><b>"+rates[2]+"</b></font>");
		al.add("<font size=\"2\" face=\"verdana\"><b>"+rates[3]+"</b></font>");
		al.add("<font size=\"2\" face=\"verdana\"><b>"+rates[4]+"</b></font>");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO_LEFT_ALIGN);
		
		//ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		
		String[] param={pkValArry[0],"","","","","",""};
		
		ArrayList retList = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,retList,ImportExportApplicationHeaderEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************************************************************************
	 * 	Change of Vessel Methods : Start
	 *********************************************************************************************************************************/

	/*********************************************************************
	*
	* Method Name:			showChangeOfVessel
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String showChangeOfVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, CH_OF_VSL_SHOW_PAGE_NAME);
		return "showChangeOfVessel";
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShowForChangeOfVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
				 
		 String iaEaNumber=(String) request.getParameter("ia_ea_no_rs");
		 String oldVesselNo=(String) request.getParameter("old_vessel_no_rs");
		 String vesselNo=(String) request.getParameter("vessel_no_rs");
		 String cargoType=(String) request.getParameter("manifest_cargo_type_desc_rs");
		 String party=(String) request.getParameter("party_name_rs");
		 String appDateString=(String) request.getParameter("application_date_s_rs");
		 String vcnChangeDateString=(String) request.getParameter("vcn_change_date_s_rs");

		 String[] param={iaEaNumber,oldVesselNo,vesselNo,cargoType,party,appDateString,vcnChangeDateString};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShowForChangeOfVessel(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,ImportExportApplicationHeaderEBean.class.getName());
		ControllerUtil.setPageName(request, CH_OF_VSL_SHOW_PAGE_NAME);
		return "showChangeOfVessel";
	}
	
	/*********************************************************************
	*
	* Method Name:			editChangeOfVessel
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String editChangeOfVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String strPK = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		ImportExportApplicationHeaderEBean ret = (ImportExportApplicationHeaderEBean) objLocalRemote.getByPK(pkValArry);
		
		if(ret.getOld_vcn() == null)
		{
			ret.setOld_vcn(ret.getVcn());
			ret.setOld_vessel_no(ret.getVessel_no());
		}
		
		if (actn != null)
			((ImportExportApplicationAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Conventional Tab
		ArrayList conventional = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getConventional().toArray(), ImportExportApplicationConventionalDetailEBean.class.getName());
		ret.setConventional(null);

		// Container Tab
		ArrayList container = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getContainer().toArray(), ImportExportApplicationContainerDetailEBean.class.getName());
		ret.setContainer(null);
	
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "CONVENTIONAL_GRID",conventional,ImportExportApplicationConventionalDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "CONTAINER_GRID",container,ImportExportApplicationContainerDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("CONVENTIONAL_GRID", request, conventional,actn);
		ControllerUtil.multiEntryArrangeAll("CONTAINER_GRID", request, container,actn);
		
		this.enableChangeOfVesselMode(request);
		ControllerUtil.setPageName(request, CH_OF_VSL_EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "editChangeOfVessel");
	}
	
	public void enableChangeOfVesselMode(HttpServletRequest request) {
		request.setAttribute("_CHANGE_OF_VESSEL_MODE_ENABLED", "true");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSaveChangeOfVessel
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String editSaveChangeOfVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		ArrayList conv =ControllerUtil.multiEntryCollectAll("CONVENTIONAL_GRID",request);
//		ArrayList cont =ControllerUtil.multiEntryCollectAll("CONTAINER_GRID",request);
		
		if (actn != null) {
			bean = ((ImportExportApplicationAction) actn).getBean();
		}
		
		String[] pk = {bean.getIa_ea_no(),bean.getIa_ea_amend_srl_no()};
		ImportExportApplicationHeaderEBean oldBean = (ImportExportApplicationHeaderEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		oldBean.setVcn(bean.getVcn());
		oldBean.setVessel_no(bean.getVessel_no());
		oldBean.setOld_vcn(bean.getOld_vcn());
		oldBean.setOld_vessel_no(bean.getOld_vessel_no());
		oldBean.setZone_id(zoneId);
//		bean.setConventional(conv);
//		bean.setContainer(cont);
		Object ret = objLocalRemote.editChangeOfVessel(oldBean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, CH_OF_VSL_SHOW_PAGE_NAME);
		
		return "showChangeOfVessel";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickConventionalChangeOfVessel
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickConventionalChangeOfVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((ImportExportApplicationAction)actn).getConvBean(), "CONVENTIONAL_GRID", "bean", "convBean", request);
		ControllerUtil.setActiveTag(request, "1");
		String otherGridIds[]={"CONTAINER_GRID"};
		String otherEbeanClassName[]={ImportExportApplicationContainerDetailEBean.class.getName()};
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		ControllerUtil.setPageName(request, CH_OF_VSL_EDIT_PAGE_NAME);
		this.enableChangeOfVesselMode(request);
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickContainerChangeOfVessal
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickContainerChangeOfVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((ImportExportApplicationAction)actn).getContBean(), "CONTAINER_GRID", "bean", "contBean", request);
		ControllerUtil.setActiveTag(request, "2");
		String otherGridIds[]={"CONVENTIONAL_GRID"};
		String otherEbeanClassName[]={ImportExportApplicationConventionalDetailEBean.class.getName()};
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		ControllerUtil.setPageName(request, CH_OF_VSL_EDIT_PAGE_NAME);
		this.enableChangeOfVesselMode(request);
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************************************************************************
	 * 	Change of Vessel Methods : End
	 *********************************************************************************************************************************/
	
	
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVesselNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		String params=request.getParameter("paramLists");
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselNumber(params);
//		if (ret != null)
//		try {
//			ControllerUtil.setLookupResult(request, response, ret, VesselNoEBean.class.getName());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return "lookup"; // Forward name
		
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselNumber(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortVesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpParty
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpParty(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpParty(params);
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
	* Method Name:			lookUpParty
	* Date of Creation:		17-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCargoHandlingAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoHandlingAgent(params);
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
	* Method Name:			lookUpExemption
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpExemption(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpExemption(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ExemptionEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		05-MAY-2012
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
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, WharfageRateMasterEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUom
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpUom(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUom(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPort
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPort(params);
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
	* Method Name:			lookUpContainer
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpContainer(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		String params=request.getParameter("paramLists");
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpContainer(params);
//		if (ret != null)
//		try {
//			ControllerUtil.setLookupResult(request, response, ret, VesselTypeEBean.class.getName());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return "lookup"; // Forward name
	return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpContainerLoad
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpContainerLoad(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpContainerLoad(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ContainerLoadEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpContainerISOCode
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpContainerISOCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpContainerISOCode(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ContainerISOCodeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPackage
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpPackage(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPackage(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PCSPackageTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPort
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCountry(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCountry(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CountryEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			customDocumentReport
	* Date of Creation:		15-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open report window
	*
	********************************************************************/
	
	public String customDocumentReport(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		// TODO Auto-generated method stub
		return "customDocumentReport";
	}
	
	public ImportExportApplicationHeaderEBean getBean() {
		return bean;
	}

	public void setBean(ImportExportApplicationHeaderEBean bean) {
		this.bean = bean;
	}

	public ImportExportApplicationConventionalDetailEBean getConvBean() {
		return convBean;
	}

	public void setConvBean(ImportExportApplicationConventionalDetailEBean convBean) {
		this.convBean = convBean;
	}

	public ImportExportApplicationContainerDetailEBean getContBean() {
		return contBean;
	}

	public void setContBean(ImportExportApplicationContainerDetailEBean contBean) {
		this.contBean = contBean;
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

	public ArrayList<CntCombo> getHazardousCargoDesc() {
		return hazardousCargoDesc;
	}

	public void setHazardousCargoDesc(ArrayList<CntCombo> hazardousCargoDesc) {
		this.hazardousCargoDesc = hazardousCargoDesc;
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

	public ArrayList<CntCombo> getTradeTypeDesc() {
		return tradeTypeDesc;
	}

	public void setTradeTypeDesc(ArrayList<CntCombo> tradeTypeDesc) {
		this.tradeTypeDesc = tradeTypeDesc;
	}

	public ArrayList<CntCombo> getCargoCategoryDesc() {
		return cargoCategoryDesc;
	}

	public void setCargoCategoryDesc(ArrayList<CntCombo> cargoCategoryDesc) {
		this.cargoCategoryDesc = cargoCategoryDesc;
	}

	public ArrayList<CntCombo> getContainerLengthList() {
		return containerLengthList;
	}

	public void setContainerLengthList(ArrayList<CntCombo> containerLengthList) {
		this.containerLengthList = containerLengthList;
	}

	public ArrayList<CntCombo> getShipStoreList() {
		return shipStoreList;
	}

	public void setShipStoreList(ArrayList<CntCombo> shipStoreList) {
		this.shipStoreList = shipStoreList;
	}
	
	/*********************************************************************
	*
	* Method Name:			openReport
	* Date of Creation:		12-December-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/	
	public String openReport(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
				
		request.getSession().setAttribute("PARAM", strPKs.split(",")[0]);
		return "report";
	}
	
}
