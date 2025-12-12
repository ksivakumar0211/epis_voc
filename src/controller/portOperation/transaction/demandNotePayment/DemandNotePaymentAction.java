package controller.portOperation.transaction.demandNotePayment;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.demandNotePayment.IDemandNotePaymentSBeanGeneric;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationDetailEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationShowVWEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class DemandNotePaymentAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Demand Note Payment.Edit";
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Demand Note Payment.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Demand Note Payment.View";

	IDemandNotePaymentSBeanGeneric objLocalRemote = null;
	LicenseRentDemandNoteGenerationEBean bean;
	LicenseRentDemandNoteGenerationDetailEBean detailBean;
	LicenseRentDemandNoteGenerationShowVWEBean showBean;

	private ArrayList<CntCombo> demandNoteTypeDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	
	
	public DemandNotePaymentAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	
	/********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		15-JAN-2013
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
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		15-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IDemandNotePaymentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DemandNotePaymentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return (IDemandNotePaymentSBeanGeneric) obj;
	}	
	
	/***********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		15-JAN-2013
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
			((DemandNotePaymentAction) actn).setBean(ret);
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
			bean = ((DemandNotePaymentAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {sesInfo.getUserInfo().getUser_id(),sesInfo.getUserInfo().getDefaultZoneID()};
		
		bean.setCreated_by(obArry[0]);
		objLocalRemote.setZone(obArry[1].toString());
		
						
		@SuppressWarnings("rawtypes")
		ArrayList licenseRentDemandNoteDtlList = ControllerUtil.multiEntryCollectAll("licenseDemandNoteGenDtl_grid_id",request);// M.E. ************************
		bean.setDtlBean(licenseRentDemandNoteDtlList);
		
		Object ret = objLocalRemote.edit(bean);
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Demand Note Generation Updated Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
		
	}
	
	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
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

}
