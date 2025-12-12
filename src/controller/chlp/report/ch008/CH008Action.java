/*********************************************************************
*
* File  Name:				CH008Action.java 
* Date of Creation:		    30-NOV-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "ABSENT FORM" Page's request 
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

package controller.chlp.report.ch008;

import java.io.InputStream;
import java.io.StringWriter;
import java.sql.Connection;
import java.sql.Statement;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;

import model.util.ModelUtil;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CH008Action extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> shiftDesc;
	
	private static final String REPORT_PAGE_NAME = "Transaction.Reports.ABSENT FORM";
	
	public CH008Action()  // Default Constructor
	{
		super();		
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		30-NOV-2012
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
	* Date of Creation:		30-NOV-2012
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
			"SELECT distinct emp.ROLL_NO, emp.employee_name, b.short_desg DESIGNATION_ID\n" +
			"FROM chlp_t_next_day_priority_dtls a, chlp_m_designation b, chlp_m_employee emp\n" + 
			"WHERE TRUNC(roll_call_date) = to_date('"+request.getParameter("date")+"','dd-mm-rrrr')\n" + 
			"AND a.shift_id = "+request.getParameter("shift")+"\n" + 
			"AND a.designation_id = b.designation_id\n" + 
			"and a.EMPLOYEE_ROLL = emp.EMPLOYEE_ROLL\n" + 
			"AND a.employee_roll NOT IN (\n" + 
			"SELECT employee_roll\n" + 
			"FROM chlp_t_emp_attendance_dtls\n" + 
			"WHERE TRUNC (attendance_date) = TRUNC (a.roll_call_date)\n" + 
			"AND shift_id = a.shift_id)\n" + 
			"order by DESIGNATION_ID,ROLL_NO";
			
			Connection conn = ModelUtil.getDSConnection();
			Statement stmt = conn.createStatement();
			
			StringBuffer[] datas = new StringBuffer[6];
			
			String[] desigList = "OBS,TC,MAI,WM,SM,MAZ".split(",");
			                     // OBS,TC,MAI,WM,SM,MAZ
			
			System.out.println("CH008 SQL: \n\n"+sql);
			
			java.sql.ResultSet rs = stmt.executeQuery(sql);
			while(rs.next()){
				for(int i=0;i<desigList.length;i++){
					if(rs.getString(3).equals(desigList[i])){
						if(datas[i]==null)datas[i] = new StringBuffer();
						datas[i].append("['"+rs.getString(1)+"','"+rs.getString(2).replaceAll("'","&#39;")+"'],");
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
			request.setAttribute("FILE_NAME", "absent_dashboard_"+request.getParameter("date")+"_shift_"+request.getParameter("shift")+".html");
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
