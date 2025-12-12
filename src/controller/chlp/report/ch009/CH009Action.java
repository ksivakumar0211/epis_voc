/*********************************************************************
*
* File  Name:				CH009Action.java 
* Date of Creation:		    12-DEC-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "Attendance Form" Page's request 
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

package controller.chlp.report.ch009;

import java.io.InputStream;
import java.io.StringWriter;
import java.sql.Connection;
import java.sql.Statement;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;

import org.apache.commons.io.IOUtils;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CH009Action extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> shiftDesc;
	
	private static final String REPORT_PAGE_NAME = "Transaction.Reports.Non Allocated Workers List";
	
	public CH009Action()  // Default Constructor
	{
		super();		
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		12-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		shiftDesc = new ArrayList<CntCombo>();	
		shiftDesc.add(new CntCombo("1", "I-SHIFT"));
		shiftDesc.add(new CntCombo("2", "II-SHIFT"));
		shiftDesc.add(new CntCombo("3", "III-SHIFT"));
		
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
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}

	
	public ArrayList<CntCombo> getShiftDesc() {
		return shiftDesc;
	}

	public void setShiftDesc(ArrayList<CntCombo> shiftDesc) {
		this.shiftDesc = shiftDesc;
	}

	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		17-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}
	
	public String download(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		try {
			
		
			String f = readFile(this.getClass().getResourceAsStream("dashboard.html"));
			
			
			String sql =
			"select EMPLOYEE_ROLL,EMPLOYEE_NAME,SHORT_DESG from(\n"+
			"select (select roll_no from chlp_m_employee where EMPLOYEE_ROLL=a.employee_roll) EMPLOYEE_ROLL,(select EMPLOYEE_NAME from chlp_m_employee where EMPLOYEE_ROLL=a.employee_roll) EMPLOYEE_NAME,c.designation_name DESIGNATION_ID, c.SHORT_DESG SHORT_DESG from\n"+  
			"chlp_t_next_day_priority_dtls n,chlp_t_emp_attendance_dtls a,\n"+    
			"chlp_m_designation c\n"+  
			"where\n"+  
			"n.employee_roll = a.employee_roll\n"+  
			"and trunc(n.roll_call_date) = trunc(a.attendance_date)\n"+  
			"and to_date(a.attendance_date,'dd/mm/rrrr') = TO_DATE('"+request.getParameter("date")+"','DD-MM-RRRR')\n"+ 
			"and n.shift_id ='"+request.getParameter("shift")+"'\n"+
			"and n.designation_id = c.designation_id\n"+   
			"and a.employee_roll not in (select r.employee_roll from\n"+  
			"chlp_td_brthwse_gng_altmnt_rol r,chlp_th_brth_wise_gng_altmnt g\n"+  
			"where\n"+  
			"g.berth_gang_allot_id = r.berth_gang_allot_id\n"+  
			"and to_date(g.date_of_allotment,'dd/mm/rrrr') = TO_DATE('"+request.getParameter("date")+"','DD-MM-RRRR')\n"+
			"and g.SHIFT_ID='"+request.getParameter("shift")+"'\n"+
			")\n"+  
			"order by\n"+ 
			"decode(c.SHORT_DESG,'WM',4,'OBS',1,'SM',5,'MAI',3,'TC',2,'MAZ',6) ,n.priority_srl\n"+
			")";
			
			
			Connection conn = ModelUtil.getDSConnection();
			Statement stmt = conn.createStatement();
			
			StringBuffer[] datas = new StringBuffer[6];
			
			String[] desigList = "OBS,TC,MAI,WM,SM,MAZ".split(",");
			
			System.out.println("CH009 SQL: \n\n"+sql);
			
			java.sql.ResultSet rs = stmt.executeQuery(sql);
			while(rs.next()){
				for(int i=0;i<desigList.length;i++){
					if(rs.getString(3).equals(desigList[i])){
						if(datas[i]==null)datas[i] = new StringBuffer();
						datas[i].append("['"+rs.getString(1)+"','"+rs.getString(2).replaceAll("'", "&#39;")+"'],");
					}
				}
			}
			
			rs.close();	stmt.close();
			
			String str = "var shft = '"+ shiftDesc.get(Integer.parseInt(request.getParameter("shift"))-1).getValue() +"';var shftDate = '"+request.getParameter("date").substring(0,5).replaceAll("-","/") +"';";
			for(int i=0;i<datas.length;i++){
				if(datas[i]!=null)str += "var data" + (i+1) + " = [" + datas[i].substring(0, datas[i].length()-1) + "];";
				else str += "var data" + (i+1) + " = [];";
			}
			f = f.replaceAll("@", str);
			conn.close();
			request.setAttribute("FILE_NAME", "attendance_dashboard_"+request.getParameter("date")+"_shift_"+request.getParameter("shift")+".html");
			request.setAttribute("FILE_BYTES", f.getBytes());
			
		} catch (Exception e) {
			e.printStackTrace();				
		}
		
		return "download_file";
	}
	
	static String readFile(InputStream inputStream)	throws java.io.IOException {
		StringWriter writer = new StringWriter();
		IOUtils.copy(inputStream, writer);
		return writer.toString();
	}
	
	
	
}