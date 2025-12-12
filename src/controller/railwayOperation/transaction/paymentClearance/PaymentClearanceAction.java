package controller.railwayOperation.transaction.paymentClearance;

import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.railwayOperation.transaction.paymentClearance.IPaymentClearanceSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PaymentClearanceAction extends CommonActionHandler{
	private static final String SHOW_PAGE = "Railway Operation.Transaction.PaymentClearance.Show";
	private static final String EDIT_PAGE = "Railway Operation.Transaction.PaymentClearance.Edit";
	private static final String VIEW_PAGE = "Railway Operation.Transaction.PaymentClearance.View";
	
	private static final long serialVersionUID = 1L;
	
	IPaymentClearanceSBeanGeneric objLocalRemote = null;
	
	private CounterPaymentEBean bean;
	
	private ArrayList<CntCombo> refAssessDdCashChqFlgDesc;
	private ArrayList<CntCombo> refActualDdCashChqFlgDesc;
	private ArrayList<CntCombo> refRefundDdCashChqFlgDesc;
	private ArrayList<CntCombo> referenceDdCashChqFlgDesc;
	private ArrayList<CntCombo> paymentRealisationDesc;
	
	public PaymentClearanceAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		10-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {

		refAssessDdCashChqFlgDesc = new ArrayList<CntCombo>();
		refActualDdCashChqFlgDesc = new ArrayList<CntCombo>();
		refRefundDdCashChqFlgDesc = new ArrayList<CntCombo>();
		referenceDdCashChqFlgDesc = new ArrayList<CntCombo>();
		paymentRealisationDesc = new ArrayList<CntCombo>();
		
		refAssessDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		refAssessDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refAssessDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		refAssessDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		refActualDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		refActualDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refActualDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		refActualDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		refRefundDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		refRefundDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refRefundDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		refRefundDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		referenceDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		referenceDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		referenceDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		referenceDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		paymentRealisationDesc.add(new CntCombo("Y", "Yes"));
		paymentRealisationDesc.add(new CntCombo("N", "No"));
		
		return null;
	}
	
	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		10-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.railwayOperation.transaction.counterPayment.ICounterPaymentSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPaymentClearanceSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PaymentClearanceSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPaymentClearanceSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		10-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, SHOW_PAGE);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		10-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null)
        {
			bean = ((PaymentClearanceAction) actn).getBean();
		}
		String strPKs = (String) request.getParameter("pk");
		String[]  params = null;
		String refTranNo = "";
		String modeDesc = "";
		String remks = "";
		String msgfilename="";

		
		if(!strPKs.equals(""))
		{
		if(strPKs.endsWith(","))
		{
			params = strPKs.split(",");
			refTranNo = params[0]; modeDesc = params[1]; 
			
		}else{
			params = strPKs.split(",");
			refTranNo = params[0]; modeDesc = params[1];remks = params[2];msgfilename=params[3];
		}
		}else{
			refTranNo=bean.getRef_tran_no();
			modeDesc=bean.getPaymentModeDesc();
			remks=bean.getRemarks();
			msgfilename=bean.getMsg_file_name();
			
		}
		
		/*StringTokenizer stPkValues = new StringTokenizer(strPKs,",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0){
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
	*/	
		
		
		
		ArrayList<CounterPaymentEBean> cpeList = new ArrayList<CounterPaymentEBean>();//03.03.2017
		ArrayList cpeListCopy = new ArrayList();
		CounterPaymentEBean counter = new CounterPaymentEBean();
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		
		if(refTranNo.startsWith("R"))
		{
			cpeList = (ArrayList<CounterPaymentEBean>) objLocalRemote.getByRefundNo(refTranNo);//03.03.2017
			if(cpeList.get(0).getRef_refund_inst_no()!=null)//03.03.2017
				counter.setRef_refund_inst_no(cpeList.get(0).getRef_refund_inst_no().toString());//03.03.2017
			
			if (cpeList != null) {
				
				ControllerUtil.setShowPageGridData(request,"edi_grid_id",cpeList,CounterPaymentEBean.class.getName());
				((PaymentClearanceAction) actn).setBean(counter);
			} 
			for(int i=0;i<cpeList.size();i++){
				CounterPaymentEBean c = (CounterPaymentEBean)cpeList.get(i);
				
				/*c.setRef_actual_amt(ControllerUtil.AddDecimalAtTheEnd(c.getRef_actual_amt()));
				c.setRef_actual_st(ControllerUtil.AddDecimalAtTheEnd(c.getRef_actual_st()));
				c.setRef_actual_edu_cess(ControllerUtil.AddDecimalAtTheEnd(c.getRef_actual_edu_cess()));
				c.setRef_actual_h_edu_cess(ControllerUtil.AddDecimalAtTheEnd(c.getRef_actual_h_edu_cess()));
				c.setRef_actual_tds(ControllerUtil.AddDecimalAtTheEnd(c.getRef_actual_tds()));
				c.setRef_actual_tot_amt(ControllerUtil.AddDecimalAtTheEnd(c.getRef_actual_tot_amt()));
                */				
				
				c.setRef_actual_amt(c.getRef_actual_amt()==null?"":c.getRef_actual_amt());
				c.setRef_actual_st(c.getRef_actual_st()==null?"":c.getRef_actual_st());
				c.setRef_actual_edu_cess(c.getRef_actual_edu_cess()==null?"":c.getRef_actual_edu_cess());
				c.setRef_actual_h_edu_cess(c.getRef_actual_h_edu_cess()==null?"":c.getRef_actual_h_edu_cess());
				c.setRef_actual_tds(c.getRef_actual_tds()==null?"":c.getRef_actual_tds());
				c.setRef_actual_tot_amt(c.getRef_actual_tot_amt()==null?"":c.getRef_actual_tot_amt());
				
				cpeListCopy.add(c);
			}
			
			ControllerUtil.multiEntryArrangeAll("edi_grid_id", request, cpeListCopy,actn);
			
			bean=new CounterPaymentEBean();
			bean.setPayment_realised_on(new Date());
			bean.setRef_refund_inst_date(new Date());
			bean.setPaymentModeDesc(modeDesc);
			
			String refundInstNo = counter.getRef_refund_inst_no(); //03.03.2017
			if(refundInstNo==null || refundInstNo.trim().length()==0) //03.03.2017
				bean.setRef_refund_inst_no(msgfilename.substring(0,8)); //03.03.2017
			else
				bean.setRef_refund_inst_no(refundInstNo);//03.03.2017
			
			bean.setRemarks(remks);
			bean.setRef_tran_no(refTranNo);//added By Sumoy

			
			if (actn != null)
			{
				((PaymentClearanceAction) actn).setBean(bean);
			}
			// Added By Ayan : End
			
			Boolean result =  objLocalRemote.checkpaymentClearTimeLimit(bean); 
			
			if(result == true)
			{
				ArrayList al = new ArrayList();
				al.add("Payment clearance cut off time limit is fixed as 24 hours");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
							
				((PaymentClearanceAction) actn).setBean(bean);
				
				ControllerUtil.setPageName(request, VIEW_PAGE);
				ControllerUtil.enableViewMode(request);	
				
				return "editRefund";
			}
			else{
				return "editRefund";
			}
		}
	
		
		
		cpeList = (ArrayList<CounterPaymentEBean>) objLocalRemote.getByCFSNo(refTranNo);//03.03.2017
		counter.setCpeList(cpeList);
		if(cpeList.get(0).getRef_assess_inst_no()!=null)//03.03.2017
			counter.setRef_assess_inst_no(cpeList.get(0).getRef_assess_inst_no().toString());//03.03.2017
		
		if (cpeList != null) {
			
			ControllerUtil.setShowPageGridData(request,"edi_grid_id",cpeList,CounterPaymentEBean.class.getName());
			((PaymentClearanceAction) actn).setBean(counter);
		}
		
		for(int i=0;i<cpeList.size();i++){
			CounterPaymentEBean c = (CounterPaymentEBean)cpeList.get(i);
			/*c.setRef_assess_amt(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_amt()));
			c.setRef_assess_st(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_st()));
			c.setRef_assess_edu_cess(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_edu_cess()));
			c.setRef_assess_h_edu_cess(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_h_edu_cess()));
			c.setRef_assess_tds(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_tds()));
			c.setRef_assess_tot_amt(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_tot_amt()));*/
			
			c.setRef_assess_amt(c.getRef_assess_amt()==null?"":c.getRef_assess_amt());
			c.setRef_assess_st(c.getRef_assess_st()==null?"":c.getRef_assess_st());
			c.setRef_assess_edu_cess(c.getRef_assess_edu_cess()==null?"":c.getRef_assess_edu_cess());
			c.setRef_assess_h_edu_cess(c.getRef_assess_h_edu_cess()==null?"":c.getRef_assess_h_edu_cess());
			c.setRef_assess_tds(c.getRef_assess_tds()==null?"":c.getRef_assess_tds());
			c.setRef_assess_tot_amt(c.getRef_assess_tot_amt()==null?"":c.getRef_assess_tot_amt());
			
			
			cpeListCopy.add(c);
		}
		
		ControllerUtil.multiEntryArrangeAll("edi_grid_id", request, cpeListCopy,actn);
		
		// Added By Ayan : Start
		bean=new CounterPaymentEBean();
		bean.setPayment_realised_on(new Date());
		bean.setRef_assess_inst_date(new Date());
		bean.setPaymentModeDesc(modeDesc);
		String assInstNo = counter.getRef_assess_inst_no();
		if(assInstNo==null || assInstNo.trim().length()==0) 
			bean.setRef_assess_inst_no(msgfilename);//03.03.2017
		else
			bean.setRef_assess_inst_no(assInstNo);//03.03.2017
		
		bean.setRemarks(remks);
		bean.setRef_tran_no(refTranNo);//added By Sumoy
		if (actn != null)
		{
			((PaymentClearanceAction) actn).setBean(bean);
		}
		// Added By Ayan : End
		
		// added By Sumoy
		Boolean result =  objLocalRemote.checkpaymentClearTimeLimit(bean); 
		
		if(result == true)
		{
			ArrayList al = new ArrayList();
			al.add("Payment clearance cut off time limit is fixed as 24 hours");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			request.getSession().setAttribute("LINK", "disable");
						
			((PaymentClearanceAction) actn).setBean(bean);
			
			ControllerUtil.setPageName(request, VIEW_PAGE);
			ControllerUtil.enableViewMode(request);	
			
			return "edit";
		}
		else {
			return "edit";
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		10-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null){
			bean = ((PaymentClearanceAction) actn).getBean();
		}	
		
		ArrayList rList = ControllerUtil.multiEntryCollectAll("edi_grid_id",request);// M.E. ************************
		bean.setCpeList(rList);
		ArrayList cpeList = new ArrayList();
		cpeList = bean.getCpeList();
		
		 	String cfsNo =((CounterPaymentEBean)cpeList.get(0)).getRef_cfs_no() ;
		 	
	        String payment_realised_on_s = bean.getPayment_realised_on_s();
	        String payment_realised_flag =bean.getPayment_realised_flag();
	        String ref_assess_inst_no =bean.getRef_assess_inst_no();
	        String ref_assess_inst_date_s = bean.getRef_assess_inst_date_s();
	        String remarks                = bean.getRemarks();
	        String refTranNo                = bean.getRef_tran_no();//Added by Sumoy
	        
    
	        ((CounterPaymentEBean)cpeList.get(0)).setPayment_realised_date_s(payment_realised_on_s);
	        ((CounterPaymentEBean)cpeList.get(0)).setPayment_realised_flag(payment_realised_flag);
	        ((CounterPaymentEBean)cpeList.get(0)).setRef_assess_inst_no(ref_assess_inst_no);
	        ((CounterPaymentEBean)cpeList.get(0)).setRef_assess_inst_date_s(ref_assess_inst_date_s);
	        ((CounterPaymentEBean)cpeList.get(0)).setRemarks(remarks);
	        ((CounterPaymentEBean)cpeList.get(0)).setRef_tran_no(refTranNo);//Added by Sumoy
	        
	        /* Added By Soumita*/
	        String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
			((CounterPaymentEBean)cpeList.get(0)).setModified_by(user);
			((CounterPaymentEBean)cpeList.get(0)).setModified_on(new Date());
			/* Adding Ends : Soumita */
			
	        Object ret = objLocalRemote.edit((CounterPaymentEBean)cpeList.get(0));
	        
	        if (((String[])ret)[0].equals("success"))
			{
				ControllerUtil.setPageSuccessMessage(request,
						"Payment Clearance Modified Successfully");
				
				return show(request, response, actn);
			}
	        else if (((String[])ret)[0].equals("error"))
			{
				ArrayList al = new ArrayList();
				al.add("Error: This Payment reference number already exist.");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				bean.setRef_tran_no(((String[])ret)[1]);
				bean.setPaymentModeDesc(((String[])ret)[2]);
				bean.setRemarks(((String[])ret)[3]);
				bean.setMsg_file_name(((String[])ret)[4]);
				((PaymentClearanceAction) actn).setBean(bean);
				return edit(request, response, actn);
			}
			else
			{		
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);
				
				return show(request, response, actn);
			}
	        
	
	}
	
	
	/*********************************************************************
	*
	* Method Name:			editSaveRefund
	* Date of Creation:		10-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSaveRefund(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null){
			bean = ((PaymentClearanceAction) actn).getBean();
		}
				
		ArrayList rList = ControllerUtil.multiEntryCollectAll("edi_grid_id",request);// M.E. ************************
		bean.setCpeList(rList);
		ArrayList cpeList = new ArrayList();
		cpeList = bean.getCpeList();
		
		 	String endNo = ((CounterPaymentEBean)cpeList.get(0)).getRef_endorsement_no() ;
	        String payment_realised_on_s = bean.getPayment_realised_on_s();
	        String payment_realised_flag = bean.getPayment_realised_flag();
	        String ref_refund_inst_no    = bean.getRef_refund_inst_no();
	        String ref_refund_inst_date_s= bean.getRef_refund_inst_date_s();
	        String remarks               = bean.getRemarks();  
	        
	        ((CounterPaymentEBean)cpeList.get(0)).setPayment_realised_date_s(payment_realised_on_s);
	        ((CounterPaymentEBean)cpeList.get(0)).setPayment_realised_flag(payment_realised_flag);
	        ((CounterPaymentEBean)cpeList.get(0)).setRef_refund_inst_no(ref_refund_inst_no);
	        ((CounterPaymentEBean)cpeList.get(0)).setRef_refund_inst_date_s(ref_refund_inst_date_s);
	        ((CounterPaymentEBean)cpeList.get(0)).setRemarks(remarks);
	        
	        /* Added By Soumita*/
	        String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
			((CounterPaymentEBean)cpeList.get(0)).setModified_by(user);
			((CounterPaymentEBean)cpeList.get(0)).setModified_on(new Date());
			/* Adding Ends : Soumita */
			
	        Object ret = objLocalRemote.editRefund((CounterPaymentEBean)cpeList.get(0));
	        
	        if (((String[])ret)[0].equals("success"))
			{
				ControllerUtil.setPageSuccessMessage(request,
						"Payment Clearance Modified Successfully");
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
	* Method Name:			formValidate
	* Date of Creation:		10-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		/* Added by Soumita on 13/02/2013 */
		String vTask = (String) request.getParameter("task");
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateEdit(request, response, actn, "edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSaveRefund")) 
		{
			return validateEdit(request, response, actn, "editRefund");
		}
		
		return null;
		/* Adding Ends : Soumita */
	}
	

	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		10-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		10-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String ref_tran_no= request.getParameter("ref_tran_no_rs");
		String ref_assessment_date_s= request.getParameter("ref_assessment_date_s_rs");
		String vessel_no= request.getParameter("vessel_no_rs");
		String vessel_name= request.getParameter("vessel_name_rs");
		String agent_category= request.getParameter("agent_category_rs");
		String agent_customer_id= request.getParameter("agent_customer_id_rs");
		String agent_customer_name= request.getParameter("agent_customer_name_rs");
		String edi_amt= request.getParameter("edi_amt_rs");
		String payment_realised_flag= request.getParameter("payment_realised_flag_rs");
		String payment_realised_on_s= request.getParameter("payment_realised_on_s_rs");
		String ref_assess_inst_no = request.getParameter("ref_assess_inst_no_rs");
		String ref_assess_inst_date_s = request.getParameter("ref_assess_inst_date_s_rs");
		String paymentModeDesc = request.getParameter("paymentModeDesc_rs");
		String msgFileName = request.getParameter("msg_file_name_rs");
		
		
		if(ref_tran_no == null)
		{
			ref_tran_no = "";
		}
		if(vessel_no == null)
		{
			vessel_no = "X";
		}
		if(vessel_name == null)
		{
			vessel_name = "X";
		}
		if(agent_category == null)
		{
			agent_category = "";
		}
		if(agent_customer_id == null)
		{
			agent_customer_id = "";
		}
		if(agent_customer_name == null)
		{
			agent_customer_name = "";
		}
		if(edi_amt == null)
		{
			edi_amt = "";
		}
		if(ref_assessment_date_s==null)
		{
			ref_assessment_date_s="";
		}
		if(payment_realised_flag==null)
		{
			payment_realised_flag="";
		}
		if(payment_realised_on_s==null)
		{
			payment_realised_on_s="";
		}
		if(ref_assess_inst_no==null)
		{
			ref_assess_inst_no="";
		}
		if(ref_assess_inst_date_s==null)
		{
			ref_assess_inst_date_s="";
		}
		
		if(paymentModeDesc==null)
		{
			paymentModeDesc="";
		}
		
		if(msgFileName==null)
		{
			msgFileName="";
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				ref_tran_no,
				ref_assessment_date_s,
				vessel_no,
				vessel_name,
				agent_category,
				agent_customer_id,
				agent_customer_name,
				edi_amt,
				payment_realised_flag,
				payment_realised_on_s,
				ref_assess_inst_no,
				ref_assess_inst_date_s,
				paymentModeDesc,
				msgFileName,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(ControllerUtil.getShowPageRangeParam(obArry,request));
		ControllerUtil.setPagination(ret, request);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CounterPaymentEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		return "show"; // Forward name

	}
	
	
	
	public String onGridClickForPayClearanceEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if(request.getSession().getAttribute("LINK").toString().equals("disable")){
					
			ControllerUtil.setPageName(request, VIEW_PAGE);
			ControllerUtil.enableViewMode(request);	
			
			ControllerUtil.multiEntrySetForward(request,"edit");
			String ret = onGridClickForPayClearance(request,response,actn);
			
			return ret;
		}
		else{
		ControllerUtil.multiEntrySetForward(request,"edit");
	//	ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForPayClearance(request,response,actn);
		
		return ret;
		}
		
	}
	
	public String onGridClickForPayClearance(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((PaymentClearanceAction)actn).getBean(), "edi_grid_id", "bean", "bean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "0");
		
		String transactionId = ((PaymentClearanceAction)actn).getBean().getTransaction_no();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = transactionId;	
		
		if((transactionId != null && transactionId.length() > 0))
		 {
			CounterPaymentEBean ret = (CounterPaymentEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"edi_grid_id"};
		String[] ebeanClassName={CounterPaymentEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// Added By Ayan : Start
		if(bean.getPayment_realised_on() == null){
			bean.setPayment_realised_on(new Date());
			bean.setRef_assess_inst_date(new Date());
		}
		// Added By Ayan : End
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/* Added By Soumita on 13.01.2013 */
	
	
	
	public String onGridClickForPayClearanceRefundPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"editRefund");
		String ret = onGridClickForPayClearanceRefund(request,response,actn);
		
		return ret;
		
	}
	
	public String onGridClickForPayClearanceRefund(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((PaymentClearanceAction)actn).getBean(), "edi_grid_id", "bean", "bean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "0");
		
		String transactionId = ((PaymentClearanceAction)actn).getBean().getTransaction_no();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = transactionId;	
		
		if((transactionId != null && transactionId.length() > 0))
		 {
			CounterPaymentEBean ret = (CounterPaymentEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"edi_grid_id"};
		String[] ebeanClassName={CounterPaymentEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// Added By Ayan : Start
		if(bean.getPayment_realised_on() == null){
			bean.setPayment_realised_on(new Date());
			bean.setRef_assess_inst_date(new Date());
		}
		// Added By Ayan : End
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		13-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName)
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		boolean wrongFormat = false;
		if (actn != null)
		{
			bean = ((PaymentClearanceAction) actn).getBean();
		}

		if (bean != null) 
		{
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Payment Realised On' Field Validation Starts */
							
			//chkFldErrMsg = ValidateUtil.chkFld(bean.getPayment_realised_on_s(),"Payment Realised On","MD",null,null); 
//			if (bean.getPayment_realised_on_s()== null || bean.getPayment_realised_on_s().isEmpty()||bean.getPayment_realised_on_s().equals("")) 
//			{ 
//				addFieldError("bean.payment_realised_date_s","Payment Realised On is required");
//				found = true;
//			}
			/* 'Payment Realised On' Field Validation Ends */
			
			/* 'Payment Realised' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPayment_realised_flag(),"Payment Realised","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.payment_realised_flag",chkFldErrMsg);
				found = true;
			}
			/* 'Payment Realised' Field Validation Ends */
		
					if(pageName.equals("edit"))
					{	
									/* 'Payment Clearence Ref. No' Field Validation Starts */
									//chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_no(),"Payment Clearence Ref. No","M"); 
										if(bean.getRef_assess_inst_no()==null || bean.getRef_assess_inst_no().isEmpty()|| bean.getRef_assess_inst_no().equals(""))
										{
											addFieldError("bean.ref_assess_inst_no","Payment Clearence Ref. No is required");
											found = true;
										}
										else
											if(bean.getRef_assess_inst_no().length()< 7)
											{
												addFieldError("bean.ref_assess_inst_no","Minumum 7 or upto 20 Maximum characters entry allowed");
												found = true;
											}
										/* Added By Soumita on 01032017 for special character validation */ 
											else
											{
												String s = bean.getRef_assess_inst_no();
												try
												{
														 Pattern p = Pattern.compile("[^A-Za-z0-9]");
														 Matcher m = p.matcher(s);
														 boolean b = m.find();

														 if (b)
															 wrongFormat = true;
												}
												catch(Exception e)
												{
													e.printStackTrace();
												}
												
												if(wrongFormat)
												{
													addFieldError("bean.ref_assess_inst_no","Only allow Numeric or Alphabet or Alphanumeric value.");
													found = true;
												}
											}
										/* Adding Ends : Soumita */
											
											
									
									/* 'Payment Clearence Ref. No' Field Validation Ends */
									
									/* 'Reference Date' Field Validation Starts */
									chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_date_s(),"Reference Date","MD",null,null); 
									if (chkFldErrMsg != null) 
									{ 
										addFieldError("bean.ref_assess_inst_date_s",chkFldErrMsg);
										found = true;
									}
									/* 'Reference Date' Field Validation Ends */
					}
					if(pageName.equals("editRefund"))
					{
								/* 'Payment Clearence Ref. No' Field Validation Starts */
								//chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_no(),"Payment Clearence Ref. No","M"); 
									if(bean.getRef_refund_inst_no()==null || bean.getRef_refund_inst_no().isEmpty()|| bean.getRef_refund_inst_no().equals(""))
									{
										addFieldError("bean.ref_refund_inst_no","Payment Clearence Ref. No is required");
										found = true;
									}
									else
										if(bean.getRef_refund_inst_no().length()< 7)
										{
											addFieldError("bean.ref_refund_inst_no","Minumum 7 or upto 20 Maximum characters entry allowed");
											found = true;
										}
									/* Added By Soumita on 01032017 for special character validation */ 
										else
											{
												String s = bean.getRef_refund_inst_no();
												try
												{	
														 Pattern p = Pattern.compile("[^A-Za-z0-9]");
														 Matcher m = p.matcher(s);
														 boolean b = m.find();
		
														 if (b)
															 wrongFormat = true;
												}
												catch(Exception e)
												{
													e.printStackTrace();
												}
												
												if(wrongFormat)
												{
													addFieldError("bean.ref_refund_inst_no","Only allow Numeric or Alphabet or Alphanumeric value.");
													found = true;
												}
											}
									/* Adding Ends : Soumita */
				}
					
					
		}
		if (found)
		{	
			try {
				if(pageName.equals("editRefund"))
				{
					@SuppressWarnings("rawtypes")
					ArrayList cpeList = ControllerUtil.multiEntryCollectAll("edi_grid_id",request);// M.E. ************************
					if(cpeList != null)ControllerUtil.setShowPageGridData(request,"edi_grid_id",cpeList,CounterPaymentEBean.class.getName());
				}
				else if(pageName.equals("edit"))
				{
					@SuppressWarnings("rawtypes")
					ArrayList cpeList = ControllerUtil.multiEntryCollectAll("edi_grid_id",request);// M.E. ************************
					if(cpeList != null)ControllerUtil.setShowPageGridData(request,"edi_grid_id",cpeList,CounterPaymentEBean.class.getName());
				}
				ControllerUtil.multiEntryRefreshData(request, null, null);// M.E.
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
	/* Adding Ends : Soumita */
	
	//Getter/setters

	public CounterPaymentEBean getBean() {
		return bean;
	}

	public void setBean(CounterPaymentEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getRefAssessDdCashChqFlgDesc() {
		return refAssessDdCashChqFlgDesc;
	}

	public void setRefAssessDdCashChqFlgDesc(
			ArrayList<CntCombo> refAssessDdCashChqFlgDesc) {
		this.refAssessDdCashChqFlgDesc = refAssessDdCashChqFlgDesc;
	}

	public ArrayList<CntCombo> getRefActualDdCashChqFlgDesc() {
		return refActualDdCashChqFlgDesc;
	}

	public void setRefActualDdCashChqFlgDesc(
			ArrayList<CntCombo> refActualDdCashChqFlgDesc) {
		this.refActualDdCashChqFlgDesc = refActualDdCashChqFlgDesc;
	}

	public ArrayList<CntCombo> getRefRefundDdCashChqFlgDesc() {
		return refRefundDdCashChqFlgDesc;
	}

	public void setRefRefundDdCashChqFlgDesc(
			ArrayList<CntCombo> refRefundDdCashChqFlgDesc) {
		this.refRefundDdCashChqFlgDesc = refRefundDdCashChqFlgDesc;
	}

	public ArrayList<CntCombo> getReferenceDdCashChqFlgDesc() {
		return referenceDdCashChqFlgDesc;
	}

	public void setReferenceDdCashChqFlgDesc(
			ArrayList<CntCombo> referenceDdCashChqFlgDesc) {
		this.referenceDdCashChqFlgDesc = referenceDdCashChqFlgDesc;
	}

	public ArrayList<CntCombo> getPaymentRealisationDesc() {
		return paymentRealisationDesc;
	}

	public void setPaymentRealisationDesc(ArrayList<CntCombo> paymentRealisationDesc) {
		this.paymentRealisationDesc = paymentRealisationDesc;
	}
	
	
}
