package controller.containerOperations.transaction.assessment;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.master.electricityCharges.ElectricityChargesEBean;
import model.containerOperations.master.handlingCharges.HandlingChargesEBean;
import model.containerOperations.master.hazardousCharges.HazardousChargesEBean;
import model.containerOperations.master.rentalCharges.RentalChargesEBean;
import model.containerOperations.master.wharfageCharges.WharfageChargesEBean;
import model.containerOperations.transaction.advancedContainers.AdvancedContainersEBean;
import model.containerOperations.transaction.assessment.AssessmentDetailEBean;
import model.containerOperations.transaction.assessment.AssessmentHeaderEBean;
import model.containerOperations.transaction.assessment.IAssessmentSBeanGeneric;
import model.containerOperations.util.Container;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.transaction.currencyExchangeRate.CurrencyExchangeRateEBean;
import model.view.PortAssessmentPaymentModeViewEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class AssessmentAction extends CommonActionHandler{
	
	
	private static final long serialVersionUID = 1L;

	IAssessmentSBeanGeneric objLocalRemote = null;
	private AssessmentHeaderEBean bean;
	private AssessmentDetailEBean dtlBean;
	private static boolean flag = false;
	private static float ass_amt=0;
	private  static int sl_no=0;
	private static float totalServiceTax;
	private static float totalTds;
	private static float grandAmount;
	private static float serviceTax;
	private static float tds;
	
	String service_consumed_date_handling,service_consumed_date_wharfage,service_consumed_date_electricty,rental_hazardous,handling_hazardous; 
	public AssessmentAction() {
		super();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		14-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IAssessmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AssessmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAssessmentSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		14-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, "Container Operations.Transaction.Endorsement.Show");
		return "show";

	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		29-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry = strPKs.split(",");
		AssessmentHeaderEBean ret = (AssessmentHeaderEBean) objLocalRemote.getByPK(pkValArry);
		
		ArrayList retList = (ArrayList) objLocalRemote.getAssessmentDetailByAssessmentNumber(pkValArry[0]);
		
		if (actn != null)
		{
			ControllerUtil.setShowPageGridData(request,"detailGridEdit",retList,AssessmentDetailEBean.class.getName());
			
			((AssessmentAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "Container Operations.Transaction.Endorsement.View");
		return "edit";
	
	}
	
	public AssessmentHeaderEBean getBean() {
		return bean;
	}

	public void setBean(AssessmentHeaderEBean bean) {
		this.bean = bean;
	}

	public AssessmentDetailEBean getDtlBean() {
		return dtlBean;
	}

	public void setDtlBean(AssessmentDetailEBean dtlBean) {
		this.dtlBean = dtlBean;
	}

	/*********************************************************************
	 * 
	 * Method Name: 			add 
	 * Date of Creation: 		24-AUGUST-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:  		    javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String
	 * Purpose: 				To display the add page.
	 * 
	 ********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		this.sl_no=0;
		this.ass_amt=0;
		flag = false;
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, "Container Operations.Transaction.Endorsement.Add");
		return "add";
	}
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		14-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		if (actn != null) {
			bean = ((AssessmentAction) actn).getBean();
			
			
		}
		@SuppressWarnings("rawtypes")
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll("detailGrid",request);
		if(detailGridRecords!=null&&detailGridRecords.size()>0)
		{	
		bean.setAssessmentDetailEBeans(detailGridRecords);
		ControllerUtil.setAuditInfo(request, bean);
		Object ret=objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Assessment Added Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			
		}
		ass_amt=0;
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, "Container Operations.Transaction.Endorsement.Show");
		return show(request,response,actn);
		}else
		{
			ControllerUtil.setPageErrorMessage(request,"At least one service required");
			ControllerUtil.setPageName(request, "Container Operations.Transaction.Endorsement.Add");
			return add(request,response,actn);
		}	
	}
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		14-May-2012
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
	* Date of Creation:		20-APR-2012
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
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForServiceAdd")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		14-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		14-May-2012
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
		String chkFldErrMsg=null;
		if (actn != null)
		{
			bean = ((AssessmentAction) actn).getBean();
			dtlBean = ((AssessmentAction) actn).getDtlBean();
		}

		if (bean != null) {
			
			
			
			if (dtlBean.getE_service_id() != null && dtlBean.getE_service_id().length() >0 ) {
				
				chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getHours(),"Hours","MPI#4");
				if (chkFldErrMsg != null) {
				addFieldError("dtlBean.hours",chkFldErrMsg);
				found = true;
				}
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent_name(),"Agent","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.agent_name",chkFldErrMsg);
			found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVcn(),"VCN","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.vcn",chkFldErrMsg);
			found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getContainer_no(),"Container","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.container_no",chkFldErrMsg);
			found = true;
			}
			// Added By Ayan : Start
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPayment_mode(),"Payment Mode","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.payment_mode_desc",chkFldErrMsg);
			found = true;
			}
			// Added By Ayan : End			
			try{
			Date dt1=ModelUtil.stringToDateYYYY(getService_consumed_date_handling());
			Date dt2=ModelUtil.stringToDateYYYY(dtlBean.getIn_date_time_s());
			if(dt1!=null && dt2!=null )
			{
			int n=dt1.compareTo(dt2);
			
			Date dt11=ModelUtil.stringToDateYYYY(getService_consumed_date_handling());
			
			Date dt22=null;
			
			dt22=ModelUtil.stringToDateYYYY(dtlBean.getOut_date_time_s());
			if(dt22==null)
				dt22=new Date();
			
			int n1=dt11.compareTo(dt22);
			if(n>=0&&n1<=0)
			{
				
				
			}else{
				
				addFieldError("service_consumed_date_handling","Handling Date should be between Actual Date In  and Actual Date Out  ");
				found = true;	
			}}
			
			}catch(Exception e){e.printStackTrace();}
			
			try{
				Date dt1=ModelUtil.stringToDateYYYY(getService_consumed_date_wharfage());
				Date dt2=ModelUtil.stringToDateYYYY(dtlBean.getIn_date_time_s());
				if(dt1!=null && dt2!=null )
				{
				int n=dt1.compareTo(dt2);
				
				Date dt11=ModelUtil.stringToDateYYYY(getService_consumed_date_wharfage());
				Date dt22=ModelUtil.stringToDateYYYY(dtlBean.getOut_date_time_s());
				int n1=dt11.compareTo(dt22);
				if(n>=0&&n1<=0)
				{
					
					
				}else{
					
					addFieldError("service_consumed_date_wharfage","Wharfage Date should be between Actual Date In  and Actual Date Out  ");
					found = true;	
				}
				}
				}catch(Exception e){e.printStackTrace();}
			
			try{
				Date dt1=ModelUtil.stringToDateYYYY(getService_consumed_date_electricty());
				Date dt2=ModelUtil.stringToDateYYYY(dtlBean.getIn_date_time_s());
				if(dt1!=null && dt2!=null )
				{
				int n=dt1.compareTo(dt2);
				
				Date dt11=ModelUtil.stringToDateYYYY(getService_consumed_date_electricty());
				Date dt22=ModelUtil.stringToDateYYYY(dtlBean.getOut_date_time_s());
				int n1=dt11.compareTo(dt22);
				if(n>=0&&n1<=0)
				{
					
				}else{
					
					addFieldError("service_consumed_date_electricty","Electricty Date should be between Actual Date In  and Actual Date Out  ");
					found = true;	
				}
				}
				}catch(Exception e){e.printStackTrace();}
			
		}
		if (found)
		{	
			try {
				
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "Container Operations.Transaction.Endorsement.Add");
			} catch (Exception e) {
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
	 * Method Name: 			lookupAgent
	 * Date of Creation:        23-AUGUST-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Agent.
	 * 
	 ********************************************************************/

	public String lookupAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("unused")
		String paramLists = (String) request.getParameter("paramLists");
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getAgent();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AdvancedContainersEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	/*********************************************************************
	 * 
	 * Method Name: 			lookupVCN
	 * Date of Creation:        23-AUGUST-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for VCN.
	 * 
	 ********************************************************************/

	public String lookupVCN(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getVCN((String) request.getParameter("paramLists"));
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AdvancedContainersEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	
	/*********************************************************************
	 * 
	 * Method Name: 			onChangeAgent
	 * Date of Creation:        23-AUGUST-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for VCN.
	 * 
	 ********************************************************************/

	public String lookupContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		String paramLists = (String) request.getParameter("paramLists");
		String args[]=paramLists.split(",");

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getContainer(args[0],args[1]);
		
		
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AdvancedContainersEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	public String onChangeAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntryClean(request);
		if (actn != null)
		{
			
			AssessmentHeaderEBean tmpEBean=new AssessmentHeaderEBean();
			String agent_cd=request.getParameter("agent_cd");
			String agentName=request.getParameter("agent_name");
			tmpEBean.setAgent_cd(agent_cd);
			tmpEBean.setAgent_name(agentName);
			
			((AssessmentAction) actn).setBean(tmpEBean);
		}
		ControllerUtil.setPageName(request, "Container Operations.Transaction.Endorsement.Add");
		return "add";
	}
	/*********************************************************************
	 * 
	 * Method Name: 			lookupRental
	 * Date of Creation:        23-AUGUST-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for VCN.
	 * 
	 ********************************************************************/

	public String lookupRental(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		String paramLists = (String) request.getParameter("paramLists");
		String args[]=paramLists.split(",");

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getRental(args[0]);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						RentalChargesEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	/*********************************************************************
	 * 
	 * Method Name: 			lookupHandling
	 * Date of Creation:        23-AUGUST-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for VCN.
	 * 
	 ********************************************************************/

	public String lookupHandling(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		String vcnAndContainerNo = (String) request.getParameter("paramLists");

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupHandling(vcnAndContainerNo);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						HandlingChargesEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	/*********************************************************************
	 * 
	 * Method Name: 			lookupElectricty
	 * Date of Creation:        23-AUGUST-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for VCN.
	 * 
	 ********************************************************************/

	public String lookupElectricty(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		String paramLists = (String) request.getParameter("paramLists");
		String args[]=paramLists.split(",");

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupElectricty(args[0]);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						ElectricityChargesEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	/*********************************************************************
	 * 
	 * Method Name: 			lookupWharfage
	 * Date of Creation:        23-AUGUST-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for VCN.
	 * 
	 ********************************************************************/

	public String lookupWharfage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		String vcnAndContainerNo = (String) request.getParameter("paramLists");

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupWharfage(vcnAndContainerNo);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						WharfageChargesEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	/*********************************************************************
	 * 
	 * Method Name: 			lookupEndorsement
	 * Date of Creation:        4-AUGUST-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for VCN.
	 * 
	 ********************************************************************/

	public String lookupEndorsement(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		String paramLists = (String) request.getParameter("paramLists");
		String args[]=paramLists.split(",");

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getEndorsement(args);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AssessmentHeaderEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	
	public String onOkClickForServiceAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String serviceTaxAndTds=objLocalRemote.getServiceTax();
		String serviceTaxAndTdsArr[]=serviceTaxAndTds.split("#");
		serviceTax=Float.parseFloat(serviceTaxAndTdsArr[0]);
		tds=Float.parseFloat(serviceTaxAndTdsArr[1]);
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "Container Operations.Transaction.Endorsment.Add");
		
		dtlBean = ((AssessmentAction) actn).getDtlBean();
		bean = ((AssessmentAction) actn).getBean();
		String pk=bean.getCont_log_srlno()+","+bean.getLog_sheet_no()+","+bean.getContainer_no();
		AdvancedContainersEBean advance=(AdvancedContainersEBean) objLocalRemote.getAdvancedContainers(pk);
		
		if(dtlBean.getOut_date_time_s().equals(""))
				{
					advance.setOut_date_time(new Date());
					dtlBean.setOut_date_time_s(ModelUtil.dateTimeYYYYToString(new Date()));
				}
		
		
		String  rentKey=Container.getRental(advance);
		float rent=0;
		String rentId=null;
		String rentCurrency=null;
		
		if(rentKey!=null)
		{
			String ara[]=	rentKey.split("#");
			rentId=	ara[0];
			rent=Float.parseFloat(ara[1]);	
			rentCurrency=ara[2];
		}
		
		//if(dtlBean.getR_service_id()!=null&& dtlBean.getR_service_id().length()>0)
		if(rentKey!=null&&!flag)
		{
						
			String otherDtlGrid[]={"detailGrid"};
			String otherDtlEbean[]={AssessmentDetailEBean.class.getName()};
			ControllerUtil.multiEntryRefreshData(request, otherDtlGrid, otherDtlEbean);
			
			AssessmentDetailEBean rental=new AssessmentDetailEBean();
			rental.setContainer_length_in_foot(dtlBean.getContainer_length_in_foot());
			rental.setCurrency(rentCurrency);
			rental.setGl_value("CONTAINER,INSIDE,RENTAL");
			
			if(rentId.contains("O")){
				rental.setGl_value("CONTAINER,OUTSIDE,RENTAL");
			}
			
			if(rentCurrency.equals("USD")){
				CurrencyExchangeRateEBean currencyExchangeRateEBean = (CurrencyExchangeRateEBean)objLocalRemote.getExchangeRate("date_s");
				float rateCurrency = Float.parseFloat(currencyExchangeRateEBean.getExchange_rate());
				System.out.println("---------------------USD Rate - " + rateCurrency);
				rent = (float) (rateCurrency*rent);
				rental.setCurrency("INR");
		   }
			
			rental.setService_charge(String.valueOf(rent));
			ass_amt=ass_amt+rent;
			rental.setTransaction_type_id(rentId);
			rental.setHours(null);
			rental.setSrl_no(String.valueOf(++sl_no));
			//===================================For Hazrious============================================
			
			if(getRental_hazardous().equalsIgnoreCase("Yes"))
			{
				rental.setRental_hazardous_amt(dtlBean.getRental_hazardous_amt());
				
				
				ControllerUtil.multiEntryRefreshData(request, otherDtlGrid, otherDtlEbean);
					
				@SuppressWarnings("unchecked")
				ArrayList<HazardousChargesEBean> hazardous=(ArrayList<HazardousChargesEBean>)objLocalRemote.getHazardousCharges();
				float rateOfRentalHazardous=Float.parseFloat(hazardous.get(0).getCharge_for_rent());
				float rental_hazardous_charge=(rent*rateOfRentalHazardous)/100;
				rent = rent + rental_hazardous_charge;
				rental.setService_charge(String.valueOf(rent));
				
				ass_amt=ass_amt+rental_hazardous_charge;
	
			}
			ControllerUtil.multiEntryAddEdit(actn,rental,"detailGrid",request,AssessmentDetailEBean.class.getName(),null,null,null);
			flag=true;
			Thread.sleep(50);	

		}
		if(dtlBean.getE_service_id()!=null&& dtlBean.getE_service_id().length()>0)
		{
			String otherDtlGrid[]={"detailGrid"};
			String otherDtlEbean[]={AssessmentDetailEBean.class.getName()};
			ControllerUtil.multiEntryRefreshData(request, otherDtlGrid, otherDtlEbean);
			
			AssessmentDetailEBean electricty=new AssessmentDetailEBean();
			electricty.setGl_value("CONTAINER,ELECTRICITY");
			electricty.setContainer_length_in_foot(dtlBean.getContainer_length_in_foot());
			electricty.setCurrency(dtlBean.getE_currency());
			electricty.setService_consumed_date_s(getService_consumed_date_electricty());
			electricty.setTransaction_type_id(dtlBean.getE_service_id());
			int hrs=Integer.parseInt(dtlBean.getHours());
			int n=0;
			if(hrs%4!=0)
			{
				n=(hrs/4)+1;
			}
			else 
				n=hrs/4;
			electricty.setHours(dtlBean.getHours());
			float charge=Float.parseFloat(dtlBean.getE_service_charges());
			
			electricty.setService_charge(String.valueOf(charge*n));
			ass_amt=ass_amt+(charge*n);
			electricty.setSrl_no(String.valueOf(++sl_no));
			ControllerUtil.multiEntryAddEdit(actn,electricty,"detailGrid",request,AssessmentDetailEBean.class.getName(),null,null,null);
			Thread.sleep(50);	
		}
		
		if(dtlBean.getH_service_id()!=null&&dtlBean.getH_service_id().length()>0)
		{
			String otherDtlGrid[]={"detailGrid"};
			String otherDtlEbean[]={AssessmentDetailEBean.class.getName()};
			ControllerUtil.multiEntryRefreshData(request, otherDtlGrid, otherDtlEbean);
			
			AssessmentDetailEBean handling=new AssessmentDetailEBean();
			handling.setGl_value("CONTAINER,HANDLING");
			handling.setService_consumed_date_s(getService_consumed_date_handling());
			handling.setContainer_length_in_foot(dtlBean.getContainer_length_in_foot());
			handling.setCurrency(dtlBean.getH_currency());
			handling.setService_charge(dtlBean.getH_service_charges());
			float handlingCharge = Float.parseFloat(dtlBean.getH_service_charges());
			float transhipmentCharge = 0.0f;
			if((dtlBean.getTranshipment_charge()!= null&&dtlBean.getTranshipment_charge().length()>0) || (!advance.getTo_origin().equals(advance.getOrigin())) ){
				if(advance.getTo_origin().equals(advance.getOrigin())){
					float transhipmentPercentage = Float.parseFloat(dtlBean.getTranshipment_charge());
					transhipmentCharge = (handlingCharge * transhipmentPercentage)/100;
					handlingCharge = handlingCharge + transhipmentCharge;
				}else{ //hetero transaction
					String vcnAndContainerNo = advance.getVcn() + "," + advance.getContainer_no();
					String toServiceId = dtlBean.getH_service_id();
					toServiceId = toServiceId.substring(0,5) + advance.getTo_origin() + toServiceId.substring(6,toServiceId.length());
					@SuppressWarnings("rawtypes")
					ArrayList ret = (ArrayList) objLocalRemote.lookupHandlingForToOrigin(vcnAndContainerNo);
					float toCharge = handlingCharge;
					if(ret != null){
						for(int i = 0; i < ret.size(); i++){
							HandlingChargesEBean hBean = (HandlingChargesEBean)ret.get(0);
							if(hBean.getHandling_id().equals(toServiceId)){
								toCharge = Float.parseFloat(hBean.getRate());
							}
						}
					}
					float transhipmentPercentage = Float.parseFloat(dtlBean.getTranshipment_charge());
					handlingCharge = (handlingCharge + toCharge)/2;
					transhipmentCharge = (handlingCharge * transhipmentPercentage)/100;
					handlingCharge = handlingCharge + transhipmentCharge;
				}
			}
			ass_amt=ass_amt+handlingCharge;
			handling.setTransaction_type_id(dtlBean.getH_service_id());
			handling.setHours(null);
			handling.setSrl_no(String.valueOf(++sl_no));
			
			
			if(dtlBean.getTranshipment_charge()!=null&&dtlBean.getTranshipment_charge().length()>0)
				handling.setTranshipment_charge(dtlBean.getTranshipment_charge());
			
			if(getHandling_hazardous().equalsIgnoreCase("Yes"))
			{
				handling.setRental_hazardous_amt(dtlBean.getHandling_hazardous_amt());
				ControllerUtil.multiEntryRefreshData(request, otherDtlGrid, otherDtlEbean);
				
				@SuppressWarnings("unchecked")
				ArrayList<HazardousChargesEBean> hazardous=(ArrayList<HazardousChargesEBean>)objLocalRemote.getHazardousCharges();
				float rateOfRentalHazardous=Float.parseFloat(hazardous.get(0).getCharge_for_handling());
				float rental_hazardous_charge=(Float.parseFloat(dtlBean.getH_service_charges())*rateOfRentalHazardous)/100;
				float hCharge = Float.valueOf(handling.getService_charge());
				hCharge = hCharge + rental_hazardous_charge;
				handling.setService_charge(String.valueOf(hCharge));
				ass_amt=ass_amt+rental_hazardous_charge;
			}
			float hCharge = Float.valueOf(handling.getService_charge());
			handling.setService_charge("" + (hCharge + transhipmentCharge));
			
			ControllerUtil.multiEntryAddEdit(actn,handling,"detailGrid",request,AssessmentDetailEBean.class.getName(),null,null,null);
			Thread.sleep(50);	

		}
		if(dtlBean.getW_service_id()!=null&& dtlBean.getW_service_id().length()>0)
		{
			String otherDtlGrid[]={"detailGrid"};
			String otherDtlEbean[]={AssessmentDetailEBean.class.getName()};
			ControllerUtil.multiEntryRefreshData(request, otherDtlGrid, otherDtlEbean);
			
			AssessmentDetailEBean wharfage=new AssessmentDetailEBean();
			wharfage.setGl_value("CONTAINER,IMPORT,WHARFAGE");
			
			wharfage.setService_consumed_date_s(getService_consumed_date_wharfage());
			wharfage.setContainer_length_in_foot(dtlBean.getContainer_length_in_foot());
			wharfage.setCurrency(dtlBean.getW_currency());
			wharfage.setService_charge(dtlBean.getW_service_charges());
			ass_amt=ass_amt+Float.parseFloat(dtlBean.getW_service_charges());
			wharfage.setTransaction_type_id(dtlBean.getW_service_id());
			wharfage.setHours(null);
			wharfage.setSrl_no(String.valueOf(++sl_no));
			ControllerUtil.multiEntryAddEdit(actn,wharfage,"detailGrid",request,AssessmentDetailEBean.class.getName(),null,null,null);
			Thread.sleep(50);	
		}
			
		
		if (actn != null) {
			AssessmentHeaderEBean beanTmp=((AssessmentAction) actn).getBean();
			beanTmp.setTotal_assessment_amount(String.valueOf(ass_amt));
			totalServiceTax=((ass_amt*serviceTax)/100);
			totalTds=(((ass_amt + totalServiceTax)*tds)/100);
			grandAmount=ass_amt+totalServiceTax+totalTds;
			
			beanTmp.setGrand_amt(String.valueOf(grandAmount));
			beanTmp.setService_tax_amt(String.valueOf(totalServiceTax));
			beanTmp.setLess_tds_amt(String.valueOf(totalTds));
		((AssessmentAction) actn).setBean(beanTmp);
		
		AssessmentDetailEBean dtlBeanTmp=((AssessmentAction) actn).getDtlBean();
		dtlBeanTmp.setR_service_id(null);
		dtlBeanTmp.setW_service_id(null);
		dtlBeanTmp.setH_service_id(null);
		dtlBeanTmp.setE_service_id(null);
		dtlBeanTmp.setHours(null);
		setService_consumed_date_electricty(null);
		setService_consumed_date_handling(null);
		setService_consumed_date_wharfage(null);
		
		((AssessmentAction) actn).setDtlBean(dtlBeanTmp);
		}
	return ControllerUtil.multiEntryGetForward(request);//M.E.

	}
	
	public String onGridDelete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String strPKs = (String) request.getParameter("pk");
		boolean isRental=false;
		ArrayList<AssessmentDetailEBean> detailGridRecords = ControllerUtil.multiEntryCollectAll("detailGrid",request);
		for(AssessmentDetailEBean adeBean:detailGridRecords)
		{
			if(adeBean.getTransaction_type_id().startsWith("RC")&& strPKs.equals(adeBean.getSrl_no()))
			{	
				isRental=true;
				break;
				
			}
			
		}
		
		if(!isRental)
		{
		
		ControllerUtil.multiEntryDelete(actn, AssessmentDetailEBean.class, "detailGrid", "bean", request);//M.E.
		
		for(AssessmentDetailEBean assEBean:detailGridRecords)
		{
					if(assEBean.getSrl_no().equals(strPKs))
					{
						float amt=Float.parseFloat(assEBean.getService_charge());
						ass_amt=ass_amt-amt;
						totalServiceTax=((ass_amt*serviceTax)/100);
						totalTds=((ass_amt*tds)/100);
						grandAmount=ass_amt+totalServiceTax+totalTds;
						System.out.println("*******************************************************");
						System.out.println("Service Tax:"+serviceTax+"      TDS:"+tds);
						System.out.println("*******************************************************");
					}
			
		}
		if (actn != null) {
			AssessmentHeaderEBean beanTmp=((AssessmentAction) actn).getBean();
			beanTmp.setTotal_assessment_amount(String.valueOf(ass_amt));
			beanTmp.setGrand_amt(String.valueOf(grandAmount));
			beanTmp.setService_tax_amt(String.valueOf(totalServiceTax));
			beanTmp.setLess_tds_amt(String.valueOf(totalTds));		
					
			((AssessmentAction) actn).setBean(beanTmp);
		}
		
		String otherGrid[]={"detailGrid"};
		String otherEbean[]={AssessmentDetailEBean.class.getName()};
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		ArrayList al = new ArrayList();
		al.add("Service Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		ControllerUtil.setPageName(request, "Container Operations.Transaction.Assessment.Add");
		return ControllerUtil.multiEntryGetForward(request);
	}
		else
		{
			String otherGrid[]={"detailGrid"};
			String otherEbean[]={AssessmentDetailEBean.class.getName()};
			ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
			
			ArrayList al = new ArrayList();
			al.add("Rental Charges cannot be deleted");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
			
			ControllerUtil.setPageName(request, "Container Operations.Transaction.Assessment.Add");
			return ControllerUtil.multiEntryGetForward(request);	
		
	}
}
		

	public static int getSl_no() {
		return sl_no;
	}

	public static void setSl_no(int sl_no) {
		AssessmentAction.sl_no = sl_no;
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/


	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String assessment_no= ControllerUtil.getFieldValueFrmFilteredSearch("assessment_no",request);
		String container_no =ControllerUtil.getFieldValueFrmFilteredSearch("container_no",request);
		String vcn=ControllerUtil.getFieldValueFrmFilteredSearch("vcn",request);
		String agent_name= ControllerUtil.getFieldValueFrmFilteredSearch("agent_name",request);
		String vessel_number= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_number",request);
		String vessel_name= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_name",request);

		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				assessment_no,
				container_no,
				vcn,
				agent_name,
				vessel_number,
				vessel_name,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,AssessmentHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Container Operations.Transaction.Endorsement.Show");
		return "show"; // Forward name

	}

	 /*********************************************************************
	*
	* Method Name:			lookupLocation
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	@SuppressWarnings("rawtypes")
	public String lookupLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		ArrayList ret = (ArrayList) objLocalRemote.getLocation();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AdvancedContainersEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup";
	}

	
	// Added by Ayan
	/*********************************************************************
	*
	* Method Name:			lookUpPaymentMode
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpPaymentMode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPaymentMode(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortAssessmentPaymentModeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String getService_consumed_date_handling() {
		return service_consumed_date_handling;
	}

	public void setService_consumed_date_handling(
			String service_consumed_date_handling) {
		this.service_consumed_date_handling = service_consumed_date_handling;
	}

	public String getService_consumed_date_wharfage() {
		return service_consumed_date_wharfage;
	}

	public void setService_consumed_date_wharfage(
			String service_consumed_date_wharfage) {
		this.service_consumed_date_wharfage = service_consumed_date_wharfage;
	}

	public String getService_consumed_date_electricty() {
		return service_consumed_date_electricty;
	}

	public void setService_consumed_date_electricty(
			String service_consumed_date_electricty) {
		this.service_consumed_date_electricty = service_consumed_date_electricty;
	}

	public String getRental_hazardous() {
		return rental_hazardous;
	}

	public void setRental_hazardous(String rental_hazardous) {
		this.rental_hazardous = rental_hazardous;
	}

	public String getHandling_hazardous() {
		return handling_hazardous;
	}

	public void setHandling_hazardous(String handling_hazardous) {
		this.handling_hazardous = handling_hazardous;
	}
	

}

