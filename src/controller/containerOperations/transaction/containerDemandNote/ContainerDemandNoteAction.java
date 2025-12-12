package controller.containerOperations.transaction.containerDemandNote;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.xwork.time.DateUtils;

import model.containerOperations.transaction.containerDemandNote.ContainerDemandNoteDtlEBean;
import model.containerOperations.transaction.containerDemandNote.ContainerDemandNoteHdrDummyEBean;
import model.containerOperations.transaction.containerDemandNote.ContainerDemandNoteHdrEBean;
import model.containerOperations.transaction.containerDemandNote.IContainerDemandNoteSBeanGeneric;
import model.containerOperations.transaction.containerDemandNote.PortInContStatusEBean;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class ContainerDemandNoteAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME="Container Operation.Transaction.Demand Note.Add";
	private static final String PROCESS_PAGE_NAME="Container Operation.Transaction.Demand Note.Process";
	private static final String SHOW_PAGE_NAME="Container Operation.Transaction.Demand Note.Show";
	private static final String DETAIL_PAGE_NAME="Container Operation.Transaction.Demand Note.Detail";
	private static final String View_PAGE_NAME="Container Operation.Transaction.Demand Note.View";
	
	IContainerDemandNoteSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> processForDesc;
	private ArrayList<CntCombo> monthDesc;
	private ArrayList<CntCombo> yearDesc;
	private ArrayList<CntCombo> availabilityOfAgentDesc;
	
	private ContainerDemandNoteHdrDummyEBean bean;
	private ContainerDemandNoteHdrEBean hdrBean;
	private ContainerDemandNoteDtlEBean dtlBean;
	
	public ContainerDemandNoteAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		30-NOV-2012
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
	* Method Name:			populateDropDown
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		processForDesc = new ArrayList<CntCombo>();
		processForDesc.add(new CntCombo("01", "First Fortnight"));
		processForDesc.add(new CntCombo("16", "Second Fortnight"));
		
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
		yearDesc.add(new CntCombo("2012", "2012"));
		yearDesc.add(new CntCombo("2013", "2013"));
		yearDesc.add(new CntCombo("2014", "2014"));
		yearDesc.add(new CntCombo("2015", "2015"));
		
		availabilityOfAgentDesc = new ArrayList<CntCombo>();
		availabilityOfAgentDesc.add(new CntCombo("N", "No"));
		availabilityOfAgentDesc.add(new CntCombo("Y", "Yes"));
		
		return null;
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
	
	private IContainerDemandNoteSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ContainerDemandNoteSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IContainerDemandNoteSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		
		
		
		bean=new ContainerDemandNoteHdrDummyEBean();
		bean.setBill_date(new Date());
		bean.setAvailability_of_agent("N");
		
		//String latestProcessId= (String) objLocalRemote.getLatestProcessedFirtNight(null);
		String[] ret = (String[]) objLocalRemote.getLatestProcessedFirtNight(null);
		String latestProcessId = ret[0];
		String latestProcessId_SysDate = ret[1];
		
		if(!latestProcessId.equals(""))
		{
			int year=Integer.parseInt(latestProcessId.substring(0,4));
			int month=Integer.parseInt(latestProcessId.substring(4,6));
			int fortNight=Integer.parseInt(latestProcessId.substring(6));
			
			if(fortNight==1)
			{
				bean.setYear(Integer.toString(year));
				
				if(month < 9)
					bean.setMonth("0"+Integer.toString(month));
				else
					bean.setMonth(Integer.toString(month));
				
				bean.setProcess_for("16"); //code reopened--
				//bean.setProcess_for("01"); // Changed By Nivedita (1rst to 15th = fortNight 1 = First Fort Night)
			}
			if(fortNight==2)
			{
				if(month==12)
				{
					year++;
					bean.setProcess_for("01");
					bean.setMonth("01");
					bean.setYear(Integer.toString(year));
				}
				else
				{
					if(month < 9)
						bean.setMonth("0"+Integer.toString(month+1));
					else
						bean.setMonth(Integer.toString(month+1));
					
					bean.setProcess_for("01"); //Code reopened
					//bean.setProcess_for("16");//Changed By Nivedita (16th to 30th/31rst = fortNight 2 = 2nd Fort Night)
					bean.setYear(Integer.toString(year));
				}
				
				
			}
			
		}
		
		//******************* The following code is added For processId with System Date
		if(!latestProcessId_SysDate.equals("")){
			int year=Integer.parseInt(latestProcessId_SysDate.substring(0,4));
			int month=Integer.parseInt(latestProcessId_SysDate.substring(4,6));
			int fortNight=Integer.parseInt(latestProcessId_SysDate.substring(6));
			
			if(fortNight==1)
			{
				bean.setYear(Integer.toString(year));
				
				if(month < 9)
					bean.setMonth("0"+Integer.toString(month));
				else
					bean.setMonth(Integer.toString(month));
				
				//bean.setProcess_for("16"); //code reopened--
				bean.setProcess_for("01"); // Changed By Nivedita (1rst to 15th = fortNight 1 = First Fort Night)
			}
			if(fortNight==2)
			{
				if(month==12)
				{
					year++;
					bean.setProcess_for("01");
					bean.setMonth("01");
					bean.setYear(Integer.toString(year));
				}
				else
				{
					if(month < 9)
						bean.setMonth("0"+Integer.toString(month+1));
					else
						bean.setMonth(Integer.toString(month+1));
					
					//bean.setProcess_for("01"); //Code reopened
					bean.setProcess_for("16");//Changed By Nivedita (16th to 30th/31rst = fortNight 2 = 2nd Fort Night)
					bean.setYear(Integer.toString(year));
				}
				
				
			}
		}
		
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		30-NOV-2012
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
			bean = ((ContainerDemandNoteAction) actn).getBean();
			
		}
		String billDt=bean.getBill_date_s();
		
		String month=bean.getMonth();
		String year=bean.getYear();
		String processFor=bean.getProcess_for();
		
		String startDt=(bean.getProcess_for()+"/"+bean.getMonth()+"/"+bean.getYear());
		
		String fortNight="1";
	
		if(bean.getProcess_for().equals("16"))
		{
			fortNight="2";
		}
		String param=bean.getYear()+bean.getMonth()+fortNight;
		
		Object[] ob={startDt,param};
		
		if(bean.getAvailability_of_agent().equalsIgnoreCase("N"))
		{
			@SuppressWarnings("rawtypes")
			Object[] ret = (Object[]) objLocalRemote.add(ob);
			
			/*if (ret != null) 
			{
				ContainerDemandNoteHdrDummyEBean dummy=(ContainerDemandNoteHdrDummyEBean) ret[0];
				
				ControllerUtil.setShowPageGridData(request,"cont_grid",(ArrayList)ret[1],PortInContStatusEBean.class.getName());
				
				ControllerUtil.multiEntryArrangeAll("cont_grid", request, ret[1],actn);
			
				((ContainerDemandNoteAction) actn).setBean(dummy);
					
					dummy.setBill_date_s(billDt);
					dummy.setMonth(month);
					dummy.setYear(year);
					dummy.setProcess_for(processFor);
			}*/ //--commented Off By Nivedita  on 27March2014
		}
		ControllerUtil.setPageName(request, PROCESS_PAGE_NAME);
		return "process"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			process
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	public String process(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((ContainerDemandNoteAction) actn).getBean();
			
		}
		
		if(bean.getProcess_for().equals("16")) 
		{
			bean.setProcess_for("2");// Edited By nivedita . "2" replaced by "16" //Again "16" replaced by "2" on 26/3/14
		}
		else if(bean.getProcess_for().equals("01"))
		{
			bean.setProcess_for("1");
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userId=sesInfo.getUserInfo().getUser_id();
		
		String startDt=(bean.getYear()+bean.getMonth()+bean.getProcess_for());
		String billDt=bean.getBill_date_s();
		
		//code for third parameter in proc (starts)
		
		ArrayList dateList = getDates(bean.getMonth(),bean.getYear(),bean.getProcess_for() );
			
		
		//code for third parameter in proc (ends)
		
		//String params[]={startDt,billDt,userId}; //  commented to take the third parameter of proc nivedita 21Oct2013
		 String params[]={startDt,billDt,userId};
		@SuppressWarnings("rawtypes")
		//Object ret = (Object) objLocalRemote.process(params,dateList);
		Object ret = (Object) objLocalRemote.process(params);
		ArrayList arrayList=new ArrayList();
		if(ret instanceof ArrayList)
		{
			arrayList=(ArrayList) ret;
		
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,"header_grid",arrayList,ContainerDemandNoteHdrEBean.class.getName());
				
			}
			
			ControllerUtil.multiEntryArrangeAll("header_grid", request, arrayList,actn);
			ControllerUtil.setPageSuccessMessage(request,
					"Demand Note Generated Successfully");
		}
		else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		ControllerUtil.setPageName(request, PROCESS_PAGE_NAME);
		return "hdr"; // Forward name
	}
	
	
	ArrayList getDates(String month , String year , String process_for){
		ArrayList list = new ArrayList();
		String day = "";
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		if(bean.getProcess_for() == "1"){
			for (int i = 0 ; i<16 ; i++){
				if((String.valueOf(i+1)).length() == 1)
					day = "0" + (String.valueOf(i));
				String dateStr1 = day + "-" + month + "-"+ year ; 
				
				try{
					Date date1 = formatter.parse(dateStr1);
					System.out.println(""+date1);
					list.add(dateStr1);
				}catch(Exception e){
					
				}
			}
		}else{
			//for month with 31 days (Jan , March, MAY , jULY , aUG, Oct , Dec)
			System.out.println("month : "+ month + "year : " + year + "process_for : " + process_for);
			if(month.equals("01") || month.equals("03") || month.equals("05") || month.equals("07") || month.equals("08") || month.equals("10") || month.equals("12")){
			for (int i = 15 ; i<31 ; i++){
				day = String.valueOf(i+1);
				String dateStr1 = day + "-" + month + "-"+ year ; 
				
				try{
					Date date1 = formatter.parse(dateStr1);
					System.out.println(""+date1);
					list.add(dateStr1);
				}catch(Exception e){
					
				}
			}
			}else if(month.equals("02")){ // For Feb 
				int yearInt = Integer.parseInt(year);
				if((yearInt % 4 == 0) && (yearInt % 100 != 0) || (yearInt % 400 == 0)){ //logic for leap year
					for (int i = 15 ; i<28 ; i++){
						day = String.valueOf(i+1);
						String dateStr1 = day + "-" + month + "-"+ year ; 
						
						try{
							Date date1 = formatter.parse(dateStr1);
							System.out.println(""+date1);
							list.add(dateStr1);
						}catch(Exception e){
							
						}
					}
				}
			}else{
			
				for (int i = 15 ; i<30 ; i++){
					day = String.valueOf(i+1);
					String dateStr1 = day + "-" + month + "-"+ year ; 
					
					try{
						Date date1 = formatter.parse(dateStr1);
						System.out.println(""+date1);
						list.add(dateStr1);
					}catch(Exception e){
						
					}
				}
				
			}
			
			
		}
		System.out.println("getDates list size :"+ list.size());
		return list;
	}
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		Object[] ret = (Object[]) objLocalRemote.dtlShow(strPK);
		
		if (ret != null) {
			ContainerDemandNoteHdrEBean header=(ContainerDemandNoteHdrEBean) ret[0];
//			ContainerDemandNoteHdrDummyEBean dummyHdr=(ContainerDemandNoteHdrDummyEBean)
			ControllerUtil.setShowPageGridData(request,"dtl_grid",(ArrayList)ret[1],ContainerDemandNoteDtlEBean.class.getName());
			((ContainerDemandNoteAction) actn).setHdrBean(header);
		}
		ControllerUtil.multiEntryArrangeAll("dtl_grid", request, ret[1],actn);
		ControllerUtil.setPageName(request, DETAIL_PAGE_NAME);
		return "dtl";
	}
	
	/*********************************************************************
	*
	* Method Name:			editForShow
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String editForShow(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		Object[] ret = (Object[]) objLocalRemote.dtlShow(strPK);
		
		if (ret != null) {
			ContainerDemandNoteHdrEBean header=(ContainerDemandNoteHdrEBean) ret[0];
//			ContainerDemandNoteHdrDummyEBean dummyHdr=(ContainerDemandNoteHdrDummyEBean)
			ControllerUtil.setShowPageGridData(request,"dtl_grid",(ArrayList)ret[1],ContainerDemandNoteDtlEBean.class.getName());
			((ContainerDemandNoteAction) actn).setHdrBean(header);
			
			if(header.getConfirmation_flag()!=null)
			{
				if(header.getConfirmation_flag().equalsIgnoreCase("Y"))
				{
					ControllerUtil.enableViewMode(request);
				}
			}
			
		}
		ControllerUtil.multiEntryArrangeAll("dtl_grid", request, ret[1],actn);
		ControllerUtil.setPageName(request, DETAIL_PAGE_NAME);
		
		
		return "dtlForShow";
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		
		String vTask = (String) request.getParameter("task");
		boolean found = false;
		
		if(vTask.equals("rollback"))
		{
			Object content=request.getSession().getAttribute("_URL_SAVE");
			System.out.println("_URL_SAVE : "+content);
			if(content ==null )
			{
				// Do nothing
			}
			
			ControllerUtil.setPageName(request, "Container Operation.Transaction.Demand Note.RollBack");
			if (found)
			{	
				return (Object) new Object[] { "rollback", getFieldErrors() };
			} 
			else
			{
				return null;
			}
		}
		if(vTask.equals("addSave"))
		{
			Date sysDate=ModelUtil.stringToDateYYYY(ModelUtil.dateYYYYToString(new Date()));
			Date fortNightDate=ModelUtil.stringToDateYYYY(bean.getProcess_for()+"-"+bean.getMonth()+"-"+bean.getYear());
			
			if(fortNightDate.after(sysDate))
			{
				try {
					ControllerUtil.setPageErrorMessage(request, "You are not able to generate Demand Note for future Dates");
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				found = true;
			}
			else
			{
				Calendar calSys = Calendar.getInstance();
				calSys.setTime(sysDate);
				int sysDay = calSys.get(Calendar.DAY_OF_MONTH);
				int sysMonth = calSys.get(Calendar.MONTH);
				int sysYear = calSys.get(Calendar.YEAR);
				
				Calendar calFort = Calendar.getInstance();
				calFort.setTime(fortNightDate);
				int fortDay = calFort.get(Calendar.DATE);
				int fortMonth = calFort.get(Calendar.MONTH);
				int fortYear = calFort.get(Calendar.YEAR);
				
				if(fortDay==1)
				{
					if(sysYear==fortYear && sysMonth == fortMonth  && sysDay<15)
					{
						try {
							ControllerUtil.setPageErrorMessage(request, "You are not able to generate Demand Note for future Dates");
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						found = true;
					}
				}
				
				if(fortDay==16)
				{
					if(sysYear==fortYear && sysMonth<=fortMonth)
					{
						try {
							ControllerUtil.setPageErrorMessage(request, "You are not able to generate Demand Note for future Dates");
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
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
	* Method Name:			show
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerDemandNoteHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String demandNoteId =  ControllerUtil.getFieldValueFrmFilteredSearch("demand_note_id",request);
		String processId =  ControllerUtil.getFieldValueFrmFilteredSearch("process_id",request);
		String lineCd =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_line_code",request);
		String agentNm =  ControllerUtil.getFieldValueFrmFilteredSearch("agentNm",request);
		String totalCont =  ControllerUtil.getFieldValueFrmFilteredSearch("total_no_of_cont",request);
		String totalRent =  ControllerUtil.getFieldValueFrmFilteredSearch("total_rent_charge",request);		
		String grandTot =  ControllerUtil.getFieldValueFrmFilteredSearch("grand_total_amt",request);
		String confirm =  ControllerUtil.getFieldValueFrmFilteredSearch("confirmationFlagDesc",request);
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				demandNoteId,
				processId,
				lineCd,
				agentNm,
				totalCont,
				totalRent,
				grandTot,
				confirm,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
		
		//Pagination code starts (Nivedita)
		ArrayList<ContainerGateInEBean> ret = (ArrayList<ContainerGateInEBean>) objLocalRemote.filteredShow( ControllerUtil.getShowPageRangeParam(obArry,request) );
		ControllerUtil.setPagination(ret, request);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerDemandNoteHdrEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
		//Pagination code ends (Nivedita)
		
		//Code below commented by nivedita
		/*if (obArry[0].length()>2 || obArry[1].length()>2 || obArry[2].length()>2 || obArry[3].length()>2 || obArry[4].length()>2 || obArry[5].length()>2 || obArry[6].length()>2 || obArry[7].length()>2)
		{
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
	
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,ContainerDemandNoteHdrEBean.class.getName());
			}
			
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			
			return "show"; // Forward name
		}
		else {
			ControllerUtil.setPageErrorMessage(request, "Please Enter any one search criteria");	
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			return "show"; // Forward name
		}*/
		//Code above commented by nivedita
	}
	
	//for Detail
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForconfirmOrRollback
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForconfirmOrRollback(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			hdrBean = ((ContainerDemandNoteAction) actn).getHdrBean();
			
		}
		
		if(hdrBean.getConfirmation_flag()!=null)
		{
			if(hdrBean.getConfirmation_flag().equalsIgnoreCase("Y"))
			{
				ControllerUtil.enableViewMode(request);
			}
		}
		ControllerUtil.multiEntryGet(actn, ((ContainerDemandNoteAction)actn).getDtlBean(), "dtl_grid", "bean", "dtlBean", request);
		ControllerUtil.setActiveTag(request, "1");
		String[] gridIds={"dtl_grid"};
		String[] ebeanClassName={ContainerDemandNoteDtlEBean.class.getName()};
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ControllerUtil.setActiveTag(request, "1");
		String pageNm=request.getParameter("pageName");
		if(pageNm.equalsIgnoreCase("dtlForShow"))
		{
			return "dtlForShow";
		}
		else
		{
			return "dtl";
		}
		
//		return onGridClickForconfirmOrRollback(request,response,actn);
	}
	
	// for confirm or roll back
	
	/*********************************************************************
	*
	* Method Name:			confirm
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	public String confirm(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		if (actn != null) {
			hdrBean = ((ContainerDemandNoteAction) actn).getHdrBean();
			
		}
		String params[]={hdrBean.getProcess_id()};
		
		@SuppressWarnings("rawtypes")
		Object ret = (Object) objLocalRemote.confirm(params);
		
		if (ret.equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Deman Note Process Confirmed Successfully");
			} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);	
//			return "confirmOrRollback";
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			rollback
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/
	public String rollback(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception 
	{
		if (actn != null) {bean = ((ContainerDemandNoteAction) actn).getBean();}
		if(bean!=null)
		{
			request.getSession().setAttribute("_URL_SAVE", "SAVE");	
			Object content=request.getSession().getAttribute("_URL_SAVE");
			System.out.println("_URL_SAVE : "+content);
			if(content.equals("SAVE"))
			{
				 if(bean.getPeriod().isEmpty())
				 {
					 ControllerUtil.setPageErrorMessage(request,"The period is required");
				     return "rollback";
				 }
				 
				 if(bean.getPeriod().length()>0)
				 {
					 Object process_id =bean.getPeriod();
					 if(bean.getPeriod().length()==7)
					 {
						 Object ret = (Object) objLocalRemote.validate(process_id);
						 if(ret.equals("Failure"))
						 {
						    ControllerUtil.setPageErrorMessage(request,"Please enter a valid fortnight");
						    return "rollback";
						 }   
					 }
				     else 
						 {
						 	ControllerUtil.setPageErrorMessage(request,"Please enter a valid 7 digits fortnight");
						 	return "rollback";
						 }
						 
				     
				 }
							
			}
			request.getSession().setAttribute("_URL_SAVE", "URL");	
			String params[]={bean.getPeriod()};
			Object ret = (Object) objLocalRemote.rollback(params);
			if (ret.equals("success"))ControllerUtil.setPageSuccessMessage(request,"Demand Note Process Rollback Successfully");
			else ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
			//request.getSession().setAttribute("_URL_SAVE", "URL");
			ControllerUtil.setPageName(request, "Container Operation.Transaction.Demand Note.RollBack");
			return "rollback"; // Forward name
	}
	
	////////////////////////////////////////////////////////////////
	public ContainerDemandNoteHdrDummyEBean getBean() {
		return bean;
	}
	public void setBean(ContainerDemandNoteHdrDummyEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getProcessForDesc() {
		return processForDesc;
	}
	public void setProcessForDesc(ArrayList<CntCombo> processForDesc) {
		this.processForDesc = processForDesc;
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
	public ArrayList<CntCombo> getAvailabilityOfAgentDesc() {
		return availabilityOfAgentDesc;
	}
	public void setAvailabilityOfAgentDesc(
			ArrayList<CntCombo> availabilityOfAgentDesc) {
		this.availabilityOfAgentDesc = availabilityOfAgentDesc;
	}
	public ContainerDemandNoteHdrEBean getHdrBean() {
		return hdrBean;
	}
	public void setHdrBean(ContainerDemandNoteHdrEBean hdrBean) {
		this.hdrBean = hdrBean;
	}
	public ContainerDemandNoteDtlEBean getDtlBean() {
		return dtlBean;
	}
	public void setDtlBean(ContainerDemandNoteDtlEBean dtlBean) {
		this.dtlBean = dtlBean;
	}

}
