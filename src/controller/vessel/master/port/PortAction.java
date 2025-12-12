/*********************************************************************
 *
 * File  Name:				PortAction.java
 * Date of Creation:		    03-MAY-2012
 * Author Name:				Data Core India Pvt. Ltd.
 * Purpose:					Process Port Page's request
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
 **/

package controller.vessel.master.port;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.port.IPortSBeanGeneric;
import model.vessel.master.port.PortEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PortAction extends CommonActionHandler {
	private static final long serialVersionUID = 1L;

	IPortSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc; // Generate Combo for Active Flag
	private ArrayList<CntCombo> countryList; // Generate Combo for Country LOV
	private ArrayList<CntCombo> transshipCmbList;// Generate Combo for Port
													// Category
	private ArrayList<CntCombo> portSideCmbList;// Generate Combo for Port Side
	
	private PortEBean bean;

	public PortAction() {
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
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));

		//Priyanka Commented as per instruction of suvashis da
//		transshipCmbList = new ArrayList<CntCombo>();
//		transshipCmbList.add(new CntCombo("T", "Transshipment Port"));
//		transshipCmbList.add(new CntCombo("G", "General Port"));
		
		//Priyanka Added
		
		transshipCmbList = new ArrayList<CntCombo>();
		transshipCmbList.add(new CntCombo("G", "General Port"));
		transshipCmbList.add(new CntCombo("T", "Transshipment Port"));
		
		
		portSideCmbList = new ArrayList<CntCombo>();
		portSideCmbList.add(new CntCombo("W", "West Side"));
		portSideCmbList.add(new CntCombo("E", "East Side"));

		countryList = new ArrayList<CntCombo>();
		@SuppressWarnings("unchecked")
		ArrayList<Object> typeObjArr = (ArrayList<Object>) objLocalRemote
				.getCountryList();
		for (Object object : typeObjArr) {
			CountryEBean country = (CountryEBean) object;
			countryList.add(new CntCombo(country.getCountry_name(), country
					.getCountry_name()));
		}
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

	private IPortSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PortSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPortSBeanGeneric) obj;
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
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		@SuppressWarnings("unused")
		String[] obArry = { sesInfo.getUserInfo().getUser_id() };

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					PortEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Vessel.Master.Port.Show");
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
		ControllerUtil.setPageName(request, "Vessel.Master.Port.Add");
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
			bean = ((PortAction) actn).getBean();

		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();
		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Port Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((PortAction) actn).setBean(null);

		ControllerUtil.setPageName(request, "Vessel.Master.Port.Add");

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
		PortEBean ret = (PortEBean) objLocalRemote.getByPK(strPK);

		if (actn != null) {
			((PortAction) actn).setBean(ret);
		}
		ControllerUtil.setPageName(request, "Vessel.Master.Port.Edit");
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
			bean = ((PortAction) actn).getBean();
		}

		PortEBean oldBean = (PortEBean) objLocalRemote.getByPK(bean
				.getPort_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		Object ret = objLocalRemote.edit(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Port Modified Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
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
					PortEBean.class.getName());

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
			bean = ((PortAction) actn).getBean();
		}

		if (bean != null) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * ***************************************
			 */

			/* 'Country Code' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCountry_cd(),"Country Name","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.country_cd",chkFldErrMsg);
			found = true;
			}
			
			
			/* 'Port Abbreviation' Field validation Ends */

			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPort_nm(),"Port Name","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.port_nm",chkFldErrMsg);
			found = true;
			}
			/* 'Port Name' Field validation Ends */

			/* 'Port Category' Field validation Starts */
			/*if (bean.getFlag_one() == null || bean.getFlag_one().length() <= 0) {
				addFieldError("bean.flag_one", "Port category is required.");
				found = true;
			}*/
			/* 'Port Category' Field validation Ends */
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
			  ControllerUtil.setPageName(request, "Vessel.Master.Port.Add");	
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, "Vessel.Master.Port.Edit");	
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
			
		} else {
			return null;
		}

	}

	/*********************************************************************
	 * 
	 * Method Name: 			lookupCountry 
	 * Date of Creation:        03-MAY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Country.
	 * 
	 ********************************************************************/

	public String lookupCountry(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("unused")
		String paramLists = (String) request.getParameter("paramLists");
		// this paramLists contains the comma seperated paramLists value

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getCountryList();
		if (ret != null)
			try {
				// ControllerUtil.setLookupResult(request, response, ret);
				ControllerUtil.setLookupResult(request, response, ret,
						CountryEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	public ArrayList<CntCombo> getCountryList() {
		return countryList;
	}

	public void setCountryList(ArrayList<CntCombo> countryList) {
		this.countryList = countryList;
	}

	public ArrayList<CntCombo> getTransshipCmbList() {
		return transshipCmbList;
	}

	public void setTransshipCmbList(ArrayList<CntCombo> transshipCmbList) {
		this.transshipCmbList = transshipCmbList;
	}

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	
	public ArrayList<CntCombo> getPortSideCmbList() {
		return portSideCmbList;
	}

	public void setPortSideCmbList(ArrayList<CntCombo> portSideCmbList) {
		this.portSideCmbList = portSideCmbList;
	}

	public PortEBean getBean() {
		return bean;
	}

	public void setBean(PortEBean bean) {
		this.bean = bean;
	}

}// End of Class.
