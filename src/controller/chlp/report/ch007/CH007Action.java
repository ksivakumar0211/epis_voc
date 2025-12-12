/*********************************************************************
*
* File  Name:				CH007Action.java 
* Date of Creation:		    27-NOV-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "POSTING ROSTER" Page's request 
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

package controller.chlp.report.ch007;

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

public class CH007Action extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> shiftDesc;
	
	private static final String REPORT_PAGE_NAME = "Reports.CHD-Call Point Operation.Transaction.Reports.Posting Roster";
	
	public CH007Action()  // Default Constructor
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
	* Purpose:				Populates the drop down 

list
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
	* Inputs Params:		

javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResp

onse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report 

page.
	*
	

********************************************************************/
	
	public String report(HttpServletRequest request, 

HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}

	
	public String download(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		try {
			
		
			String f = readFile(this.getClass().getResourceAsStream("dashboard.html"));
			
			/*
			String sql =
			"SELECT   c.roll_no,\n" +
			"         CASE\n" + 
			"            WHEN DECODE (NVL (b.is_reliever, 'N'), 'Y', 'R', 'N') = 'R'\n" + 
			"               THEN    sa_agent\n" + 
			"                    || '-'\n" + 
			"                    || DECODE (NVL (b.is_reliever, 'N'), 'Y', 'R', 'N')\n" + 
			"                    || '/'\n" + 
			"            ELSE    sa_agent\n" + 
			"                 || '-'\n" + 
			"                 || RANK () OVER (PARTITION BY g.priority_srl_no,d.short_desg ORDER BY  h.priority_srl)\n" + 
			"                 || '/'\n" + 
			"         END EMPL,\n" + 
			"         '-'||e.position_name, UPPER (d.designation_name)\n" + 
			"    FROM chlp_th_brth_wise_gng_altmnt a,\n" + 
			"         chlp_td_brthwse_gng_altmnt_rol b,\n" + 
			"         chlp_m_employee c,\n" + 
			"         chlp_m_designation d,\n" + 
			"         vs_md_loc_position e,\n" + 
			"         chlp_th_agent_indent_info f,\n" + 
			"         (SELECT position_cd, priority_srl_no\n" + 
			"            FROM chlp_m_day_wise_brth_priority\n" + 
			"           WHERE day_of_the_week =\n" + 
			"                    TRIM (TO_CHAR (TO_DATE('"+request.getParameter("date")+"','DD-MM-RRRR'),\n" + 
			"                                   'DAY'\n" + 
			"                                  )\n" + 
			"                         )) g,\n" + 
			"         chlp_t_next_day_priority_dtls h\n" + 
			"   WHERE a.berth_gang_allot_id = b.berth_gang_allot_id\n" + 
			"     AND h.roll_call_date = TRUNC (a.date_of_allotment)\n" + 
			"     AND h.shift_id = a.shift_id\n" + 
			"     AND h.employee_roll = b.employee_roll\n" + 
			"     AND b.employee_roll = c.employee_roll\n" + 
			"     AND c.designation_id = d.designation_id\n" + 
			"     AND a.berth_code = e.position_cd\n" + 
			"     AND g.position_cd = a.berth_code\n" + 
			"     AND a.indent_code = f.indent_code\n" + 
			"     AND TRUNC (a.date_of_allotment) = TO_DATE('"+request.getParameter("date")+"','DD-MM-RRRR')\n" + 
			"     AND a.shift_id = "+request.getParameter("shift")+"\n" + 
			"ORDER BY d.short_desg,g.priority_srl_no,h.priority_srl";
			
			*/
			String sql = 
			"SELECT   roll_no employee_roll,\n" +
			"           empl,\n" + 
			"           berth,\n" + 
			"           designation_id\n" + 
			"    FROM   (  SELECT   c.roll_no,\n" + 
			"                       CASE\n" + 
			"                          WHEN DECODE (NVL (b.is_reliever, 'N'),\n" + 
			"                                       'Y', 'R',\n" + 
			"                                       'N') = 'R'\n" + 
			"                          THEN\n" + 
			"                             i.man_agent_code || '-'\n" + 
			"                             || DECODE (NVL (b.is_reliever, 'N'),\n" + 
			"                                        'Y', 'R',\n" + 
			"                                        'N')\n" + 
			"                             || '/'\n" + 
			"                          ELSE\n" + 
			"                             i.man_agent_code || '-'\n" + 
			"                             || RANK ()\n" + 
			"                                   OVER (\n" + 
			"                                      PARTITION BY g.priority_srl_no,\n" + 
			"                                                   d.designation_name\n" + 
			"                                      ORDER BY h.priority_srl\n" + 
			"                                   )\n" + 
			"                             || '/'\n" + 
			"                       END\n" + 
			"                          empl,\n" + 
			"                       '-' || e.position_name berth,\n" + 
			"                       UPPER (d.short_desg) designation_id\n" + 
			"                FROM   chlp_th_brth_wise_gng_altmnt a,\n" + 
			"                       chlp_td_brthwse_gng_altmnt_rol b,\n" + 
			"                       chlp_m_employee c,\n" + 
			"                       chlp_m_designation d,\n" + 
			"                       vs_md_loc_position e,\n" + 
			"                       chlp_th_agent_indent_info f,\n" + 
			"                       (SELECT   position_cd, priority_srl_no\n" + 
			"                          FROM   chlp_m_day_wise_brth_priority\n" + 
			"                         WHERE   day_of_the_week =\n" + 
			"                                    TRIM(TO_CHAR (\n" + 
			"                                            TO_DATE ('"+request.getParameter("date")+"',\n" + 
			"                                                     'DD-MM-RRRR'),\n" + 
			"                                            'DAY'\n" + 
			"                                         ))) g,\n" + 
			"                       chlp_t_next_day_priority_dtls h,\n" + 
			"                       po_mh_agent i\n" + 
			"               WHERE   a.berth_gang_allot_id = b.berth_gang_allot_id\n" + 
			"                       AND f.stevedor_agent = i.party_cd\n" + 
			"                       AND TRUNC (h.roll_call_date) =\n" + 
			"                             TRUNC (a.date_of_allotment)\n" + 
			"                       AND h.shift_id = a.shift_id\n" + 
			"                       AND h.employee_roll = b.employee_roll\n" + 
			"                       AND b.employee_roll = c.employee_roll\n" + 
			"                       AND c.designation_id = d.designation_id\n" + 
			"                       AND a.berth_code = e.position_cd\n" + 
			"                       AND g.position_cd = a.berth_code\n" + 
			"                       AND a.indent_code = f.indent_code\n" + 
			"                       AND TRUNC (a.date_of_allotment) =\n" + 
			"                             TO_DATE ('"+request.getParameter("date")+"', 'DD-MM-RRRR')\n" + 
			"                       AND a.shift_id = "+request.getParameter("shift")+"\n" + 
			"            ORDER BY   DECODE (d.short_desg,\n" + 
			"                               'WM',\n" + 
			"                               4,\n" + 
			"                               'OBS',\n" + 
			"                               1,\n" + 
			"                               'SM',\n" + 
			"                               5,\n" + 
			"                               'MAI',\n" + 
			"                               3,\n" + 
			"                               'TC',\n" + 
			"                               2,\n" + 
			"                               'MAZ',\n" + 
			"                               6), g.priority_srl_no, h.priority_srl)";
			
			
			
			Connection conn = ModelUtil.getDSConnection();
			Statement stmt = conn.createStatement();
			
			StringBuffer[] datas = new StringBuffer[6];
			
			String[] desigList = "OBS,TC,MAI,WM,SM,MAZ".split(",");
			
			System.out.println("CH007 SQL: \n\n"+sql);
			
			java.sql.ResultSet rs = stmt.executeQuery(sql);
			while(rs.next()){
				for(int i=0;i<desigList.length;i++){
					if(rs.getString(4).equals(desigList[i].toUpperCase())){
						if(datas[i]==null)datas[i] = new StringBuffer();
						datas[i].append("['"+rs.getString(1)+"','"+rs.getString(3).replaceFirst("-", "") +"','"+rs.getString(2)+"'],");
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
			request.setAttribute("FILE_NAME", "posting_roster_dashboard_"+request.getParameter("date")+"_shift_"+request.getParameter("shift")+".html");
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


