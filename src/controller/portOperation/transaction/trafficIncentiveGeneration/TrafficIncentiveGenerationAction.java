package controller.portOperation.transaction.trafficIncentiveGeneration;


import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;



import model.portOperation.transaction.trafficIncentiveGeneration.ITrafficIncentiveGenerationSBeanGeneric;
import model.portOperation.transaction.trafficIncentiveGeneration.TrafficIncentiveGenerationStEBean;
import model.util.ModelUtil;


import controller.chlp.transaction.incentiveGeneration.IncentiveGenerationAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class TrafficIncentiveGenerationAction extends CommonActionHandler
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ITrafficIncentiveGenerationSBeanGeneric  objLocalRemote = null;

	private TrafficIncentiveGenerationStEBean bean;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Traffic Incentive Generation.Add";
	private ArrayList<CntCombo> monthDesc;
	private ArrayList<CntCombo> yearDesc;
	
	
	
	public TrafficIncentiveGenerationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ITrafficIncentiveGenerationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("TrafficIncentiveGenerationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ITrafficIncentiveGenerationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		monthDesc = new ArrayList<CntCombo>();
		monthDesc.add(new CntCombo("01", "January"));
		monthDesc.add(new CntCombo("02", "February"));
		monthDesc.add(new CntCombo("03", "March"));
		monthDesc.add(new CntCombo("04", "April"));
		monthDesc.add(new CntCombo("05", "May"));
		monthDesc.add(new CntCombo("06", "June"));
		monthDesc.add(new CntCombo("07", "July"));
		monthDesc.add(new CntCombo("08", "August"));
		monthDesc.add(new CntCombo("09", "September"));
		monthDesc.add(new CntCombo("10", "October"));
		monthDesc.add(new CntCombo("11", "November"));
		monthDesc.add(new CntCombo("12", "December"));
		
		yearDesc = new ArrayList<CntCombo>();
		int year = Calendar.getInstance().get(Calendar.YEAR);
		// current year
		yearDesc.add(new CntCombo(Integer.toString(year), Integer.toString(year)));
		// previous years
		for(int i=10;i>0;i--)
		{
			int yearValue=year-i;
			yearDesc.add(new CntCombo(Integer.toString(yearValue), Integer.toString(yearValue)));
		}
		// future years
		for(int i=1;i<=10;i++)
		{
			int yearValue=year+i;
			yearDesc.add(new CntCombo(Integer.toString(yearValue), Integer.toString(yearValue)));
		}
		
		
		return null;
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
		/****Added by Ananya on 25.11.2015 as per Solman ticket number is 8000001418****/
		String vTask = (String) request.getParameter("task");
		
		/* ************** Add Page ************** */
        if (vTask != null && vTask.length() > 0 && vTask.equals("generateIncentive")) 
        {
	      return validateAddEdit(request, response, actn, "add");
        }		
		return null;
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
		
		/****Added by Ananya on 25.11.2015 as per Solman ticket number is 8000001418****/
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((TrafficIncentiveGenerationAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'From Date' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getFromDate(),"From Date","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.fromDate",chkFldErrMsg);
				found = true;
			}
			/* 'From Date' Field validation Ends */	
			
			/* 'To Date' Greater than 'From Date' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getToDate(),"To Date","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.toDate",chkFldErrMsg);
				found = true;
			}else{
				Date frmDate=ModelUtil.stringToDateYYYY(bean.getFromDate());
				Date toDate=ModelUtil.stringToDateYYYY(bean.getToDate());
				chkFldErrMsg = ValidateUtil.chkFld(toDate,"To Date","D$G",frmDate,"From Date");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.toDate",chkFldErrMsg+"  From Date");
					found = true;
				}								
			}
			/* 'To Date' Greater than 'From Date' Field validation Ends */				
			
		}
		if (found)
		{	
			
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
		/****Added by Ananya on 25.11.2015 as per Solman ticket number is 8000001418 ends****/
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		05-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		request.setAttribute("INCENTIVE_GENERATED", "false");
		request.setAttribute("GENERATE_INCENTIVE", "false");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return "add"; 
	}	
	
	/*********************************************************************
	*
	* Method Name:			generateIncentive
	* Date of Creation:		05-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String generateIncentive(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		if (actn != null) 
		{
			bean = ((TrafficIncentiveGenerationAction) actn).getBean();
			
			/*****Commented by Ananya on 25.11.2015 as per instruction by Ratul da with subject:"Incentive generation problem-Reg"****/
			/*
			String month=bean.getMonth();
			String year=bean.getYear();
			
			String monthYear=month+year;
			*/
			/**Commented by Ananya on 25.11.2015 as per instruction by Ratul da with subject:"Incentive generation problem-Reg"****/
			//Object[] dates=(Object[]) objLocalRemote.generateIncentive(bean.getFromDate(),bean.getToDate());
			
			Object ret=(Object) objLocalRemote.processIncentive(bean.getFromDate(),bean.getToDate());
			
			if (ret != null) 
			{
				ArrayList incentiveList = new ArrayList();
				incentiveList = (ArrayList) ret;
				
				if (incentiveList != null)
					ControllerUtil.setShowPageGridData(request,"INCENTIVE_GRID", incentiveList,	TrafficIncentiveGenerationStEBean.class.getName());
				
				ControllerUtil.multiEntryArrangeAll("INCENTIVE_GRID", request,incentiveList, actn);
				
				//Ananya Comments Start
				
/*				if (dates[0] != null) {
					bean.setFromDate(dates[0].toString());
				}
				if (dates[1] != null) {
					bean.setToDate(dates[1].toString());
				}*/
				
				//Ananya Comments End
			}
			
		}
		
//		try {
//		    Thread.sleep(25000);
//		} catch(InterruptedException ex) {
//		    Thread.currentThread().interrupt();
//		}
		
		request.setAttribute("INCENTIVE_GENERATED", "true");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return "add"; 
	}	
	
	/*********************************************************************
	*
	* Method Name:			reject
	* Date of Creation:		05-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String reject(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ArrayList ret=new ArrayList();
		ControllerUtil.setShowPageGridData(request,"INCENTIVE_GRID",ret,TrafficIncentiveGenerationStEBean.class.getName());
		ControllerUtil.multiEntryArrangeAll("INCENTIVE_GRID", request, ret,actn);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return "add"; 
	}	
	
	/*********************************************************************
	*
	* Method Name:			confirm
	* Date of Creation:		05-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String confirm(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		if (actn != null) 
		{
			bean = ((TrafficIncentiveGenerationAction) actn).getBean();
		
			ArrayList incentiveList = ControllerUtil.multiEntryCollectAll("INCENTIVE_GRID", request);
			Object ret = objLocalRemote.confirm(new Object[]{incentiveList,bean.getFromDate(),bean.getToDate()});
			
			if (((String[]) ret)[0].equals("success")) 
			{
				ArrayList newList = new ArrayList();
				ControllerUtil.setShowPageGridData(request, "INCENTIVE_GRID",newList,TrafficIncentiveGenerationStEBean.class.getName());
				ControllerUtil.multiEntryArrangeAll("INCENTIVE_GRID", request,newList, actn);

				ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
			}
			else 
			{
				ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			}
		}
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return "add"; 
	}	
	
	public String returnPercentage(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		
            //just want to see a progress bar so do static for now...
			
			System.out.println("Return");
			
			String html="";
//			html+="<table width=\"50\"><tr><td>";
//			html+="<div style=\"display:block;\" id=\"ajaxloader3\"></div>";
//			html+="<tr><td>";
			html+="<br><p align=\"center\"><font color=\"blue\" size=\"2\">Processed<br>"+model.util.ModelUtil.getSystemParamValue("traffic.processing")+"%</font>";
//			html+="</td></tr>";
//			html+="</td></tr></table>";
			
			
			request.setAttribute("AjaxData",html);
			return "ajaxReturn"; 
		
		
		
		
	}
	
	
	public ArrayList<CntCombo> getMonthDesc() {
		return monthDesc;
	}

	public void setMonthDesc(ArrayList<CntCombo> monthDesc) {
		this.monthDesc = monthDesc;
	}

	public ArrayList<CntCombo> getYearDesc() {
		return yearDesc;
	}

	public void setYearDesc(ArrayList<CntCombo> yearDesc) {
		this.yearDesc = yearDesc;
	}

	public TrafficIncentiveGenerationStEBean getBean() {
		return bean;
	}

	public void setBean(TrafficIncentiveGenerationStEBean bean) {
		this.bean = bean;
	}

}
