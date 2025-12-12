/*********************************************************************
*
* File  Name:				CH026Action.java 
* Date of Creation:		    09-DEC-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "Roster" Page's request 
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

package controller.chlp.report.ch026;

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

public class CH026Action extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> shiftDesc;
	
	private static final String REPORT_PAGE_NAME = "Reports.CHD-Call Point Operation.Transactional.Roster";
	
	public CH026Action()  // Default Constructor
	{
		super();		
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		09-DEC-2012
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

	/*public ArrayList<CntCombo> getDayDesc() {
		return dayDesc;
	}

	public void setDayDesc(ArrayList<CntCombo> dayDesc) {
		this.dayDesc = dayDesc;
	}*/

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

	
}
