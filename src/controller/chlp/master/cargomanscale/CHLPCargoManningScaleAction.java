/*********************************************************************
*
* File Name:				CHLPCargoManningScaleAction.java
* Date of Creation:		    18-MAY-2012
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
package controller.chlp.master.cargomanscale;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.chlp.master.cargomanscale.CHLPCargoManningScaleDetailEBean;
import model.chlp.master.cargomanscale.CHLPCargoManningScaleHeaderEBean;
import model.chlp.master.cargomanscale.ICHLPCargoManningScaleSBeanGeneric;
import model.chlp.master.cargooperation.CHLPCargoOperationEBean;
import model.chlp.master.datum.CHLPCommodityDatumEBean;
import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.designation.CHLPDesignationVWEBean;


import model.portOperation.master.cargo.CargoEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.CHLPCombDesigViewEBean;

import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CHLPCargoManningScaleAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 846039530391745460L;
    
	ICHLPCargoManningScaleSBeanGeneric objLocalRemote = null;
	private CHLPCargoManningScaleHeaderEBean bean;
	private CHLPCargoManningScaleDetailEBean selectedCargoManningScaleDetailEBean;
	private ArrayList<CntCombo> actDeactFlagDesc; 
	private ArrayList<CntCombo> boardShoreTagDesc; 
//	private ArrayList<CntCombo> desc; 
//	private ArrayList<CntCombo> descType; 
	private final String ADD_PAGE = "CHD-Call Point Operation.Master.Cargo Manning Scale.Add";
	private final String EDIT_PAGE = "CHD-Call Point Operation.Master.Cargo Manning Scale.Edit";	

	/**
	 * 
	 */
	public CHLPCargoManningScaleAction() {
		// TODO Auto-generated constructor stub
		super();
		objLocalRemote = getSBean();
		populateDropDown();	
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	public String populateDropDown() {
		actDeactFlagDesc = new ArrayList<CntCombo>();
		boardShoreTagDesc = new ArrayList<CntCombo>();
//		desc = new ArrayList<CntCombo>();
//		descType = new ArrayList<CntCombo>();
		
		actDeactFlagDesc.add(new CntCombo("N", "Yes"));
		actDeactFlagDesc.add(new CntCombo("Y", "No"));
		
//		desc.add(new CntCombo("N", "No"));
//		desc.add(new CntCombo("Y", "Yes"));		
		
		boardShoreTagDesc.add(new CntCombo("N", "On Board"));
		boardShoreTagDesc.add(new CntCombo("S", "On Shore"));
		
//		descType.add(new CntCombo("N", "NO NEED"));
//		descType.add(new CntCombo("V", "VESSEL"));
//		descType.add(new CntCombo("I", "INDENT"));
//		descType.add(new CntCombo("G", "GANG"));

		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		18-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.master.cargomanscale.ICHLPCargoManningScaleSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICHLPCargoManningScaleSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPCargoManningScaleSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHLPCargoManningScaleSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		18-May-2012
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
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry[0]);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPCargoManningScaleHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "CHD-Call Point Operation.Master.Cargo Manning Scale.Show");
		return "show"; // Forward name

	}	

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		18-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		18-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

		if (actn != null) {
			bean = ((CHLPCargoManningScaleAction) actn).getBean();
		}
		
		// Cargo Manning Scale Detail
		@SuppressWarnings("rawtypes")
		ArrayList manScaleDetailList = ControllerUtil.multiEntryCollectAll("cargomanscale_grid_id",request);// M.E. ************************
		bean.setManScaleDetail(manScaleDetailList);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {
				 sesInfo.getUserInfo().getUser_id()
				   };		

		ControllerUtil.setAuditInfo(request, bean);
		
		bean.setCreated_by(obArry[0]);
		bean.setCreated_on(new Date());
		
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("duplicate"))
		{
			ControllerUtil.setPageErrorMessage(request,
					"The specified Cargo Manning Type already exists : "+ ((Object[]) ret)[1]);
		} else if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Cargo Manning Scale Details Added Successfully");
		} else {
			if(((String[])ret)[1].startsWith("org.hibernate.NonUniqueObjectException: a different object with the same identifier value was already associated with the session:")){
				ControllerUtil.setPageErrorMessage(request, "Duplicate :"
						+ "Same Designation for Same Board/Shore Tag For a particular Manning Cargo Type could not be Added!");
			}else{
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);	
			}
			ControllerUtil.setPageName(request, ADD_PAGE);
			return "add";
		}
		
		ControllerUtil.multiEntryClean(request);
		((CHLPCargoManningScaleAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE);
		return show( request,
				 response, actn); // Forward name
	}	

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		if(pkValArry.length > 0)
//		{
//			int i = 0;
//			while (stPkValues.hasMoreTokens())
//				pkValArry[i++] = stPkValues.nextToken();
//		}
		if(strPK.equals(""))
		{
			strPK = bean.getManning_scale_id();
		}		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		CHLPCargoManningScaleHeaderEBean ret = (CHLPCargoManningScaleHeaderEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((CHLPCargoManningScaleAction) actn).setBean(ret);			
		}
		
		@SuppressWarnings("rawtypes")
		ArrayList manScaleDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getManScaleDetail().toArray(), CHLPCargoManningScaleDetailEBean.class.getName());
		
		ret.setManScaleDetail(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"cargomanscale_grid_id",manScaleDetailList,CHLPCargoManningScaleDetailEBean.class.getName());
			((CHLPCargoManningScaleAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("cargomanscale_grid_id", request, manScaleDetailList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		18-May-2012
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
			bean = ((CHLPCargoManningScaleAction) actn).getBean();
		}
		
		String[] pkValArry = new String[1];
		pkValArry[0] = bean.getManning_scale_id();
		
		CHLPCargoManningScaleHeaderEBean oldBean = (CHLPCargoManningScaleHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Cargo Manning Scale Details
		
		ArrayList manScaleDetailList = ControllerUtil.multiEntryCollectAll("cargomanscale_grid_id",request);// M.E. ************************
		bean.setManScaleDetail(manScaleDetailList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Cargo Manning Scale Details Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}

	/*********************************************************************
	 * 
	 * Method Name: 			lookupDesignation
	 * Date of Creation:        18-MAY-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Designation.
	 * 
	 ********************************************************************/
	public String lookupDesignation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateDesignationLookup();		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CHLPDesignationVWEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	/*********************************************************************
	 * 
	 * Method Name: 			lookupCargoType
	 * Date of Creation:        09-AUG-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Cargo Code Description.
	 * 
	 ********************************************************************/
	public String lookupCargoType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateCargoTypeLookup();		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CargoEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	/*********************************************************************
	 * 
	 * Method Name: 			lookupReliever
	 * Date of Creation:        22-AUG-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Combination of Reliever.
	 * 
	 ********************************************************************/
	public String lookupReliever(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateRelieverLookup();		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CHLPCombDesigViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	/*********************************************************************
	 * 
	 * Method Name: 			lookupCargoOperationType
	 * Date of Creation:        27-AUG-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Cargo Operation Description.
	 * 
	 ********************************************************************/
	@SuppressWarnings("unchecked")
	public String lookupCargoOperationType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCargoOperationLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPCargoOperationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForCargoManScaleDetailsOnAddPage
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Cargo Manning Scale Details Tab of Add Page.
	*
	********************************************************************/
	public String onOkClickForCargoManScaleDetailsOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		String ret = onOkClickForCargoManScaleDetails(request,response,actn,"add");
		if(request.getSession().getAttribute("gridFlag") != null){
		request.getSession().removeAttribute("gridFlag");
		}
		return ret;
		
	}

	/*********************************************************************
	*
	* Method Name:			onOkClickForCargoManScaleDetailsOnEditPage
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Cargo Manning Scale Details Tab of Edit Page.
	*
	********************************************************************/
	public String onOkClickForCargoManScaleDetailsOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onOkClickForCargoManScaleDetails(request,response,actn,"edit");
		return ret;
		
	}

	/*********************************************************************
	*
	* Method Name:			onOkClickForCargoManScaleDetails
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForCargoManScaleDetailsOnAddPage() and onOkClickForCargoManScaleDetailsOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	private String onOkClickForCargoManScaleDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn, String page) throws Exception {

		selectedCargoManningScaleDetailEBean = ((CHLPCargoManningScaleAction) actn).getSelectedCargoManningScaleDetailEBean();
		ArrayList<CHLPCargoManningScaleDetailEBean> manScaleDetailList = ControllerUtil.multiEntryCollectAll("cargomanscale_grid_id",request);// M.E. ************************
		if(manScaleDetailList.size() > 0){
		for(CHLPCargoManningScaleDetailEBean detailBean : manScaleDetailList){
			   if(page.equalsIgnoreCase("add")){
					if(detailBean.getManning_scale_id() == null)
					{
					   if(request.getSession().getAttribute("gridFlag") == null ){
						if((detailBean.getDesignation_id().equals(selectedCargoManningScaleDetailEBean.getDesignation_id()))
								&& (detailBean.getBoard_shore_tag().equals(selectedCargoManningScaleDetailEBean.getBoard_shore_tag()))){
							ControllerUtil.setActiveTag(request, "0");
							addFieldError("selectedCargoManningScaleDetailEBean.board_shore_tag","New/Existing Cargo Manning Scale details cannot be updated with Duplicate Record");
						   ((CHLPCargoManningScaleAction) actn).setSelectedCargoManningScaleDetailEBean(null);
							return add(request,response,actn);
						}
					   }
					}
			   }		
            else if(page.equalsIgnoreCase("edit")){			
			if(selectedCargoManningScaleDetailEBean.getManning_scale_id().equalsIgnoreCase(""))
			{
				if((detailBean.getDesignation_id().equals(selectedCargoManningScaleDetailEBean.getDesignation_id()))
						&& (detailBean.getBoard_shore_tag().equals(selectedCargoManningScaleDetailEBean.getBoard_shore_tag()))){
					ControllerUtil.setActiveTag(request, "0");
					addFieldError("selectedCargoManningScaleDetailEBean.board_shore_tag","New/Existing Cargo Manning Scale details cannot be updated with Duplicate Record");
				   ((CHLPCargoManningScaleAction) actn).setSelectedCargoManningScaleDetailEBean(null);
					return edit(request,response,actn);			   
				}
			}
		}	   
		}
	   }
		
		bean = ((CHLPCargoManningScaleAction) actn).getBean();
		if(bean.getAct_deact_flag()==null || bean.getAct_deact_flag().equals("N"))
		{
			String[] otherGridIds = null;
			String[] otherEBeans = null;
				
			ControllerUtil.multiEntryAddEdit(actn,selectedCargoManningScaleDetailEBean,"cargomanscale_grid_id",request,
					CHLPCargoManningScaleDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
			
			((CHLPCargoManningScaleAction) actn).setSelectedCargoManningScaleDetailEBean(null);
			ControllerUtil.setActiveTag(request, "1");
		}
		else if(bean.getAct_deact_flag().equals("Y"))
		{
			if(selectedCargoManningScaleDetailEBean.getAct_deact_flag().equals("Y"))
			{
				String[] otherGridIds = null;
				String[] otherEBeans = null;
					
				ControllerUtil.multiEntryAddEdit(actn,selectedCargoManningScaleDetailEBean,"cargomanscale_grid_id",request,
						CHLPCargoManningScaleDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
				
				((CHLPCargoManningScaleAction) actn).setSelectedCargoManningScaleDetailEBean(null);
				ControllerUtil.setActiveTag(request, "1");
				return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
			ControllerUtil.setActiveTag(request, "0");
			addFieldError("bean.act_deact_flag","New/Existing Cargo Manning Scale details cannot be added/activated untill this Cargo Manning Type is Active.Please Activate it first");
		   ((CHLPCargoManningScaleAction) actn).setSelectedCargoManningScaleDetailEBean(null);
			return edit(request,response,actn);
		}
						
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}

	/*********************************************************************
	*
	* Method Name:			onGridClickForCargoManScaleDetailsOnAddPage
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Cargo Manning Scale Details Tab of Add Page.
	*
	********************************************************************/
	
	public String onGridClickForCargoManScaleDetailsOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		request.getSession().setAttribute("gridFlag", "Y");
		String ret = onGridClickForCargoManScaleDetails(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForCargoManSclaeDetailsOnEditPage
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Cargo Manning Scale Details Tab of Edit Page.
	*
	********************************************************************/
	public String onGridClickForCargoManScaleDetailsOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForCargoManScaleDetails(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForCargoManScaleDetails
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForCargoManScaleDetailsOnAddPage() and onGridClickForCargoManScaleDetailsOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	public String onGridClickForCargoManScaleDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((CHLPCargoManningScaleAction)actn).getSelectedCargoManningScaleDetailEBean(), "cargomanscale_grid_id", "bean", "selectedCargoManningScaleDetailEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String manScaleId = ((CHLPCargoManningScaleAction)actn).getSelectedCargoManningScaleDetailEBean().getManning_scale_id();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = manScaleId;	
		
		if((manScaleId != null && manScaleId.length() > 0))
		 {
			CHLPCargoManningScaleHeaderEBean ret = (CHLPCargoManningScaleHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"cargomanscale_grid_id"};
		String[] ebeanClassName={CHLPCargoManningScaleDetailEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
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

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		String vTask = (String) request.getParameter("task");

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.equals("onOkClickForCargoManScaleDetailsOnAddPage")) 
		{
			return validateCargoManningScaleDetailForAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}		
		
		if (vTask != null && vTask.equals("onOkClickForCargoManScaleDetailsOnEditPage"))
		{
			return validateCargoManningScaleDetailForAddEdit(request, response, atn, "edit");
		}		
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Cargo Manning Scale Details.  
	*
	********************************************************************/
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, nan;
		
		if (actn != null)
		{
			bean = ((CHLPCargoManningScaleAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Manning Cargo Type' Field validation Starts */
			if (bean.getCargoDesc() == null || bean.getCargoDesc().length() <= 0) {
				addFieldError("bean.cargoDesc","Type of Cargo is required.");
				found = true;
			}
			/* 'Manning Cargo Type' Field validation Ends */
			
			/* 'Datum' Field validation Starts */
//			if (bean.getDatum() == null || bean.getDatum().length() <= 0) {
//				addFieldError("bean.datum","Datum is required.");
//				found = true;
//			}			
//			nan = false;
//			if(bean.getDatum().isEmpty()== false || bean.getDatum().length() > 0){
//			try
//			{					
//				Integer.parseInt(bean.getDatum());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("bean.datum","Datum should be Numeric.");
//				found = true;			
//			}						
//		  }
			/* 'Datum' Field validation Starts */
		}	
			
			//************************************************
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		if(!found)
		{
			@SuppressWarnings("rawtypes")
			ArrayList cargomanscaleDetailList = ControllerUtil.multiEntryCollectAll("cargomanscale_grid_id",request);// M.E. ************************
			if(cargomanscaleDetailList.size() <= 0) 
			{
				try {
					ControllerUtil.setPageErrorMessage(request, "Can't Submit, First Enter Cargo Manning Scale Details");
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
									
				ControllerUtil.setActiveTag(request, "1");
				found = true;
			}
		}				
		if (found)
		{		
			String[] gridIds={"cargomanscale_grid_id"};
			String[] ebeanClassName={CHLPCargoManningScaleDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
			}			
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateCargoManningScaleDetailForAddEdit
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add and Edit Page of Detail of Cargo Manning Scale Details.
	*
	********************************************************************/
	private Object validateCargoManningScaleDetailForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false, nan;
		
		if (actn != null)
		{
			selectedCargoManningScaleDetailEBean = ((CHLPCargoManningScaleAction) actn).getSelectedCargoManningScaleDetailEBean();
		}

		if (selectedCargoManningScaleDetailEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			/* 'Designation' Field validation Starts */
			if (selectedCargoManningScaleDetailEBean.getDesignation_name() == null || selectedCargoManningScaleDetailEBean.getDesignation_name().length() <= 0) {
				addFieldError("selectedCargoManningScaleDetailEBean.designation_name","Designation is required.");
				found = true;
			}
            /* 'Designation' Field validation Ends */	

			/* 'Min Strength' Field validation Starts */
//			nan = false;
//			if(selectedCargoManningScaleDetailEBean.getMin_strength().isEmpty()== false || selectedCargoManningScaleDetailEBean.getMin_strength().length() > 0){
//			try
//			{					
//				Integer.parseInt(selectedCargoManningScaleDetailEBean.getMin_strength());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("selectedCargoManningScaleDetailEBean.min_strength","Min Strength should be Numeric.");
//				selectedCargoManningScaleDetailEBean.setMin_strength(null);
//				found = true;			
//			}else{
//				if(selectedCargoManningScaleDetailEBean.getMax_strength().isEmpty()== false || selectedCargoManningScaleDetailEBean.getMax_strength().length() > 0){
//					if(Integer.parseInt(selectedCargoManningScaleDetailEBean.getMax_strength()) <= Integer.parseInt(selectedCargoManningScaleDetailEBean.getMin_strength())){
//						addFieldError("selectedCargoManningScaleDetailEBean.min_strength","Min Strength should be less than Max Strength.");
//						found = true;			
//					}
//				}
//			}
//		  }
			/* 'Min Strength' Field validation Starts */

			/* 'Max Strength' Field validation Starts */
			nan = false;
			if(selectedCargoManningScaleDetailEBean.getMax_strength().isEmpty()== false || selectedCargoManningScaleDetailEBean.getMax_strength().length() > 0){
			try
			{					
				Integer.parseInt(selectedCargoManningScaleDetailEBean.getMax_strength());
			}
			catch(Exception ne)
			{
				nan = true;				
			}
			if(nan)
			{
				addFieldError("selectedCargoManningScaleDetailEBean.max_strength","Max Strength should be Numeric.");
				selectedCargoManningScaleDetailEBean.setMax_strength(null);
				found = true;			
			}
//			else{
//				if(selectedCargoManningScaleDetailEBean.getMin_strength().isEmpty()== false || selectedCargoManningScaleDetailEBean.getMin_strength().length() > 0){
//					if(Integer.parseInt(selectedCargoManningScaleDetailEBean.getMax_strength()) <= Integer.parseInt(selectedCargoManningScaleDetailEBean.getMin_strength())){
//						addFieldError("selectedCargoManningScaleDetailEBean.max_strength","Max Strength should be more than Min Strength.");
//						found = true;			
//					}
//				}
//			}						
		  }
			/* 'Max Strength' Field validation Starts */

			
			/* 'Employee Strength' Field validation Starts */
//			nan = false;
//			if(selectedCargoManningScaleDetailEBean.getEmp_strength().isEmpty()== false || selectedCargoManningScaleDetailEBean.getEmp_strength().length() > 0){
//			try
//			{					
//				Integer.parseInt(selectedCargoManningScaleDetailEBean.getEmp_strength());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("selectedCargoManningScaleDetailEBean.emp_strength","Employee Strength should be Numeric.");
//				found = true;			
//			}						
//		  }
			/* 'Employee Strength' Field validation Starts */
			
			/* 'Per' Field validation Starts */
//			nan = false;
//			if(selectedCargoManningScaleDetailEBean.getPer().isEmpty()== false || selectedCargoManningScaleDetailEBean.getPer().length() > 0){
//			try
//			{					
//				Integer.parseInt(selectedCargoManningScaleDetailEBean.getPer());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("selectedCargoManningScaleDetailEBean.per","Per Filed should be Numeric.");
//				found = true;			
//			}						
//		  }
			/* 'Per' Field validation Starts */
			

			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		  }
		
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"cargomanscale_grid_id"};
			String[] ebeanClassName={CHLPCargoManningScaleDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
			}
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/**
	 * @return the bean
	 */
	public CHLPCargoManningScaleHeaderEBean getBean() {
		return bean;
	}

	/**
	 * @param bean the bean to set
	 */
	public void setBean(CHLPCargoManningScaleHeaderEBean bean) {
		this.bean = bean;
	}

	/**
	 * @return the selectedCargoManningScaleDetailEBean
	 */
	public CHLPCargoManningScaleDetailEBean getSelectedCargoManningScaleDetailEBean() {
		return selectedCargoManningScaleDetailEBean;
	}

	/**
	 * @param selectedCargoManningScaleDetailEBean the selectedCargoManningScaleDetailEBean to set
	 */
	public void setSelectedCargoManningScaleDetailEBean(
			CHLPCargoManningScaleDetailEBean selectedCargoManningScaleDetailEBean) {
		this.selectedCargoManningScaleDetailEBean = selectedCargoManningScaleDetailEBean;
	}

	/**
	 * @return the actDeactFlagDesc
	 */
	public ArrayList<CntCombo> getActDeactFlagDesc() {
		return actDeactFlagDesc;
	}

	/**
	 * @param actDeactFlagDesc the actDeactFlagDesc to set
	 */
	public void setActDeactFlagDesc(ArrayList<CntCombo> actDeactFlagDesc) {
		this.actDeactFlagDesc = actDeactFlagDesc;
	}

	/**
	 * @return the boardShoreTagDesc
	 */
	public ArrayList<CntCombo> getBoardShoreTagDesc() {
		return boardShoreTagDesc;
	}

	/**
	 * @param boardShoreTagDesc the boardShoreTagDesc to set
	 */
	public void setBoardShoreTagDesc(ArrayList<CntCombo> boardShoreTagDesc) {
		this.boardShoreTagDesc = boardShoreTagDesc;
	}

	/**
	 * @return the desc
	 */
//	public ArrayList<CntCombo> getDesc() {
//		return desc;
//	}

	/**
	 * @param desc the desc to set
	 */
//	public void setDesc(ArrayList<CntCombo> desc) {
//		this.desc = desc;
//	}

	/**
	 * @return the descType
	 */
//	public ArrayList<CntCombo> getDescType() {
//		return descType;
//	}

	/**
	 * @param descType the descType to set
	 */
//	public void setDescType(ArrayList<CntCombo> descType) {
//		this.descType = descType;
//	}
	
}
