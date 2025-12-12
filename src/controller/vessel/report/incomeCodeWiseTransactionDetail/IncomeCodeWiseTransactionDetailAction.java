package controller.vessel.report.incomeCodeWiseTransactionDetail;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.vessel.report.incomeCodeWiseTransactionDetail.GLCodeDescHolderPojo;
import model.vessel.report.incomeCodeWiseTransactionDetail.IIncomeCodeWiseTransactionDetailSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class IncomeCodeWiseTransactionDetailAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/* Achintya Start - 06092013
	 * Type of Change: Block the following code & re-write it with appropriate one.
	 * Reason  for Change: Alter the page Name as per Menu. */

	//	private static final String REPORT_PAGE_NAME = "Vessel.Reports.Income Code Wise TransactionDetail";
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Transactional.Income code wise Transaction Detail";
	/* Achintya End - 06092013 */
	
	/* Achintya Start - 09092013
	 * Type of Change: Add the following codes, for communication with Session Bean
	 * Reason for Change: Add GL_Code/Income Code LOV. */
	
	IIncomeCodeWiseTransactionDetailSBeanGeneric objLocalRemote = null;
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		09-SEP-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IIncomeCodeWiseTransactionDetailSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IIncomeCodeWiseTransactionDetailSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("IncomeCodeWiseTransactionDetailSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IIncomeCodeWiseTransactionDetailSBeanGeneric) obj;
	}
	
	/* Achintya End - 09092013 */
	
	
	private ArrayList<CntCombo>allMarineTraficList,allAssessmentRefund,zoneDesc;
	
	public ArrayList<CntCombo> getAllMarineTraficList() {
		return allMarineTraficList;
	}
	public void setAllMarineTraficList(ArrayList<CntCombo> allMarineTraficList) {
		this.allMarineTraficList = allMarineTraficList;
	}
	public ArrayList<CntCombo> getAllAssessmentRefund() {
		return allAssessmentRefund;
	}
	public void setAllAssessmentRefund(ArrayList<CntCombo> allAssessmentRefund) {
		this.allAssessmentRefund = allAssessmentRefund;
	}
	
	public ArrayList<CntCombo> getZoneDesc() {
		return zoneDesc;
	}
	public void setZoneDesc(ArrayList<CntCombo> zoneDesc) {
		this.zoneDesc = zoneDesc;
	}
	//IFinalBillReportSBeanGeneric objLocalRemote = null;
	public IncomeCodeWiseTransactionDetailAction()  // No Argument Constructor of The Class
	{
		super();
		objLocalRemote = getSBean();
		populateDropDown(); 
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() 
	{	
		
		allMarineTraficList = new ArrayList<CntCombo>();
		allMarineTraficList.add(new CntCombo("Marine", "Marine"));
		allMarineTraficList.add(new CntCombo("Traffic", "Traffic"));
		allMarineTraficList.add(new CntCombo("Pass Collection", "Pass Collection"));
		allMarineTraficList.add(new CntCombo("CHD", "CHD"));
		allMarineTraficList.add(new CntCombo("All", "All"));
		
		allAssessmentRefund = new ArrayList<CntCombo>();
		allAssessmentRefund.add(new CntCombo("Both", "Both"));
		allAssessmentRefund.add(new CntCombo("Assessment", "Assessment"));
		allAssessmentRefund.add(new CntCombo("Refund", "Refund"));
		
		zoneDesc = new ArrayList<CntCombo>();
		zoneDesc.add(new CntCombo("ZONE/1", "Zone A"));
		zoneDesc.add(new CntCombo("ZONE/2", "Zone B"));
		zoneDesc.add(new CntCombo("CHD", "CHD"));
		zoneDesc.add(new CntCombo("All", "All"));
				
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
        ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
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
	
	/*********************************************************************
	*
	* Method Name:			lookupGLCode
	* Date of Creation:		09-SEP-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the GL Code lookup table.
	*
	********************************************************************/
	
	public String lookupGLCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {		
		String s = ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID();
		
		System.out.println(s);
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateGLCodeLookup(s);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, GLCodeDescHolderPojo.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
}
