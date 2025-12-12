package controller.containerOperations.transaction.cfsGeneration;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.transaction.cfsGeneration.AssessedDemandNoteEBean;
import model.containerOperations.transaction.cfsGeneration.ICFSGenerationSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.CFSGenerationContainerDemandNoteViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CFSGenerationAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	ICFSGenerationSBeanGeneric objLocalRemote = null;
	
	private AssessedDemandNoteEBean bean;
	
	
	private static final String  ADD_PAGE_NAME="Container Operation.Transaction.Rental Payment.Add";
	private static final String EDIT_PAGE_NAME="Container Operation.Transaction.Rental Payment.Edit";
//	private static final String VIEW_PAGE_NAME="Container Operation.Transaction.Rental Payment.View";
	private static final String SHOW_PAGE_NAME="Container Operation.Transaction.Rental Payment.Show";
	
	private ArrayList<CntCombo> rdnTypeDesc;

	
	
	public CFSGenerationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		17-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		rdnTypeDesc = new ArrayList<CntCombo>();
		
		rdnTypeDesc.add(new CntCombo("C", "Container Demand Note (CDN)"));
		rdnTypeDesc.add(new CntCombo("D", "Transit Demand Note (TDN)"));
		rdnTypeDesc.add(new CntCombo("R", "Ground Rental Demand Note (RDN)"));
		rdnTypeDesc.add(new CntCombo("M", "Marshaling Yard Rental Demand Note (RDN)"));
		rdnTypeDesc.add(new CntCombo("O", "Room Rental Demand Note (RDN)"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		17-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				 model.portOperation.transaction.cargologsheet.ICargoLodSheetSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICFSGenerationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CFSGenerationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICFSGenerationSBeanGeneric) obj;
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
		
		boolean found = false;
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			if (actn != null)
			{
				bean = ((CFSGenerationAction) actn).getBean();
				if(bean != null)
				{
					String chkFldErrMsg = ValidateUtil.chkFld(bean.getDemand_note_id(),"Demand Note Id","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.demand_note_id",chkFldErrMsg);
						found = true;
					}
				}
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
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		17-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		bean = new AssessedDemandNoteEBean();
		bean.setPayment_date(new Date());
		// Added by Soumita on 20.06.2013 as instructed by Subharata Da
		String ret = (String) objLocalRemote.getPenaltyPercent();
		bean.setPenalty_percent("Penalty Percentage is "+ret+"%");
		// Adding Ends : Soumita9
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return "add";
	}	

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		17-JAN-2013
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
			bean = ((CFSGenerationAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			String pk = ((String[])ret)[1];
			String demandNote = ((String[])ret)[2];
			ControllerUtil.setPageSuccessMessage(request,"CFS No <b>"+pk+"</b> generated successfully for the Demand Note <b>"+demandNote+"</b>");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		((CFSGenerationAction) actn).setBean(null);

		return show(request,response,actn);//"add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		17-JAN-2013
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
//			ControllerUtil.setShowPageGridData(request,null,ret,AssessedDemandNoteEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		17-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		String cfsNo =  ControllerUtil.getFieldValueFrmFilteredSearch("cfs_no",request);
//		String demandNoteId =  ControllerUtil.getFieldValueFrmFilteredSearch("demand_note_id",request);
//		String genDate =  ControllerUtil.getFieldValueFrmFilteredSearch("demand_note_gen_date_s",request);
//		String paymentDate =  ControllerUtil.getFieldValueFrmFilteredSearch("payment_date_s",request);
//		String payableDate =  ControllerUtil.getFieldValueFrmFilteredSearch("payable_date_s",request);
//		String partyName =  ControllerUtil.getFieldValueFrmFilteredSearch("party_name",request);
//		String lineName =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_line_code_name",request);
//		String penaltyDays =  ControllerUtil.getFieldValueFrmFilteredSearch("penalty_days",request);
//		String penaltyAmt =  ControllerUtil.getFieldValueFrmFilteredSearch("penalty_amt",request);
//		String grandTotalAmt =  ControllerUtil.getFieldValueFrmFilteredSearch("grand_total_amt",request);
//		
//		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//
//		String[] obArry = {
//							cfsNo,demandNoteId,genDate,paymentDate,payableDate,partyName,lineName,penaltyDays,penaltyAmt,grandTotalAmt,
//							sesInfo.getUserInfo().getUser_id(),sesInfo.getUserInfo().getSelectedZoneID()
//				  		  };
//	
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,AssessedDemandNoteEBean.class.getName());
//		}
//		
		
		String cfsNo =  ControllerUtil.getFieldValueFrmFilteredSearch("cfs_no",request);
		String demandNoteId =  ControllerUtil.getFieldValueFrmFilteredSearch("demand_note_id",request);// Added by Soumita on 20.06.2013 as instructed by Subharata Da
		String partyName =  ControllerUtil.getFieldValueFrmFilteredSearch("party_name",request);
		String paymentDate =  ControllerUtil.getFieldValueFrmFilteredSearch("demand_note_gen_date_s",request);
		String payableDate =  ControllerUtil.getFieldValueFrmFilteredSearch("payable_date_s",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
							cfsNo,demandNoteId,partyName,paymentDate,payableDate,
							sesInfo.getUserInfo().getUser_id(),sesInfo.getUserInfo().getSelectedZoneID()
						  };

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,AssessedDemandNoteEBean.class.getName());
		}

		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		17-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		
		
		AssessedDemandNoteEBean ret = (AssessedDemandNoteEBean) objLocalRemote.getByPK(strPKs);
		String p = (String) objLocalRemote.getPenaltyPercent();
		ret.setPenalty_percent("Penalty Percentage is "+p+"%");
		
		if (actn != null)
			((CFSGenerationAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		17-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings("unused")
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		if (actn != null) {
			bean = ((CFSGenerationAction) actn).getBean();
		}
		String pk=bean.getCfs_no();
		AssessedDemandNoteEBean oldBean = (AssessedDemandNoteEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpDemandNote
	* Date of Creation:		17-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpDemandNote(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		String params=request.getParameter("paramLists");
		params+=","+zoneID;
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpDemandNote(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CFSGenerationContainerDemandNoteViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	@SuppressWarnings("unchecked")
	public String lookUpAutoDemandNote(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoDemandNote(new String[]{"note","%"+request.getParameter("term")+"%",
																												"zoneId",zoneID,
																												"type",request.getParameter("bean.rdn_type")}));
		return "ajaxReturn";
	}
	
	/*********************************************************************
	*
	* Method Name:			getPenaltyAmount
	* Date of Creation:		17-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String getPenaltyAmount(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String demandDateString=request.getParameter("demandDate");
		String amount=request.getParameter("amount");
		String rdnType=request.getParameter("rdnType");
		String paymentDateString=request.getParameter("paymentDateString");
		
		
		if(demandDateString==null)
			demandDateString="";
		if(amount==null)
			amount="";
		
		Date demandDate=ModelUtil.stringToDateYYYY(demandDateString);
		Date sysDate=new Date();
		Date passDay=null;
		if(rdnType.equals("D"))
			passDay=demandDate;
		else
			passDay=ModelUtil.stringToDateYYYY(paymentDateString);
		
		Object[] ob=new Object[]{passDay,sysDate,amount};
		Object ret = (Object) objLocalRemote.getPenaltyAmount(ob);
		
		ControllerUtil.setAjaxReturnData(request, response, ret.toString());
		return "ajaxReturn";
	}

	
	
	public AssessedDemandNoteEBean getBean() {
		return bean;
	}

	public void setBean(AssessedDemandNoteEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getRdnTypeDesc() {
		return rdnTypeDesc;
	}

	public void setRdnTypeDesc(ArrayList<CntCombo> rdnTypeDesc) {
		this.rdnTypeDesc = rdnTypeDesc;
	}
	
}
