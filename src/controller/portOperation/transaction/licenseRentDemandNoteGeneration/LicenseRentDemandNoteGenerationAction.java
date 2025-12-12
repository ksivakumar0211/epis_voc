/*********************************************************************
*
* File Name:				LicenseRentDemandNoteGenerationAction.java 
* Date of Creation:		    03-july-2012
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

package controller.portOperation.transaction.licenseRentDemandNoteGeneration;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.licenseRentDemandNoteGeneration.ILicenseRentDemandNoteGenerationSBeanGeneric;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationDetailEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationShowVWEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.PartyLovVWEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class LicenseRentDemandNoteGenerationAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Transaction.Demand Note Generation.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Demand Note Generation.Edit";
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Demand Note Generation.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Demand Note Generation.View";
	
	ILicenseRentDemandNoteGenerationSBeanGeneric objLocalRemote = null;
	LicenseRentDemandNoteGenerationEBean bean;
	LicenseRentDemandNoteGenerationDetailEBean detailBean;
	LicenseRentDemandNoteGenerationShowVWEBean showBean;

	private ArrayList<CntCombo> demandNoteTypeDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	
	public LicenseRentDemandNoteGenerationEBean getBean() {
		return bean;
	}

	public void setBean(LicenseRentDemandNoteGenerationEBean bean) {
		this.bean = bean;
	}

	public LicenseRentDemandNoteGenerationDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(LicenseRentDemandNoteGenerationDetailEBean detailBean) {
		this.detailBean = detailBean;
	}

	
	public LicenseRentDemandNoteGenerationShowVWEBean getShowBean() {
		return showBean;
	}

	public void setShowBean(LicenseRentDemandNoteGenerationShowVWEBean showBean) {
		this.showBean = showBean;
	}

	public ArrayList<CntCombo> getDemandNoteTypeDesc() {
		return demandNoteTypeDesc;
	}

	public void setDemandNoteTypeDesc(ArrayList<CntCombo> demandNoteTypeDesc) {
		this.demandNoteTypeDesc = demandNoteTypeDesc;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
		/* Default Constructor */
	public LicenseRentDemandNoteGenerationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ILicenseRentDemandNoteGenerationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LicenseRentDemandNoteGenerationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return (ILicenseRentDemandNoteGenerationSBeanGeneric) obj;
	}	
	
	/********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		demandNoteTypeDesc = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();
		
		demandNoteTypeDesc.add(new CntCombo("R","Rental Plot"));
		demandNoteTypeDesc.add(new CntCombo("D","Port Transit Area"));
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		return null;
	}
	
	/***********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	************************************************************************/
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	/***********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	************************************************************************/	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/***********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	************************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);	// M.E. *************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		
		return ControllerUtil.multiEntrySetForward(request, "add"); 	// M.E. ************
			
	}
	
	/***********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	************************************************************************/
	
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((LicenseRentDemandNoteGenerationAction) actn).getBean();
		}
		/*ControllerUtil.setAuditInfo(request, bean);*/
		
		/*Added for ZONE-Id*/
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 String user = sesInfo.getUserInfo().getUser_id();
		 
		 /*bean.setZone_id(zoneID);*/
		/*End*/
		 		
		Object ret = null;
		
		/*Enumeration en = request.getParameterNames();*/
		
		String party_code = this.getPartyCd(bean);
		bean.setParty_code(party_code);
		bean.setCreated_by(user);
		objLocalRemote.setZone(zoneID);
		ret = objLocalRemote.add(bean);
						
		if (((String[])ret)[1].trim().equals("Demand note generation Process Successful"))
		{	
			/*ControllerUtil.setPageSuccessMessage(request,
					"License Rent Demand Note Generation Added Successfully");*/
			ControllerUtil.setPageSuccessMessage(request,((String[])ret)[1]);
		} else {
			
			/*ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			*/
			/*if(((String[])ret)[0].equals("ERROR"))*/
			/*if(((String[])ret)[1].equals("Demand note generation Process already done for this date and party"))*/
				
			/*ControllerUtil.setPageErrorMessage(request,"Procedure Error");*/
			ControllerUtil.setPageErrorMessage(request,((String[])ret)[1]);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
		}
		
		ControllerUtil.multiEntryClean(request);
		/*((RentVacationApplicationAction) actn).setBean(null);*/
		
		return show(request,response,actn); // Forward name
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		String vTask = (String) request.getParameter("task");
		
		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAdd(request, response, atn, "add");
		}
				
		return null;
	}
	
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((LicenseRentDemandNoteGenerationAction) actn).getBean();
		}
		
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			
			/** Expected Arrival/Departure Date start **/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAssess_date(),"Assessment Date","MD",null, null); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.assess_date_s",chkFldErrMsg);
				found = true;
			}
			
		}
	       			
		if (found)
		{		
			//String[] gridId={"CalinfDetail_grid_id"};
			//String[] ebeanClassName={CALINFDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request,null,null);	// M.E.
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
			return (Object) new Object[] {pageName,getFieldErrors() };
		} 
		else
		{
			return null;
		}
		
	 
		
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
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
		
		LicenseRentDemandNoteGenerationEBean ret = (LicenseRentDemandNoteGenerationEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1],pkValArry[2],pkValArry[3]});
		
		@SuppressWarnings("rawtypes")
		ArrayList licenseDemandNoteDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getDtlBean().toArray(), LicenseRentDemandNoteGenerationDetailEBean.class.getName());
		
		ret.setDtlBean(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"licenseDemandNoteGenDtl_grid_id",licenseDemandNoteDtlList,LicenseRentDemandNoteGenerationDetailEBean.class.getName());
			((LicenseRentDemandNoteGenerationAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("licenseDemandNoteGenDtl_grid_id", request, licenseDemandNoteDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when		  
		 * Status Flag will be S -> Submit
		 * */
		
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((LicenseRentDemandNoteGenerationAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {sesInfo.getUserInfo().getUser_id(),sesInfo.getUserInfo().getDefaultZoneID()};
		
		bean.setCreated_by(obArry[0]);
		objLocalRemote.setZone(obArry[1]);
		
				
		@SuppressWarnings("rawtypes")
		ArrayList licenseRentDemandNoteDtlList = ControllerUtil.multiEntryCollectAll("licenseDemandNoteGenDtl_grid_id",request);// M.E. ************************
		bean.setDtlBean(licenseRentDemandNoteDtlList);
		
		Object ret = objLocalRemote.edit(bean);
		//String dirName = ((String[])ret)[1];			//this code was used when process called from action.
		//String dirName_arr[] = dirName.split("#");
		
		if (((String[])ret)[0].equals("success"))
		{
			/** this has been commented on 14.11.2012 **/
			//String s = (String)ediGeneration(bean,dirName_arr[1]);
			//if(s.equals("success"))
				ControllerUtil.setPageSuccessMessage(request,"Demand Note Generation Updated Successfully");
			//else if(s.equals(null))
				//ControllerUtil.setPageErrorMessage(request, "Error: " + s);
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
		
	}
	
	/** following code has been ignored as called from sbean. **/
	public String ediGeneration(Object ob,String dirName){
		
		LicenseRentDemandNoteGenerationEBean licenseDemandEBean = (LicenseRentDemandNoteGenerationEBean) ob;
		
		try{
		if (licenseDemandEBean.getStatus_flag().equals("S")) {
			
			/* The following block of code decides which type of file is to be generated - Start */
			String fileExtn = "";
			
			if(Double.parseDouble(licenseDemandEBean.getRent_amount()) > 0)
			{
				fileExtn = ".crn";
			}
			else if (Double.parseDouble(licenseDemandEBean.getRent_amount()) < 0)
			{
				fileExtn = ".dbn";
			}
			/* The above block of code decides which type of file is to be generated - End */
			
			Object[] objt = {licenseDemandEBean.getProcess_id(),licenseDemandEBean.getParty_cd(),licenseDemandEBean.getAllotment_order_no(),ModelUtil.dateTimeYYYYToString(licenseDemandEBean.getCreated_on())};
			
			CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) objLocalRemote.getCounterPaymentEBean(objt);
			
			Object retObj = objLocalRemote.returnEDIMsgForDemurrageEndorsement(counterPaymentEBean);
			String msg = retObj.toString();
			String filename = msg.substring(17, 25);
			//String dirName = EjbProperties.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR); 
			String fileName = filename + fileExtn;
			File dir = new File(dirName);
			if (dir.exists()) {
				System.out.println("Directory already exists");

			} else {
				System.out.println("New Directory creation");
				dir.mkdirs();
			}
			File actualFile = new File(dir, fileName);
			if (actualFile.createNewFile())
				System.out.println("File is created");
			try {
				BufferedWriter out = new BufferedWriter(new FileWriter(
						actualFile));
				String outText = msg.toString();
				out.write(outText);
				out.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			return("success");
		  }
		 }
			catch (Exception e) {
			e.printStackTrace();
			String eMsg = getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			}
		return null;
	}
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
       
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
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
		
		String[] pk = {pkValArry[0],pkValArry[1],pkValArry[2]};
		
		if(pkValArry[3].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Demand Note Generation Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Demand Note Generation ");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Can't Delete License Rent Demand Note Generation...");
			al.add("Application Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteLicenseRentDemandDtl
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Daily 
	* 						Transaction Summary Detail Tab
	*
	**********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String onGridDeleteLicenseRentDemandDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, LicenseRentDemandNoteGenerationDetailEBean.class, "licenseDemandNoteGenDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "LicenseRentDemandNoteGenerationDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Demand Note Generation Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Demand Note Generation Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		//new addition by Prosenjit.
		String gridIds[]={"licenseDemandNoteGenDtl_grid_id"};
		String ebeanClassName[]={LicenseRentDemandNoteGenerationDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		//end of addtion.
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,
	* 						Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page 
	* 						Filtered Parameters.  
	*
	*********************************************************************/	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String processId= request.getParameter("process_id_rs");
		String demandId= request.getParameter("demand_note_id_rs");
		String runDate= request.getParameter("run_date_rs");
		String assessmentDate= request.getParameter("assessment_date_rs");
		String allotmentOrderNo = request.getParameter("allotment_order_no_rs");
		String partyName= request.getParameter("party_name_rs");
		String totalAmount= request.getParameter("rent_amount_rs");
		String statusFlag= request.getParameter("statusFlagDesc_rs");
		String demandNoteTypeFlag= request.getParameter("demandNoteTypeDesc_rs");
				
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(processId == null)
		{
			processId = "";
		}
		if(demandId == null)
		{
			demandId = "";
		}
		if(runDate == null)
		{
			runDate = "";
		}		
		if(assessmentDate == null)
		{
			assessmentDate = "";
		}
		if(allotmentOrderNo == null)
		{
			allotmentOrderNo = "";
		}
		if(partyName == null)
		{
			partyName = "";
		}
		
		if(totalAmount == null)
		{
			totalAmount = "";
		}
		
		if(statusFlag == null)
		{
			statusFlag = "";
		}
		if(demandNoteTypeFlag == null)
		{
			demandNoteTypeFlag = "";
		}
				
		String[] obArry = {
				processId,
				demandId,
				runDate,
				assessmentDate,
				allotmentOrderNo,
				partyName,
				totalAmount,
				statusFlag,
				demandNoteTypeFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				};	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LicenseRentDemandNoteGenerationShowVWEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
		
	}
	
	/*******************************************************************
	*
	* Method Name:			lookUpParty
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	public Object lookUpParty(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpParty(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PartyLovVWEBean.class.getName());
			
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "lookup"; // Forward name 
	}

	/*********************************************************************
	*
	* Method Name:			getPartyCd
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getPartyCd(Object obj)
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		/*String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";*/
		bean = (LicenseRentDemandNoteGenerationEBean) obj;
		String sql="SELECT * FROM po_demand_note_party_vw_180 WHERE AGENT_NM = '" + bean.getAgent_nm() +"'" ;
		String party_cd = "";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt.executeQuery(sql);
			while(rs1!=null && rs1.next()){
				party_cd = rs1.getString(1);
			}
			rs1.close();
			stmt1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		return party_cd;
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		03-December-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	@SuppressWarnings("null")
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
				
		request.getSession().setAttribute("PARAM", strPKs);
		return "bill";
	}
	
	
}
