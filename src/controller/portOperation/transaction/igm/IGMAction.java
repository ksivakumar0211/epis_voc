package controller.portOperation.transaction.igm;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.opensymphony.xwork2.ActionContext;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.portOperation.transaction.igm.IIGMSBeanGeneric;
import model.portOperation.transaction.igm.IgmVCNViewEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;
import model.vessel.master.vesselType.VesselTypeEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class IGMAction extends CommonActionHandler  {
	
	/**
	 * 
	 */
	
	
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "Port Operation.Reports.IGM";
	
	IIGMSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> sameBottomCargoDesc;
	private ArrayList<CntCombo> shipStoresDeclartionDesc;
	private ArrayList<CntCombo> crewListDesc;
	private ArrayList<CntCombo> passengerListDesc;
	private ArrayList<CntCombo> crewEffectDeclarationDesc;
	private ArrayList<CntCombo> maritimeDeclarationDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> socFlagDesc;
	private ArrayList<CntCombo> containerStatusDesc;
	
	private IGMHeaderEBean bean;
	private IGMCargoDetailEBean cargoBean;
	private IGMContainerDetailEBean containerBean;
	
	

	public IGMAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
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
	public String populateDropDown() {
		sameBottomCargoDesc = new ArrayList<CntCombo>();
		shipStoresDeclartionDesc = new ArrayList<CntCombo>();
		crewListDesc = new ArrayList<CntCombo>();
		passengerListDesc = new ArrayList<CntCombo>();
		crewEffectDeclarationDesc = new ArrayList<CntCombo>();
		maritimeDeclarationDesc = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();
		socFlagDesc = new ArrayList<CntCombo>();
		containerStatusDesc = new ArrayList<CntCombo>();
		
		sameBottomCargoDesc.add(new CntCombo("N", "No"));
		sameBottomCargoDesc.add(new CntCombo("Y", "Yes")); 
		
		shipStoresDeclartionDesc.add(new CntCombo("N", "No"));
		shipStoresDeclartionDesc.add(new CntCombo("Y", "Yes")); 
		
		crewListDesc.add(new CntCombo("N", "No"));
		crewListDesc.add(new CntCombo("Y", "Yes")); 
		
		passengerListDesc.add(new CntCombo("N", "No"));
		passengerListDesc.add(new CntCombo("Y", "Yes")); 
		
		crewEffectDeclarationDesc.add(new CntCombo("N", "No"));
		crewEffectDeclarationDesc.add(new CntCombo("Y", "Yes")); 
		
		maritimeDeclarationDesc.add(new CntCombo("N", "No"));
		maritimeDeclarationDesc.add(new CntCombo("Y", "Yes")); 
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit")); 
		
		socFlagDesc.add(new CntCombo("N", "No"));
		socFlagDesc.add(new CntCombo("Y", "Yes")); 
		
		containerStatusDesc.add(new CntCombo("NOR", "Normal"));
		containerStatusDesc.add(new CntCombo("REF", "Reffer"));
		return null;
	}

	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.transaction.igm.IIGMSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IIGMSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("IGMSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IIGMSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Add");		
		return ControllerUtil.multiEntrySetForward(request, "add"); 
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null)
			bean = ((IGMAction) actn).getBean();
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		//bean.setCreated_by("A0001");
		//bean.setCreated_on(new Date());
		/* Hard Code End */
		
		ArrayList all =ControllerUtil.multiEntryCollectAll("cargoGrid",request);
		bean.setCargo(all);
		ArrayList cont =ControllerUtil.multiEntryCollectAll("containerGrid",request);
		bean.setContainer(cont);
		
		// Duplicate checking starts of Functional Keys in the table for Manual Entry 
		Object ret = null;
		String rtn = duplicateEntryCheck(bean);
		
		if(rtn.equalsIgnoreCase("Y")){
			ControllerUtil.setPageErrorMessage(request, "IGM Record already Exists");
			ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Add");
			return ControllerUtil.multiEntrySetForward(request, "add");
		}
		else if(rtn.equalsIgnoreCase("N")){
			ret = objLocalRemote.add(bean);
		}
		// Duplicate checking ends of Functional Keys in the table for Manual Entry 

		if (ret == null)
		{
			((IGMAction) actn).setBean(null);
			// Add message modified by PROSENJIT on 24.08.2012.
			ControllerUtil.setPageSuccessMessage(request,"IGM Added Successfully");
			// End.
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error ");
		}

		
//		return "add";
		ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Show");
		
		return show(request,response,actn);
	}

	private String duplicateEntryCheck (Object ob)
	{
		IGMHeaderEBean obj = (IGMHeaderEBean)ob;
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String  day= obj.getIgm_date_s().substring(0, 2);
		String  month= obj.getIgm_date_s().substring(3, 5);
		String year = obj.getIgm_date_s().substring(6, 8);
		if(day.charAt(0) == '0'){
			day = day.substring(1,2);
		}
		if(month.charAt(0) == '0'){
			month = month.substring(1,2);
		}
		
		String igm_dt_s = month+"/"+day+"/20"+year;
		
		String sql="SELECT PO_COMMON_UTILITY_PKG.DUP_CHK_IN_TAB_FN('PO_TH_CHPOI03_IGM_SUB_PCS','"+obj.getIgm_no()+obj.getVoyage_no()+"') FROM DUAL";
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			}
			
			rs1.close();
			stmt1.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		return query;
	}// End of Method.


	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
	/*	String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,IGMHeaderEBean.class.getName());*/
		ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Show");
		return "show";
		
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		System.out.println("Testing-1-strPKs------>>"+strPKs);
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			System.out.println("Testing-1-strPKs------>>"+pkValArry);
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		System.out.println("Testing-1");
		IGMHeaderEBean igm = (IGMHeaderEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		System.out.println("Testing-2");
		if (actn != null)
		{
			((IGMAction) actn).setBean(igm);
		}
		
		/* Detail Part - Record Fetching Start. */
		ArrayList cargoList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(igm.getCargo().toArray(), IGMCargoDetailEBean.class.getName());
		System.out.println("Testing-3");
		ArrayList containerList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(igm.getContainer().toArray(), IGMContainerDetailEBean.class.getName());
		System.out.println("Testing-4");
		igm.setCargo(null);
		igm.setContainer(null);
		
		if (igm != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"cargoGrid",cargoList,IGMCargoDetailEBean.class.getName());			
			ControllerUtil.setShowPageGridData(request,"containerGrid",containerList,IGMContainerDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("cargoGrid", request, cargoList,actn);// M.E. ************************
		ControllerUtil.multiEntryArrangeAll("containerGrid", request, containerList,actn);// M.E. ************************
		
		/* Detail Part - Record Fetching End. */
		ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Edit");
		
		if(igm.getStatus_flag() != null){
			if(igm.getStatus_flag().equals("S"))
			{
				ControllerUtil.setPageName(request, "Port Operation.Application.IGM.View");
				ControllerUtil.enableViewMode(request);				
			}
		}
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		05-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((IGMAction) actn).getBean();
		}		
		
		IGMHeaderEBean oldBean = (IGMHeaderEBean) objLocalRemote.getByPK(new String[]{bean.getChpoi03_document_number(),bean.getChpoi03_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		// Cargo Details
		ArrayList cargoList = ControllerUtil.multiEntryCollectAll("cargoGrid",request);// M.E. ************************
		bean.setCargo(cargoList);

		// Container  Details
		ArrayList containerList = ControllerUtil.multiEntryCollectAll("containerGrid",request);// M.E. ************************
		bean.setContainer(containerList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"IGM Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();			
		}		
		
		String[] pk = {pkValArry[0],pkValArry[1]};
		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				
				ArrayList al = new ArrayList();
				al.add("IGM Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("IGM");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		}
		else
		{
//			ControllerUtil.setPageErrorMessage(request, "Can't Delete IGM, Application Status not in Draft mode...");
			ArrayList al = new ArrayList();
			al.add("Can't Delete IGM...");
			al.add("Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		return show(request,response,actn);
	}
	
	//For Cargo Page starts
	
	/*********************************************************************
	*
	* Method Name:			okClickAddCargo
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Add");
		String ret = okClickForCargo(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForCargo
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		cargoBean = ((IGMAction) actn).getCargoBean();
		
		String otherGrid[]={"containerGrid"};
		String otherEbean[]={IGMContainerDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,cargoBean,"cargoGrid",request,
				IGMCargoDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		
		((IGMAction) actn).setCargoBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForCargo
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on CargoList page
	*
	********************************************************************/
	public String onGridClickForCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		
		ControllerUtil.multiEntryGet(actn, ((IGMAction)actn).getCargoBean(), "cargoGrid", "bean", "cargoBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"containerGrid"};
		String ebeanClassName[]={IGMContainerDetailEBean.class.getName()};
		
		//added
		IGMHeaderEBean igm = (IGMHeaderEBean)((IGMAction)actn).getBean();
		if(igm.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, "Port Operation.Application.IGM.View");
			ControllerUtil.enableViewMode(request);	
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
			return ControllerUtil.multiEntrySetForward(request, "edit");
		}
		//added
		
		else{
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);		
			return ControllerUtil.multiEntryGetForward(request);
			}
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditCargo
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Edit");
		String ret = okClickForCargo(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteCargo
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Cargo Edit Page
	*
	********************************************************************/	
	public String onGridDeleteCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
	ControllerUtil.multiEntryDelete(actn, IGMCargoDetailEBean.class, "cargoGrid", "bean", request);//M.E.
	ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Edit");
	
	String strPKs = (String) request.getParameter("pk");
	StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
	String[] pkValArry = new String[stPkValues.countTokens() + 1];
	Object ret = null;
	
	if(pkValArry.length > 1)
	{
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
					
		pkValArry[i] = "IGMCargoDetailEBean";
		
		ret = objLocalRemote.delete(pkValArry);
	}
	
	if (ret == null || ((String[])ret)[0].equals("success"))
	{
		ArrayList al = new ArrayList();
		al.add("Cargo Details Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		
	} 
	else
	{
		ArrayList al = new ArrayList();
		al.add("Cannot Delete Cargo Details");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
	}
	
	ControllerUtil.setActiveTag(request, "1");
	
	
	return ControllerUtil.multiEntryGetForward(request);
	}
	
	//For Cargo Page ends
	
	//For Container starts
	
	/*********************************************************************
	*
	* Method Name:			okClickAddContainer
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Add");
		String ret = okClickForContainer(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForContainer
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		containerBean = ((IGMAction) actn).getContainerBean();
		
		String otherGrid[]={"cargoGrid"};
		String otherEbean[]={IGMCargoDetailEBean.class.getName()};
		ControllerUtil.multiEntryAddEdit(actn,containerBean,"containerGrid",request,
				IGMContainerDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		((IGMAction) actn).setContainerBean(null);
		ControllerUtil.setActiveTag(request, "2");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForContainer
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on ContainerList page
	*
	********************************************************************/
	public String onGridClickForContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((IGMAction)actn).getContainerBean(), "containerGrid", "bean", "containerBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String gridIds[]={"cargoGrid"};
		String ebeanClassName[]={IGMCargoDetailEBean.class.getName()};
		
		//added
				IGMHeaderEBean igm = (IGMHeaderEBean)((IGMAction)actn).getBean();
				if(igm.getStatus_flag().equals("S"))
				{
					ControllerUtil.setPageName(request, "Port Operation.Application.IGM.View");
					ControllerUtil.enableViewMode(request);	
					ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
					return ControllerUtil.multiEntrySetForward(request, "edit");
				}
				//added
				
				else{
					ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);		
					return ControllerUtil.multiEntryGetForward(request);
					}
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditContainer
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Container Edit Page
	*
	********************************************************************/	
	
	public String okClickEditContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Edit");
		String ret = okClickForContainer(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteContainer
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Container Edit Page
	*
	********************************************************************/	
	public String onGridDeleteContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
	ControllerUtil.multiEntryDelete(actn, IGMContainerDetailEBean.class, "containerGrid", "bean", request);//M.E.
	ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Edit");
	
	String strPKs = (String) request.getParameter("pk");
	StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
	String[] pkValArry = new String[stPkValues.countTokens() + 1];
	Object ret = null;
	
	if(pkValArry.length > 1)
	{
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
					
		pkValArry[i] = "IGMContainerDetailEBean";
		
		ret = objLocalRemote.delete(pkValArry);
	}
	
	if (ret == null || ((String[])ret)[0].equals("success"))
	{
		ArrayList al = new ArrayList();
		al.add("Container Details Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		
	} 
	else
	{
		ArrayList al = new ArrayList();
		al.add("Cannot Delete Container Details");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
	}
	
	ControllerUtil.setActiveTag(request, "2");
	
	//added
	String gridIds[]={"containerGrid","cargoGrid"};
	String ebeanClassName[]={IGMContainerDetailEBean.class.getName(),
			IGMCargoDetailEBean.class.getName()};
	ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
	//added
	
	return ControllerUtil.multiEntryGetForward(request);
	}
	//For Container ends
	
	//Lookup starts
	//For Header starts
	/*********************************************************************
	*
	* Method Name:			lookupPortOfArrival
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Port Of Arrival lookup table.
	*
	********************************************************************/
	
	public String lookupPortOfArrival(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populatePortOfArrivalLookup(null);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	//For Header starts
	//Lookup Ends

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Add");
			return validateAddEdit(request, response, actn,"add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddCargo")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Add");
			return validateCargoAdd(request, response, actn,"add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddContainer")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Add");
			return validateContainerAdd(request, response, actn,"add");
		}
		
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Edit");
			return validateAddEdit(request, response, actn,"edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditCargo")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Edit");
			return validateCargoAdd(request, response, actn,"edit");
		}		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditContainer")) {
			ControllerUtil.setPageName(request, "Port Operation.Transaction.IGM.Edit");
			return validateContainerAdd(request, response, actn,"edit");
		}
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		boolean found = false;
		if (actn != null)
		{
			bean = ((IGMAction) actn).getBean();
			
		}
		
		/* Manifest Header Validation : Start */
		if(bean.getCustom_house_code()==null || bean.getCustom_house_code().length() <= 0)
		{
			addFieldError("bean.custom_house_code", "Custom house Code is required");
			found = true;
		}
		
		if(bean.getIgm_no()==null || bean.getIgm_no().length()<=0)
		{
			addFieldError("bean.igm_no", "IGM No is required");
			found = true;
		}else{ //if(bean.getIgm_no() != null || bean.getIgm_no().length() != 0){
			try{
				Integer srlNo = Integer.parseInt(bean.getIgm_no().toString());
				if(srlNo < 0)
				{
					addFieldError("bean.igm_no", "Please Enter a positive IGM No");
					found = true;
				}
			}
			catch(Exception ex)
			{
				addFieldError("bean.igm_no", "IGM No is a Numeric Field");
				found = true;
			}
		}
		
		if(bean.getIgm_date_s()==null || bean.getIgm_date_s().length()<=0)
		{
			addFieldError("bean.igm_date_s", "IGM Date is required");
			found = true;
		}else if(bean.getIgm_date_s() != null && bean.getIgm_date().after(new Date()) ) {
			addFieldError("bean.igm_date_s","IGM Date should not be After the System Date.");
			found = true;
		}
		
		
/*		if(!bean.getEta_s().equals("")){
			if (bean.getEta() != null && bean.getEta().after(new Date()) ) {
				addFieldError("bean.eta_s","Expected Date And Time should not be After the System Date.");
				found = true;
			}
		}*/
		
		if(!bean.getTotal_no_of_lines().equals("")){
			if(bean.getTotal_no_of_lines() != null || bean.getTotal_no_of_lines().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(bean.getTotal_no_of_lines().toString());
					if(srlNo < 0)
					{
						addFieldError("bean.total_no_of_lines", "Please Enter a positive Total no. of Lines");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("bean.total_no_of_lines", "Total no. of Lines is a Numeric Field");
					found = true;
				}
			}
		}
		
		
		if( bean.getLight_house_dues() != null && bean.getLight_house_dues().trim().length() > 0 )
		{
        	try {
				Long var = Long.parseLong(bean.getLight_house_dues());
				if(var < 0)
				{
					addFieldError("bean.light_house_dues", "Please Enter positive value for Light house dues");
					found = true;
				}
				else if(bean.getLight_house_dues().length() > 11)
				{
					addFieldError("bean.light_house_dues", "Please Enter maximum 10 digits for Numeric value");
					found = true;
				}
        	}
			catch(Exception e){
	        try {
				Double expDouble = Double.parseDouble(bean.getLight_house_dues());
				if(expDouble < 0.0)
				{
					addFieldError("bean.light_house_dues", "Please Enter positive value for Light house dues");
					found = true;
				}
				else
				{
					String rgString = "^[0-9]{1,9}+(\\.[0-9]{1,2})?$";
					CharSequence inputStr = bean.getLight_house_dues().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
		        if (matcher.matches()) {
		            System.out.println("Matched");
		        } else {
		            System.out.println("Not Matched");
		            //addFieldError("bean.expected_draft","Please enter maximum 2 digit after Decimal point");
		            addFieldError("bean.light_house_dues","Please enter in \"xxxxxxx.xx\" Format for Decimal value");
					found = true;				
		        		}
					}
				}
				catch(NumberFormatException ex)
				{
					addFieldError("bean.light_house_dues", "Please Enter a Decimal value for Light house dues");
					found = true;
				}
			}	
		}

		/* Manifest Header Validation : End */
		
		if (found)
		{	
			try {
				String gridIds[]={"containerGrid","cargoGrid"};
				String ebeanClassName[]={IGMContainerDetailEBean.class.getName(),
						IGMCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//ControllerUtil.setActiveTag(request, "1");
			// Added by PROSENJIT on 23.08.2012.
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Add");	
			}
			
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Edit");	
			}
			// End.
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
	
	}
	
	/*********************************************************************
	*
	* Method Name:			validateCargoAdd
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateCargoAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn,String page) 
	{
		boolean found = false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean=((IGMAction) actn).getBean();
			cargoBean = ((IGMAction) actn).getCargoBean();
		}
		
		if(cargoBean.getLine_no()==null || cargoBean.getLine_no().trim().length() <= 0 )
		{
			addFieldError("cargoBean.line_no", "Line No is required");
			found = true;
		}
		else
		{
			try
			{
				Double line_no = Double.parseDouble(cargoBean.getLine_no().toString());
				if(line_no > 99999.999)
				{
					addFieldError("cargoBean.line_no", "Line No is a Numeric Field");
					found = true;
				}
			}
			catch(Exception ex)
			{
				addFieldError("cargoBean.line_no", "Line No is a Numeric Field");
				found = true;
			}
		}
		
		if(cargoBean.getBl_no()==null || cargoBean.getBl_no().length() <= 0)
		{
			addFieldError("cargoBean.bl_no", "B/L No is required");
			found = true;
		}
		
		// B/L Date validation added by Soumita //
		chkFldErrMsg = ValidateUtil.chkFld(cargoBean.getBl_date(),"B/L Date","MD",null,null);
		 if (chkFldErrMsg != null)
		 {
		addFieldError("cargoBean.bl_date_s",chkFldErrMsg);
		found = true;
		}
		 
		if(cargoBean.getBl_date()==null && cargoBean.getBl_date_s()==null && cargoBean.getBl_date_s().length() <= 0)
		{
			addFieldError("cargoBean.bl_date_s", "B/L Date is required.");
			found = true;
		}
		
		if(!cargoBean.getBl_date_s().equals("")){
		if (cargoBean.getBl_date() != null && cargoBean.getBl_date().after(new Date()) ) {
			addFieldError("cargoBean.bl_date_s","B/L Date should not be After the System Date.");
			found = true;
		}
		}
		
		if(!cargoBean.getHouse_bl_date_s().equals("")){
			if (cargoBean.getHouse_bl_date() != null && cargoBean.getHouse_bl_date().after(new Date()) ) {
				addFieldError("cargoBean.house_bl_date_s","House B/L Date should not be After the System Date.");
				found = true;
			}
		}
		
		if(!cargoBean.getNumber_of_packages().equals("")){
			if(cargoBean.getNumber_of_packages() != null || cargoBean.getNumber_of_packages().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(cargoBean.getNumber_of_packages().toString());
					if(srlNo < 0)
					{
						addFieldError("cargoBean.number_of_packages", "Please Enter a positive Number of Packages");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("cargoBean.number_of_packages", "Number of Packages is a Numeric Field");
					found = true;
				}
			}
		}
	
		
		if( cargoBean.getGross_weight() != null && cargoBean.getGross_weight().trim().length() > 0 )
		{
        	try {
				Long var = Long.parseLong(cargoBean.getGross_weight());
				if(var < 0)
				{
					addFieldError("cargoBean.gross_weight", "Please Enter positive value for Gross Weight");
					found = true;
				}
				else if(cargoBean.getGross_weight().length() > 11)
				{
					addFieldError("cargoBean.gross_weight", "Please Enter maximum 10 digits for Numeric value");
					found = true;
				}
        	}
			catch(Exception e){
	        try {
				Double expDouble = Double.parseDouble(cargoBean.getGross_weight());
				if(expDouble < 0.0)
				{
					addFieldError("cargoBean.gross_weight", "Please Enter positive value for Gross Weight");
					found = true;
				}
				else
				{
					String rgString = "^[0-9]{1,11}+(\\.[0-9]{1,3})?$";
					CharSequence inputStr = cargoBean.getGross_weight().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
		        if (matcher.matches()) {
		            System.out.println("Matched");
		        } else {
		            System.out.println("Not Matched");
		            addFieldError("cargoBean.gross_weight","Please enter in \"xxxxxxxxx.xxx\" Format for Decimal value");
					found = true;				
		        		}
					}
				}
				catch(NumberFormatException ex)
				{
					addFieldError("cargoBean.gross_weight", "Please Enter a Decimal value for Gross Weight");
					found = true;
				}
			}	
		}
		
		if( cargoBean.getGross_volume() != null && cargoBean.getGross_volume().trim().length() > 0 )
		{
        	try {
				Long var = Long.parseLong(cargoBean.getGross_volume());
				if(var < 0)
				{
					addFieldError("cargoBean.gross_volume", "Please Enter positive value for Gross Volume");
					found = true;
				}
				else if(cargoBean.getGross_volume().length() > 11)
				{
					addFieldError("cargoBean.gross_volume", "Please Enter maximum 10 digits for Numeric value");
					found = true;
				}
        	}
			catch(Exception e){
	        try {
				Double expDouble = Double.parseDouble(cargoBean.getGross_volume());
				if(expDouble < 0.0)
				{
					addFieldError("cargoBean.gross_volume", "Please Enter positive value for Gross Volume");
					found = true;
				}
				else
				{
					String rgString = "^[0-9]{1,11}+(\\.[0-9]{1,3})?$";
					CharSequence inputStr = cargoBean.getGross_volume().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
		        if (matcher.matches()) {
		            System.out.println("Matched");
		        } else {
		            System.out.println("Not Matched");
		            addFieldError("cargoBean.gross_volume","Please enter in \"xxxxxxxxx.xxx\" Format for Decimal value");
					found = true;				
		        		}
					}
				}
				catch(NumberFormatException ex)
				{
					addFieldError("cargoBean.gross_volume", "Please Enter a Decimal value for Gross Volume");
					found = true;
				}
			}	
		}
		
		if (found)
		{	
			ControllerUtil.setActiveTag(request, "1");
			
			try {
				String gridIds[]={"containerGrid","cargoGrid"};
				String ebeanClassName[]={IGMContainerDetailEBean.class.getName(),
						IGMCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			// Added by PROSENJIT on 23.08.2012.
			if(page.equals("add"))
			{
			  ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Add");	
			}
			
			else if(page.equals("edit"))
			{
			  ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Edit");	
			}
			// End.
			return (Object) new Object[] { page, getFieldErrors() };
		}
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateContainerAdd
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateContainerAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn,String page) 
	{
		boolean found = false;
		if (actn != null)
		{
			bean=((IGMAction) actn).getBean();
			containerBean = ((IGMAction) actn).getContainerBean();
		}
		
		if(containerBean.getLine_no()==null || containerBean.getLine_no().trim().length() <= 0 )
		{
			addFieldError("containerBean.line_no", "Line No is required");
			found = true;
		}
		else
		{
			try
			{
				Double line_no = Double.parseDouble(containerBean.getLine_no().toString());
				if(line_no > 99999.999)
				{
					addFieldError("containerBean.line_no", "Line No is a Numeric Field");
					found = true;
				}
			}
			catch(Exception ex)
			{
				addFieldError("containerBean.line_no", "Line No is a Numeric Field");
				found = true;
			}
		}
		
		if(!containerBean.getSub_line_no().equals("")){
			if(containerBean.getSub_line_no() != null || containerBean.getSub_line_no().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(containerBean.getSub_line_no().toString());
					if(srlNo < 0)
					{
						addFieldError("containerBean.sub_line_no", "Please Enter a positive Sub Line No");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("containerBean.sub_line_no", "Sub Line No is a Numeric Field");
					found = true;
				}
			}
		}
		
		
		if(containerBean.getContainer_no()==null || containerBean.getContainer_no().trim().length() <= 0 )
		{
			addFieldError("containerBean.container_no", "Container no is required.");
			found = true;
		}
		else{
			// Validation added for checking Capital Alpha-Numeric 11 character of Container No.
			// by PROSENJIT on 23.08.2012, as instructed by Subhabrata da.
			
			String ret = (String)objLocalRemote.checkAlphaNumeric(containerBean);

			if( ret.equals("0")){
				addFieldError("containerBean.container_no", "Container no should be 11 digit Alpha-numeric");
				found = true;
			}			
			// End of Addition.
			
			// Comment out by PROSENJIT on 23.08.2012.
			/*try
			{
				Double line_no = Double.parseDouble(containerBean.getContainer_no().toString());
				if(line_no > 99999.999)
				{
					addFieldError("containerBean.container_no", "Container no is a Numeric Field");
					found = true;
				}
			}
			catch(Exception ex)
			{
				addFieldError("containerBean.container_no", "Container no is a Numeric Field");
				found = true;
			}*/
			// End
		}
		
		
		if(!containerBean.getTotal_no_of_packages_in_cont().equals("")){
			if(containerBean.getTotal_no_of_packages_in_cont() != null || containerBean.getTotal_no_of_packages_in_cont().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(containerBean.getTotal_no_of_packages_in_cont().toString());
					if(srlNo < 0)
					{
						addFieldError("containerBean.total_no_of_packages_in_cont", "Please Enter a positive Tot no. of Pack in Container ");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("containerBean.total_no_of_packages_in_cont", "Tot no. of Pack in Container is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!containerBean.getContainer_weight().equals("")){
			if(containerBean.getContainer_weight() != null || containerBean.getContainer_weight().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(containerBean.getContainer_weight().toString());
					if(srlNo < 0)
					{
						addFieldError("containerBean.container_weight", "Please Enter a positive Container weight ");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("containerBean.container_weight", "Container weight is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!containerBean.getIso_code().equals("")){
			if(containerBean.getIso_code() != null || containerBean.getIso_code().length() != 0){
				try{
					Integer srlNo = Integer.parseInt(containerBean.getIso_code().toString());
					if(srlNo < 0)
					{
						addFieldError("containerBean.iso_code", "Please Enter a positive Number of ISO Code");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("containerBean.iso_code", "ISO Code is a Numeric Field");
					found = true;
				}
			}
		}
		
		if (found)
		{	
			ControllerUtil.setActiveTag(request, "2");
			
			try {
				String gridIds[]={"containerGrid","cargoGrid"};
				String ebeanClassName[]={IGMContainerDetailEBean.class.getName(),
						IGMCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			// Added by PROSENJIT on 23.08.2012.
			if(page.equals("add"))
			{
			  ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Add");	
			}
			
			else if(page.equals("edit"))
			{
			  ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Edit");	
			}
			// End.
			return (Object) new Object[] { page, getFieldErrors() };
		}
		else
		{
			return null;
		}
		
}

	//Getter and Setter Methods created
	
	//LookUps starts
	/*********************************************************************
	*
	* Method Name:			lookUpShippingAgent
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpShippingAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpShippingAgent(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpPortOfArrival
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpPortOfArrival(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPortOfArrival(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLastPortCalled
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpLastPortCalled(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLastPortCalled(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPcpl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpPcpl(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPcpl(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpPcpllpc
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpPcpllpc(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPcpllpc(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselType
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpVesselType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselType(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLoadPort
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpLoadPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLoadPort(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpDestPort
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpDestPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpDestPort(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpDestPort
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargoNature(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoNature(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpIMOCallSign
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	// LOV modified by PROSENJIT on 23.08.2012, as instructed by Subhbrata da.
	public String lookUpIMOCallSign(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpIMOCallSign(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, IgmVCNViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	// End of modification.
	
	/*********************************************************************
	*
	* Method Name:			lookUpVoyageNo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpVoyageNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVoyageNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CALINVEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpTerminalOperator
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpTerminalOperator(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpTerminalOperator(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpMLO
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpMLO(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpMLO(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpMLO
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCarrierAgencyCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCarrierAgencyCd(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpDischargePort
	* Date of Creation:		21-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpDischargePort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpDischargePort(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUOMWt
	* Date of Creation:		21-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUOMWt(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOMWt(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUOMVol
	* Date of Creation:		21-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUOMVol(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOMVol(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	//LookUps ends
	
	//XML Upload starts
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		01-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Upload");
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		01-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				print various error messages on the screen.
	*
	********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((IGMAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			
			//following code has been modified by Prosenjit on 24.11.2012.
			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
				// Xml upload message modified by PROSENJIT on 24.08.2012.
				ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully");
				// End.
			}else {
				ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret1)[1]);
				ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Upload");
				return "upload";
			}
			//Procedure Call
						
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Upload");
			return "upload";
		}
		
		((IGMAction) actn).setBean(null);
		//return show(request,response,actn);
		return ControllerUtil.multiEntrySetForward(request, "add");
	}
	
	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	*
	********************************************************************/
	
	public Object procCall() {
		// TODO Auto-generated method stub
		try {
			
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CHPOI03')}");
				cs.execute();
				conn.close();
				return new String[] { "success",""};
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
				return new String[] { "err", e.getMessage() };
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}// End of Method.
	//XML Upload ends
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String chpoi03_document_number = request.getParameter("chpoi03_document_number_rs");
		String chpoi03_amendment_number = request.getParameter("chpoi03_amendment_number_rs");
		String igm_no = request.getParameter("igm_no_rs");
		String igm_date_s = request.getParameter("igm_date_rs");
		String imo_code_of_vessel = request.getParameter("imo_code_of_vessel_rs");
		String statusFlagDesc = request.getParameter("statusFlagDesc_rs");
		if(chpoi03_document_number == null)
		{
			chpoi03_document_number = "";
		}
		if(chpoi03_amendment_number == null)
		{
			chpoi03_amendment_number = "";
		}
		if(igm_no == null)
		{
			igm_no = "";
		}
		if(igm_date_s == null)
		{
			igm_date_s = "";
		}
		if(imo_code_of_vessel == null)
		{
			imo_code_of_vessel = "";
		}
		if(statusFlagDesc == null)
		{
			statusFlagDesc = "";
		}
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				chpoi03_document_number,
				chpoi03_amendment_number,
				igm_no,
				igm_date_s,
				imo_code_of_vessel,
				statusFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,IGMHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Application.IGM.Show");
		
		return "show"; // Forward name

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
	
	public IIGMSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IIGMSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ArrayList<CntCombo> getSameBottomCargoDesc() {
		return sameBottomCargoDesc;
	}

	public void setSameBottomCargoDesc(ArrayList<CntCombo> sameBottomCargoDesc) {
		this.sameBottomCargoDesc = sameBottomCargoDesc;
	}

	public ArrayList<CntCombo> getShipStoresDeclartionDesc() {
		return shipStoresDeclartionDesc;
	}

	public void setShipStoresDeclartionDesc(
			ArrayList<CntCombo> shipStoresDeclartionDesc) {
		this.shipStoresDeclartionDesc = shipStoresDeclartionDesc;
	}

	public ArrayList<CntCombo> getCrewListDesc() {
		return crewListDesc;
	}

	public void setCrewListDesc(ArrayList<CntCombo> crewListDesc) {
		this.crewListDesc = crewListDesc;
	}

	public ArrayList<CntCombo> getPassengerListDesc() {
		return passengerListDesc;
	}

	public void setPassengerListDesc(ArrayList<CntCombo> passengerListDesc) {
		this.passengerListDesc = passengerListDesc;
	}

	public ArrayList<CntCombo> getCrewEffectDeclarationDesc() {
		return crewEffectDeclarationDesc;
	}

	public void setCrewEffectDeclarationDesc(
			ArrayList<CntCombo> crewEffectDeclarationDesc) {
		this.crewEffectDeclarationDesc = crewEffectDeclarationDesc;
	}

	public ArrayList<CntCombo> getMaritimeDeclarationDesc() {
		return maritimeDeclarationDesc;
	}

	public void setMaritimeDeclarationDesc(
			ArrayList<CntCombo> maritimeDeclarationDesc) {
		this.maritimeDeclarationDesc = maritimeDeclarationDesc;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	

	public IGMHeaderEBean getBean() {
		return bean;
	}

	public void setBean(IGMHeaderEBean bean) {
		this.bean = bean;
	}

	public IGMCargoDetailEBean getCargoBean() {
		return cargoBean;
	}

	public void setCargoBean(IGMCargoDetailEBean cargoBean) {
		this.cargoBean = cargoBean;
	}

	public IGMContainerDetailEBean getContainerBean() {
		return containerBean;
	}

	public void setContainerBean(IGMContainerDetailEBean containerBean) {
		this.containerBean = containerBean;
	}
	public ArrayList<CntCombo> getSocFlagDesc() {
		return socFlagDesc;
	}

	public void setSocFlagDesc(ArrayList<CntCombo> socFlagDesc) {
		this.socFlagDesc = socFlagDesc;
	}

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	public ArrayList<CntCombo> getContainerStatusDesc() {
		return containerStatusDesc;
	}

	public void setContainerStatusDesc(ArrayList<CntCombo> containerStatusDesc) {
		this.containerStatusDesc = containerStatusDesc;
	}

	//Getter and Setter Methods created
	
	/*********************************************************************
	*
	* Method Name:			generateReport
	* Date of Creation:		31-JAN-2014
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report from Show Page.
	*
	********************************************************************/
	public String generateReport(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String pkArry[] = request.getParameter("pk").split(",");
		bean = new IGMHeaderEBean();
		bean.setChpoi03_document_number(pkArry[0]);
		bean.setChpoi03_amendment_number(pkArry[1]);
		return "reportFrmShowPage";
		}
	}
