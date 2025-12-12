package controller.chlp.transaction.endorsement;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.vesselProfile.GearEBean;
import model.agent.master.vesselProfile.InsurenceEBean;
import model.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeEBean;
import model.chlp.transaction.advanceLevyCharge.CHLPAdvanceLevyChargeDetailEBean;
import model.chlp.transaction.endorsement.EndorsementDetailEBean;
import model.chlp.transaction.endorsement.EndorsementEBean;
import model.chlp.transaction.endorsement.IEndorsementSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.vesselNo.VesselNoEBean;
import model.view.CHLPActualLevyViewEBean;
import controller.common.pageControl.CntCombo;
import controller.portOperation.agent.application.importExportApplication.ImportExportApplicationAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class EndorsementAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final String ADD_PAGE_NAME 	= "CHD-Call Point Operation.Transaction.Endorsement.Add";
	private static final String EDIT_PAGE_NAME 	= "CHD-Call Point Operation.Transaction.Endorsement.View";	
	private static final String SHOW_PAGE_NAME 	= "CHD-Call Point Operation.Transaction.Endorsement.Show";
	private static final String VIEW_PAGE_NAME 	= "CHD-Call Point Operation.Transaction.Endorsement.View";	
	
	IEndorsementSBeanGeneric objLocalRemote = null;
	private EndorsementEBean bean;
	private ArrayList<CntCombo> operationAreaDesc,typeOfIndentDesc,spOperationDesc,paymentDesc;
	
	Date sysDate=new Date();
	String currDateInString=ModelUtil.dateTimeYYYYToString(sysDate);
	
	public EndorsementAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		05-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		operationAreaDesc = new ArrayList<CntCombo>();
		typeOfIndentDesc = new ArrayList<CntCombo>();
		spOperationDesc = new ArrayList<CntCombo>();
		paymentDesc = new ArrayList<CntCombo>();
		
		operationAreaDesc.add(new CntCombo(" ", "NA"));		
		operationAreaDesc.add(new CntCombo("A", "Transit Shed & Warehouse"));
		operationAreaDesc.add(new CntCombo("Z", "Zone B"));
		
		typeOfIndentDesc.add(new CntCombo("N", "Stevedore"));		
		typeOfIndentDesc.add(new CntCombo("S", "Shore"));
		
		spOperationDesc.add(new CntCombo("N", "Normal Operation"));
		spOperationDesc.add(new CntCombo("Y", "Special Operation"));
		
		paymentDesc.add(new CntCombo("P", "PCS"));
		paymentDesc.add(new CntCombo("E", "EDI"));				
		paymentDesc.add(new CntCombo("S", "Counter"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		05-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IAdvanceLevyChargeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IEndorsementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("EndorsementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEndorsementSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		05-SEP-2012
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
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,EndorsementEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		07-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		Object resultObject = ControllerUtil.getFieldValueFrmFilteredSearchMultiple("tran_no,tran_dt_s,levy_cd,act_qty,amt",request);
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(resultObject);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,EndorsementEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		16-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	

		showForAdd(request, response);
		
		bean=new EndorsementEBean();
		bean.setTran_dt_s(currDateInString);
		((EndorsementAction) actn).setBean(bean);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		16-oct-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() 
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,EndorsementEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		18-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((EndorsementAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		@SuppressWarnings("rawtypes")
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("ENDORSEMENT_DETAIL_GRID",request);// M.E. ************************
		bean.setEndorsementDetail(detailList);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId = sesInfo.getUserInfo().getDefaultZoneID();
		
		Object ret = objLocalRemote.add(new Object[]{bean,zoneId});
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Endorsement Added Successfully "+ ((Object[]) ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"ENDORSEMENT_DETAIL_GRID"};
				String ebeanClassName[]={EndorsementDetailEBean.class.getName()};
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		((EndorsementAction) actn).setBean(null);
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		18-OCT-2012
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
		EndorsementEBean ret = (EndorsementEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
			((EndorsementAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Detail Tab
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getEndorsementDetail().toArray(), EndorsementDetailEBean.class.getName());
		ret.setEndorsementDetail(null);
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "ENDORSEMENT_DETAIL_GRID",detailList,EndorsementDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("ENDORSEMENT_DETAIL_GRID", request, detailList,actn);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		ControllerUtil.enableViewMode(request);
		return getAmountEdit(request, response,actn);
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
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("ENDORSEMENT_DETAIL_GRID",request);
				
		if (actn != null) {
			bean = ((EndorsementAction) actn).getBean();
		}
		
		String pk = bean.getTran_no();
		EndorsementEBean oldBean = (EndorsementEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		bean.setEndorsementDetail(detailList);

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
	* Method Name:			processForEndorsementDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String processForEndorsementDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((EndorsementAction) actn).getBean();
		}
		ArrayList ret = (ArrayList)objLocalRemote.processForIndentDetail(bean);
//		String retResult = ret.toString();
		
		if(ret.size()== 0 || ret.contains(null))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();			
			al.add("Error: Can't Calculate Endorsement Amount...");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		else
		{
			ArrayList<EndorsementDetailEBean> detailList=new ArrayList<EndorsementDetailEBean>();
			bean.setAmt(ret.get(0).toString());
			
			EndorsementDetailEBean detail=new EndorsementDetailEBean();
			
			// Rate
			detail.setAct_qty(bean.getAct_qty());
			detail.setRate(ret.get(1).toString());
			detail.setAmt(ret.get(2).toString());
			detail.setGl_code(ret.get(3).toString());
			detail.setType("LA");
			detailList.add(detail);
			
			// Pension
			detail=new EndorsementDetailEBean();
			detail.setAct_qty(bean.getAct_qty());
			detail.setRate(ret.get(4).toString());
			detail.setAmt(ret.get(5).toString());
			detail.setGl_code(ret.get(6).toString());
			detailList.add(detail);
			detail.setType("PFLA");
			
			// Time Rate
			detail=new EndorsementDetailEBean();
			detail.setAct_qty(bean.getAct_qty());
			detail.setRate(ret.get(7).toString());
			detail.setAmt(ret.get(8).toString());
			detail.setGl_code(ret.get(9).toString());
			detail.setType("TRLA");
			detailList.add(detail);
			
			// Piece Rate
			detail=new EndorsementDetailEBean();
			detail.setAct_qty(bean.getAct_qty());
			detail.setRate(ret.get(10).toString());
			detail.setAmt(ret.get(11).toString());
			detail.setGl_code(ret.get(12).toString());
			detail.setType("PI");
			detailList.add(detail);
			
			// Dust allowance Rate
//			if(Integer.parseInt(ret.get(14).toString()) > 0)
//			{
//				detail=new EndorsementDetailEBean();
//				detail.setAct_qty(bean.getAct_qty());
//				detail.setRate(ret.get(13).toString());
//				detail.setAmt(ret.get(14).toString());
//				detail.setGl_code(ret.get(15).toString());
//				detail.setType("DST");
//				detailList.add(detail);
//			}
			
			// Crane allowance Rate
//			if(Integer.parseInt(ret.get(17).toString()) > 0)
//			{
//				detail=new EndorsementDetailEBean();
//				detail.setAct_qty(bean.getAct_qty());
//				detail.setRate(ret.get(16).toString());
//				detail.setAmt(ret.get(17).toString());
//				detail.setGl_code(ret.get(18).toString());
//				detail.setType("CRN");
//				detailList.add(detail);
//			}
			if(ret != null)
			{
				ControllerUtil.setShowPageGridData(request, "ENDORSEMENT_DETAIL_GRID",detailList,EndorsementDetailEBean.class.getName());
			}
			ControllerUtil.multiEntryArrangeAll("ENDORSEMENT_DETAIL_GRID", request, detailList,actn);
		}
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		ControllerUtil.setActiveTag(request, "1");
		return "add";
	}
	
	
	/****************************************************************
	 * Detail : Start
	 ****************************************************************/
	private EndorsementDetailEBean detailBean;
	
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
	
	public String onGridClickDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((EndorsementAction)actn).getDetailBean(), "ENDORSEMENT_DETAIL_GRID", "bean", "detailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	
	/****************************************************************
	 * Detail : End
	 ****************************************************************/

	/*********************************************************************
	*
	* Method Name:			lookUpLevyCd
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpLevyCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLevyCd(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPActualLevyViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLevyCd
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String getAmount(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null) {
			bean = ((EndorsementAction) actn).getBean();
		}
		
		Object[] ob = (Object[]) objLocalRemote.getAmount(bean.getLevy_cd());
		
		
		if (ob != null)
		{
			AdvanceLevyChargeEBean assess=(AdvanceLevyChargeEBean) ob[0];
			bean.setTotalAssessedAmt(assess.getAmt());
			ArrayList<CHLPAdvanceLevyChargeDetailEBean> assessDetailList = (ArrayList<CHLPAdvanceLevyChargeDetailEBean>) ob[1];
			
			try {
			for(int i=0;i<assessDetailList.size();i++)
			{
				CHLPAdvanceLevyChargeDetailEBean adv=(CHLPAdvanceLevyChargeDetailEBean) assessDetailList.get(i);
				
				if(adv.getType().equals("LA"))
					bean.setAssessedLevyAmt(adv.getAmt());
				if(adv.getType().equals("PFLA"))
					bean.setAssessedPfLevyAmt(adv.getAmt());
				if(adv.getType().equals("TRLA"))
					bean.setAssessedTrLevyAmt(adv.getAmt());
				
			}
			
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return "add"; // Forward name
	}
	
	@SuppressWarnings("unchecked")
	public String getAmountEdit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null) {
			bean = ((EndorsementAction) actn).getBean();
		}
		
		Object[] ob = (Object[]) objLocalRemote.getAmount(bean.getLevy_cd());
		
		
		if (ob != null)
		{
			AdvanceLevyChargeEBean assess=(AdvanceLevyChargeEBean) ob[0];
			bean.setTotalAssessedAmt(assess.getAmt());
			ArrayList<CHLPAdvanceLevyChargeDetailEBean> assessDetailList = (ArrayList<CHLPAdvanceLevyChargeDetailEBean>) ob[1];
			
			try {
			for(int i=0;i<assessDetailList.size();i++)
			{
				CHLPAdvanceLevyChargeDetailEBean adv=(CHLPAdvanceLevyChargeDetailEBean) assessDetailList.get(i);
				
				if(adv.getType().equals("LA"))
					bean.setAssessedLevyAmt(adv.getAmt());
				if(adv.getType().equals("PFLA"))
					bean.setAssessedPfLevyAmt(adv.getAmt());
				if(adv.getType().equals("TRLA"))
					bean.setAssessedTrLevyAmt(adv.getAmt());
				
			}
			
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return "edit"; // Forward name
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
		// TODO Auto-generated method stub
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("processForEndorsementDetail")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		return null;
	}

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((EndorsementAction) actn).getBean();
		}
		
		String chkFldErrMsg=ValidateUtil.chkFld(bean.getLevy_cd(), "Levy Code", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.levy_cd",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getVessel_no(), "Vessel Number", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.vessel_no",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getVessel_name(), "Vessel Name", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.vessel_name",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getCargo_cd_desc(), "Cargo", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.cargo_cd",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getStevedore_agent_name(), "Stevedore Agent", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.stevedore_agent",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getTran_dt(), "Endorsement Date", "MD$GECD", sysDate ,"Current Date");
		if (chkFldErrMsg != null) {
			addFieldError("bean.tran_dt_s",chkFldErrMsg);
			found = true;
		}
		if (found)
		{	
			try {
				
				String gridIds[]={"ENDORSEMENT_DETAIL_GRID"};
				String ebeanClassName[]={EndorsementDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "2");
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	public IEndorsementSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IEndorsementSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public EndorsementEBean getBean() {
		return bean;
	}

	public void setBean(EndorsementEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getOperationAreaDesc() {
		return operationAreaDesc;
	}

	public void setOperationAreaDesc(ArrayList<CntCombo> operationAreaDesc) {
		this.operationAreaDesc = operationAreaDesc;
	}

	

	public ArrayList<CntCombo> getTypeOfIndentDesc() {
		return typeOfIndentDesc;
	}

	public void setTypeOfIndentDesc(ArrayList<CntCombo> typeOfIndentDesc) {
		this.typeOfIndentDesc = typeOfIndentDesc;
	}

	public ArrayList<CntCombo> getSpOperationDesc() {
		return spOperationDesc;
	}

	public void setSpOperationDesc(ArrayList<CntCombo> spOperationDesc) {
		this.spOperationDesc = spOperationDesc;
	}

	public EndorsementDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(EndorsementDetailEBean detailBean) {
		this.detailBean = detailBean;
	}

	public ArrayList<CntCombo> getPaymentDesc() {
		return paymentDesc;
	}

	public void setPaymentDesc(ArrayList<CntCombo> paymentDesc) {
		this.paymentDesc = paymentDesc;
	}

	

	
}
