/*********************************************************************
*
* File Name:				CHLPDailyAttendanceAction.java
* Date of Creation:		    01-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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
package controller.chlp.transaction.dailyattendance;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.transaction.dailyattendance.CHLPDailyAttendanceEBean;
import model.chlp.transaction.dailyattendance.CHLPDailyAttendanceSTEBean;
import model.chlp.transaction.dailyattendance.CHLPFileReaderUtil;
import model.chlp.transaction.dailyattendance.ICHLPDailyAttendanceSBeanGeneric;

import model.util.SessionInfo;

import controller.agent.master.vesselProfile.VesselProfileAction;
import controller.chlp.master.datum.CHLPCommodityWiseDatumAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CHLPDailyAttendanceAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8839496175871212943L;
	
	ICHLPDailyAttendanceSBeanGeneric objLocalRemote = null;
	
	private String emp_roll;
	private String procChoice;
	private String dateTime;
	
	private ArrayList<CntCombo> procChoiceDesc;
	
	private File uploadFile;



	/**
	 * 
	 */
	public CHLPDailyAttendanceAction() {
		// TODO Auto-generated constructor stub
		super();
		objLocalRemote = getSBean();
		populateDropDown();
	}


	public String populateDropDown() 
	{	
		procChoiceDesc = new ArrayList<CntCombo>();
		procChoiceDesc.add(new CntCombo("S", "Swipe Card Entry")); 
		procChoiceDesc.add(new CntCombo("M", "Manual Entry"));
		return null;
	}
		
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.transaction.dailyattendance.ICHLPDailyAttendanceSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICHLPDailyAttendanceSBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPDailyAttendanceSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHLPDailyAttendanceSBeanGeneric)obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, "CHD-Call Point Operation.Transaction.Daily Attendance.Process");
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		File file = null;
		
		System.out.println("Here....222");
		if (actn != null) {
			System.out.println("Here....");
			file = ((CHLPDailyAttendanceAction)actn).getUploadFile();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		DateFormat dateformatter = new SimpleDateFormat("dd-MM-yyyy");		
		DateFormat timeformatter = new SimpleDateFormat("dd-MM-yyyy HH:mm");


		System.out.println(emp_roll.split("\n")[0]);
		
		if(procChoice.equals("M")){
			ArrayList<CHLPDailyAttendanceSTEBean> objList = new ArrayList<CHLPDailyAttendanceSTEBean>();
			
			String[] emps = emp_roll.replaceAll("[\r]", "") .split("\n");
			
			for(String emp:emps){
				CHLPDailyAttendanceSTEBean dbean = new CHLPDailyAttendanceSTEBean();
				dbean.setEmp_roll_no(emp);
				dbean.setDate_of_attendance( dateformatter.parse(dateTime.split(" ")[0]));
				dbean.setTime_of_attendance( timeformatter.parse(dateTime));
				objList.add(dbean);
			}
			Object ret = objLocalRemote.addST(objList,sesInfo.getUserInfo().getSelectedZoneID(),sesInfo.getUserInfo().getUser_id());
			if (((String[]) ret)[0].equals("success")) {
				ControllerUtil.setPageSuccessMessage(request,
						"Daily Attendance Data generated Successfully for Date :" + ((Object[]) ret)[1]);
				procChoice = "S";
				emp_roll = "";
				dateTime = "";
			} 
			else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);
			}
			return "add";
		}

		CHLPFileReaderUtil frutil = new CHLPFileReaderUtil();
		CHLPDailyAttendanceSTEBean stEBean = null;

		ArrayList<CHLPDailyAttendanceSTEBean> objList = new ArrayList<CHLPDailyAttendanceSTEBean>();

		DateFormat intimeformatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss a");
		DateFormat attndateformatter = new SimpleDateFormat("dd/MM/yyyy");
		
		ArrayList recList = null;

		try {
			Object ret = null;
			

			String[] obArry = {
						sesInfo.getUserInfo().getSelectedZoneID(),
						sesInfo.getUserInfo().getUser_id()
						  };
			
			
			String inputFileLocation = System.getProperty("CMS_DATA_FILE_DIRECTORY");
			System.out.println("inputFileLocation = " + inputFileLocation);

			String badFileLocation = System.getProperty("CMS_BAD_FILE_DIRECTORY");
			System.out.println("badFileLocation = " + badFileLocation);

			File directory = null;File[] files = null;int len = 1;
			
			if(file==null && inputFileLocation!=null){
				directory = new File(inputFileLocation);
				files = directory.listFiles();
				len = files.length;
			}
				
			for (int index = 0; index < len; index++) {

			    if(files!=null){
			    	System.out.println("FILE Name  :"+files[index].toString());
			    	System.out.println("FILE Last Modified : " + attndateformatter.format(files[index].lastModified()));
			    }
				
			    if(    file!=null || (   attndateformatter.format(new Date()).equals(attndateformatter.format(files[index].lastModified()))  )  ){
				
				
			    if(file!=null)recList = frutil.readFile(file.getAbsolutePath(), badFileLocation);
			    else recList = frutil.readFile(files[index].toString(), badFileLocation);
				
				int count = 0;
				int ct = 0;

				for (int i = 0; i < recList.size() / 4; i++) {
					stEBean = new CHLPDailyAttendanceSTEBean();
					stEBean.setRdr_no(recList.get(count++).toString());
					String intime = recList.get(count++).toString();

					stEBean.setTime_of_attendance(intimeformatter.parse(intime));
					String attnDate = recList.get(count++).toString();

					stEBean.setDate_of_attendance(attndateformatter
							.parse(attnDate));
					stEBean.setEmp_roll_no(recList.get(count++).toString());
//					stEBean.setCms_mode(recList.get(count++).toString());
					stEBean.setCms_mode("");
					objList.add(stEBean);
				    System.out.println("  ||"+recList.get(ct++)+"   ||   "+recList.get(ct++)+" ||  "+recList.get(ct++)+"   ||   "+recList.get(ct++));
				}
				
				}
			}

			if(objList.isEmpty()== false){
				ret = objLocalRemote.addST(objList,obArry[0],obArry[1]);
			}else{
				ControllerUtil.setPageSuccessMessage(request,
						"No File found to process Daily Attendance For Today :" + attndateformatter.format(new Date()));
			}
			

			if (((String[]) ret)[0].equals("success")) {
				ControllerUtil.setPageSuccessMessage(request,
						"Daily Attendance Data generated Successfully for Date :" + ((Object[]) ret)[1]);
			} 
			else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);
			}

		} catch (Exception e) {
			// TODO: handle exception
		  e.printStackTrace();
		  ControllerUtil.setPageErrorMessage(request, "Error:"
					+ e.getMessage());  
		}

		ControllerUtil.setPageName(request,
				"CHD-Call Point Operation.Transaction.Daily Attendance.Process");

		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		06-JUN-2012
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
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry[0]);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,CHLPDailyAttendanceEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "CHD-Call Point Operation.Transaction.Daily Attendance Details.Show");
		return "show"; // Forward name				
	}
	
	/* (non-Javadoc)
	 * @see controller.util.CommonActionHandler#execute(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/* (non-Javadoc)
	 * @see controller.util.CommonActionHandler#formValidate(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse, java.lang.Object)
	 */
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			boolean found = false;
			if (atn != null)
			{
				CHLPDailyAttendanceAction action = (CHLPDailyAttendanceAction)atn;
				if(action.getProcChoice().equals("M")){
					if(action.getDateTime()==null || action.getDateTime().length()==0){addFieldError("dateTime","Shift start is required.");found=true;}
					if(action.getEmp_roll()==null || action.getEmp_roll().length()==0){addFieldError("emp_roll","Emp Roll is required.");found=true;}
				}
			}
			if (found)
			{
				return (Object) new Object[] { "add", getFieldErrors() };
			}
		}
		return null;
	}


	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		16-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String attendanceDate = request.getParameter("attendance_date_s_rs");
		String empNumber = request.getParameter("roll_no_rs");
		String shift = request.getParameter("shift_name_rs");
		String reportingTime = request.getParameter("reporting_time_s_rs");
		String isHoliday= request.getParameter("isHolidayDesc_rs");
		String designationName= request.getParameter("designation_name_rs");
				
		if(attendanceDate == null)
		{
			attendanceDate="";
		}		
		if(empNumber == null)
		{
			empNumber="";
		}		
		if(shift == null)
		{
			shift="";
		}
		if(reportingTime == null)
		{
			reportingTime="";
		}		
		if(isHoliday == null)
		{
			isHoliday="";
		}
		if(isHoliday == null)
		{
			designationName="";
		}
		
		String[] obArry = {
				attendanceDate,
				empNumber,
				shift,
				reportingTime,
				isHoliday,
				designationName
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPDailyAttendanceEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "CHD-Call Point Operation.Transaction.Daily Attendance Details.Show");
		
		return "show"; // Forward name

	}

	public String getEmp_roll() {
		return emp_roll;
	}

	public void setEmp_roll(String emp_roll) {
		this.emp_roll = emp_roll;
	}



	public String getProcChoice() {
		return procChoice;
	}


	public void setProcChoice(String procChoice) {
		this.procChoice = procChoice;
	}


	public String getDateTime() {
		return dateTime;
	}


	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}
	public ArrayList<CntCombo> getProcChoiceDesc() {
		return procChoiceDesc;
	}


	public void setProcChoiceDesc(ArrayList<CntCombo> procChoiceDesc) {
		this.procChoiceDesc = procChoiceDesc;
	}


	public File getUploadFile() {
		return uploadFile;
	}


	public void setUploadFile(File uploadFile) {
		this.uploadFile = uploadFile;
	}
	
}
