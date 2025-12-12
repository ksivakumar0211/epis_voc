/*********************************************************************
*
* File  Name:				CH001Action.java 
* Date of Creation:		    30-NOV-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "ROLL CALL" Page's request 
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

package controller.chlp.report.ch001;

import java.io.InputStream;
import java.io.StringWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;

import model.util.ModelUtil;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CH001Action extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> shiftDesc;
	
	private static final String REPORT_PAGE_NAME = "Transaction.Reports.ROLL CALL";
	
	public CH001Action()  // Default Constructor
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
			
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cStmt =
			conn.prepareCall("{ call RPT_CH001_PROC(?, ?, ?) }");
			cStmt.registerOutParameter(1, oracle.jdbc.OracleTypes.CURSOR);
			cStmt.setTimestamp(2, new java.sql.Timestamp( sdf.parse(request.getParameter("date")).getTime() ));
			cStmt.setInt(3, Integer.parseInt(request.getParameter("shift")));
			cStmt.execute();
			
			StringBuffer[] datas = new StringBuffer[6];
			
			//String[] desigList = "On-Board Supervisor,Tally Clerk,Maistry,Winch Man,Signal Man,Mazdoor".split(",");
			String[] desigList = "OBS,TC,MAI,WM,SM,MAZ".split(",");
			
			
			java.sql.ResultSet rs = (java.sql.ResultSet)cStmt.getObject(1);
			while(rs.next()){
				for(int i=0;i<desigList.length;i++){
					if(rs.getString(6).equals(desigList[i])){
						if(datas[i]==null)datas[i] = new StringBuffer();
						datas[i].append("['"+rs.getString(1)+"','"+rs.getString(3)+"','"+rs.getString(4)+"'],");
					}
				}
			}
			
			rs.close(); cStmt.close();
			
			String str = "var shft = '"+ shiftDesc.get(Integer.parseInt(request.getParameter("shift"))-1).getValue() +"';var shftDate = '"+request.getParameter("date").substring(0,5).replaceAll("-","/") +"';";
			for(int i=0;i<datas.length;i++){
				if(datas[i]!=null)str += "var data" + (i+1) + " = [" + datas[i].substring(0, datas[i].length()-1) + "];";
				else str += "var data" + (i+1) + " = [];";
			}
			f = f.replaceAll("@", str);
			conn.close();
			request.setAttribute("FILE_NAME", "chlp_roll_call_dashboard_"+request.getParameter("date")+"_shift_"+request.getParameter("shift")+".html");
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

