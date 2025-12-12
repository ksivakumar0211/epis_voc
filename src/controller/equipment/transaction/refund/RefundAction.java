package controller.equipment.transaction.refund;

import java.util.ArrayList;
import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.equipment.transaction.refund.IRefundSBeanGeneric;
import model.equipment.transaction.refund.RefundDtlEBean;
import model.equipment.transaction.refund.RefundHdrEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;



public class RefundAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Equipment.Transaction.Refund.Add";
	private static final String EDIT_PAGE_NAME ="Equipment.Transaction.Refund.Edit";	
	private static final String SHOW_PAGE_NAME ="Equipment.Transaction.Refund.Show";
	private static final String VIEW_PAGE_NAME ="Equipment.Transaction.Refund.View";

	IRefundSBeanGeneric objLocalRemote = null;
	
	
	RefundHdrEBean bean;
	RefundDtlEBean dtlBean;
	
	
	private ArrayList<CntCombo> vslOppTypeCmb; 
	
	public static HashMap<String, String> assesNoMap=new HashMap<String, String>();
	
	 
	
	public RefundAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
		
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		vslOppTypeCmb = new ArrayList<CntCombo>();
		vslOppTypeCmb.add(new CntCombo("G", "General"));
		vslOppTypeCmb.add(new CntCombo("B", "Ballast"));
		vslOppTypeCmb.add(new CntCombo("R", "Reship/Unship/Repair"));
		
	
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.transaction.servicePlan.IServicePlanSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IRefundSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RefundSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRefundSBeanGeneric) obj;
	}
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		HttpSession session=request.getSession();
		assesNoMap.clear();
		session.setAttribute("EQU_REFUND_PAGE_NAME", "add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		ControllerUtil.multiEntryClean(request);
		return "add";
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		05-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		if (actn != null) {
			bean = ((RefundAction) actn).getBean();
		}
		@SuppressWarnings("rawtypes")
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll("headerGrid",request);
		bean.setRefundDtlEBean(detailGridRecords);
		ControllerUtil.setAuditInfo(request, bean);
		Object ret=objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Refund Added Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			
		}
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		HttpSession session=request.getSession();
		session.setAttribute("EQUIP_HDR_BEAN", null);	
		return show(request,response,actn);
	
	}
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		05-JULY-2012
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
	* Method Name:			edit
	* Date of Creation:		05-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/

	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session=request.getSession();
		assesNoMap.clear();
		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry=strPKs.split(",");
		ControllerUtil.multiEntryClean(request);
		//	ArrayList retList = (ArrayList)objLocalRemote.getByPK(pkValArry[0]);
			
			RefundHdrEBean ret = (RefundHdrEBean) objLocalRemote.getByPK(pkValArry);
			
			session.setAttribute("EQUIP_HDR_BEAN", ret);
			
			ArrayList DetailList = (ArrayList) objLocalRemote.getRefundDetailByRefundNo(ret.getRefund_no());
			
			
			
			ArrayList<RefundDtlEBean> detailList = (ArrayList<RefundDtlEBean>)DetailList;

			
			for(RefundDtlEBean dtl:detailList)
			{
				assesNoMap.put(dtl.getEq_hire_assm_id(), dtl.getRefunded());
			}
			
			
			
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,"headerGrid",DetailList,RefundDtlEBean.class.getName());
				((RefundAction) actn).setBean(ret);
			}
			
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			ControllerUtil.multiEntryArrangeAll("headerGrid", request, DetailList,actn);
			return ControllerUtil.multiEntrySetForward(request, "edit");
			
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		06-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		HttpSession session = request.getSession();
		bean=(RefundHdrEBean) session.getAttribute("EQUIP_HDR_BEAN");
		if (actn != null) {
			bean = ((RefundAction) actn).getBean();
		}

		@SuppressWarnings("rawtypes")
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll("headerGrid",request);
		bean.setRefundDtlEBean(detailGridRecords);
		ControllerUtil.setAuditInfo(request, bean);
		Object ret=objLocalRemote.edit(bean);
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Refund Modified Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			
		}
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return show(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		o4-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		return null;
	}
	
	
	
	

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		10-JULY-2012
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
			return validateAdd(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAdd(request, response, actn, "edit");
		}
			
		return null;
	}

	

	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		10-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg=null;
		
		if (actn != null)
		{
			bean = ((RefundAction) actn).getBean();
		}
		if (bean != null) 
		{
			
			
			/*if (bean.getEndorse_no() == null ||bean.getEndorse_no().equals("") ||bean.getEndorse_no().length() <= 0) 
			{
				addFieldError("bean.endorse_no","Endorsement No. is required");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEndorse_no(),"Endorsement No.","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.endorse_no",chkFldErrMsg);
			found = true;
			}
			
		if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		if (found)
		{	
			try {
				String gridIds[]={"headerGrid"};
				String ebeanClassName[]={RefundDtlEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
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
	* Method Name:			lookupReason
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Reason lookup table.
	*
	********************************************************************/
	
	public String lookupEndorsmentNumber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateEndorsmentNumberLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, RefundHdrEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		13-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/


	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
				
					String refund_no= ControllerUtil.getFieldValueFrmFilteredSearch("refund_no",request);
					//String refund_date_s =ControllerUtil.getFieldValueFrmFilteredSearch("refund_date_s",request);
					String endorse_no=ControllerUtil.getFieldValueFrmFilteredSearch("endorse_no",request);
					//String endorse_date_s= ControllerUtil.getFieldValueFrmFilteredSearch("endorse_date_s",request);
					String agentName= ControllerUtil.getFieldValueFrmFilteredSearch("agentName",request);
					String tot_refund_amt= ControllerUtil.getFieldValueFrmFilteredSearch("tot_refund_amt",request);
					String tot_refund_ser_tax= ControllerUtil.getFieldValueFrmFilteredSearch("tot_refund_ser_tax",request);

					
					SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
					
					/*String[] obArry = {
							refund_no,refund_date_s,endorse_no,endorse_date_s,agentName,tot_refund_amt,tot_refund_ser_tax,
							sesInfo.getUserInfo().getUser_id(),
							sesInfo.getUserInfo().getSelectedZoneID()
							  };*/
					String[] obArry = {
							refund_no,endorse_no,agentName,tot_refund_amt,tot_refund_ser_tax,
							sesInfo.getUserInfo().getUser_id(),
							sesInfo.getUserInfo().getSelectedZoneID()
							  };

					
					ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
					

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,RefundHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	public RefundHdrEBean getBean() {
		return bean;
	}
	public void setBean(RefundHdrEBean bean) {
		this.bean = bean;
	}
	public RefundDtlEBean getDtlBean() {
		return dtlBean;
	}
	public void setDtlBean(RefundDtlEBean dtlBean) {
		this.dtlBean = dtlBean;
	}
	public ArrayList<CntCombo> getVslOppTypeCmb() {
		return vslOppTypeCmb;
	}
	public void setVslOppTypeCmb(ArrayList<CntCombo> vslOppTypeCmb) {
		this.vslOppTypeCmb = vslOppTypeCmb;
	}
	
	
	//*******************************************HEADER********************************************************
	public String onChangeForHeaderGrid(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		HttpSession session=request.getSession();
		assesNoMap.clear();
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		String endorsNo= request.getParameter("endorse_no");
		String endorse_date_s= request.getParameter("endorse_date_s");
		String agentName= request.getParameter("agentName");
		String agent_cd= request.getParameter("agent_cd");
		String tot_refund_amt= request.getParameter("tot_refund_amt");
		//String tot_refund_ser_tax= request.getParameter("refund_ser_tax");
		
		RefundHdrEBean headerBean=new RefundHdrEBean();
		headerBean.setEndorse_no(endorsNo);
		headerBean.setEndorse_date_s(endorse_date_s);
		headerBean.setAgentName(agentName);
		headerBean.setAgent_cd(agent_cd);
		headerBean.setTot_refund_amt(tot_refund_amt);
	//	headerBean.setTot_refund_ser_tax(tot_refund_ser_tax);
			
			ArrayList headerGridList = (ArrayList) objLocalRemote.getEndorseHireDetailByEndorsNo(endorsNo);
			
			float totalServiceTax=0;
			
			ArrayList<RefundDtlEBean> detailList = (ArrayList<RefundDtlEBean>)headerGridList;
			for(RefundDtlEBean dtl:detailList)
			{
				totalServiceTax=totalServiceTax+Float.parseFloat(dtl.getRefund_ser_tax());
				dtl.setRefunded("N");
			}
		//	headerBean.setTotal_service_tax(String.valueOf(totalServiceTax))	;
			headerBean.setTot_refund_ser_tax(String.valueOf(totalServiceTax));
				
				ControllerUtil.setShowPageGridData(request,"headerGrid",headerGridList,RefundDtlEBean.class.getName());
				((RefundAction) actn).setBean(headerBean);
				session.setAttribute("EQUIP_HDR_BEAN", headerBean);
				
			ControllerUtil.multiEntryArrangeAll("headerGrid", request, headerGridList,actn);

		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	@SuppressWarnings("unchecked")
	public String refund(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session=request.getSession();
		String strPK = (String) request.getParameter("pk");
		String param[] = strPK.split(",");
		assesNoMap.put(param[0],"Y");
		
		String msg="success";
		/*if (msg.equals("success"))
		{
			
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Refunded Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		*/
		RefundHdrEBean hdrBeanFromSession=null;
		try{
		hdrBeanFromSession=(RefundHdrEBean) session.getAttribute("EQUIP_HDR_BEAN");
		}catch(Exception e){e.printStackTrace();}
		//	ArrayList headerGridList = (ArrayList) objLocalRemote.getEndorseHireDetailByEndorsNo(hdrBeanFromSession.getEndorse_no());
		ArrayList headerGridList = ControllerUtil.multiEntryCollectAll("headerGrid",request);
			ArrayList tempList=new ArrayList();
			ArrayList<RefundDtlEBean> detailList = (ArrayList<RefundDtlEBean>)headerGridList;
			for(RefundDtlEBean dtl:detailList)
			{
				if(assesNoMap.get(dtl.getEq_hire_assm_id())!=null)
				{
					dtl.setRefunded(assesNoMap.get(dtl.getEq_hire_assm_id()));
				}
				else
					dtl.setRefunded("N");
					
				
				
				tempList.add(dtl);
			}
						
				ControllerUtil.setShowPageGridData(request,"headerGrid",tempList,RefundDtlEBean.class.getName());
				//hdrBeanFromSession.setRefundDtlEBean(tempList);
			((RefundAction) actn).setBean(hdrBeanFromSession);
				
				
			ControllerUtil.multiEntryArrangeAll("headerGrid", request, tempList,actn);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return "add";//M.E.
		

	}
	
	@SuppressWarnings("unchecked")
	public String notRefund(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session=request.getSession();
				
		String strPK = (String) request.getParameter("pk");
		
		String param[] = strPK.split(",");
		assesNoMap.put(param[0],"N");
		
		String msg="success";
		
		/*if (msg.equals("success"))
		{
			
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Refunded Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} */
		RefundHdrEBean hdrBeanFromSession=null;
		try{
		hdrBeanFromSession=(RefundHdrEBean) session.getAttribute("EQUIP_HDR_BEAN");
		}catch(Exception e){e.printStackTrace();}
			//ArrayList headerGridList = (ArrayList) objLocalRemote.getEndorseHireDetailByEndorsNo(hdrBeanFromSession.getEndorse_no());
			@SuppressWarnings("rawtypes")
			ArrayList headerGridList = ControllerUtil.multiEntryCollectAll("headerGrid",request);
			
			
			ArrayList tempList=new ArrayList();
			ArrayList<RefundDtlEBean> detailList = (ArrayList<RefundDtlEBean>)headerGridList;

			
			for(RefundDtlEBean dtl:detailList)
			{
				if(assesNoMap.get(dtl.getEq_hire_assm_id())!=null)
				{
					dtl.setRefunded(assesNoMap.get(dtl.getEq_hire_assm_id()));
				}
				else
					dtl.setRefunded("N");
				
				tempList.add(dtl);
			}
			
						
				ControllerUtil.setShowPageGridData(request,"headerGrid",tempList,RefundDtlEBean.class.getName());
				//hdrBeanFromSession.setRefundDtlEBean(tempList);
				((RefundAction) actn).setBean(hdrBeanFromSession);
				
				
			ControllerUtil.multiEntryArrangeAll("headerGrid", request, tempList,actn);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return "add";//M.E.
		

	}
	
	@SuppressWarnings("unchecked")
	public String refundEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session=request.getSession();
		String strPK = (String) request.getParameter("pk");
		String param[] = strPK.split(",");
		assesNoMap.put(param[0],"Y");
		
		String msg="success";
		
		if (actn != null) {
			bean = ((RefundAction) actn).getBean();
		}
		
		
		RefundHdrEBean hdrBeanFromSession=null;
		try{
		hdrBeanFromSession=(RefundHdrEBean) session.getAttribute("EQUIP_HDR_BEAN");
		}catch(Exception e){e.printStackTrace();}
		//	ArrayList headerGridList = (ArrayList) objLocalRemote.getEndorseHireDetailByEndorsNo(hdrBeanFromSession.getEndorse_no());
		ArrayList headerGridList = ControllerUtil.multiEntryCollectAll("headerGrid",request);
			ArrayList tempList=new ArrayList();
			ArrayList<RefundDtlEBean> detailList = (ArrayList<RefundDtlEBean>)headerGridList;
			for(RefundDtlEBean dtl:detailList)
			{
				if(assesNoMap.get(dtl.getEq_hire_assm_id())!=null)
				{
					dtl.setRefunded(assesNoMap.get(dtl.getEq_hire_assm_id()));
				}
				else
					dtl.setRefunded("N");
					
				
				
				tempList.add(dtl);
			}
						
				ControllerUtil.setShowPageGridData(request,"headerGrid",tempList,RefundDtlEBean.class.getName());
				//hdrBeanFromSession.setRefundDtlEBean(tempList);
			((RefundAction) actn).setBean(hdrBeanFromSession);
				
				
			ControllerUtil.multiEntryArrangeAll("headerGrid", request, tempList,actn);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";//M.E.
		

	}
	
	@SuppressWarnings("unchecked")
	public String notRefundEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session=request.getSession();
				
		String strPK = (String) request.getParameter("pk");
		
		String param[] = strPK.split(",");
		assesNoMap.put(param[0],"N");
		
		String msg="success";
		
		/*if (msg.equals("success"))
		{
			
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Refunded Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} */
		RefundHdrEBean hdrBeanFromSession=null;
		try{
		hdrBeanFromSession=(RefundHdrEBean) session.getAttribute("EQUIP_HDR_BEAN");
		}catch(Exception e){e.printStackTrace();}
			//ArrayList headerGridList = (ArrayList) objLocalRemote.getEndorseHireDetailByEndorsNo(hdrBeanFromSession.getEndorse_no());
			@SuppressWarnings("rawtypes")
			ArrayList headerGridList = ControllerUtil.multiEntryCollectAll("headerGrid",request);
			
			
			ArrayList tempList=new ArrayList();
			ArrayList<RefundDtlEBean> detailList = (ArrayList<RefundDtlEBean>)headerGridList;

			
			for(RefundDtlEBean dtl:detailList)
			{
				if(assesNoMap.get(dtl.getEq_hire_assm_id())!=null)
				{
					dtl.setRefunded(assesNoMap.get(dtl.getEq_hire_assm_id()));
				}
				else
					dtl.setRefunded("N");
				
				tempList.add(dtl);
			}
			
						
				ControllerUtil.setShowPageGridData(request,"headerGrid",tempList,RefundDtlEBean.class.getName());
				//hdrBeanFromSession.setRefundDtlEBean(tempList);
				((RefundAction) actn).setBean(hdrBeanFromSession);
				
				
			ControllerUtil.multiEntryArrangeAll("headerGrid", request, tempList,actn);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";//M.E.
		

	}
	
	public static HashMap<String, String> getAssesNoMap() {
		return assesNoMap;
	}
	public static void setAssesNoMap(HashMap<String, String> assesNoMap) {
		RefundAction.assesNoMap = assesNoMap;
	}
	
}
