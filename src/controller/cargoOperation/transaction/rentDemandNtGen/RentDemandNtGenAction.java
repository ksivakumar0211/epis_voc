package controller.cargoOperation.transaction.rentDemandNtGen;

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

import model.cargoOperation.transaction.rentDemandNtGen.IRentDemandNtGenSBeanGeneric;
import model.cargoOperation.transaction.rentDemandNtGen.PartyAllotOrderDemVw;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationDetailEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationShowVWEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class RentDemandNtGenAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	
	private static final String ADD_PAGE_NAME ="Cargo Operation.Transaction.Rental Demand Note Generation.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Rental Demand Note Generation.Edit";
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Rental Demand Note Generation.Show";
	private static final String VIEW_PAGE_NAME ="Cargo Operation.Transaction.Rental Demand Note Generation.View";
	private static final String BATCH_EDIT_PAGE_NAME="Cargo Operation.Transaction.Rental Demand Note Generation.Batch Edit";
	
	
	IRentDemandNtGenSBeanGeneric objLocalRemote = null;
	LicenseRentDemandNoteGenerationEBean bean;
	LicenseRentDemandNoteGenerationDetailEBean detailBean;
	LicenseRentDemandNoteGenerationShowVWEBean showBean;
	
	private ArrayList<CntCombo> demandNoteTypeDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	public IRentDemandNtGenSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IRentDemandNtGenSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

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
	
	
	public RentDemandNtGenAction() {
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
	
	private IRentDemandNtGenSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RentDemandNtGenSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return (IRentDemandNtGenSBeanGeneric) obj;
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
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		this.getSession(sesInfo.getUserInfo().getSelectedZoneID());
		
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
			bean = ((RentDemandNtGenAction) actn).getBean();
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
		
		
						
		if (((String[])ret)[1].trim().equals("Demand note generation Process Successful") && !((String[])ret)[3].trim().equals(""))
		{	
			/* Commented By Soumita */
			/*ControllerUtil.setPageSuccessMessage(request,
					"License Rent Demand Note Generation Added Successfully");
			ControllerUtil.setPageSuccessMessage(request,((String[])ret)[1]);*/
			
			/* Added By Soumita */
			String id = ((String[])ret)[2];
			//ControllerUtil.setPageSuccessMessage(request,"Rental Demand Note Generation Added Successfully -  <b><font color='navy'>"+id+"</font></b>");
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			bean.setProcess_id(((String[])ret)[2]);
			bean.setAllotment_order_no(((String[])ret)[3]);
			bean.setParty_code(((String[])ret)[4]);
			bean.setStatus_flag(((String[])ret)[5]);
			((RentDemandNtGenAction) actn).setBean(bean);
			return edit(request,response,actn);//"add"; // Forward name
		} else {
			
			/*ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			*/
			/*if(((String[])ret)[0].equals("ERROR"))*/
			/*if(((String[])ret)[1].equals("Demand note generation Process already done for this date and party"))*/
				
			/*ControllerUtil.setPageErrorMessage(request,"Procedure Error");*/
			
			/* Commented By Soumita */
			
			/*ControllerUtil.setPageErrorMessage(request,((String[])ret)[1]);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
*/		
			bean.setProcess_id(((String[])ret)[2]);
			//ControllerUtil.setPageErrorMessage(request,((String[])ret)[1]);
			//return show(request,response,actn); // Forward name
			return batchShowForEdit(request,response,actn); // Forward name
			}
		
//		return show(request,response,actn); // Forward name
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
			bean = ((RentDemandNtGenAction) actn).getBean();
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
       
		/* Added By soumita */
		if (actn != null)
        {
			bean = ((RentDemandNtGenAction) actn).getBean();
		}
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		LicenseRentDemandNoteGenerationEBean ret = new LicenseRentDemandNoteGenerationEBean();
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
			Object[] param={pkValArry[0],pkValArry[1],pkValArry[2],pkValArry[3]};
			ret = (LicenseRentDemandNoteGenerationEBean) objLocalRemote.getByPK(param);
		}
		else{
			String process_id=bean.getProcess_id();
			String allotment_no=bean.getAllotment_order_no();
			String party_code=bean.getParty_code();
			String status=bean.getStatus_flag();
			Object[] param={process_id,party_code,allotment_no,status};
//			String[] param={process_id,allotment_no,party_code,status};
			ret = (LicenseRentDemandNoteGenerationEBean) objLocalRemote.getByPK(param);
		}
		//Added for GST Implementation 	
		String assessDate = ModelUtil.dateYYYYToString(ret.getAssess_date());
		System.out.println("assessDate********"+assessDate);
		request.getSession().setAttribute("ASSESS_DT", assessDate);
		//GST Implementation 
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
//		LicenseRentDemandNoteGenerationEBean ret = (LicenseRentDemandNoteGenerationEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1],pkValArry[2],pkValArry[3]});
		
		@SuppressWarnings("rawtypes")
		ArrayList licenseDemandNoteDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getDtlBean().toArray(), LicenseRentDemandNoteGenerationDetailEBean.class.getName());
		
		ret.setDtlBean(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"licenseDemandNoteGenDtl_grid_id",licenseDemandNoteDtlList,LicenseRentDemandNoteGenerationDetailEBean.class.getName());
			((RentDemandNtGenAction) actn).setBean(ret);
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
	
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((RentDemandNtGenAction) actn).getBean();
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
				ControllerUtil.setPageSuccessMessage(request,"Rental Demand Note Generation Updated Successfully -  <b><font color='navy'>"+((String[])ret)[2]+"</font></b>");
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
	
/* Added By Soumita on 11-03-2013 */
	
	/*********************************************************************
	*
	* Method Name:			confirm
	* Date of Creation:		07-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	public String confirm(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		bean = ((RentDemandNtGenAction) actn).getBean();
		

		bean.setStatus_flag("S");
		bean.setCreated_by("A0001");
		Object ret = objLocalRemote.confirm(bean);
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Rental Demand Note Generated Successfully- <b><font color='navy'>"+((String[])ret)[5]+"</font></b>");
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
		
		
	}
	
	/* Adding Ends : Soumita on 11-03-2013 */
	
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
		/* Added By Soumita on 11.03.2013 */
		if (actn != null)
        {
			bean = ((RentDemandNtGenAction ) actn).getBean();
		}
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		String process_id = "";
		String allotment_no ="";
		String party_code ="";
		String status ="";
		Object ret =null;
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();	
				process_id = pkValArry[0];
				party_code = pkValArry[1];
				allotment_no = pkValArry[2];
				status = pkValArry[3];
		}
		else{
			process_id = bean.getProcess_id();
			allotment_no = bean.getAllotment_order_no();
			party_code = bean.getParty_code();
			status = bean.getStatus_flag();
		}
		
		String[] pk = {process_id,party_code,allotment_no};
		
		/*if(pkValArry[3].equals("D"))
		{*/
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Rental Demand Note Generation Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else if (((String[])ret)[0].equals("success")){

				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Demand Note Generation ");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Can't Delete Rental Rent Demand Note Generation...");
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
			al.add("Rental Demand Note Generation Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Rental Demand Note Generation Detail");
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
		String totalAmount= request.getParameter("grand_total_amt_rs");
		String statusFlag= request.getParameter("statusFlagDesc_rs");
		String demandNoteTypeFlag= request.getParameter("demandNoteTypeDesc_rs");
		String cfsNo= request.getParameter("cfs_no_rs");
		String cfsDate= request.getParameter("payment_date_s_rs");
		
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
		if(cfsNo == null)
		{
			cfsNo = "";
		}
		if(cfsDate == null)
		{
			cfsDate = "";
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
				sesInfo.getUserInfo().getSelectedZoneID(),
				cfsNo,
				cfsDate
				};	
		
		this.getSession(sesInfo.getUserInfo().getSelectedZoneID());
		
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
	
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpParty(zoneID);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PartyAllotOrderDemVw.class.getName());
			
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "lookup"; // Forward name 
	}
	
	public Object lookUpAutoParty(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoParty(new String[]{"allot","%"+request.getParameter("term")+"%",
																										"zoneId",zoneID}));
		return "ajaxReturn";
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
	public void getSession(String zone_id) {
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" DELETE FROM GN_ACTIVE_SESSION ";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
					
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
		
		Connection conn1 = ModelUtil.getDSConnection();
		PreparedStatement pstmt2 = null;
		Statement stmt2 = null;
		ResultSet rs2 = null;
		
		String sql=" INSERT INTO GN_ACTIVE_SESSION VALUES ('"+zone_id+"')";
		
		try 
		{
			pstmt2 = conn1.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt2 = conn1.createStatement();
			rs2 = pstmt2.executeQuery(sql);
		
			rs2.close();
			stmt2.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	public String reportGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		String str = strPKs.split(",")[4];
		request.getSession().setAttribute("PARAM",str );
		return "report";
	}
	
	/* Added by Soumita on 25.10.2013 as per Issue ID - CR22OCT13_0078 */
	/***********************************************************************
	*
	* Method Name:			batchShowForEdit
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	************************************************************************/	
	public String batchShowForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
			
		if (actn != null)
		{
			bean = ((RentDemandNtGenAction) actn).getBean();
		}
		
		String gridIds="licenseDemandNoteGenDtl_grid_id";
		String processId = bean.getProcess_id();
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(processId);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,gridIds,ret,LicenseRentDemandNoteGenerationShowVWEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, BATCH_EDIT_PAGE_NAME);
		
		return "batchShowForEdit"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			confirmBatch
	* Date of Creation:		25-OCT-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	public String confirmBatch(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" UPDATE PO_DEMAND_NOTE_DATA SET STATUS_FLAG='S' WHERE STATUS_FLAG='D' AND DEMAND_NOTE_TYPE='R' ";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
					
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
	
		ControllerUtil.setPageSuccessMessage(request,"Rental Demand Note Generated Successfully");
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			deleteBatch
	* Date of Creation:		25-OCT-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	public String deleteBatch(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" DELETE FROM PO_DEMAND_NOTE_DATA WHERE STATUS_FLAG='D' AND DEMAND_NOTE_TYPE='R' ";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
					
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
		
				
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
		
		
	}
	
	/* Adding Ends : Soumita */
}
