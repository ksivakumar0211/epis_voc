package controller.chlp.transaction.incentiveGeneration;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.transaction.incentive.IncentiveSTEBean;
import model.chlp.transaction.incentiveGeneration.IIncentiveGenerationSBeanGeneric;
import model.util.ModelUtil;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class IncentiveGenerationAction  extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	IIncentiveGenerationSBeanGeneric  objLocalRemote = null;

	private IncentiveSTEBean bean;
	
	private static final String  ADD_PAGE_NAME="CHLP.Transaction.Incentive Generation.Add";
	private ArrayList<CntCombo> monthDesc;
	private ArrayList<CntCombo> yearDesc;
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	public IncentiveGenerationAction() {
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
	
	private IIncentiveGenerationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("IncentiveGenerationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IIncentiveGenerationSBeanGeneric) obj;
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
		
		
//		yearDesc.add(new CntCombo("2012", "2012"));
//		yearDesc.add(new CntCombo("2013", "2013"));
//		yearDesc.add(new CntCombo("2014", "2014"));
//		yearDesc.add(new CntCombo("2015", "2015"));
		
		
		return null;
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
		ArrayList incentiveList = ControllerUtil.multiEntryCollectAll("INCENTIVE_GRID", request);
		if (incentiveList != null)
			ControllerUtil.setShowPageGridData(request,"INCENTIVE_GRID", incentiveList,	IncentiveSTEBean.class.getName());
		
		ControllerUtil.multiEntryArrangeAll("INCENTIVE_GRID", request,incentiveList, actn);
		request.setAttribute("GANG_INCENTIVE_GENERATED", "false");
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
			bean = ((IncentiveGenerationAction) actn).getBean();
			
//			String month=bean.getMonth();
//			String year=bean.getYear();
			
//			String monthYear=month+year;
			
			Object[] ret=(Object[]) objLocalRemote.generateIncentive(bean.getFromDate(), bean.getToDate());
			
			if (ret != null) 
			{
				ArrayList incentiveList = new ArrayList();
				incentiveList = (ArrayList) ret[0];
				
				if (incentiveList != null)
					ControllerUtil.setShowPageGridData(request,"INCENTIVE_GRID", incentiveList,	IncentiveSTEBean.class.getName());
				
				ControllerUtil.multiEntryArrangeAll("INCENTIVE_GRID", request,incentiveList, actn);
				if(ret[1] != null)
					bean.setFromDate1(ret[1].toString());
				if(ret[2] != null)
					bean.setToDate1(ret[2].toString());
			}
			
		}
		request.setAttribute("GANG_INCENTIVE_GENERATED", "true");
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
		ControllerUtil.setShowPageGridData(request,"INCENTIVE_GRID",ret,IncentiveSTEBean.class.getName());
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
			bean = ((IncentiveGenerationAction) actn).getBean();
		
			ArrayList incentiveList = ControllerUtil.multiEntryCollectAll("INCENTIVE_GRID", request);
			if(incentiveList.isEmpty()){
				ControllerUtil.setPageErrorMessage(request,"Please Generate Incentive First");	
			}
			else{
			Object ret = objLocalRemote.confirm(new Object[]{incentiveList,bean.getFromDate1(),bean.getToDate1()});
			
			if (((String[]) ret)[0].equals("success")) 
			{
				ArrayList newList = new ArrayList();
				ControllerUtil.setShowPageGridData(request, "INCENTIVE_GRID",newList,IncentiveSTEBean.class.getName());
				ControllerUtil.multiEntryArrangeAll("INCENTIVE_GRID", request,newList, actn);

				ControllerUtil.setPageSuccessMessage(request,"Gang Incentive Posted Successfully To SAP");
			}
			else 
			{
				ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			}
			}
		}
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return "add"; 
	}	
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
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
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((IncentiveGenerationAction) actn).getBean();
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
	}
	
	
	public IncentiveSTEBean getBean() {
		return bean;
	}
	public void setBean(IncentiveSTEBean bean) {
		this.bean = bean;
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
}
