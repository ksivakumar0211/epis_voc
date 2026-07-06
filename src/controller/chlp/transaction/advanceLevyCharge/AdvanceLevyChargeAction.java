/*********************************************************************
*
* File  Name:				AdvanceLevyChargeAction.java 
* Date of Creation:		    05-SEP-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Page Page's request 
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


package controller.chlp.transaction.advanceLevyCharge;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.chlp.application.agentIndent.CHLPAgentInfoDetailEBean;
import model.chlp.master.advanceLevy.AdvanceLevyEBean;
import model.chlp.master.cargooperation.CHLPCargoOperationEBean;
import model.chlp.master.mdop.CHLPModeOfOperationEBean;
import model.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeEBean;
import model.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeVCNAgentRelCarViewEBean;
import model.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeViewEBean;
import model.chlp.transaction.advanceLevyCharge.CHLPAdvanceLevyChargeDetailEBean;
import model.chlp.transaction.advanceLevyCharge.IAdvanceLevyChargeSBeanGeneric;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.rentRequisition.Party2VwEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.chlp.application.agentIndent.CHLPAgentIndentAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class AdvanceLevyChargeAction extends CommonActionHandler  {
	

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME 	= "CHD-Call Point Operation.Transaction.Advance Royalty Charge.Add";
	private static final String EDIT_PAGE_NAME 	= "CHD-Call Point Operation.Transaction.Advance Royalty Charge.Edit";	
	private static final String SHOW_PAGE_NAME 	= "CHD-Call Point Operation.Transaction.Advance Royalty Charge.Show";
	private static final String VIEW_PAGE_NAME 	= "CHD-Call Point Operation.Transaction.Advance Royalty Charge.View";	
	
	IAdvanceLevyChargeSBeanGeneric objLocalRemote = null;
	private AdvanceLevyChargeEBean bean;
	private CHLPAdvanceLevyChargeDetailEBean detailBean;
	private ArrayList<CntCombo> operationAreaDesc,typeOfOperationDesc,spOperationDesc,paymentModeDesc;
	

	
	private AdvanceLevyChargeViewEBean advanceLevyChargeViewEBean;
	
	public AdvanceLevyChargeAction() {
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
				
		operationAreaDesc =  new ArrayList<CntCombo>();
		typeOfOperationDesc = new ArrayList<CntCombo>();
		spOperationDesc = new ArrayList<CntCombo>();
		paymentModeDesc = new ArrayList<CntCombo>();
		
		operationAreaDesc.add(new CntCombo(" ", "NA"));		
		operationAreaDesc.add(new CntCombo("A", "Transit Shed & Warehouse"));
		operationAreaDesc.add(new CntCombo("Z", "Zone B"));
		
		typeOfOperationDesc.add(new CntCombo("N", "Stevedore"));		
		typeOfOperationDesc.add(new CntCombo("S", "Shore"));
		
		spOperationDesc.add(new CntCombo("N", "Normal Operation"));
		spOperationDesc.add(new CntCombo("Y", "Special Operation"));
		
		paymentModeDesc.add(new CntCombo("P", "PCS"));
		paymentModeDesc.add(new CntCombo("E", "EDI"));		
		paymentModeDesc.add(new CntCombo("S", "Counter"));
		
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
	
	private IAdvanceLevyChargeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AdvanceLevyChargeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAdvanceLevyChargeSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		05-SEP-2012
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
	* Date of Creation:		05-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
		String vTask = (String) request.getParameter("task");
		
				/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("processFromAddPage")) 
		{
			return validateProcessRelatedRequiredFieldAddEdit(request, response, actn, "add");
			
		}
			/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("processFromEditPage")) 
		{
			return validateProcessRelatedRequiredFieldAddEdit(request, response, actn, "edit");
		}
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		05-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	

	    if (bean == null) {
	        bean = new AdvanceLevyChargeEBean();
	    }
	    
	    SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
	    String agentCd = sesInfo.getUserInfo().getAgent_cd();

	    if (bean.getTran_dt_s() == null || bean.getTran_dt_s().trim().isEmpty()) {
	        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
	        bean.setTran_dt_s(sdf.format(new Date()));
	    }
	    System.out.println("agentCd---------------------->>>>"+agentCd);
	    @SuppressWarnings("unchecked")
		ArrayList<Party2VwEBean> ret = (ArrayList<Party2VwEBean>) objLocalRemote.populateStevedoreAgent(agentCd);
	    System.out.println("Length-------------->>>"+ret.size());
	    for(int i=0;i<ret.size();i++) {
	    	Party2VwEBean party2VwEBean = ret.get(0);
	    	bean.setStevedoreAgentName(party2VwEBean.getAgent_nm());
	    	bean.setStevedore_agent(party2VwEBean.getParty_cd());
	    	bean.setAgent_category(party2VwEBean.getAgent_category());
//	    	bean.setParty_cd(bean.getParty_cd());
//	    	bean.setAgent_category(bean.getAgent_category());
	    	System.out.println("Agent_nm-------------->>>"+party2VwEBean.getAgent_nm());
	    	System.out.println("Party_cd-------------->>>"+party2VwEBean.getParty_cd());
	    	System.out.println("Agent_category-------------->>>"+party2VwEBean.getAgent_category());
	    }
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		05-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((AdvanceLevyChargeAction) actn).getBean();			
		}
		Object flag="";
		if(bean==null)
		{
			 bean = (AdvanceLevyChargeEBean) request.getSession().getAttribute("_BEAN");	
			 flag = request.getSession().getAttribute("_POPUPFLAG");	
		}
		if(bean != null && flag.equals(""))
		{
					
				ArrayList<Object> resultList = (ArrayList<Object>) objLocalRemote.returnSameTransactionStatus(bean);
				if(!resultList.isEmpty())
				{
						if(resultList.get(0).toString().equals("1") )
						{
						    ArrayList al = new ArrayList();
						    al.add("Same Type of Royalty Payment Already Exists!");
							al.add("Do You want to Proceed ?");
							request.getSession().setAttribute("POPUP_CONFIRM_BOX", "_CONFIRM_BOX");
							request.getSession().setAttribute("TASK", "addSave");
							request.getSession().setAttribute("_BEAN", bean);
							request.getSession().setAttribute("_POPUPFLAG", "true");
							ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);	
							return  add(request,response,actn);
						}
				}
		
		}
		
		
		
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
		bean.setLevyDetail(detailList);
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Advance Royalty Charge Added Successfully with CFS NUMBER : " + ((Object[]) ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((AdvanceLevyChargeAction) actn).setBean(null);
//		request.getSession().removeAttribute("BEAN");
//		request.getSession().removeAttribute("POPUPFLAG");	
		/* Achintya Start - 19102012 */
//		showForAdd(request, response);
//		
//		return "add";
		
		return show(request, response, actn);
		/* Achintya End - 19102012 */
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		05-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		AdvanceLevyChargeEBean ret = (AdvanceLevyChargeEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((AdvanceLevyChargeAction) actn).setBean(ret);			
		}
		
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getLevyDetail().toArray(), CHLPAdvanceLevyChargeDetailEBean.class.getName());
		if(ret != null){
			ControllerUtil.setShowPageGridData(request,"DETAIL_GRID",detailList,CHLPAdvanceLevyChargeDetailEBean.class.getName());			
		}
		
		ControllerUtil.multiEntryArrangeAll("DETAIL_GRID", request,detailList,actn);
		
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		
		ControllerUtil.enableViewMode(request);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		05-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((AdvanceLevyChargeAction) actn).getBean();
		}			
		
		AdvanceLevyChargeEBean oldBean = (AdvanceLevyChargeEBean) objLocalRemote.getByPK(bean.getTran_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Advance Royalty Charge Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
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
//			ControllerUtil.setShowPageGridData(request,null,ret,AdvanceLevyChargeEBean.class.getName());
//		}	
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		10-APRIL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		request.getSession().setAttribute("PARAM", strPKs);
		return "bill";
	}	

	public AdvanceLevyChargeEBean getBean() {
		return bean;
	}

	public void setBean(AdvanceLevyChargeEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getOperationAreaDesc() {
		return operationAreaDesc;
	}

	public void setOperationAreaDesc(ArrayList<CntCombo> operationAreaDesc) {
		this.operationAreaDesc = operationAreaDesc;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupStevedoreAgent
	* Date of Creation:		06-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupStevedoreAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList<Party2VwEBean> ret = (ArrayList<Party2VwEBean>) objLocalRemote.populateStevedoreAgentLookup(null);

		if (ret != null)
			try {
//				ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
				ControllerUtil.setLookupResult(request, response, ret, Party2VwEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		request.setAttribute(ControllerUtil.Lookup_Disable_Value,"3###Bank A/C not Found");
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupStevedoreAgent
	* Date of Creation:		06-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupVCN(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVCNLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AdvanceLevyChargeVCNAgentRelCarViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			processFromAddPage
	* Date of Creation:		07-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Process Button Pressed on Add Page.
	*
	********************************************************************/	
	public String processFromAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		this.process(request,response,actn);
		
		showForAdd(request, response);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			processFromEditPage
	* Date of Creation:		07-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Process Button Pressed on Edit Page.
	*
	********************************************************************/	
	public String processFromEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		this.process(request,response,actn);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			process
	* Date of Creation:		06-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To Execute the process.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	private String process(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((AdvanceLevyChargeAction) actn).getBean();
		}
		@SuppressWarnings("rawtypes")
		ArrayList ret = objLocalRemote.runProcess(bean);
		
		//if(retResult.equals("err"))
		if(ret.size() == 0)
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();			
			al.add("Error: Can't Calculate Levy Amount...");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		else
		{
			//total = amt
			ArrayList<CHLPAdvanceLevyChargeDetailEBean> detailList = new ArrayList<CHLPAdvanceLevyChargeDetailEBean>();
			bean.setAmt(ret.get(0).toString());
			
			CHLPAdvanceLevyChargeDetailEBean detailObj = new CHLPAdvanceLevyChargeDetailEBean();
			detailObj.setRate(ret.get(1).toString());
			detailObj.setAmt(ret.get(2).toString());
			detailObj.setGl_code(ret.get(3).toString());
			detailObj.setTran_no(ret.get(10).toString());
			detailObj.setQty_of_cargo(bean.getQty_of_cargo());
			detailObj.setType("LA");
			
			/*Achintya Start - 19102012 */
			detailObj.setAssesmentType("Levy Amount");
			/*Achintya End - 19102012 */
			
			detailList.add(detailObj);
			
			detailObj = new CHLPAdvanceLevyChargeDetailEBean();
			detailObj.setRate(ret.get(4).toString());
			detailObj.setAmt(ret.get(5).toString());
			detailObj.setGl_code(ret.get(6).toString());
			detailObj.setTran_no(ret.get(10).toString());
			detailObj.setQty_of_cargo(bean.getQty_of_cargo());
			detailObj.setType("PFLA");
			
			/*Achintya Start - 19102012 */
			detailObj.setAssesmentType("Pension Fund Levy Amount");
			/*Achintya End - 19102012 */
			
			detailList.add(detailObj);
			
			detailObj = new CHLPAdvanceLevyChargeDetailEBean();
			detailObj.setRate(ret.get(7).toString());
			detailObj.setAmt(ret.get(8).toString());
			detailObj.setGl_code(ret.get(9).toString());
			detailObj.setTran_no(ret.get(10).toString());
			detailObj.setQty_of_cargo(bean.getQty_of_cargo());
			detailObj.setType("TRLA");
			
			/*Achintya Start - 19102012 */
			detailObj.setAssesmentType("Time Rate Levy Amount");
			/*Achintya End - 19102012 */
			
			detailList.add(detailObj);
			
			System.out.println("size : "+detailList.size());
			
			if(ret != null)
			{
				ControllerUtil.setShowPageGridData(request, "DETAIL_GRID",detailList,CHLPAdvanceLevyChargeDetailEBean.class.getName());
			}
			ControllerUtil.multiEntryArrangeAll("DETAIL_GRID", request, detailList,actn);
			
			ControllerUtil.setActiveTag(request, "1");
			//return "add";
		}
		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickDetail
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
		String strPK = (String) request.getParameter("pk");
		String[] pkValArry = strPK.split(",");
		
		@SuppressWarnings("unchecked")
		ArrayList<CHLPAdvanceLevyChargeDetailEBean> detailList =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
		
		if(detailList.size() != 0){
			for(int i = 0 ;i <detailList.size();i++){
				CHLPAdvanceLevyChargeDetailEBean detailBean = (CHLPAdvanceLevyChargeDetailEBean) detailList.get(i);
				if(pkValArry[0].equals(detailBean.getTran_no()) && pkValArry[1].equals(detailBean.getGl_code()) && pkValArry[2].equals("LA")){
					try {
						//if(detailBean.getType().equals("LA")){
							detailBean.setLevyAmt(detailBean.getAmt());
							detailBean.setLevyAmtRate(detailBean.getRate());
							detailBean.setPfLevyAmt("0");
							detailBean.setPfLevyAmtRate("0");
							detailBean.setTrLevyAmt("0");
							detailBean.setTrLevyAmtRate("0");
						//}
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				
				if(pkValArry[0].equals(detailBean.getTran_no()) && pkValArry[1].equals(detailBean.getGl_code()) && pkValArry[2].equals("PFLA")){
					try {
						//if(detailBean.getType().equals("PFLA")){
							detailBean.setLevyAmt("0");
							detailBean.setLevyAmtRate("0");
							detailBean.setPfLevyAmt(detailBean.getAmt());
							detailBean.setPfLevyAmtRate(detailBean.getRate());
							detailBean.setTrLevyAmt("0");
							detailBean.setTrLevyAmtRate("0");
						//}
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				
				if(pkValArry[0].equals(detailBean.getTran_no()) && pkValArry[1].equals(detailBean.getGl_code()) && pkValArry[2].equals("TRLA")){
					try {
						//if(detailBean.getType().equals("TRLA")){
							detailBean.setLevyAmt("0");
							detailBean.setLevyAmtRate("0");
							detailBean.setPfLevyAmt("0");
							detailBean.setPfLevyAmtRate("0");
							detailBean.setTrLevyAmt(detailBean.getAmt());
							detailBean.setTrLevyAmtRate(detailBean.getRate());
						//}
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				ControllerUtil.multiEntryGet(actn, ((AdvanceLevyChargeAction)actn).getDetailBean(), "DETAIL_GRID", "bean", "detailBean", request);
				ControllerUtil.setActiveTag(request, "1");
				
				String otherGridIds[]=null;
				String otherEbeanClassName[]=null;
				
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
			}
		}
		return ControllerUtil.multiEntrySetForward(request, "add");
	}
	
	
	/*********************************************************************
	*
	* Method Name:			okClickAddDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		@SuppressWarnings("unchecked")
		ArrayList<CHLPAdvanceLevyChargeDetailEBean> detailList =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
		
		if(detailList.size() != 0)
		{
			ControllerUtil.setShowPageGridData(request, "DETAIL_GRID",detailList,CHLPAdvanceLevyChargeDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("DETAIL_GRID", request, detailList,actn);
		
		ControllerUtil.setActiveTag(request, "1");
		
		detailBean = ((AdvanceLevyChargeAction) actn).getDetailBean();
		detailBean.setLevyAmt("0");
		detailBean.setLevyAmtRate("0");
		detailBean.setPfLevyAmt("0");
		detailBean.setPfLevyAmtRate("0");
		detailBean.setTrLevyAmt("0");
		detailBean.setTrLevyAmtRate("0");
		
		/*ControllerUtil.multiEntryGet(actn, ((AdvanceLevyChargeAction)actn).getDetailBean(), "DETAIL_GRID", "bean", "detailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGridIds[]=null;
		String otherEbeanClassName[]=null;
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);*/
		
		return ControllerUtil.multiEntrySetForward(request, "add");
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((AdvanceLevyChargeAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Transaction Date' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTran_dt(),"Transaction Date","MD$GECD",null,null);
			if (chkFldErrMsg != null) {				
				addFieldError("bean.tran_dt_s",chkFldErrMsg);
				found = true;
			}
			/* 'Transaction Date' Field validation Ends */	
			
			/* 'Vessel Registration No.' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVcn(),"Vessel Registration No.","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vcn",chkFldErrMsg);
				found = true;
			}			
			/* 'Vessel Registration No.' Field validation Ends */
			
			/* 'Stevedore Agent' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getStevedore_agent(),"Stevedore Agent","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.stevedore_agent",chkFldErrMsg);
				found = true;
			}			
			/* 'Stevedore Agent' Field validation Ends */
			
			/* 'Quantity of Cargo to be handled (MT)' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getQty_of_cargo(),"Quantity of Cargo to be handled (MT)","MPF#12,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.qty_of_cargo",chkFldErrMsg);
				found = true;
			}			
			/* 'Quantity of Cargo to be handled (MT)' Field validation Ends */
			
			/* 'Amount (INR)' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAmt(),"Levy Amount (INR)","MPF#12,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.amt","Please Click the Process Button.");
				found = true;
			}			
			/* 'Amount (INR)' Field validation Ends */
			
			/* ******************************
			 * Conditional Validation Starts
			 * ****************************** */
			if(bean.getSp_operation().equals("Y"))
			{
				/* 'Operation Area' Field validation Starts */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getOp_area_code(),"Operation Area","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.op_area_code",chkFldErrMsg);
					found = true;
				}			
				/* 'Operation Area' Field validation Ends */
			}
			/* Conditional Validation Ends */
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			String[] gridIds={"DETAIL_GRID"};
			String[] ebeanClassName={CHLPAdvanceLevyChargeDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}		
			
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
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
	* Method Name:			validateProcessRelatedRequiredFieldAddEdit
	* Date of Creation:		07-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page for Process Button.  
	*
	********************************************************************/
	
	private Object validateProcessRelatedRequiredFieldAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((AdvanceLevyChargeAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
						
			/* 'Vessel Registration No.' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVcn(),"Vessel Registration No.","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vcn",chkFldErrMsg);
				found = true;
			}			
			/* 'Vessel Registration No.' Field validation Ends */			
			
			/* 'Quantity of Cargo to be handled (MT)' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getQty_of_cargo(),"Quantity of Cargo to be handled (MT)","MPF#12,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.qty_of_cargo",chkFldErrMsg);
				found = true;
			}			
			/* 'Quantity of Cargo to be handled (MT)' Field validation Ends */
			
			/* ******************************
			 * Conditional Validation Starts
			 * ****************************** */
			if(bean.getSp_operation().equals("Y"))
			{
				/* 'Operation Area' Field validation Starts */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getOp_area_code(),"Operation Area","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.op_area_code",chkFldErrMsg);
					found = true;
				}			
				/* 'Operation Area' Field validation Ends */
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_cd().toString(),"","M");
			if (chkFldErrMsg == null) {										
				Object  result = objLocalRemote.chkNatureOfCargoAvailableStatus(bean.getCargo_cd());
				
				chkFldErrMsg = ValidateUtil.chkFld((String)result,"","M");
				if (chkFldErrMsg == null) {	
					
					chkFldErrMsg = ValidateUtil.chkFld(bean.getNeture_of_cargo(),"Nature of Cargo","M");
					if (chkFldErrMsg != null) {	
						addFieldError("bean.neture_of_cargo",chkFldErrMsg);
						found = true;
					}
				}
			}
			
			/* Conditional Validation Ends */
			
			
			/* Achintya Start - 19102012 */
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Transaction Date' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTran_dt(),"Transaction Date","MD$GECD",null,null);
			if (chkFldErrMsg != null) {				
				addFieldError("bean.tran_dt_s",chkFldErrMsg);
				found = true;
			}
			/* 'Transaction Date' Field validation Ends */	
			
			
			
			/* 'Stevedore Agent' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getStevedore_agent(),"Stevedore Agent","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.stevedore_agent",chkFldErrMsg);
				found = true;
			}			
			/* 'Stevedore Agent' Field validation Ends */
			
			
			
			
			
			/* Achintya End - 19102012 */
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			String[] gridIds={"DETAIL_GRID"};
			String[] ebeanClassName={CHLPAdvanceLevyChargeDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
			
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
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
		
		Object resultObject = ControllerUtil.getFieldValueFrmFilteredSearchMultiple("tran_no,tran_dt_s,cargoDesc,qty_of_cargo,amt,cfs_no",request);
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(resultObject);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,AdvanceLevyChargeEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		07-SEP-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,AdvanceLevyChargeEBean.class.getName());
		
		return "add"; // Forward name
	}

	public ArrayList<CntCombo> getTypeOfOperationDesc() {
		return typeOfOperationDesc;
	}

	public void setTypeOfOperationDesc(ArrayList<CntCombo> typeOfOperationDesc) {
		this.typeOfOperationDesc = typeOfOperationDesc;
	}

	public ArrayList<CntCombo> getSpOperationDesc() {
		return spOperationDesc;
	}

	public void setSpOperationDesc(ArrayList<CntCombo> spOperationDesc) {
		this.spOperationDesc = spOperationDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpModeOfOperation
	* Date of Creation:		11-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Mode Of Operation lookup table.
	*
	********************************************************************/
	
	public String lookUpModeOfOperation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateModeOfOperationLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CHLPModeOfOperationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupOpAreaCode
	* Date of Creation:		18-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Advance Levy lookup table.
	*
	********************************************************************/
	
	public String lookupOpAreaCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateOpAreaCodeLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AdvanceLevyEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCheckLevySOR
	* Date of Creation:		25-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Advance Levy SOR lookup table.
	*
	********************************************************************/
	
	public String lookupCheckLevySOR(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateCheckLevySORLookup(paramLists);
//
//		if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret, AdvanceLevyChargeViewEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
		
		
		StringTokenizer stPkValues = new StringTokenizer(paramLists, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		if (actn != null) {
			bean = ((AdvanceLevyChargeAction) actn).getBean();
		}
		
		AdvanceLevyChargeViewEBean advanceLevyChargeViewEBean = (AdvanceLevyChargeViewEBean) objLocalRemote.getLevySOR(pkValArry);
		
		
		
		
		if (actn != null)
		{
			((AdvanceLevyChargeAction) actn).setAdvanceLevyChargeViewEBean(advanceLevyChargeViewEBean);			
		}
		return "levyChargeSORLookup"; // Forward name
	}

	public AdvanceLevyChargeViewEBean getAdvanceLevyChargeViewEBean() {
		return advanceLevyChargeViewEBean;
	}

	public void setAdvanceLevyChargeViewEBean(
			AdvanceLevyChargeViewEBean advanceLevyChargeViewEBean) {
		this.advanceLevyChargeViewEBean = advanceLevyChargeViewEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupNatureOfCargo
	* Date of Creation:		26-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupNatureOfCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
		System.out.println("lookupNatureOfCargo-paramLists----->>>"+paramLists);
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateNatureOfCargoLookup(paramLists);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CHLPCargoOperationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	public IAdvanceLevyChargeSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IAdvanceLevyChargeSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public CHLPAdvanceLevyChargeDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(CHLPAdvanceLevyChargeDetailEBean detailBean) {
		this.detailBean = detailBean;
	}

	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}

	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	
	
}
