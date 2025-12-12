package controller.vessel.master.rate;




import java.math.BigDecimal;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.rate.DetentionRateDetailEBean;
import model.vessel.master.rate.IRateSBeanGeneric;
import model.vessel.master.rate.RateEBean;
import model.vessel.master.rate.RecursiveDetentionDODEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class RecursiveDetentionAction extends CommonActionHandler{
	
	
	private DetentionRateDetailEBean bean;
	private RecursiveDetentionDODEBean detentionDODBean;

	private static final String  DOD_PAGE_NAME="Vessel.Master.Rate.Detention.Detail";
	private ArrayList<CntCombo> detentiondelFlagDesc;
	private ArrayList<CntCombo> detentionDODdelFlagDesc;
	
	public DetentionRateDetailEBean getBean() {
		return bean;
	}

	public void setBean(DetentionRateDetailEBean bean) {
		this.bean = bean;
	}

	public RecursiveDetentionDODEBean getDetentionDODBean() {
		return detentionDODBean;
	}

	public void setDetentionDODBean(RecursiveDetentionDODEBean detentionDODBean) {
		this.detentionDODBean = detentionDODBean;
	}

	public ArrayList<CntCombo> getDetentiondelFlagDesc() {
		return detentiondelFlagDesc;
	}

	public void setDetentiondelFlagDesc(ArrayList<CntCombo> detentiondelFlagDesc) {
		this.detentiondelFlagDesc = detentiondelFlagDesc;
	}

	public ArrayList<CntCombo> getDetentionDODdelFlagDesc() {
		return detentionDODdelFlagDesc;
	}

	public void setDetentionDODdelFlagDesc(
			ArrayList<CntCombo> detentionDODdelFlagDesc) {
		this.detentionDODdelFlagDesc = detentionDODdelFlagDesc;
	}

	private static final long serialVersionUID = 2191344865294699997L;
	IRateSBeanGeneric objLocalRemote = null;
	
	public RecursiveDetentionAction() {
		super();
		populateDropDown();
		objLocalRemote= getSBean();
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
		detentiondelFlagDesc = new ArrayList<CntCombo>();
		detentionDODdelFlagDesc = new ArrayList<CntCombo>();
		
		detentiondelFlagDesc.add(new CntCombo("N", "Yes"));
		detentiondelFlagDesc.add(new CntCombo("Y", "No")); 
		detentionDODdelFlagDesc.add(new CntCombo("N", "Yes"));
		detentionDODdelFlagDesc.add(new CntCombo("Y", "No")); 

		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IRateSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RateSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRateSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForDetentionDOD")) 
		{
			return validateDOD(request, response, actn, "edit");
		}
		
		
		return null;
	}
	
	private Object validateDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		
		boolean found = false;
		boolean notInRange=false;
		boolean nan =false;
		boolean wrongFormat =false;
		
		if (actn != null)
		{
			detentionDODBean = ((RecursiveDetentionAction) actn).getDetentionDODBean();
		}
        if(detentionDODBean!=null)
        {
        	/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
        	if (detentionDODBean.getRecur_deten_chrg_detl() == null || detentionDODBean.getRecur_deten_chrg_detl().length() <= 0) 
			{
				addFieldError("detentionDODBean.recur_deten_chrg_detl","Recursive Detention Detail is required.");
				found = true;
			}
        	        
        	// Date Validations:starts
        	
//        	if (detentionDODBean.getValid_from_s() == null || detentionDODBean.getValid_from_s().length() <= 0) 
//			{
//				addFieldError("detentionDODBean.valid_from_s","Valid From Date is required.");
//				found = true;
//			}
//        	if (detentionDODBean.getValid_upto_s() == null || detentionDODBean.getValid_upto_s().length() <= 0) 
//			{
//				addFieldError("detentionDODBean.valid_upto_s","Valid Upto Date is required.");
//				found = true;
//			}
//        	        	
//        	if((detentionDODBean.getValid_from_s().isEmpty()==false || detentionDODBean.getValid_from_s().length() > 0) && (detentionDODBean.getValid_upto_s().isEmpty()==false || detentionDODBean.getValid_upto_s().length() > 0))
//        	{
//        		
//        		if (detentionDODBean.getValid_from().after(
//        				detentionDODBean.getValid_upto())) {
//        			addFieldError(
//    						"detentionDODBean.valid_from_s",
//    						"Valid From Date should be before Valid Upto Date.");
//    				found = true;
//    			}
//        		
//        	}
        	        	
        	// Date Validations:ends
        	
        	
			/* ***************************************
			 * NON Mandatory Field Validation Starts 
			 * *************************************** */
        	if (detentionDODBean.getUnit_applicable_per().isEmpty() == false || detentionDODBean.getUnit_applicable_per().length() > 0) 
			{
				if(detentionDODBean.getUom_desc() == null || detentionDODBean.getUom_desc().length() <= 0)
				{
        		addFieldError("detentionDODBean.uom_desc"," UOM is required.");
				found = true;
				}
			}
			if( detentionDODBean.getRecur_deten_chrg_inr().isEmpty() == false || detentionDODBean.getRecur_deten_chrg_inr().length() > 0)
			{
				
				try
				{					
					BigDecimal av1 = new BigDecimal(detentionDODBean.getRecur_deten_chrg_inr());
					BigDecimal av2 = new BigDecimal("10000000000");
					if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

						notInRange = true;
					}
					//Check Format
					int size = detentionDODBean.getRecur_deten_chrg_usd().length();
				    int indexOfDecimalPt = detentionDODBean.getRecur_deten_chrg_inr().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) ) //|| detentionDODBean.getRecur_deten_chrg_inr().startsWith("0")
				    {
			    		wrongFormat = true;
				    }
					
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					ControllerUtil.setActiveTag(request, "1");
					addFieldError("detentionDODBean.recur_deten_chrg_inr","Recursive Detention Charge (INR) should be numeric.");
					found = true;
				}
				if(notInRange || wrongFormat)
				{
					ControllerUtil.setActiveTag(request, "1");
					addFieldError("detentionDODBean.recur_deten_chrg_inr","Recursive Detention Charge (INR) must be between 0 to 9999999999.99999");
					found = true;			
				}
			}// End of If Block.
			
			
			 notInRange=nan=false;
			 nan =false;
			 wrongFormat=false;
			 if( detentionDODBean.getRecur_deten_chrg_usd().isEmpty() == false || detentionDODBean.getRecur_deten_chrg_usd().length() > 0)
				{
					
					try
					{	
						BigDecimal av1 = new BigDecimal(detentionDODBean.getRecur_deten_chrg_usd());
						BigDecimal av2 = new BigDecimal("10000000000");
						if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

							notInRange = true;
						}
						//Check Format
						int size = detentionDODBean.getRecur_deten_chrg_usd().length();
					    int indexOfDecimalPt = detentionDODBean.getRecur_deten_chrg_usd().indexOf('.');
				    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| detentionDODBean.getRecur_deten_chrg_usd().startsWith("0")
					    {
				    		wrongFormat = true;
					    }
					}
					catch(Exception ne)
					{
						nan = true;
					}
					if(nan)
					{
						ControllerUtil.setActiveTag(request, "1");
						addFieldError("detentionDODBean.recur_deten_chrg_usd","Recursive Detention Charge (USD) should be numeric.");
						found = true;
					}
					if(notInRange || wrongFormat)
					{
						ControllerUtil.setActiveTag(request, "1");
						addFieldError("detentionDODBean.recur_deten_chrg_usd","Recursive Detention Charge (USD) must be between 0 to 9999999999.99999");
						found = true;			
					}
				}// End of If Block.
				
				
			
						 nan =false;
						 
						 if( detentionDODBean.getUnit_applicable_per().isEmpty() == false || detentionDODBean.getUnit_applicable_per().length() > 0)
							{
								
								try
								{					
									Integer.parseInt(detentionDODBean.getUnit_applicable_per());
								}
								catch(Exception ne)
								{
									nan = true;
								}
								if(nan)
								{
									ControllerUtil.setActiveTag(request, "1");
									addFieldError("detentionDODBean.unit_applicable_per","Per Qty should be numeric.");
									found = true;			
								}
							}// End Of If Block.
        	
        }
		
		if (found)
		{	
			try {
				
				String gridIds[]={"RecursiveDetentionRateDetail_grid_id"};
				String ebeanClassName[]={RecursiveDetentionDODEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "1");
			ControllerUtil.setPageName(request, DOD_PAGE_NAME);
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	/*********************************************************************
	*
	* Method Name:			openDofD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open DOD page
	*
	********************************************************************/

	
	public String openDofD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		bean = (DetentionRateDetailEBean) ControllerUtil.multiEntryOpenDofD(request,
				DetentionRateDetailEBean.class.getName(), bean, actn, "DetentionRateDetail_grid_id",
				"RecursiveDetentionRateDetail_grid_id");
		((RecursiveDetentionAction) actn).setBean(bean);

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		
		String closerflag=(String)request.getSession().getAttribute("flag");
		bean.setCloser_flag(closerflag);
		String copyrow=(String)request.getSession().getAttribute("COPYROW");				
		if(copyrow==null||copyrow.equals("null"))
		{
			if(closerflag==null ||closerflag.trim().equals(""))
			{
				// do nothing  // same work control goes to : execute line:code1 //common for copy row and edit
			}
			else
			if(closerflag.trim().equals("Y"))
			{
				ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
						"use by other Vessel Applications");
			//	request.getSession().setAttribute("SaveButton", "disabled");
			//	ControllerUtil.enableViewMode(request);
			
			}
			
			
		}
		else if(copyrow.equals("copyrow"))
		{
			if(closerflag==null ||closerflag.trim().equals(""))
			{
				// do nothing  // same work control goes to : execute line:code1 //common for copy row and edit
			}
			else
			if(closerflag.trim().equals("Y") || closerflag.trim().equals("N"))
			{
				bean.setCloser_flag("");
			}
		}
		
		
		//--------------------------------------------------------------------
		//code1:---------------

		if (bean.getRecursiveDetentionDODEBean() != null) 
		{
			@SuppressWarnings("rawtypes")
			ArrayList sub_list = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(bean.getRecursiveDetentionDODEBean()
							.toArray(), RecursiveDetentionDODEBean.class.getName());
			if(sub_list==null) 
			{
				ControllerUtil.setShowPageGridData(request,"RecursiveDetentionRateDetail_grid_id",bean.getRecursiveDetentionDODEBean().toArray(),RecursiveDetentionDODEBean.class.getName());
			}
			else{	   
						for(int i=0;i<sub_list.size();i++){
							
							RecursiveDetentionDODEBean detentionDoDBean =(RecursiveDetentionDODEBean)sub_list.get(i); 
							Object UOMcd = detentionDoDBean.getUom_cd();
							if(UOMcd==null || UOMcd.equals(""))
							{
								detentionDoDBean.setUom_desc("");
							}
							else{
						            String uom_Desc = (String)objLocalRemote.getUOMname(UOMcd);
						            detentionDoDBean.setUom_desc(uom_Desc);
								}
							
						}
			
				}
			
			
			ControllerUtil.setShowPageGridData(request,"RecursiveDetentionRateDetail_grid_id",bean.getRecursiveDetentionDODEBean().toArray(),RecursiveDetentionDODEBean.class.getName());
			
			ControllerUtil.multiEntryArrangeAll("RecursiveDetentionRateDetail_grid_id", request,
					sub_list, actn);// M.E. ************************
		}
		//ControllerUtil.enableViewMode(request);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForDetentionDOD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForDetentionDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		String savebutton=(String)request.getSession().getAttribute("SaveButton");
		if(savebutton.equals("disabled"))
		{
			   String[] gridId={"RecursiveDetentionRateDetail_grid_id"};
			   String[] ebeanClassName={RecursiveDetentionDODEBean.class.getName()};
			   ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
			   ((RecursiveDetentionAction) actn).setDetentionDODBean(null);
				ControllerUtil.setActiveTag(request, "1");
				ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
						"use by other Vessel Applications");
				ControllerUtil.setPageName(request, DOD_PAGE_NAME);
				return "edit";//M.E.
		}
		
		detentionDODBean = ((RecursiveDetentionAction) actn).getDetentionDODBean();
		
		@SuppressWarnings("rawtypes")
		ArrayList subList = ControllerUtil.multiEntryCollectAll("RecursiveDetentionRateDetail_grid_id",request);
		
		bean = ((RecursiveDetentionAction) actn).getBean();
		if(bean.getDel_flag()==null || bean.getDel_flag().equals("N")|| bean.getDel_flag().equals(""))
		{
			
			
			String[] otherGridIds=null;
			String[] otherEBeans=null;
				
			ControllerUtil.multiEntryAddEdit(actn,detentionDODBean,"RecursiveDetentionRateDetail_grid_id",request,
					RecursiveDetentionDODEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
			
			((RecursiveDetentionAction) actn).setDetentionDODBean(null);
			ControllerUtil.setActiveTag(request, "1");
		}
		else if(bean.getDel_flag().equals("Y"))
		{
//			ControllerUtil.setPageErrorMessage(request, "New/Existing services cannot be added/activated untill Service Type"
//					+ bean.getService_type_desc() +"is Active. Please Activate it first" );	
			if(detentionDODBean.getDel_flag().equals("Y"))
			{
				String[] otherGridIds=null;
				String[] otherEBeans=null;
					
				ControllerUtil.multiEntryAddEdit(actn,detentionDODBean,"RecursiveDetentionRateDetail_grid_id",request,
						RecursiveDetentionDODEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
				
				((RecursiveDetentionAction) actn).setDetentionDODBean(null);
				ControllerUtil.setActiveTag(request, "1");
				return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
			ControllerUtil.setActiveTag(request, "0");
			addFieldError("bean.del_flag","New/Existing Recursive Detention Rate cannot be added/activated untill this Detention Rate is Active.Please Activate it first from main Detention detail page");
		   ((RecursiveDetentionAction) actn).setDetentionDODBean(null);
		   ControllerUtil.setShowPageGridData(request, "RecursiveDetentionRateDetail_grid_id", subList, RecursiveDetentionDODEBean.class.getName());
		}
		
//		ControllerUtil.multiEntryAddEdit(actn, detentionDODBean,"RecursiveDetentionRateDetail_grid_id", request,
//				null,null,null,null);// M.E.
//		
//		
//		((RecursiveDetentionAction) actn).setDetentionDODBean(null);
		

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		return "edit";
	}

	/*********************************************************************
	*
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Container DOD page
	*
	********************************************************************/

	public String onGridClickRecursiveDetentionDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((RecursiveDetentionAction) actn).getDetentionDODBean(), "RecursiveDetentionRateDetail_grid_id", "bean",
				"detentionDODBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		String savebutton=(String)request.getSession().getAttribute("SaveButton");
		if(savebutton.equals("disabled"))
			ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
					"use by other Vessel Applications");
		return "edit";// ME
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			done
	* Date of Creation:		08--2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add/edit a record in DataBase.
	*
	********************************************************************/
	
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryCloseDofD("DetentionRateDetail_grid_id", "RecursiveDetentionRateDetail_grid_id",
				DetentionRateDetailEBean.class.getName(), RecursiveDetentionDODEBean.class.getName(),
				"recursiveDetentionDODEBean", request);
		return "parent";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-JUL-2011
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
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);

		if (ret != null) {
			for(int i=0;i<ret.size();i++)
			{
				RateEBean rateEBean = (RateEBean)ret.get(i);
				Object servicecd = rateEBean.getService_cd();
				if(servicecd==null)
				{
					rateEBean.setService_desc("");
				}
				else{
						String service_Desc = (String)objLocalRemote.getServicename(servicecd);
						rateEBean.setService_desc(service_Desc);
					}
				
			}
			ControllerUtil.setShowPageGridData(request,null,ret,RateEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Vessel.Master.Rate.Show");
		return "show"; // Forward name

	}
	
	/*******************************************************************************
	 ************************* DETAIL LOOK UP*********************	
	 ************************* RECURSIVE DETENTION RATE MASTER ************************
	 ********************************************************************************/
	
	
	/*********************************************************************
	*
	* Method Name:			lookupUOMDetentionDOD
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupUOMDetentionDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="UOMDetentionDOD";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUomLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, RecursiveDetentionDODEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
}
