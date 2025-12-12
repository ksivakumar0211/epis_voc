/*********************************************************************
*
* File Name:				BEApplicationAction.java 
* Date of Creation:		    16-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Agent Delivery Order Application Page's request 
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


package controller.portOperation.application.beApplication;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.beApplication.BEApplicationCargoDetailEBean;
import model.portOperation.application.beApplication.BEApplicationContainerDetailEBean;
import model.portOperation.application.beApplication.BEApplicationHdrEBean;
import model.portOperation.application.beApplication.IBEApplicationSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class BEApplicationAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;

	IBEApplicationSBeanGeneric objLocalRemote = null;
	private BEApplicationHdrEBean bean;
	
	
	private static final String  ADD_PAGE_NAME="Port Operation.Application.Bill Of Entry.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Application.Bill Of Entry.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Application.Bill Of Entry.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Application.Bill Of Entry.Show";
	private static final String UPLOAD_PAGE_NAME="Port Operation.Application.Bill Of Entry.Upload";
	
	
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> natureOfCargo;
	
	public BEApplicationAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		statusFlagDesc = new ArrayList<CntCombo>();
		natureOfCargo = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit")); 
		
		natureOfCargo.add(new CntCombo("C", "Containerized"));
		natureOfCargo.add(new CntCombo("P", "Packaged")); 
		natureOfCargo.add(new CntCombo("LB", "Liquid Bulk"));
		natureOfCargo.add(new CntCombo("DB", "Dry Bulk")); 
		natureOfCargo.add(new CntCombo("CP", "Part Containerized"));
		
		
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
	
	private IBEApplicationSBeanGeneric getSBean(){
	 
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BEApplicationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBEApplicationSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		16-MAY-2012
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddCargo")) 
		{
			return validateCargo(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditCargo")) 
		{
			return validateCargo(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddContainer")) 
		{
			return validateContainer(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditContainer")) 
		{
			return validateContainer(request, response, actn, "edit");
		}
		
		return null;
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
		String chkFldErrMsg = null;
		/*
		if (contBean.getContainer_no()== null || contBean.getContainer_no().equals("") || contBean.getContainer_no().length() <= 0) 
		{
			addFieldError("contBean.container_no","Container No  is required");
			found = true;
		}*/
		
		/*Container No starts*/
		chkFldErrMsg = ValidateUtil.chkFld(contBean.getContainer_no(),"Container No","M");
		if (chkFldErrMsg != null) {				
			addFieldError("contBean.container_no",chkFldErrMsg);
			found = true;
		}
		if(contBean.getContainer_no().length() != 11 && contBean.getContainer_no().length() != 0)
		{
			addFieldError("contBean.container_no","Container No should have 11 characters.");
			found = true;			
		}
		
		/*Container No End*/
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","CONTAINER_GRID"};
				String ebeanClassName[]={BEApplicationCargoDetailEBean.class.getName(),
						BEApplicationContainerDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
				}
				
				
				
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

		//return "";
	}
	
	/*********************************************************************
	*
	* Method Name:			validateCargo
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false, emptyDateField, inValidDate, notInRange ,nan;
		
	/*	if (actn != null)
		{
			convBean = ((BEApplicationAction) actn).getConvBean();
		}
		
		if (convBean.getCustom_house_code()== null || convBean.getCustom_house_code().equals("") || convBean.getCustom_house_code().length() <= 0) 
		{
			addFieldError("convBean.custom_house_code","Custom House Code is required");
			found = true;
		}
		
		if (convBean.getIgm_no()== null || convBean.getIgm_no().equals("") || convBean.getIgm_no().length() <= 0) 
		{
			addFieldError("convBean.igm_no","IGM No is required");
			found = true;
		}
		
		if (convBean.getIgm_date_s()== null || convBean.getIgm_date_s().equals("") || convBean.getIgm_date_s().length() <= 0) 
		{
			addFieldError("convBean.igm_date_s","IGM Date is required");
			found = true;
		}
		
		
		if (convBean.getLine_no()== null || convBean.getLine_no().equals("") || convBean.getLine_no().length() <= 0) 
		{
			addFieldError("convBean.line_no","Line No is required");
			found = true;
		}
		
		if (convBean.getBl_no()== null || convBean.getBl_no().equals("") || convBean.getBl_no().length() <= 0) 
		{
			addFieldError("convBean.bl_no","Bill of Entry No is required");
			found = true;
		}
		
		if (convBean.getBl_date_s()== null || convBean.getBl_date_s().equals("") || convBean.getBl_date_s().length() <= 0) 
		{
			addFieldError("convBean.bl_date_s","Bill of Entry Date is required");
			found = true;
		}*/
		
		
		if (convBean.getInvoice_no()== null || convBean.getInvoice_no().equals("") || convBean.getInvoice_no().length() <= 0) 
		{
			addFieldError("convBean.invoice_no","Invoice No. is required");
			found = true;
		}
		
		if (convBean.getItem_sr_no_in_invoice()== null || convBean.getItem_sr_no_in_invoice().equals("") || convBean.getItem_sr_no_in_invoice().length() <= 0) 
		{
			addFieldError("convBean.item_sr_no_in_invoice","Item Sr No In Invoice  is required");
			found = true;
		}
		
		if (convBean.getItem_desc_as_decl()== null || convBean.getItem_desc_as_decl().equals("") || convBean.getItem_desc_as_decl().length() <= 0) 
		{
			addFieldError("convBean.item_desc_as_decl","Item Description As Declared is required");
			found = true;
		}
		
		
		if (convBean.getHs_classification()== null || convBean.getHs_classification().equals("") || convBean.getHs_classification().length() <= 0 ) 
		{
			addFieldError("convBean.hs_classification","HS classification is required");
			found = true;
		}
		/*
		if (convBean.getCif_value()== null || convBean.getCif_value().equals("") || convBean.getCif_value().length() <= 0) 
		{
			addFieldError("convBean.cif_value","CIF Value is required");
			found = true;
		}*/
		
		
		if (convBean.getAssessable_value_dec()== null || convBean.getAssessable_value_dec().equals("") || convBean.getAssessable_value_dec().length() <= 0) 
		{
			addFieldError("convBean.assessable_value_dec","Assessable Value Desc is required");
			found = true;
		}
		
		
		
		
		
		nan = false; // Re-initialized flag variables to false.
		
		// 'Assessable Value' Field validation Starts 
		if( convBean.getAssessable_value_dec().isEmpty() == false || convBean.getAssessable_value_dec().length() > 0)
		{
			 //Iff 'Assessable Value' is not an empty Field... 
			try
			{					
				//Integer.parseInt(convBean.getAssessable_value_dec());
				
				Double.parseDouble(convBean.getAssessable_value_dec());

			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("convBean.assessable_value_dec","Assessable Value should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		// 'Assessable Value' Field validation Ends 
		
			
				
		nan = false; // Re-initialized flag variables to false.
		
		// 'HS Classification' Field validation Starts 
		if( convBean.getHs_classification().isEmpty() == false || convBean.getHs_classification().length() > 0 
				&& convBean.getHs_classification().matches("^[0-9]*$"))
		{
			// Iff 'HS Classification' is not an empty Field... 
			try
			{					
				Integer.parseInt(convBean.getHs_classification());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("convBean.hs_classification","HS Classification should be integer.");
				found = true;			
			}
		}// End Of If Block.
		// 'HS Classification' Field validation Ends 
		
		
		
		
		nan = false; // Re-initialized flag variables to false.
		
		 //'Item Sr No In Invoice' Field validation Starts 
		if( convBean.getItem_sr_no_in_invoice().isEmpty() == false || convBean.getItem_sr_no_in_invoice().length() > 0 && convBean.getItem_sr_no_in_invoice().matches("^[0-9]*$"))
		{
			// Iff 'Item Sr No In Invoice' is not an empty Field... 
			try
			{					
				Integer.parseInt(convBean.getItem_sr_no_in_invoice());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("convBean.item_sr_no_in_invoice","Item Sr No In Invoice should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		// 'Item Sr No In Invoice' Field validation Ends 
		
		
	
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","CONTAINER_GRID"};
				String ebeanClassName[]={BEApplicationCargoDetailEBean.class.getName(),
						BEApplicationContainerDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
				}
				
				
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
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false, emptyDateField, inValidDate, notInRange ,nan;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((BEApplicationAction) actn).getBean();
		}
		
		if (bean.getCustom_house_code()== null || bean.getCustom_house_code().equals("") || bean.getCustom_house_code().length() <= 0) 
		{
			addFieldError("bean.custom_house_code","Custom House Code is required");
			found = true;
		}
		
		if (bean.getIgm_no()== null || bean.getIgm_no().equals("") || bean.getIgm_no().length() <= 0) 
		{
			addFieldError("bean.igm_no","IGM No is required");
			found = true;
		}
		
		
		
		
		if (bean.getLine_no()== null || bean.getLine_no().equals("") || bean.getLine_no().length() <= 0) 
		{
			addFieldError("bean.line_no","Line No. is required");
			found = true;
		}
		
		if (bean.getBl_no()== null || bean.getBl_no().equals("") || bean.getBl_no().length() <= 0) 
		{
			addFieldError("bean.bl_no","Bill of Entry No. is required");
			found = true;
		}
		
		// Modified by Prosenjit on 26-09-2012, To stop duplicate checking in edit page.
		else if(pageName.equals("add"))
		{
			/* Duplicate Checking for 'Bill_Of_Entry_Number' */
			Boolean result =  objLocalRemote.checkBLNo(bean); 
			if(result == true)
			{
				addFieldError("bean.bl_no","Bill Of Entry already exists.");
				found = true;
			}
		}
		// End of Modification by Prosenjit on 26-09-2012.
		
		
		/* Validation for IGM Date & BL Date by Prosenjit on 26-09-12,as instructed by Subhabrata */
		chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_date(),"IGM Date","MD$LCD",null,null); 
		if (chkFldErrMsg != null) { 
			addFieldError("bean.igm_date_s",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getBl_date(),"Bill Of Entry Date","MD$LCD",null,null);
		if (chkFldErrMsg != null) {				
			addFieldError("bean.bl_date_s",chkFldErrMsg);
			found = true;
		}
		/* End of validation. */ 
		
		
		if (bean.getIe_code()== null || bean.getIe_code().equals("") || bean.getIe_code().length() <= 0) 
		{
			addFieldError("bean.ie_code","IE Code is required");
			found = true;
		}
		
		if (bean.getImporter_name()== null || bean.getImporter_name().equals("") || bean.getImporter_name().length() <= 0) 
		{
			addFieldError("bean.importer_name","Importer Name is required");
			found = true;
		}
		
		if (bean.getImporter_address()== null || bean.getImporter_address().equals("") || bean.getImporter_address().length() <= 0) 
		{
			addFieldError("bean.getImporter_address","Importer Address is required");
			found = true;
		}
		
		if (bean.getCha_code()== null || bean.getCha_code().equals("") || bean.getCha_code().length() <= 0) 
		{
			addFieldError("bean.cha_code","CHA Code is required");
			found = true;
		}
		
		if (bean.getNature_of_cargo()== null || bean.getNature_of_cargo().equals("") || bean.getNature_of_cargo().length() <= 0) 
		{
			addFieldError("bean.nature_of_cargo","Nature of Cargo is required");
			found = true;
		}
		
		if (bean.getDeclared_assessable_value()== null || bean.getDeclared_assessable_value().equals("") || bean.getDeclared_assessable_value().length() <= 0) 
		{
			addFieldError("bean.declared_assessable_value","Declared Assessable Value is required");
			found = true;
		}
		
		if (bean.getCif_value()== null || bean.getCif_value().equals("") || bean.getCif_value().length() <= 0) 
		{
			addFieldError("bean.cif_value","CIF Value is required");
			found = true;
		}
		
		if (bean.getTot_cus_duty()== null || bean.getTot_cus_duty().equals("") || bean.getTot_cus_duty().length() <= 0) 
		{
			addFieldError("bean.tot_cus_duty","Total customs Duty is required");
			found = true;
		}
		
		
		
		if (bean.getHss_importer_address()== null || bean.getHss_importer_address().equals("") || bean.getHss_importer_address().length() <= 0) 
		{
			addFieldError("bean.hss_importer_address","HSS Address is required");
			found = true;
		}
		
		if (bean.getHss_importer_address2()== null || bean.getHss_importer_address2().equals("") || bean.getHss_importer_address2().length() <= 0) 
		{
			addFieldError("bean.hss_importer_address2","HSS Address2 is required");
			found = true;
		}
		
		
		if (bean.getDoc_type()== null || bean.getDoc_type().equals("") || bean.getDoc_type().length() <= 0) 
		{
			addFieldError("bean.doc_type","Document Type is required");
			found = true;
		}
		
		if (bean.getImporter_address()== null || bean.getImporter_address().equals("") || bean.getImporter_address().length() <= 0) 
		{
			addFieldError("bean.importer_address","Importer Address is required");
			found = true;
		}
		
		
		if (bean.getUnit_of_qty()== null || bean.getUnit_of_qty().equals("") || bean.getUnit_of_qty().length() <= 0) 
		{
			addFieldError("bean.unit_of_qty","Unit of Quantity is required");
			found = true;
		}
		
		if (bean.getHss_importer_name()== null || bean.getHss_importer_name().equals("") || bean.getHss_importer_name().length() <= 0) 
		{
			addFieldError("bean.hss_importer_name","HSS Importer Name is required");
			found = true;
		}
		
		
		if (bean.getHss_pin_code()== null || bean.getHss_pin_code().equals("") || bean.getHss_pin_code().length() <= 0) 
		{
			addFieldError("bean.hss_pin_code","HSS PIN is required");
			found = true;
		}
		
			
		/*
		if (bean.getPcs_client_time_s()== null || bean.getPcs_client_time_s().equals("") || bean.getPcs_client_time_s().length() <= 0) 
		{
			addFieldError("bean.pcs_client_time_s","PCS Client Time is required");
			found = true;
		}
		
		
		if (bean.getMsg_trailer_date_s()== null || bean.getMsg_trailer_date_s().equals("") || bean.getMsg_trailer_date_s().length() <= 0) 
		{
			addFieldError("bean.msg_trailer_date_s","Msg Trailer Date is required");
			found = true;
		}*/
		
		if (bean.getGross_weight()== null || bean.getGross_weight().equals("") || bean.getGross_weight().length() <= 0) 
		{
			addFieldError("bean.gross_weight","Gross Weight is required");
			found = true;
		}
		
		
		if (bean.getCountry_of_origin()== null || bean.getCountry_of_origin().equals("") || bean.getCountry_of_origin().length() <= 0) 
		{
			addFieldError("bean.country_of_origin","Country of Origin is required");
			found = true;
		}
		
		
		
		
		
		
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		
		 nan = false; // Re-initialized flag variables to false.
		
				
		/* 'Igm No' Field validation Starts */
		if( bean.getIgm_no().isEmpty() == false || bean.getIgm_no().length() > 0 && bean.getIgm_no().matches("^[0-9]*$"))
		{
			/* Iff 'Igm No' is not an empty Field... */
			try
			{					
				//Integer.parseInt(bean.getIgm_no());
				Long.parseLong(bean.getIgm_no());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.igm_no","IGM No should be integer.");
				found = true;			
			}
		}// End Of If Block.
		/* 'Igm No' Field validation Ends */
		
		 nan = false; // Re-initialized flag variables to false.
		
		/* 'Line No' Field validation Starts */
		if( bean.getLine_no().isEmpty() == false || bean.getLine_no().length() > 0 && bean.getLine_no().matches("^[0-9]*$"))
		{
			/* Iff 'Line No' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getLine_no());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.line_no","Line No should be integer.");
				found = true;			
			}
		}// End Of If Block.
		/* 'Line No' Field validation Ends */
		
		
		
		 nan = false; // Re-initialized flag variables to false.
		
		/* 'Sub Line No' Field validation Starts */
		if( bean.getSub_line_no().isEmpty() == false || bean.getSub_line_no().length() > 0 && bean.getSub_line_no().matches("^[0-9]*$"))
		{
			/* Iff 'Sub Line No' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getSub_line_no());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.sub_line_no","Sub Line No should be integer.");
				found = true;			
			}
		}// End Of If Block.
		/* 'Sub Line No' Field validation Ends */
		
		
		 nan = false; // Re-initialized flag variables to false.
		
		
		/* 'Sub Gross Weight' Field validation Starts */
		if( bean.getGross_weight().isEmpty() == false || bean.getGross_weight().length() > 0 &&!bean.getGross_weight().matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
		{
			/* Iff 'Gross Weight' is not an empty Field... */
			try
			{					
				//Integer.parseInt(bean.getGross_weight());
				Double.parseDouble(bean.getGross_weight());
		
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.gross_weight","Gross Weight should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'Gross Weight' Field validation Ends */
							
		
		 nan = false; // Re-initialized flag variables to false.
		

		/* 'Declared Assessable value' Field validation Starts */
		if( bean.getDeclared_assessable_value().isEmpty() == false || bean.getDeclared_assessable_value().length() > 0 &&!bean.getDeclared_assessable_value().matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
		{
			/* Iff 'Declared Assessable value' is not an empty Field... */ 
			try
			{					
				//Integer.parseInt(bean.getDeclared_assessable_value());
				Double.parseDouble(bean.getDeclared_assessable_value());
				
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.declared_assessable_value","Declared Assessable Value should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'Declared Assessable value' Field validation Ends */
		
//////////////////////////////////////////////////////////////////////////////////////////////////////////////
        /* if(bean.getDeclared_assessable_value()!=null&&!bean.getDeclared_assessable_value().matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
         {
                         addFieldError("bean.declared_assessable_value","Declared Assessable Value should be numeric.");
                         found = true;
                         
         }
         
         
         if(bean.getCif_value()!=null&&!bean.getCif_value().matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
         {
                         addFieldError("bean.cif_value","CIF value should be numeric.");
                         found = true;
                         
         }
		 
         
         if(bean.getCif_value()!=null&&!bean.getCif_value().matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
         {
                         addFieldError("bean.cif_value","CIF value should be numeric.");
                         found = true;
                         
         }
         */
         
//////////////////////////////////////////////////////////////////////////////////////////////////////////////		 
		 nan = false; // Re-initialized flag variables to false.
		
		 		
		/* 'CIF value' Field validation Starts */
		if( bean.getCif_value().isEmpty() == false || bean.getCif_value().length() > 0 &&!bean.getCif_value().matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
			
		{
		/*	 Iff 'CIF value' is not an empty Field... */ 
			try
			{					
				//Integer.parseInt(bean.getCif_value());
				Double.parseDouble(bean.getCif_value());
				//Long.parseLong(bean.getCif_value());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			
			if(nan)
			{
				addFieldError("bean.cif_value","CIF value should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'CIF value' Field validation Ends */
		
		
		/* if(bean.getCif_value()!=null&&!bean.getCif_value().matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
         {
                         addFieldError("bean.cif_value","CIF value should be numeric.");
                         found = true;
                         
         }*/
         
		
		
		
		
		 nan = false; // Re-initialized flag variables to false.
		
		
		/* 'Total customs duty' Field validation Starts */
		if( bean.getTot_cus_duty().isEmpty() == false || bean.getTot_cus_duty().length() > 0 )
		{
			/* Iff 'Total customs duty' is not an empty Field... */
			try
			{					
			//	Integer.parseInt(bean.getTot_cus_duty());
				Double.parseDouble(bean.getTot_cus_duty());
				//Long.parseLong(bean.getTot_cus_duty());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.tot_cus_duty","Total Customs Duty should be an integer");
				found = true;			
			}
		}// End Of If Block.
		/* 'Total customs duty' Field validation Ends */
		
		
		
		 nan = false; // Re-initialized flag variables to false.
		
		
		/* 'No of pack' Field validation Starts */
		if( bean.getNo_of_pack().isEmpty() == false || bean.getNo_of_pack().length() > 0 && bean.getNo_of_pack().matches("^[0-9]*$"))
		{
			/* Iff 'No of pack' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getNo_of_pack());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.no_of_pack","No of Pack should be integer.");
				found = true;			
			}
		}// End Of If Block.
		/* 'No of pack' Field validation Ends */
		
	
		
		
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		
		
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		/** Date validation is commented below by Prosenjit on 26-09-2012. **/
		/* Validation Logic:: 
		 * IGM Date <= Current Date */
//		emptyDateField = inValidDate = false;// Initialized flag variables to false.
//		
//		if(bean.getIgm_date_s().isEmpty())
//		{
//			emptyDateField = true;
//		}
//		else
//		{				
//			if(bean.getIgm_date().compareTo(new Date()) > 0)
//			{
//				inValidDate = true;
//			}
//		}
//		/* If 'IGM Date' is less than or equal to Current Date*/
//		if(inValidDate)
//		{
//			addFieldError("bean.igm_date_s","IGM Date should be less than or equal to Current Date.");
//			found = true;
//		}
//		/* IGM Date Validation Ends*/
//		
//		
//		/* Validation Logic:: 
//		 * Bill of Entry Date <= Current Date */
//		emptyDateField = inValidDate = false;// Initialized flag variables to false.
//		
//		if(bean.getBl_date_s().isEmpty())
//		{
//			emptyDateField = true;
//		}
//		else
//		{				
//			if(bean.getBl_date().compareTo(new Date()) > 0)
//			{
//				inValidDate = true;
//			}
//		}
//		/* If 'Bill of Entry Date' is less than or equal to Current Date*/
//		if(inValidDate)
//		{
//			addFieldError("bean.bl_date_s","Bill of Entry Date should be less than or equal to Current Date.");
//			found = true;
//		}
		/* Bill of Entry Date Validation Ends*/
		

		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		
		
		
		
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","CONTAINER_GRID"};
				String ebeanClassName[]={BEApplicationContainerDetailEBean.class.getName(),
						BEApplicationCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
				}
				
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
	* Method Name:			add
	* Date of Creation:		16-MAY-2012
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
		//return "add";
	}	
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		16-MAY-2012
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
			bean = ((BEApplicationAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);

		
		ControllerUtil.setAuditInfo(request, bean);
		/* Hard Code Start */
//		bean.setCreated_by("A0001");
//		bean.setCreated_on(new Date());
		/* Hard Code End */
		ArrayList convList =ControllerUtil.multiEntryCollectAll("CARGO_GRID",request);// M.E. ************************
		ArrayList contList =ControllerUtil.multiEntryCollectAll("CONTAINER_GRID",request);// M.E. ************************
		bean.setBeApplicationDtl(convList);// M.E. ************************
		bean.setBeApplicationContainerDtl(contList);// M.E. ************************
		

		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Bill Of Entry Added Successfully "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"CARGO_GRID","CONTAINER_GRID"};
				String ebeanClassName[]={BEApplicationCargoDetailEBean.class.getName(),
						BEApplicationContainerDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((BEApplicationAction) actn).setBean(null);
		return show( request, response, actn); // Forward name
		
		
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		16-MAY-2012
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
		
		BEApplicationHdrEBean ret = (BEApplicationHdrEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		ArrayList beApplicationDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getBeApplicationDtl().toArray(), BEApplicationCargoDetailEBean.class.getName());
		ArrayList beApplicationDetailContainerList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getBeApplicationContainerDtl().toArray(), BEApplicationContainerDetailEBean.class.getName());
		ret.setBeApplicationDtl(null);
		ret.setBeApplicationContainerDtl(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"CARGO_GRID",beApplicationDetailList,BEApplicationCargoDetailEBean.class.getName());
			((BEApplicationAction) actn).setBean(ret);
			
			ControllerUtil.setShowPageGridData(request,"CONTAINER_GRID",beApplicationDetailContainerList,BEApplicationContainerDetailEBean.class.getName());
			((BEApplicationAction) actn).setBean(ret);
		}
		ControllerUtil.multiEntryArrangeAll("CARGO_GRID", request, beApplicationDetailList,actn);// M.E. ************************
		
		ControllerUtil.multiEntryArrangeAll("CONTAINER_GRID", request, beApplicationDetailContainerList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when		  
		 * Status Flag will be S -> Submit
		 * */
		
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request,VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		ArrayList conv =ControllerUtil.multiEntryCollectAll("CARGO_GRID",request);
		ArrayList cont =ControllerUtil.multiEntryCollectAll("CONTAINER_GRID",request);
		
		if (actn != null) {
			bean = ((BEApplicationAction) actn).getBean();
		}
		
		String[] pk = {bean.getChpoi09_document_number(),bean.getChpoi09_amendment_number()};
		BEApplicationHdrEBean oldBean = (BEApplicationHdrEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		bean.setBeApplicationDtl(conv);
		bean.setBeApplicationContainerDtl(cont);
		
//			ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Bill Of Entry Modified Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	/*
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		@SuppressWarnings("unused")
		String[] obArry = {
			sesInfo.getUserInfo().getUser_id()
					  };
		
		String s = sesInfo.getUserInfo().getUser_id();
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,BEApplicationHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	*/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,BEApplicationHdrEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);*/
		
		return "show";
	}
	
	
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		2-JUNE-2012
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
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		2-JUNE-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				print various error messages on the screen.
	*
	********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
			{
		
		System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&");
		if (actn != null) {
			bean = ((BEApplicationAction) actn).getBean();
		}
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {

			/*//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
			}
			//Procedure Call
*/
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		((BEApplicationAction) actn).setBean(null);
		return show(request,response,actn);
	}


	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	*
	********************************************************************/
	
	public Object procCall() {
		// TODO Auto-generated method stub
		try {
			
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CHPOI09')}");
				cs.execute();
				conn.close();

				return new String[] { "success",""};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
				return new String[] { "err", e.getMessage() };
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}// End of Method.
	//XML Upload ends

	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
/*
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
		
		
		if(pkValArry[1].equals("D"))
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
	}*/
	

	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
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
		
		String[] pk = {pkValArry[0],pkValArry[1]};
		
		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Record Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("BE Application");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			ArrayList al = new ArrayList();
			al.add("Can't Delete Bill of Entry Application...");
			al.add("Application Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	}
	
	
	
	
//////////////////////////////////////////////////////////////////////////////////////////////////////
//CARGO DETAIL ENTRY START
//////////////////////////////////////////////////////////////////////////////////////////////////////
private BEApplicationCargoDetailEBean convBean;
	

/*********************************************************************
*
* Method Name:			okClickForCargo
* Date of Creation:		16-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				
*
********************************************************************/	

private String okClickForCargo(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception 
{

	convBean = ((BEApplicationAction) actn).getConvBean();
	
	String otherGrid[]={"CONTAINER_GRID"};
	String otherEbean[]={BEApplicationContainerDetailEBean.class.getName()};
	
	ControllerUtil.multiEntryAddEdit(actn,convBean,"CARGO_GRID",request,
			BEApplicationCargoDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
	
			
	((BEApplicationAction) actn).setConvBean(null);
	ControllerUtil.setActiveTag(request, "1");
	return ControllerUtil.multiEntryGetForward(request);//M.E.
}
	

/*********************************************************************
*
* Method Name:			okClickAddCargo
* Date of Creation:		16-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
*
********************************************************************/	

public String okClickAddCargo(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception 
{
	ControllerUtil.multiEntrySetForward(request,"add");
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	String ret = okClickForCargo(request,response,actn);
	ControllerUtil.setActiveTag(request, "1");
	return ret;
}


/*********************************************************************
*
* Method Name:			okClickEditCargo
* Date of Creation:		16-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				OK button clicked on Cargo Edit Page
*
********************************************************************/	

public String okClickEditCargo(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	
	ControllerUtil.multiEntrySetForward(request,"edit");
	ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	
	String ret = okClickForCargo(request,response,actn);
	return ret;
	
}

/*********************************************************************
*
* Method Name:			onGridClickCargo
* Date of Creation:		16-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				When data selected from grid on Cargo Cargo page
*
********************************************************************/

public String onGridClickCargo(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception 
{

	ControllerUtil.multiEntryGet(actn, ((BEApplicationAction)actn).getConvBean(), "CARGO_GRID", "bean", "convBean", request);
	ControllerUtil.setActiveTag(request, "1");
	
	///////////////////////////////////////////////////////////////////////////////////////////
	
	
	String docNumber = ((BEApplicationAction)actn).getConvBean().getChpoi09_document_number();
	String ammendmentNo = ((BEApplicationAction)actn).getConvBean().getChpoi09_amendment_number();
	//String itemSrlNo=((BEApplicationAction)actn).getConvBean().getChpoi09_item_srl_no();
	
	String[] pkValArry = new String[2];
	pkValArry[0] = docNumber;
	pkValArry[1] = ammendmentNo;
	
	if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
	{
		BEApplicationHdrEBean ret = (BEApplicationHdrEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		
		/* Open Edit Page in View Mode Only when		  
		 * Status Flag will be S -> Submit
		 * */
		
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
	}
	
	
	///////////////////////////////////////////////////////////////////////////////////////////
	
	String otherGridIds[]={"CONTAINER_GRID"};
	String otherEbeanClassName[]={BEApplicationContainerDetailEBean.class.getName()};
	
	ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
	
	return ControllerUtil.multiEntryGetForward(request);
}

/*********************************************************************
*
* Method Name:			onGridDeleteCargo
* Date of Creation:		16-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				When data is deleted from grid on Cargo Cargo page
*
********************************************************************/

public String onGridDeleteCargo(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception 
{
	ControllerUtil.multiEntryDelete(actn, BEApplicationCargoDetailEBean.class, "CARGO_GRID", "bean", request);//M.E.
	String strPKs = (String) request.getParameter("pk");
	
	StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
	String[] pkValArry = new String[stPkValues.countTokens()];
	Object ret =null;
	if(pkValArry.length>0){
	int i = 0;
	while (stPkValues.hasMoreTokens())
		pkValArry[i++] = stPkValues.nextToken();
	
	
	ret = objLocalRemote.deleteBEApplicationDtl(pkValArry);
	}
	if(ret==null)
	{
		ArrayList al = new ArrayList();
		al.add("Record Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
	}
	else if (((String[])ret)[0].equals("success")) 
	{
		ArrayList al = new ArrayList();
		al.add("Record Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		
	} 
	else 
	{
		ArrayList al = new ArrayList();
		al.add("Cannot Deleted Record");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
	}
	
	ControllerUtil.setActiveTag(request, "1");
	
	String gridIds[]={"CARGO_GRID","CONTAINER_GRID"};
	String ebeanClassName[]={BEApplicationCargoDetailEBean.class.getName(),
			BEApplicationContainerDetailEBean.class.getName()};
	
	ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
	
	return ControllerUtil.multiEntryGetForward(request);

}

//////////////////////////////////////////////////////////////////////////////////////////////////////
//CARGO DETAIL ENTRY EMD
//////////////////////////////////////////////////////////////////////////////////////////////////////


//////////////////////////////////////////////////////////////////////////////////////////////////////
//CONTAINER DETAIL ENTRY START
//////////////////////////////////////////////////////////////////////////////////////////////////////
private BEApplicationContainerDetailEBean contBean;

/*********************************************************************
*
* Method Name:			okClickForContainer
* Date of Creation:		16-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				
*
********************************************************************/	

private String okClickForContainer(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception 
{

	contBean = ((BEApplicationAction) actn).getContBean();
	
	String otherGrid[]={"CARGO_GRID"};
	String otherEbean[]={BEApplicationCargoDetailEBean.class.getName()};
	
	ControllerUtil.multiEntryAddEdit(actn,contBean,"CONTAINER_GRID",request,
			BEApplicationContainerDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
	
		
	((BEApplicationAction) actn).setContBean(null);
	ControllerUtil.setActiveTag(request, "2");
	return ControllerUtil.multiEntryGetForward(request);//M.E.		
}


/*********************************************************************
*
* Method Name:			okClickAddContainer
* Date of Creation:		16-MAY-2012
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
* Date of Creation:		16-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				OK button clicked on Cargo Edit Page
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
* Date of Creation:		16-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				When data selected from grid on Cargo Cargo page
*
********************************************************************/

public String onGridClickContainer(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception 
{
	ControllerUtil.multiEntryGet(actn, ((BEApplicationAction)actn).getContBean(), "CONTAINER_GRID", "bean", "contBean", request);
	ControllerUtil.setActiveTag(request, "2");
	
	//////////////////////////////////////////////////////////////////////////////////////////
	
	
	
	String docNumber = ((BEApplicationAction)actn).getContBean().getChpoi09_document_number();
	String ammendmentNo = ((BEApplicationAction)actn).getContBean().getChpoi09_amendment_number();
	
	String[] pkValArry = new String[2];
	pkValArry[0] = docNumber;
	pkValArry[1] = ammendmentNo;
	
	if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
	{
		BEApplicationHdrEBean ret = (BEApplicationHdrEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		
		/* Open Edit Page in View Mode Only when		  
		 * Status Flag will be S -> Submit
		 * */
		
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
	}
	
	
	//////////////////////////////////////////////////////////////////////////////////////////
	
	
	String otherGridIds[]={"CARGO_GRID"};
	String otherEbeanClassName[]={BEApplicationCargoDetailEBean.class.getName()};
	
	ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
	
	return ControllerUtil.multiEntryGetForward(request);
}

/*********************************************************************
*
* Method Name:			onGridDeleteContainer
* Date of Creation:		16-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				When data selected from grid on Cargo Cargo page
*
********************************************************************/


public String onGridDeleteContainer(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	
	ControllerUtil.multiEntryDelete(actn, BEApplicationContainerDetailEBean.class, "CONTAINER_GRID", "bean", request);//M.E.
	String strPKs = (String) request.getParameter("pk");
	StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
	String[] pkValArry = new String[stPkValues.countTokens()];
	Object ret =null;
	if(pkValArry.length>0){
	int i = 0;
	while (stPkValues.hasMoreTokens())
		pkValArry[i++] = stPkValues.nextToken();
	
	
	ret = objLocalRemote.deleteBEApplicationContainerDtl(pkValArry);
	}
	if(ret==null){
		ArrayList al = new ArrayList();
		al.add("Record Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
	}
	else if (((String[])ret)[0].equals("success")) {
		ArrayList al = new ArrayList();
		al.add("Record Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		
	} else {

		ArrayList al = new ArrayList();
		al.add("Cannot Deleted Record");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		
	}
	
	ControllerUtil.setActiveTag(request, "2");
	
	String gridIds[]={"CARGO_GRID","CONTAINER_GRID"};
	String ebeanClassName[]={BEApplicationCargoDetailEBean.class.getName(),
			BEApplicationContainerDetailEBean.class.getName()};
	
	ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
	
	return ControllerUtil.multiEntryGetForward(request);
}

//////////////////////////////////////////////////////////////////////////////////////////////////////
//CONTAINER DETAIL ENTRY END
//////////////////////////////////////////////////////////////////////////////////////////////////////


/*********************************************************************
*
* Method Name:			populateUnitOfQuantityLookup
* Date of Creation:		07-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				Object
* Purpose:				To open lookup window
*
********************************************************************/

public String populateUnitOfQuantityLookup(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
{
	String params=request.getParameter("paramLists");
	ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateUnitOfQuantityLookup(params);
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
* Method Name:			populateCountryOfOriginLookup
* Date of Creation:		07-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				Object
* Purpose:				To open lookup window
*
********************************************************************/

/* method modified by Prosenjit on 26-09-2012. */
public String populateCountryOfOriginLookup(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
{
	
	@SuppressWarnings("unchecked")
	ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCountryOfOriginLookup(null);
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
* Method Name:			populateIECodeLookup
* Date of Creation:		23-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				Object
* Purpose:				To open lookup window
*
********************************************************************/

public String populateIECodeLookup(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
{
	
	System.out.println("=========");
	String params=request.getParameter("paramLists");
	ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateIECodeLookup(params);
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
* Method Name:			populateCHACodeLookup
* Date of Creation:		23-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				Object
* Purpose:				To open lookup window
*
********************************************************************/

public String populateCHACodeLookup(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
{
	String params=request.getParameter("paramLists");
	ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCHACodeLookup(params);
	if (ret != null)
	try {
		ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
	} catch (Exception e) {
		e.printStackTrace();
	}
	return "lookup"; // Forward name
}


/*******************************************************************
*
* Method Name:			filteredShow
* Date of Creation:		12-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,
* 						javax.servlet.http.HttpServletResponse,
* 						Object,String
* Outputs:				Object
* Purpose:				To display the records based on Show Page 
* 						Filtered Parameters.  
*
********************************************************************/

public String filteredShow(HttpServletRequest request,
	HttpServletResponse response, Object actn) throws Exception {

	/*igm_no,igm_date_s,line_no,sub_line_no,bl_no,bl_date_s,statusFlagDesc*/
	
	String igmNo= request.getParameter("igm_no_rs");
	String igmDate= request.getParameter("igm_date_s_rs");
	String lineNo= request.getParameter("line_no_rs");
	String subLineNo= request.getParameter("sub_line_no_rs");
	String blNo= request.getParameter("bl_no_rs");
	String blDate= request.getParameter("bl_date_s_rs");
	String statusFlag= request.getParameter("statusFlagDesc_rs");

	SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

	if(igmNo == null)
	{
		igmNo = "";
	}
	if(igmDate == null)
	{
		igmDate = "";
	}
	
	if(lineNo == null)
	{
		lineNo = "";
	}
	
	if(subLineNo == null)
	{
		subLineNo = "";
	}
	
	if(blNo == null)
	{
		blNo = "";
	}
	
	if(blDate == null)
	{
		blDate = "";
	}
	if(statusFlag == null)
	{
		statusFlag = "";
	}
	
	String[] obArry = {
			igmNo,
			igmDate,
			lineNo,
			subLineNo,
			blNo,
			blDate,
			statusFlag,
			sesInfo.getUserInfo().getUser_id(),
			sesInfo.getUserInfo().getSelectedZoneID()
			};
	
	@SuppressWarnings("rawtypes")
	ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
	
	if (ret != null) {
		ControllerUtil.setShowPageGridData(request,null,ret,BEApplicationHdrEBean.class.getName());
	}
	ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
	return "show"; // Forward name
}




public IBEApplicationSBeanGeneric getObjLocalRemote() {
	return objLocalRemote;
}


public void setObjLocalRemote(IBEApplicationSBeanGeneric objLocalRemote) {
	this.objLocalRemote = objLocalRemote;
}


public BEApplicationHdrEBean getBean() {
	return bean;
}


public void setBean(BEApplicationHdrEBean bean) {
	this.bean = bean;
}


public ArrayList<CntCombo> getStatusFlagDesc() {
	return statusFlagDesc;
}


public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
	this.statusFlagDesc = statusFlagDesc;
}


public ArrayList<CntCombo> getNatureOfCargo() {
	return natureOfCargo;
}


public void setNatureOfCargo(ArrayList<CntCombo> natureOfCargo) {
	this.natureOfCargo = natureOfCargo;
}


public BEApplicationCargoDetailEBean getConvBean() {
	return convBean;
}


public void setConvBean(BEApplicationCargoDetailEBean convBean) {
	this.convBean = convBean;
}


public BEApplicationContainerDetailEBean getContBean() {
	return contBean;
}


public void setContBean(BEApplicationContainerDetailEBean contBean) {
	this.contBean = contBean;
}


public static long getSerialversionuid() {
	return serialVersionUID;
}


	








}
