package controller.containerOperations.transaction.ggaFile;

import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.containerOperations.transaction.ggaFile.GGAFileSTEBean;
import model.containerOperations.transaction.ggaFile.IGgaFileSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class GgaFileAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME="Container Operation.Transaction.GGA File.Add";
	private static final String SHOW_PAGE_NAME="Container Operation.Transaction.GGA File.Show";
	private static final String EDIT_PAGE_NAME="Container Operation.Transaction.GGA File.Edit";
	private static final String VIEW_PAGE_NAME="Container Operation.Transaction.GGA File.View";
	
	private ContainerGateInEBean bean;
	private GGAFileSTEBean ggaBean;
	
	IGgaFileSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> ietDesc;
	private ArrayList<CntCombo> foreignCostalDesc;
	private ArrayList<CntCombo> loadingStatusDesc;
	private ArrayList<CntCombo> portInDesc;
	private ArrayList<CntCombo> terminalOperatorDesc;
	
	public GgaFileAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IGgaFileSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GgaFileSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGgaFileSBeanGeneric) obj;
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
		
		ietDesc = new ArrayList<CntCombo>();
		foreignCostalDesc = new ArrayList<CntCombo>();
		loadingStatusDesc = new ArrayList<CntCombo>();
		loadingStatusDesc = new ArrayList<CntCombo>();
		portInDesc = new ArrayList<CntCombo>();
		terminalOperatorDesc = new ArrayList<CntCombo>();
		
		ietDesc.add(new CntCombo("I", "Import"));
		ietDesc.add(new CntCombo("E", "Export"));
		ietDesc.add(new CntCombo("T", "Transhipment"));
		
		foreignCostalDesc.add(new CntCombo("F", "Foreign"));
		foreignCostalDesc.add(new CntCombo("C", "Costal"));
		
		loadingStatusDesc.add(new CntCombo("F", "Full"));
		loadingStatusDesc.add(new CntCombo("E", "Empty"));
		
		portInDesc.add(new CntCombo("Y", "Yes"));
		portInDesc.add(new CntCombo("N", "No"));
		
		terminalOperatorDesc.add(new CntCombo("SICAL", "TCT(PSA SICAL)"));
		terminalOperatorDesc.add(new CntCombo("DBGT", "DBGT"));
		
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
		String vTask = (String) request.getParameter("task");
		boolean found=false;
		
		
		if (vTask.equals("generateFile")) {
			if (actn != null) {
				bean = ((GgaFileAction) actn).getBean();

//				if (bean.getGga_creation_date_s() == null
//						|| bean.getGga_creation_date_s().equals("")
//						|| bean.getGga_creation_date_s().length() <= 0) {
//					addFieldError("bean.gga_creation_date_s",
//							"GGA File Creation Date is required");
//					found = true;
//				}
				
				
				String chkFldErrMsg=ValidateUtil.chkFld(bean.getGga_creation_date(), "GGA File Creation Date", "M", null,null);
				if (chkFldErrMsg != null) {
					addFieldError("bean.gga_creation_date_s",chkFldErrMsg);
					found = true;
				}
			}
		}
		if (found)
		{	
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
			return (Object) new Object[] { "add", getFieldErrors() };
		} 
		else
		{
			return null;
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		bean= new ContainerGateInEBean();
		Object ret = (Object)objLocalRemote.getLatestGgaCreationDate(null);
		Date latestDate=new Date();
		if(ret != null)
		{
			latestDate=(Date) ret;
			Calendar cal = Calendar.getInstance();  
			cal.setTime(latestDate);  
			cal.add(Calendar.DATE, 1); // add 1 days  
			  
			latestDate = cal.getTime();
		}
		bean.setGga_creation_date(latestDate);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			generateFile
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String generateFile(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	

		if (actn != null) {
			bean = ((GgaFileAction) actn).getBean();
			
			String dateInString=bean.getGga_creation_date_s();
			String operator=bean.getTerminalOperator();
			String[] obj = {dateInString,operator};
			Object[] ret = (Object[])objLocalRemote.generateFile(obj);
		
		if (ret[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"GGA File Generated Successfully");
		
			String filePath=(String) ret[1];
			String fileName=(String) ret[2];
			
			if(filePath!=null){
				Object[] ob=(Object[])this.setFileToDownload(filePath,fileName,request);
				if(ob != null)
				{
					File f=(File) ob[1];
					bean.setGgaPath(f);
					bean.setGgaPath_file(fileName);
					bean.setGgaPath_msg("test");
				}
			}
		} 
		else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ret[1]);
					
		}
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		}
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		return "add";
	}

	
	private Object setFileToDownload(String filePath,String fileName,HttpServletRequest request) {

		
		
		java.io.File file = new java.io.File(filePath);
		
		if (!file.exists())
			return null;

		byte[] bytes = null;
		try {
			java.io.FileInputStream is = new java.io.FileInputStream(file);
			bytes = new byte[(int) file.length()];
			// System.out.println("File length>"+file.length());

			is.read(bytes);
			is.close();
			// System.out.println("storing at "+filename);
			
			String sess="test#"+fileName;
			request.getSession().setAttribute(sess, bytes);
			
			return new Object[]{filePath,file};
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(null);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,SicalInEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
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

		String transactionDate =  ControllerUtil.getFieldValueFrmFilteredSearch("tran_date_s",request);
		String containerNo =  ControllerUtil.getFieldValueFrmFilteredSearch("container_no",request);
		String containerSize =  ControllerUtil.getFieldValueFrmFilteredSearch("container_size",request);
		String loadingStatus =  ControllerUtil.getFieldValueFrmFilteredSearch("loading_status",request);		
		String gateInDateTime =  ControllerUtil.getFieldValueFrmFilteredSearch("gate_in_date_time_s",request);
		String inDateTime =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_in_date_time_s",request);
		String lineCode =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_line_code",request);
		String lineName =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_line_name",request);
		
		
		String[] obArry = {transactionDate,containerNo,containerSize,loadingStatus,gateInDateTime,inDateTime,lineCode,lineName};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,GGAFileSTEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		GGAFileSTEBean ret = (GGAFileSTEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((GgaFileAction) actn).setGgaBean(ret);			
		}
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		return "edit";
	}

	
	public ContainerGateInEBean getBean() {
		return bean;
	}

	public void setBean(ContainerGateInEBean bean) {
		this.bean = bean;
	}

	public GGAFileSTEBean getGgaBean() {
		return ggaBean;
	}

	public void setGgaBean(GGAFileSTEBean ggaBean) {
		this.ggaBean = ggaBean;
	}

	public ArrayList<CntCombo> getIetDesc() {
		return ietDesc;
	}

	public void setIetDesc(ArrayList<CntCombo> ietDesc) {
		this.ietDesc = ietDesc;
	}

	public ArrayList<CntCombo> getForeignCostalDesc() {
		return foreignCostalDesc;
	}

	public void setForeignCostalDesc(ArrayList<CntCombo> foreignCostalDesc) {
		this.foreignCostalDesc = foreignCostalDesc;
	}

	public ArrayList<CntCombo> getLoadingStatusDesc() {
		return loadingStatusDesc;
	}

	public void setLoadingStatusDesc(ArrayList<CntCombo> loadingStatusDesc) {
		this.loadingStatusDesc = loadingStatusDesc;
	}

	public ArrayList<CntCombo> getPortInDesc() {
		return portInDesc;
	}

	public void setPortInDesc(ArrayList<CntCombo> portInDesc) {
		this.portInDesc = portInDesc;
	}

	public ArrayList<CntCombo> getTerminalOperatorDesc() {
		return terminalOperatorDesc;
	}

	public void setTerminalOperatorDesc(ArrayList<CntCombo> terminalOperatorDesc) {
		this.terminalOperatorDesc = terminalOperatorDesc;
	}
	

}
