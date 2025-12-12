 package controller.railwayOperation.transaction.endorsement;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.transaction.assesment.AssesmentHdrEBean;
import model.railwayOperation.transaction.endorsement.EndorsementDtlEBean;
import model.railwayOperation.transaction.endorsement.EndorsementHdrEBean;
import model.railwayOperation.transaction.endorsement.IEndorsementRailSBeanGeneric;
import model.railwayOperation.transaction.rakeDeparture.RakeDepartureDetailEBean;
import model.railwayOperation.transaction.rakeDeparture.RakeDepartureVesselDetailEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonsReadyForDepartureViewEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class EndorsementAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;

	IEndorsementRailSBeanGeneric objLocalRemote = null;
	private EndorsementHdrEBean bean;
	
	
	private static final String  ADD_PAGE_NAME="Railway Operation.Transaction.Endorsement.Add";
	private static final String EDIT_PAGE_NAME="Railway Operation.Transaction.Endorsement.Edit";
	private static final String VIEW_PAGE_NAME="Railway Operation.Transaction.Endorsement.View";
	private static final String SHOW_PAGE_NAME="Railway Operation.Transaction.Endorsement.Show";
	private String sysdate = ModelUtil.dateTimeYYYYToString(new Date());
	
	private ArrayList<CntCombo> cargoContFlagDesc;
	private ArrayList<CntCombo> endorsedFlagDesc;
	private ArrayList<CntCombo> paymentModeDesc;
	
	public EndorsementAction() 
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
		cargoContFlagDesc = new ArrayList<CntCombo>();
		cargoContFlagDesc.add(new CntCombo("C", "Cargo"));
		cargoContFlagDesc.add(new CntCombo("T", "Container")); 
		
		endorsedFlagDesc = new ArrayList<CntCombo>();
		endorsedFlagDesc.add(new CntCombo("Y", "Yes"));
		endorsedFlagDesc.add(new CntCombo("N", "No")); 
		
		paymentModeDesc = new ArrayList<CntCombo>();
		paymentModeDesc.add(new CntCombo("E", "EDI"));
		paymentModeDesc.add(new CntCombo("P", "PCS"));
		paymentModeDesc.add(new CntCombo("S", "Counter"));
		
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
	
	private IEndorsementRailSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("EndorsementRailSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEndorsementRailSBeanGeneric) obj;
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddEndorsementDtl")) 
		{
			return validateDtl(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditEndorsementDtl")) 
		{
			return validateDtl(request, response, actn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateDtl
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			endorsementBean = ((EndorsementAction) actn).getEndorsementBean();
		}
		
		
		chkFldErrMsg = ValidateUtil.chkFld(endorsementBean.getAsst_bill_no(),"Assesment Bill No","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("endorsementBean.asst_bill_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(endorsementBean.getCargo_cont_flag(),"Cargo/Container Flag","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("endorsementBean.cargo_cont_flag",chkFldErrMsg);
			found = true;
		}
		
		
		if (found)
		{	
			try {
				
				String gridIds[]={"DTL_GRID"};
				String ebeanClassName[]={EndorsementDtlEBean.class.getName()};
				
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
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((EndorsementAction) actn).getBean();
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getEndorse_date(),"Endorsement Date","MD",null, null);
		if (chkFldErrMsg != null)
		{				
			addFieldError("bean.endorse_date_s",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent_cd(),"	Agent","M"); 
		if (chkFldErrMsg != null) 
		{ 
			addFieldError("bean.agent_cd",chkFldErrMsg);
			found = true;
		}
		
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"DTL_GRID"};
				String ebeanClassName[]={EndorsementDtlEBean.class.getName()};
				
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
			bean = ((EndorsementAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone_id= sesInfo.getUserInfo().getSelectedZoneID();	
		
		bean.setZone_id(zone_id);
		
		@SuppressWarnings("rawtypes")
		ArrayList dtlList =ControllerUtil.multiEntryCollectAll("DTL_GRID",request);// M.E. ************************
		ArrayList finaldtlList = new ArrayList();
	
		// Code to Filter only those Records which have the Endorsed value ="Y"
		//  --------------- Start---------------
		for(int i=0;i<dtlList.size();i++)
		{
			EndorsementDtlEBean endorsementDtlEBean = (EndorsementDtlEBean)dtlList.get(i);
			if(endorsementDtlEBean.getEndorsed().equals("Y"))
			{
				finaldtlList.add(endorsementDtlEBean);
			}
		}
		bean.setEndorsementDtl(finaldtlList);// M.E. ************************
	    //  ----------------- End ----------------
		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			String returnMsg =null;
			
			if(((String[])ret)[2]==null )
			   {
				    returnMsg = "Endorsement done Successfully: Generated Endorsement number is :"+((String[])ret)[1] ;
			   }
			else{
				returnMsg = "Endorsement done Successfully: Generated Endorsement number is :"+((String[])ret)[1] +"and CFS number for Additional Payment is:"+((String[])ret)[2] ;
			}
			ControllerUtil.setPageSuccessMessage(request,returnMsg);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"DTL_GRID"};
				String ebeanClassName[]={EndorsementDtlEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((EndorsementAction) actn).setBean(null);
		return show( request,response, actn); // Forward name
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
		
		EndorsementHdrEBean ret = (EndorsementHdrEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
			((EndorsementAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Dtl Tab
		ArrayList dtl = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getEndorsementDtl().toArray(), EndorsementDtlEBean.class.getName());

		ret.setEndorsementDtl(null);
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "DTL_GRID",dtl,EndorsementDtlEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("DTL_GRID", request, dtl,actn);
		
		ControllerUtil.enableViewMode(request);
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);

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
		return null;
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
		
			String endrBillNo= request.getParameter("endr_bill_no_rs");
			String endrDt_s= request.getParameter("endorse_date_s_rs");
			String totRefundAmt= request.getParameter("tot_refund_amt_rs");
			
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			
			
			String[] obArry = {
					endrBillNo,
					endrDt_s,
					totRefundAmt,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
			
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,EndorsementHdrEBean.class.getName());
			}
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			return "show"; // Forward name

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
			return null;
			}

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	private EndorsementDtlEBean endorsementBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForEndorsementDtl
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForEndorsementDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		endorsementBean = ((EndorsementAction) actn).getEndorsementBean();
		
		String Grid[]={"DTL_GRID"};
		String Ebean[]={EndorsementDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,endorsementBean,"DTL_GRID",request,WagonDetailEBean .class.getName(),null,Grid,Ebean);// M.E.
		
		((EndorsementAction) actn).setEndorsementBean(null);
		ControllerUtil.setActiveTag(request, "1");
		
		//calculating detail values and set to hdr fields:Starts //
		
		@SuppressWarnings("rawtypes")
		ArrayList dtlList =ControllerUtil.multiEntryCollectAll("DTL_GRID",request);// M.E. ************************
	
		DecimalFormat zeroDForm = new DecimalFormat("#0.00");	
		
			double assAmt=0.00;
			double assServTaxAmt=0.00;
			double assTDSAmt=0.00;
			double actTotalAmt=0.00;
			double actTotalStAmt=0.00;
			double actTotalTDSAmt=0.00;
			double totalRefundAmt=0.00;
			double totalAssessedAmt=0.00;
			double totalActualAmt=0.00;
			
			for(int i=0;i<dtlList.size();i++)
			{
				EndorsementDtlEBean endorsementDtl=(EndorsementDtlEBean) dtlList.get(i);
				
				if(endorsementDtl.getEndorsed().equals("Y")){
					
				
				if(endorsementDtl.getAss_amt().length()>0)
				{
					double dtlAssAmt=Double.parseDouble(endorsementDtl.getAss_amt());
					assAmt=assAmt+dtlAssAmt;
				//	assAmt=Double.valueOf(zeroDForm.format(Math.round(assAmt)));
				//	assAmt=Double.valueOf(zeroDForm.format(assAmt));
					assAmt=Double.parseDouble(zeroDForm.format(assAmt));
					
				}
				
				if(endorsementDtl.getAss_st_amt().length()>0)
				{
					double dtlassServTaxAmt=Double.parseDouble(endorsementDtl.getAss_st_amt());
					assServTaxAmt=assServTaxAmt+dtlassServTaxAmt;
				//	assServTaxAmt=Double.valueOf(zeroDForm.format(Math.round(assServTaxAmt)));
					assServTaxAmt=Double.parseDouble(zeroDForm.format(assServTaxAmt));
						
				}
				
				if(endorsementDtl.getAss_tds_amt().length()>0)
				{
					double dtlTDSAmt=Double.parseDouble(endorsementDtl.getAss_tds_amt());
					assTDSAmt=assTDSAmt+dtlTDSAmt;
				//	assTDSAmt=Double.valueOf(zeroDForm.format(Math.round(assTDSAmt)));
					assTDSAmt=Double.parseDouble(zeroDForm.format(assTDSAmt));
					
				}
				
				if(endorsementDtl.getAct_amt().length()>0)
				{
					double dtlActTotalAmt=Double.parseDouble(endorsementDtl.getAct_amt());
					actTotalAmt=actTotalAmt+dtlActTotalAmt;
				//	actTotalAmt=Double.valueOf(zeroDForm.format(Math.round(actTotalAmt)));
					actTotalAmt=Double.parseDouble(zeroDForm.format(actTotalAmt));
					
					
				}
				
				if(endorsementDtl.getAct_st_amt().length()>0)
				{
					double dtlactTotalStAmt=Double.parseDouble(endorsementDtl.getAct_st_amt());
					actTotalStAmt=actTotalStAmt+dtlactTotalStAmt;
				//	actTotalStAmt=Double.valueOf(zeroDForm.format(Math.round(actTotalStAmt)));
					actTotalStAmt=Double.parseDouble(zeroDForm.format(actTotalStAmt));
					
				}
				
				
				if(endorsementDtl.getAct_tds_amt().length()>0)
				{
					double dtlactTotalTDSAmt=Double.parseDouble(endorsementDtl.getAct_tds_amt());
					actTotalTDSAmt=actTotalTDSAmt+dtlactTotalTDSAmt;
				//	actTotalTDSAmt=Double.valueOf(zeroDForm.format(Math.round(actTotalTDSAmt)));
					actTotalTDSAmt=Double.parseDouble(zeroDForm.format(actTotalTDSAmt));
					
				}
				
				if(endorsementDtl.getRefund_amt().length()>0)
				{
					double dtlTotalRefundAmt=Double.parseDouble(endorsementDtl.getRefund_amt());
					totalRefundAmt=totalRefundAmt+dtlTotalRefundAmt;
				//	totalRefundAmt=Double.valueOf(zeroDForm.format(Math.round(totalRefundAmt)));
					totalRefundAmt=Double.parseDouble(zeroDForm.format(totalRefundAmt));
					
				}
				
				if(endorsementDtl.getTot_ass_amt().length()>0)
				{
					double dtlAssessedAmt=Double.parseDouble(endorsementDtl.getTot_ass_amt());
					totalAssessedAmt=totalAssessedAmt+dtlAssessedAmt;
				//	totalAssessedAmt=Double.valueOf(zeroDForm.format(Math.round(totalAssessedAmt)));
					totalAssessedAmt=Double.parseDouble(zeroDForm.format(totalAssessedAmt));
					
				}
				
				if(endorsementDtl.getTot_act_amt().length()>0)
				{
					double dtlTotalActualAmt=Double.parseDouble(endorsementDtl.getTot_act_amt());
					totalActualAmt=totalActualAmt+dtlTotalActualAmt;
				//	totalActualAmt=Double.valueOf(zeroDForm.format(Math.round(totalActualAmt)));
					totalActualAmt=Double.parseDouble(zeroDForm.format(totalActualAmt));
					
				}//Double.parseDouble(zeroDForm.format(
				bean.setAssessed_tot_amt(zeroDForm.format(assAmt));	
				bean.setAssessed_tot_ser_tax(zeroDForm.format(assServTaxAmt));
				bean.setAssessed_tot_tds(zeroDForm.format(assTDSAmt));
				bean.setActual_tot_amt(zeroDForm.format(actTotalAmt));
				bean.setActual_tot_ser_tax(zeroDForm.format(actTotalStAmt));
				bean.setActual_tot_tds(zeroDForm.format(actTotalTDSAmt));
				bean.setTot_refund_amt(zeroDForm.format(totalRefundAmt));
				bean.setAssessed_amt(zeroDForm.format(totalAssessedAmt));
				bean.setActual_amt(zeroDForm.format(totalActualAmt));
				bean.setTot_refund_amt_abs(zeroDForm.format((Math.abs(totalRefundAmt))));
			  }
			}
			
			//calculating detail values and set to hdr fields:Ends //
			
			return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddEndorsementDtl
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddEndorsementDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForEndorsementDtl(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditEndorsementDtl
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditEndorsementDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForEndorsementDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickEndorsement
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickEndorsementDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((EndorsementAction)actn).getEndorsementBean(), "DTL_GRID", "bean", "endorsementBean", request);
		ControllerUtil.setActiveTag(request, "1");
		EndorsementDtlEBean endrDtl = ((EndorsementAction)actn).getEndorsementBean();
		String GridIds[]={"DTL_GRID"};
		String EbeanClassName[]={EndorsementDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, GridIds, EbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteEndorsementDtl
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		return null;

	}
	

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//DETAIL ENTRY EMD
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	

	/*********************************************************************
	*
	* Method Name:			lookUpAsstBillNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAsstBillNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		/*String params=request.getParameter("paramLists");
		String billNo="";
		@SuppressWarnings("rawtypes")
		ArrayList endorsementDetailList =ControllerUtil.multiEntryCollectAll("DTL_GRID",request);
		for(int i=0;i<endorsementDetailList.size();i++)
		{
			EndorsementDtlEBean detail=(EndorsementDtlEBean) endorsementDetailList.get(i);
			if(billNo.equals(""))
				billNo="'"+detail.getAsst_bill_no()+"'";
			else
				billNo=billNo+",'"+detail.getAsst_bill_no()+"'";
		}
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAsstBillNo(params+"#"+billNo);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AssesmentHdrEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}*/
		
		String params=request.getParameter("paramLists");
		String billNo ="";
		DecimalFormat zeroDForm = new DecimalFormat("#0.00");
		DecimalFormat zeroForm = new DecimalFormat("#");
		
		Object ob = ControllerUtil.adjustMultiEntryLookup("lookUpAsstBillNo", new String[]{"asst_bill_no"},
				EndorsementDtlEBean.class, actn, "DTL_GRID", request);
        
		Object[] obArry = (Object[])ob;
		boolean openLookup = (Boolean)obArry[0];
		
		if(openLookup)
		{
			@SuppressWarnings("rawtypes")
			ArrayList endorsementDetailList =ControllerUtil.multiEntryCollectAll("DTL_GRID",request);
			for(int i=0;i<endorsementDetailList.size();i++)
			{
				EndorsementDtlEBean detail=(EndorsementDtlEBean) endorsementDetailList.get(i);
				if(billNo.equals(""))
					billNo="'"+detail.getAsst_bill_no()+"'";
				else
					billNo=billNo+",'"+detail.getAsst_bill_no()+"'";
			}
			
			@SuppressWarnings("unchecked")
			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAsstBillNo(params+"#"+billNo);
			if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AssesmentHdrEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}	
			
			/*@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookUpAsstBillNo(params+"#"+billNo);
			
			
			ControllerUtil.setLookupResult(request, response, ret, AssesmentHdrEBean.class.getName());*/
			return "mlookup";
		}
		else{
			@SuppressWarnings("rawtypes")
			ArrayList resultList = (ArrayList)obArry[1];
			
			if (actn != null)
			{
				endorsementBean = ((EndorsementAction) actn).getEndorsementBean();
				bean = ((EndorsementAction) actn).getBean();
			}
			
			
			for(int ctr = 0; ctr < resultList.size(); ctr++)
			{
				EndorsementDtlEBean endorsementDtlEBean= new EndorsementDtlEBean();
				endorsementDtlEBean = (EndorsementDtlEBean)resultList.get(ctr);
				String[] params1={endorsementDtlEBean.getAsst_bill_no(),bean.getAgent_cd()};
				
				ArrayList  result=(ArrayList) objLocalRemote.populateAssesmentDtl(params1);
			/*	DecimalFormat zeroDForm = new DecimalFormat("#0.00");
				DecimalFormat zeroForm = new DecimalFormat("#");*/
				if(!result.isEmpty())
				{
					Object[] obj=(Object[])result.get(0);
					
					 if(obj[0]!=null)
						 endorsementDtlEBean.setAsst_bill_no(obj[0].toString());
					
					if(obj[3]!=null)
						endorsementDtlEBean.setVessel_no(obj[3].toString());
					
					if(obj[4]!=null)
						endorsementDtlEBean.setCargo_cd(obj[4].toString());
					
					if(obj[6]!=null)
						endorsementDtlEBean.setCargo_cont_flag(obj[6].toString());
					
					if(endorsementDtlEBean.getCargo_cont_flag().equalsIgnoreCase("C"))
						{
						endorsementDtlEBean.setCargoContFlagDesc("Cargo");
						}
						else if(endorsementDtlEBean.getCargo_cont_flag().equalsIgnoreCase("T"))
							{
							endorsementDtlEBean.setCargoContFlagDesc("Container");
							}
					
					if(obj[7]!=null)
						endorsementDtlEBean.setAss_loaded_20(zeroForm.format(Math.round(Double.parseDouble(obj[7].toString()))));
					
					if(obj[8]!=null)
						endorsementDtlEBean.setAss_loaded_above_20(zeroForm.format(Math.round(Double.parseDouble(obj[8].toString()))));
					
					if(obj[9]!=null)
						endorsementDtlEBean.setAss_empty_20(zeroForm.format(Math.round(Double.parseDouble(obj[9].toString()))));
					
					if(obj[10]!=null)
						endorsementDtlEBean.setAss_empty_above_20(zeroForm.format(Math.round(Double.parseDouble(obj[10].toString()))));
					
					if(obj[11]!=null)
						endorsementDtlEBean.setAss_cargo_qty(obj[11].toString());
					
					if(obj[12]!=null)
						endorsementDtlEBean.setAss_amt(zeroDForm.format(Double.parseDouble(obj[12].toString())));
						
					if(obj[13]!=null)
						endorsementDtlEBean.setAss_st_amt(zeroDForm.format(Double.parseDouble(obj[13].toString())));
					
					if(obj[14]!=null)
						endorsementDtlEBean.setAss_tds_amt(zeroDForm.format(Double.parseDouble(obj[14].toString())));
					
					if(obj[15]!=null)
						endorsementDtlEBean.setTot_ass_amt(zeroDForm.format(Double.parseDouble(obj[15].toString())));
					
					if(obj[16]!=null)
						endorsementDtlEBean.setAct_loaded_20(zeroForm.format(Math.round(Double.parseDouble(obj[16].toString()))));
							
					if(obj[17]!=null)
						endorsementDtlEBean.setAct_loaded_above_20(zeroForm.format(Math.round(Double.parseDouble(obj[17].toString()))));
					
					if(obj[18]!=null)
						endorsementDtlEBean.setAct_empty_20(zeroForm.format(Math.round(Double.parseDouble(obj[18].toString()))));
					
					if(obj[19]!=null)
						endorsementDtlEBean.setAct_empty_above_20(zeroForm.format(Math.round(Double.parseDouble(obj[19].toString()))));
					
					if(obj[20]!=null)
						endorsementDtlEBean.setAct_cargo_qty(obj[20].toString());
					
					if(obj[21]!=null)
						endorsementDtlEBean.setAct_amt(zeroDForm.format(Double.parseDouble(obj[21].toString())));
					
					if(obj[22]!=null)
						endorsementDtlEBean.setAct_st_amt(zeroDForm.format(Double.parseDouble(obj[22].toString())));
					
					if(obj[23]!=null)
						endorsementDtlEBean.setAct_tds_amt(zeroDForm.format(Double.parseDouble(obj[23].toString())));
					
					if(obj[24]!=null)
						endorsementDtlEBean.setTot_act_amt(zeroDForm.format(Double.parseDouble(obj[24].toString())));
					
					if(obj[25]!=null){
						endorsementDtlEBean.setRefund_amt(zeroDForm.format(Double.parseDouble(obj[25].toString())));
						String rfAmount = zeroDForm.format(Double.parseDouble(obj[25].toString()));
						if(Double.parseDouble(rfAmount)<0.00){
							endorsementDtlEBean.setAdditionalPayment(Double.toString((Math.abs(Double.parseDouble(rfAmount)))));
						}else{
							endorsementDtlEBean.setRefundAmount(Double.toString((Math.abs(Double.parseDouble(rfAmount)))));
						}
					}
					
					
					
					endorsementDtlEBean.setEndorsed("Y");
					
					
					String sorval=(String)result.get(1);
					endorsementDtlEBean.setSorValue(sorval);
					
				}
					
				ControllerUtil.multiEntryAddEdit(actn,endorsementDtlEBean,"DTL_GRID",request,
						EndorsementDtlEBean.class.getName(),null,null,null);// M.E.
				
				Thread.sleep(50);	
			}
		}
		
		String[] gridIds={"DTL_GRID"};
		String[] ebeanClassName={EndorsementDtlEBean.class.getName()};
		
		ArrayList dtlList =ControllerUtil.multiEntryCollectAll("DTL_GRID",request);
		
		double assAmt=0.00;
		double assServTaxAmt=0.00;
		double assTDSAmt=0.00;
		double actTotalAmt=0.00;
		double actTotalStAmt=0.00;
		double actTotalTDSAmt=0.00;
		double totalRefundAmt=0.00;
		double totalAssessedAmt=0.00;
		double totalActualAmt=0.00;
		for(int i=0;i<dtlList.size();i++)
		{
			EndorsementDtlEBean endorsementDtl=(EndorsementDtlEBean) dtlList.get(i);
			
			if(endorsementDtl.getAss_amt().length()>0)
			{
				double dtlAssAmt=Double.parseDouble(endorsementDtl.getAss_amt());
				assAmt=assAmt+dtlAssAmt;
				assAmt=Double.parseDouble(zeroDForm.format(assAmt));
				
			}
			
			if(endorsementDtl.getAss_st_amt().length()>0)
			{
				double dtlassServTaxAmt=Double.parseDouble(endorsementDtl.getAss_st_amt());
				assServTaxAmt=assServTaxAmt+dtlassServTaxAmt;
				assServTaxAmt=Double.parseDouble(zeroDForm.format(assServTaxAmt));
					
			}
			
			if(endorsementDtl.getAss_tds_amt().length()>0)
			{
				double dtlTDSAmt=Double.parseDouble(endorsementDtl.getAss_tds_amt());
				assTDSAmt=assTDSAmt+dtlTDSAmt;
				assTDSAmt=Double.parseDouble(zeroDForm.format(assTDSAmt));
				
			}
			
			if(endorsementDtl.getAct_amt().length()>0)
			{
				double dtlActTotalAmt=Double.parseDouble(endorsementDtl.getAct_amt());
				actTotalAmt=actTotalAmt+dtlActTotalAmt;
				actTotalAmt=Double.parseDouble(zeroDForm.format(actTotalAmt));
				
				
			}
			
			if(endorsementDtl.getAct_st_amt().length()>0)
			{
				double dtlactTotalStAmt=Double.parseDouble(endorsementDtl.getAct_st_amt());
				actTotalStAmt=actTotalStAmt+dtlactTotalStAmt;
				actTotalStAmt=Double.parseDouble(zeroDForm.format(actTotalStAmt));
				
			}
			
			
			if(endorsementDtl.getAct_tds_amt().length()>0)
			{
				double dtlactTotalTDSAmt=Double.parseDouble(endorsementDtl.getAct_tds_amt());
				actTotalTDSAmt=actTotalTDSAmt+dtlactTotalTDSAmt;
				actTotalTDSAmt=Double.parseDouble(zeroDForm.format(actTotalTDSAmt));
				
			}
			
			if(endorsementDtl.getRefund_amt().length()>0)
			{
				double dtlTotalRefundAmt=Double.parseDouble(endorsementDtl.getRefund_amt());
				totalRefundAmt=totalRefundAmt+dtlTotalRefundAmt;
				totalRefundAmt=Double.parseDouble(zeroDForm.format(totalRefundAmt));
				
			}
			
			if(endorsementDtl.getTot_ass_amt().length()>0)
			{
				double dtlAssessedAmt=Double.parseDouble(endorsementDtl.getTot_ass_amt());
				totalAssessedAmt=totalAssessedAmt+dtlAssessedAmt;
				totalAssessedAmt=Double.parseDouble(zeroDForm.format(totalAssessedAmt));
				
			}
			
			if(endorsementDtl.getTot_act_amt().length()>0)
			{
				double dtlTotalActualAmt=Double.parseDouble(endorsementDtl.getTot_act_amt());
				totalActualAmt=totalActualAmt+dtlTotalActualAmt;
				totalActualAmt=Double.parseDouble(zeroDForm.format(totalActualAmt));
				
			}
			bean.setAssessed_tot_amt(zeroDForm.format(assAmt));	
			bean.setAssessed_tot_ser_tax(zeroDForm.format(assServTaxAmt));
			bean.setAssessed_tot_tds(zeroDForm.format(assTDSAmt));
			bean.setActual_tot_amt(zeroDForm.format(actTotalAmt));
			bean.setActual_tot_ser_tax(zeroDForm.format(actTotalStAmt));
			bean.setActual_tot_tds(zeroDForm.format(actTotalTDSAmt));
			bean.setTot_refund_amt(zeroDForm.format(totalRefundAmt));
			bean.setAssessed_amt(zeroDForm.format(totalAssessedAmt));
			bean.setActual_amt(zeroDForm.format(totalActualAmt));
			bean.setTot_refund_amt_abs(zeroDForm.format((Math.abs(totalRefundAmt))));
		}
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);

	
	}

	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgent(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String lookUPAgent(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
	 {
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPAgent(new String[]{"agent",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	
	}
	
	
	public String lookUpVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVslNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, EndorsementHdrEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/////// Function call Starts:///////
	/*********************************************************************
	*
	* Method Name:			populateAssesmentDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo detail according to vcn
	*
	********************************************************************/
	
	public String populateAssesmentDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
	
		if (actn != null)
		{
			endorsementBean = ((EndorsementAction) actn).getEndorsementBean();
			bean = ((EndorsementAction) actn).getBean();
		}
		String[] params={endorsementBean.getAsst_bill_no(),bean.getAgent_cd()};
		
		ArrayList  result=(ArrayList) objLocalRemote.populateAssesmentDtl(params);
		
		DecimalFormat zeroDForm = new DecimalFormat("#0.00");
		DecimalFormat zeroForm = new DecimalFormat("#");

		if(!result.isEmpty())
		{
			Object[] ob=(Object[])result.get(0);
			
			 if(ob[0]!=null)
				 endorsementBean.setAsst_bill_no(ob[0].toString());
			
			if(ob[3]!=null)
				 endorsementBean.setVessel_no(ob[3].toString());
			
			if(ob[4]!=null)
				 endorsementBean.setCargo_cd(ob[4].toString());
			
			if(ob[6]!=null)
				 endorsementBean.setCargo_cont_flag(ob[6].toString());
			
			if(endorsementBean.getCargo_cont_flag().equalsIgnoreCase("C"))
				{
					endorsementBean.setCargoContFlagDesc("Cargo");
				}
				else if(endorsementBean.getCargo_cont_flag().equalsIgnoreCase("T"))
					{
						endorsementBean.setCargoContFlagDesc("Container");
					}
			
			if(ob[7]!=null)
				 endorsementBean.setAss_loaded_20(zeroForm.format(Math.round(Double.parseDouble(ob[7].toString()))));
			
			if(ob[8]!=null)
				 endorsementBean.setAss_loaded_above_20(zeroForm.format(Math.round(Double.parseDouble(ob[8].toString()))));
			
			if(ob[9]!=null)
				 endorsementBean.setAss_empty_20(zeroForm.format(Math.round(Double.parseDouble(ob[9].toString()))));
			
			if(ob[10]!=null)
				 endorsementBean.setAss_empty_above_20(zeroForm.format(Math.round(Double.parseDouble(ob[10].toString()))));
			
			if(ob[11]!=null)
				 endorsementBean.setAss_cargo_qty(ob[11].toString());
			
			if(ob[12]!=null)
				// endorsementBean.setAss_amt(zeroDForm.format(Math.round(Double.parseDouble(ob[12].toString()))));
			     endorsementBean.setAss_amt(zeroDForm.format(Double.parseDouble(ob[12].toString())));
				
			if(ob[13]!=null)
				// endorsementBean.setAss_st_amt(zeroDForm.format(Math.round(Double.parseDouble(ob[13].toString()))));
				 endorsementBean.setAss_st_amt(zeroDForm.format(Double.parseDouble(ob[13].toString())));
			
			if(ob[14]!=null)
				// endorsementBean.setAss_tds_amt(zeroDForm.format(Math.round(Double.parseDouble(ob[14].toString()))));
				 endorsementBean.setAss_tds_amt(zeroDForm.format(Double.parseDouble(ob[14].toString())));
			
			if(ob[15]!=null)
				//System.out.println("Total Assessment Amount ---> "+(ob[15].toString()));
				// endorsementBean.setTot_ass_amt(zeroDForm.format(Math.round(Double.parseDouble(ob[15].toString()))));
				endorsementBean.setTot_ass_amt(zeroDForm.format(Double.parseDouble(ob[15].toString())));
			
			if(ob[16]!=null)
				 endorsementBean.setAct_loaded_20(zeroDForm.format(Math.round(Double.parseDouble(ob[16].toString()))));
			
			if(ob[17]!=null)
				// endorsementBean.setAct_loaded_above_20(zeroDForm.format(Math.round(Double.parseDouble(ob[17].toString()))));
				endorsementBean.setAct_loaded_above_20(zeroDForm.format(Double.parseDouble(ob[17].toString())));
			
			if(ob[18]!=null)
				// endorsementBean.setAct_empty_20(zeroDForm.format(Math.round(Double.parseDouble(ob[18].toString()))));
				endorsementBean.setAct_empty_20(zeroDForm.format(Double.parseDouble(ob[18].toString())));
			
			if(ob[19]!=null)
				 endorsementBean.setAct_empty_above_20(zeroDForm.format(Double.parseDouble(ob[19].toString())));
			
			if(ob[20]!=null)
				 endorsementBean.setAct_cargo_qty(ob[20].toString());
			
			if(ob[21]!=null)
				// endorsementBean.setAct_amt(zeroDForm.format(Math.round(Double.parseDouble(ob[21].toString()))));
				endorsementBean.setAct_amt(zeroDForm.format(Double.parseDouble(ob[21].toString())));
			
			if(ob[22]!=null)
				// endorsementBean.setAct_st_amt(zeroDForm.format(Math.round(Double.parseDouble(ob[22].toString()))));
			       endorsementBean.setAct_st_amt(zeroDForm.format(Double.parseDouble(ob[22].toString())));
			
			if(ob[23]!=null)
				 endorsementBean.setAct_tds_amt(zeroDForm.format(Double.parseDouble(ob[23].toString())));
			
			if(ob[24]!=null)
				 //endorsementBean.setTot_act_amt(zeroDForm.format(Math.round(Double.parseDouble(ob[24].toString()))));
				endorsementBean.setTot_act_amt(zeroDForm.format(Double.parseDouble(ob[24].toString())));
			
			if(ob[25]!=null){
			//	endorsementBean.setRefund_amt(zeroDForm.format(Math.round(Double.parseDouble(ob[25].toString()))));
				endorsementBean.setRefund_amt(zeroDForm.format(Double.parseDouble(ob[25].toString())));
				String rfAmount = zeroDForm.format(Double.parseDouble(ob[25].toString()));
			//	if(Integer.parseInt(rfAmount)<0){
				if(Double.parseDouble(rfAmount)<0.00){
					endorsementBean.setAdditionalPayment(Double.toString((Math.abs(Double.parseDouble(rfAmount)))));
				}else{
					endorsementBean.setRefundAmount(Double.toString((Math.abs(Double.parseDouble(rfAmount)))));
				}
			}
		}
	
		String GridIds[]={"DTL_GRID"};
		String EbeanClassName[]={EndorsementDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, GridIds, EbeanClassName);
		
		ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return "add";
	}
	
/////// Function call Ends:///////

	public EndorsementHdrEBean getBean() {
		return bean;
	}

	public void setBean(EndorsementHdrEBean bean) {
		this.bean = bean;
	}

	public EndorsementDtlEBean getEndorsementBean() {
		return endorsementBean;
	}

	public void setEndorsementBean(EndorsementDtlEBean endorsementBean) {
		this.endorsementBean = endorsementBean;
	}

	public IEndorsementRailSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IEndorsementRailSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ArrayList<CntCombo> getEndorsedFlagDesc() {
		return endorsedFlagDesc;
	}

	public void setEndorsedFlagDesc(ArrayList<CntCombo> endorsedFlagDesc) {
		this.endorsedFlagDesc = endorsedFlagDesc;
	}

	public ArrayList<CntCombo> getCargoContFlagDesc() {
		return cargoContFlagDesc;
	}

	public void setCargoContFlagDesc(ArrayList<CntCombo> cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
	}

	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}

	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}

	public String getSysdate() {
		return sysdate;
	}

	public void setSysdate(String sysdate) {
		this.sysdate = sysdate;
	}

}
