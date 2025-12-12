package controller.vessel.transaction.currencyExchangeRate;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.application.empleavedetails.CHLPEmpLeaveDetailsEBean;
import model.util.SessionInfo;
import model.vessel.transaction.currencyExchangeRate.CurrencyExchangeRateEBean;
import model.vessel.transaction.currencyExchangeRate.ICurrencyExchangeRateSBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class CurrencyExchangeRateAction extends CommonActionHandler  {


	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	ICurrencyExchangeRateSBeanGeneric objLocalRemote = null;
	private CurrencyExchangeRateEBean bean;
//	private ArrayList<CntCombo> activeFlagDesc; 
	
//	public ArrayList<CntCombo> getActiveFlagDesc() {
//		return activeFlagDesc;
//	}
//
//
//	public void setActiveFlagDesc(ArrayList<CntCombo> activeFlagDesc) {
//		this.activeFlagDesc = activeFlagDesc;
//	}

	public CurrencyExchangeRateEBean getBean() {
		return bean;
	}
	public void setBean(CurrencyExchangeRateEBean bean) {
		this.bean = bean;
	}

	public CurrencyExchangeRateAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	 * 
	 * Method Name: 				populateDropDown 
	 * Date of Creation: 			03-MAY-2012 
	 * Author Name:				    Data Core India Pvt. Ltd. 
	 * Inputs Params:				N/A 
	 * Outputs: 					java.lang.String
	 * Purpose: 					Populates the drop down list
	 * 
	 ********************************************************************/
	
	public String populateDropDown() {
//		activeFlagDesc = new ArrayList<CntCombo>();
//		activeFlagDesc.add(new CntCombo("N", "Yes"));
//		activeFlagDesc.add(new CntCombo("Y", "No"));

		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICurrencyExchangeRateSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CurrencyExchangeRateSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICurrencyExchangeRateSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//				
//		String[] obArry = {
//					sesInfo.getUserInfo().getUser_id()
//					  };
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
////
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,CurrencyExchangeRateEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Vessel.Transaction.Currency Exchange Rate.Show");
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the filtered data.
	*
	********************************************************************/
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String exchangerate= request.getParameter("exchange_rate_rs");
		String exchangedate= request.getParameter("exchange_date_s_rs");
	
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				exchangerate,
				exchangedate,
				sesInfo.getUserInfo().getUser_id(),
				
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CurrencyExchangeRateEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Vessel.Transaction.Currency Exchange Rate.Show");
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the vessel Sail Out edit page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
				
		ControllerUtil.setPageName(request, "Vessel.Transaction.Currency Exchange Rate.Add");
		request.getSession().setAttribute("PAGE","add");
		showForCurrencyExchangeRate(request, response);
		return "currencyExchangeRate";
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the vessel Sail Out edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		request.getSession().setAttribute("PAGE","edit");
		return currencyExchangeRate(request,response,actn);
	}
	/*********************************************************************
	*
	* Method Name:			currencyExchangeRate
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String currencyExchangeRate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		String pagename =(String)request.getSession().getAttribute("PAGE");
		String strPK = (String) request.getParameter("pk");
		
		CurrencyExchangeRateEBean ret = (CurrencyExchangeRateEBean) objLocalRemote.getByPK(strPK);
	
		
		
		if (actn != null)
		{
			((CurrencyExchangeRateAction) actn).setBean(ret);			
		}
		
		if(pagename==null || pagename.equals("add"))
		{
			showForCurrencyExchangeRate(request, response);
			ControllerUtil.setPageName(request, "Vessel.Transaction.Currency Exchange Rate.Add");	
		}
		else if(pagename==null || pagename.equals("edit"))
		{
			ControllerUtil.setPageName(request, "Vessel.Transaction.Currency Exchange Rate.Edit");
		}

		return "currencyExchangeRate";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			currencyExchangeRateSave
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String currencyExchangeRateSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String pagename =(String)request.getSession().getAttribute("PAGE");
		if (actn != null) {
			bean = ((CurrencyExchangeRateAction) actn).getBean();
			
		}
        
		if(pagename ==null || pagename.equals("add"))
		{
		    ControllerUtil.setAuditInfo(request, bean);
		}
		else if(pagename.equals("edit"))
		{
			CurrencyExchangeRateEBean oldBean = (CurrencyExchangeRateEBean) objLocalRemote.getByPK(bean.getExchange_sl_no());
			ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		}
			
		Object ret = objLocalRemote.edit(bean);
		
		if(pagename ==null || pagename.equals("add"))
		{
				if (((String[])ret)[0].equals("success"))
				{	
					ControllerUtil.setPageSuccessMessage(request,
							"Currency Exchange Rate Added Successfully");
				} else {
					ControllerUtil.setPageErrorMessage(request, "Error:"
							+ ((Object[]) ret)[1]);			
				}
				
				((CurrencyExchangeRateAction) actn).setBean(null);
				
				ControllerUtil.setPageName(request, "Vessel.Transaction.Currency Exchange Rate.Add");
				
				showForCurrencyExchangeRate(request, response);
				
				return "currencyExchangeRate"; // Forward name
		}
		else if(pagename.equals("edit"))
		{
			
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Currency Exchange Rate Modified Successfully");
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);			
			}
			
			ControllerUtil.setPageName(request, "Vessel.Transaction.Currency Exchange Rate.Edit");
			request.getSession().setAttribute("PAGE","add");
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			showForCurrencyExchangeRate
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForCurrencyExchangeRate(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() 
						};
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForCurrencyExchangeRate(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,CurrencyExchangeRateEBean.class.getName());
		
		return "currencyExchangeRate"; // Forward name
	}
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		20-APR-2012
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
		
		String pagename =(String)request.getSession().getAttribute("PAGE");
		
		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("currencyExchangeRateSave")) 
		{
			return validateCurrencyExchangeRate(request, response, actn, pagename);
		}
		
		
		return null;
	}

	
	
	/*********************************************************************
	*
	* Method Name:			validateCurrencyExchangeRate
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the vesselSailOut Page of VesselSailOut.  
	*
	********************************************************************/
	
	private Object validateCurrencyExchangeRate(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean notInRange=false;
		boolean nan =false;
		boolean wrongFormat =false;
		
		if (actn != null)
		{
			bean = ((CurrencyExchangeRateAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
					
			if (bean.getExchange_date_s() == null || bean.getExchange_date_s().equals("") || bean.getExchange_date_s().length() <= 0) 
			{
				addFieldError("bean.exchange_date_s","Exchange Date is required");
				found = true;
			}
			
			if (bean.getExchange_rate() == null || bean.getExchange_rate().equals("") || bean.getExchange_rate().length() <= 0) 
			{
				addFieldError("bean.exchange_rate","Exchange Rate is required");
				found = true;
			}
			
			if(bean.getExchange_date_s().isEmpty()== false || bean.getExchange_date_s().length()>0)
			{
				
				Date currentDate =new Date();
				Date beanDate=bean.getExchange_date();
				
				DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy");
				String currentdate = datetime.format(currentDate);
				String beandate = datetime.format(beanDate);
				
				try {
					currentDate=(Date) datetime.parse(currentdate);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					beanDate =(Date) datetime.parse(beandate);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				if (beanDate.after(
						currentDate)) {
	    			addFieldError(
							"bean.exchange_date_s",
							"Exchange Date should be equal or lesser than Current Date");
					found = true;
				}
			}
			
			
			
			if( bean.getExchange_rate().isEmpty() == false || bean.getExchange_rate().length() > 0)
			{
				
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getExchange_rate());
					BigDecimal av2 = new BigDecimal("1000000000");
					if (av1.doubleValue() <= 0 || av1.doubleValue() >= av2.doubleValue()) {

						notInRange = true;
					}
					//Check Format
					int size = bean.getExchange_rate().length();
				    int indexOfDecimalPt = bean.getExchange_rate().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 3< size - 1) || bean.getExchange_rate().startsWith("0"))
				    {
			    		wrongFormat = true;
				    }
					
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					ControllerUtil.setActiveTag(request, "1");
					addFieldError("bean.exchange_rate","Exchange Date should be numeric.");
					found = true;
				}
				if(notInRange || wrongFormat)
				{
					ControllerUtil.setActiveTag(request, "1");
					addFieldError("bean.exchange_rate","Exchange Date must be between 1 to 999999999.999");
					found = true;			
				}
			}// End of If Block.
			
		}
		if(pageName ==null || pageName.equals("add"))	
		{
				Boolean result =  objLocalRemote.checkForDuplicateDate(bean); 
				if(result == true)
				{
					try {
						addFieldError("bean.exchange_date_s","Duplicate Exchange Date");
						found = true;
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
		}
		if (found)
		{	
			try {
				showForCurrencyExchangeRate(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName ==null || pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, "Vessel.Transaction.Currency Exchange Rate.Add");	
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, "Vessel.Transaction.Currency Exchange Rate.Edit");	
			}
			return (Object) new Object[] { "currencyExchangeRate", getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	
	

}
