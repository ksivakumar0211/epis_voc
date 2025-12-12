package controller.vessel.transaction.miscellaneousCharges;

import java.text.DateFormat;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.transaction.miscellaneousCharges.IMiscellaneousChargesSBeanGeneric;
import model.vessel.transaction.miscellaneousCharges.MiscellaneousChargesDetailEBean;
import model.vessel.transaction.miscellaneousCharges.MiscellaneousChargesEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class MiscellaneousChargesAction extends CommonActionHandler{
	
private static final long serialVersionUID = 1L;
    
	IMiscellaneousChargesSBeanGeneric objLocalRemote = null;
	private MiscellaneousChargesEBean bean;
	private MiscellaneousChargesDetailEBean detailBean;
	
	
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Miscellaneous Charges.Add";
    private static final String EDIT_PAGE_NAME="Vessel.Transaction.Miscellaneous Charges.Edit";
   	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Miscellaneous Charges.Show";	
	
	private ArrayList<CntCombo> billingmodeflaglist;
	private ArrayList<CntCombo> endorFlagList;
	private ArrayList<CntCombo> serviceTaxflaglist;
	private ArrayList<CntCombo> tdsSppliFlagDesc;
	
	

	public MiscellaneousChargesAction() {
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
	
	public String populateDropDown() 
	{	
	
		billingmodeflaglist = new ArrayList<CntCombo>();
		billingmodeflaglist.add(new CntCombo("E", "EDI"));
		billingmodeflaglist.add(new CntCombo("P", "PCS"));
		billingmodeflaglist.add(new CntCombo("S", "SAP"));
		
		endorFlagList = new ArrayList<CntCombo>();
		endorFlagList.add(new CntCombo("Y", "Yes"));
		endorFlagList.add(new CntCombo("N", "No"));
		
		serviceTaxflaglist = new ArrayList<CntCombo>();
		//serviceTaxflaglist.add(new CntCombo("", "--Select--"));
		serviceTaxflaglist.add(new CntCombo("N", "No"));
		serviceTaxflaglist.add(new CntCombo("Y", "Yes"));
		
		tdsSppliFlagDesc = new ArrayList<CntCombo>();
		tdsSppliFlagDesc.add(new CntCombo("Y", "Yes"));
		tdsSppliFlagDesc.add(new CntCombo("N", "No"));
	
		return null;
	}
	
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IMiscellaneousChargesSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("MiscellaneousChargesSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IMiscellaneousChargesSBeanGeneric) obj;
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.equals("onOkClickForMiscellaneousChargesDetailOnAddPage")) 
		{
			return validateMiscellaneousChargesDetailAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.equals("onOkClickForMiscellaneousChargesDetailOnEditPage")) 
		{
			return validateMiscellaneousChargesDetailAddEdit(request, response, actn, "edit");
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateMiscellaneousChargesDetailAddEdit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Validate the Add/Edit Page of MiscellaneousCharges Details. 
	*
	********************************************************************/
	
	//----------------------	Detail-----------------------------------------------
		private Object validateMiscellaneousChargesDetailAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		String chkFldErrMsg = null;	
  
		
		if (actn != null)
		{
			detailBean = ((MiscellaneousChargesAction) actn).getDetailBean();
		}

		if (bean != null) {
			
//commented as per instruction of Suvashis Da,because service cd is not in table //
			
//			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getServicedesc(),"Service","M");
//			if (chkFldErrMsg != null) {
//			addFieldError("detailBean.servicedesc",chkFldErrMsg);
//			found = true;
//			}
			
			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getAmt(),"","PF#10,2");
			if (chkFldErrMsg != null) {
			addFieldError("detailBean.amt",chkFldErrMsg);
			found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getSt_amt(),"Qty","PF#8,2");
			if (chkFldErrMsg != null) {
			addFieldError("detailBean.st_amt",chkFldErrMsg);
			found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getTot_amt(),"Qty","PF#10,2");
			if (chkFldErrMsg != null) {
			addFieldError("detailBean.tot_amt",chkFldErrMsg);
			found = true;
			}
// Priyanka Starts //
//////////////////////validation for "only one detail is allowed":starts ////////////////////////
			
	String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_MiscellaneousChargesDetail_grid_id");
	
	if(bean.getVessel_no()!= null)
	{				
	try {
	@SuppressWarnings("rawtypes")
	ArrayList dtlList = ControllerUtil.multiEntryCollectAll("MiscellaneousChargesDetail_grid_id",request);
	
	if(pageName.equals("add"))
	{
		if(lpk.equalsIgnoreCase("null"))
		{
			if(dtlList.size()>0)
			{
				ControllerUtil.setPageErrorMessage(request,"Can't Submit, Only One Detail Can be Submitted");
				ControllerUtil.setActiveTag(request, "0");
				found = true;
			}
		}
		
	}
	if(pageName.equals("edit"))
	{
		if(detailBean.getSrl_no()==null || detailBean.getSrl_no().length() <= 0)
			{
				ControllerUtil.setPageErrorMessage(request, "Can't Submit, Only One Detail Can be Submitted");
				ControllerUtil.setActiveTag(request, "0");
				found = true;
			}
		else
			{
				if(detailBean.getGl_code() == null || detailBean.getGl_code().length() <= 0)
				{
					ControllerUtil.setActiveTag(request, "0");
				}
			}
	}
	} catch (Exception e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
	}
	}
//////////////////////validation for "only one detail is allowed":ends ////////////////////////	
//Priyanka Ends //			

		}
			
			ControllerUtil.setActiveTag(request, "0");
			
			if (found)
			{		
				String[] gridId={"MiscellaneousChargesDetail_grid_id"};
				String[] ebeanClassName={MiscellaneousChargesDetailEBean.class.getName()};
				
				try {
					ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}			
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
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
		* Method Name:			validateAddEdit
		* Date of Creation:		20-APR-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				Validate the Add/Edit Page of MiscellaneousCharges. 
		*
		********************************************************************/
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		//boolean nan = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((MiscellaneousChargesAction) actn).getBean();
		}
		
		if(bean!=null)
		{
			if (bean.getBill_misc_dt_s() == null || bean.getBill_misc_dt_s().equals("") || bean.getBill_misc_dt_s().length() <= 0) 
			{
				addFieldError("bean.bill_misc_dt_s","Charge Date is required");
				found = true;
			}
			
			if (bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().length() <= 0) 
			{
				addFieldError("bean.vessel_no","Vessel No is required");
				found = true;
			}
			//commenting as per instruction of suvashis da because these are deleted from db //			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getTot_amt(),"Qty","PF#12,2");
//			if (chkFldErrMsg != null) {
//			addFieldError("bean.tot_amt",chkFldErrMsg);
//			found = true;
//			}
			//commenting as per instruction of suvashis da because these are deleted from db //			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getTot_st_amt(),"Qty","PF#10,2");
//			if (chkFldErrMsg != null) {
//			addFieldError("bean.tot_st_amt",chkFldErrMsg);
//			found = true;
//			}
			//commenting as per instruction of suvashis da because these are deleted from db //
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getGrant_tot_amt(),"Qty","PF#12,2");
//			if (chkFldErrMsg != null) {
//			addFieldError("bean.grant_tot_amt",chkFldErrMsg);
//			found = true;
//			}
			
		}
		
			
		
		if(bean.getBill_misc_dt_s().isEmpty()== false || bean.getBill_misc_dt_s().length()>0)
		{
			
			Date currentDate =new Date();
			Date beanDate=bean.getBill_misc_dt();
			
			DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy");
			String currentdate = datetime.format(currentDate);
			String beandate = datetime.format(beanDate);
			
			try {
				currentDate=(Date) datetime.parse(currentdate);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			try {
				beanDate =(Date) datetime.parse(beandate);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if (currentDate.after(
					beanDate)) {
    			addFieldError(
						"bean.bill_asst_dt_s",
						"Miscellaneous Date should be equal or greater than Current Date");
				found = true;
			}
		}
// priyanka starts:atleast one detail should be added //		
		if(bean.getVessel_no()!= null)
		{				
			try {
				@SuppressWarnings("rawtypes")
				ArrayList dtlList = ControllerUtil.multiEntryCollectAll("MiscellaneousChargesDetail_grid_id",request);
				
				if(dtlList.size() <= 0)
				{
					if(bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().trim().length() <= 0)
					{
						ControllerUtil.setActiveTag(request, "0");
					}
					else
					{
					   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Detail");
										
					   ControllerUtil.setActiveTag(request, "0");
					   found = true;
					}
				}
			}catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
// priyanka ends:atleast one detail should be added //				
		if (found)
		{	
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//				return (Object) new Object[] { "validateAdd", getFieldErrors() };
				return (Object) new Object[] { "add", getFieldErrors() };
			}	
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//				return (Object) new Object[] { "validateEdit", getFieldErrors() };
				return (Object) new Object[] { "edit", getFieldErrors() };
			}
			
		} 
		else
		{
			return null;
		}
	}

	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		
		if(actn != null)
		{
			bean=((MiscellaneousChargesAction) actn).getBean();
		}
		if(bean==null)
		{
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		
		MiscellaneousChargesEBean miscellaneousChargesEBean = new MiscellaneousChargesEBean();
		Date Currentdate =new Date();
		DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		String cuttentdatetime = datetime.format(Currentdate);
		miscellaneousChargesEBean.setBill_misc_dt_s(cuttentdatetime);
//		miscellaneousChargesEBean.setGrant_tot_amt("0.00");//commenting as per instruction of suvashis da because these are deleted from db //
//		miscellaneousChargesEBean.setTot_amt("0.00");//commenting as per instruction of suvashis da because these are deleted from db //
//		miscellaneousChargesEBean.setTot_st_amt("0.00");//commenting as per instruction of suvashis da because these are deleted from db //
		((MiscellaneousChargesAction) actn).setBean(miscellaneousChargesEBean);
		
		MiscellaneousChargesDetailEBean mcdBean = new MiscellaneousChargesDetailEBean();
		mcdBean.setAmt("0.00");
		mcdBean.setTot_amt("0.00");
		mcdBean.setTds("0.00");
		mcdBean.setSt_amt("0.00");
		mcdBean.setEdu_cess("0.00");
		mcdBean.setH_edu_cess("0.00");
	
		((MiscellaneousChargesAction) actn).setDetailBean(mcdBean);
		}
		else{
//			bean.setGrant_tot_amt("0.00");//commenting as per instruction of suvashis da because these are deleted from db //
//			bean.setTot_amt("0.00");//commenting as per instruction of suvashis da because these are deleted from db //
			((MiscellaneousChargesAction) actn).setBean(bean);
			
	     	}
		
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************;
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((MiscellaneousChargesAction) actn).getBean();
			
		}
		//Priyanka Added for ST_APPLI_FLAG :starts//
//		if(detailBean.getSt_appli_flag().equalsIgnoreCase("True"))
//		{
//			detailBean.setSt_appli_flag("Y");
//		}
//		else if (detailBean.getSt_appli_flag().equalsIgnoreCase("False"))
//		{
//			detailBean.setSt_appli_flag("N");
//		}
		//Priyanka Added for ST_APPLI_FLAG :ends//
		
//		Boolean flag= controller.util.ControllerUtil.multiEntryIsGridSpecificFieldEntryFound(request,"MiscellaneousChargesDetail_grid_id","st_amt");
//	    System.out.println(flag);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);

		
		ArrayList miscellaneousChargesDetailList = ControllerUtil.multiEntryCollectAll("MiscellaneousChargesDetail_grid_id",request);// M.E. ************************
//		if(miscellaneousChargesDetailList.size()!=0)
//		{
//			for(int i=0; i<miscellaneousChargesDetailList.size();i++)
//			{
//				MiscellaneousChargesDetailEBean mcdBean =(MiscellaneousChargesDetailEBean)miscellaneousChargesDetailList.get(i);
//			
//				if(mcdBean.getSt_appli_flag().equals("true"))
//				{
//					mcdBean.setSt_appli_flag("Y");
//				}
//				else if(mcdBean.getSt_appli_flag().equals("false"))
//				{
//					mcdBean.setSt_appli_flag("N");
//				}
//						
//			}
//		}		
		bean.setMiscellaneousChargesDetailEBean(miscellaneousChargesDetailList);
		
		
		
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		ControllerUtil.setAuditInfo(request, bean);
		
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Miscellaneous Charges Added Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		ControllerUtil.multiEntryClean(request);
		((MiscellaneousChargesAction) actn).setBean(null);

		return show(request,response,actn); // Forward name
	}
	
		
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		DecimalFormat decim = new DecimalFormat("#0.00");
		String strPK = (String) request.getParameter("pk");
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		if(pkValArry.length > 0)
//		{
//			int i = 0;
//			while (stPkValues.hasMoreTokens())
//				pkValArry[i++] = stPkValues.nextToken();
//		}
			
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		MiscellaneousChargesEBean ret = (MiscellaneousChargesEBean) objLocalRemote.getByPK(strPK);
		
	//Priyanka Added for ST_APPLI_FLAG :starts//
//		if(ret.getMiscellaneousChargesDetailEBean().get(0).getSt_appli_flag()!=null)
//		{
//			if(ret.getMiscellaneousChargesDetailEBean().get(0).getSt_appli_flag().equalsIgnoreCase("Y"))
//			{
//				ret.getMiscellaneousChargesDetailEBean().get(0).setSt_appli_flag("True");
//			}
//			else if (ret.getMiscellaneousChargesDetailEBean().get(0).getSt_appli_flag().equalsIgnoreCase("N"))
//			{
//				ret.getMiscellaneousChargesDetailEBean().get(0).setSt_appli_flag("False");
//			}
//		}
	//Priyanka Added for ST_APPLI_FLAG :ends//
		
//		String totstamt=ret.getTot_st_amt();//commenting as per instruction of suvashis da because these are deleted from db //
//		String totamt=ret.getTot_amt();//commenting as per instruction of suvashis da because these are deleted from db //
//		String grandtot=ret.getGrant_tot_amt();//commenting as per instruction of suvashis da because these are deleted from db //
		//commenting as per instruction of suvashis da because these are deleted from db //		
//		 Boolean flag= controller.util.ControllerUtil.multiEntryIsGridSpecificFieldEntryFound(request,"MiscellaneousChargesDetail_grid_id","st_amt");
//		 if(flag)
//		 {
//			 if(totstamt==null ||totstamt.length()<=0)
//			 {
//				 totstamt="0.00";
//			 }
//			 
//		 }
//		
//		if(totamt==null ||grandtot==null ||totamt.length()<=0||grandtot.length()<=0)
//		{
//			
//			totamt="0.00";
//			grandtot="0.00";
//		}
//		
//		if(totstamt!=null) // Priyanka Added
//			ret.setTot_st_amt(decim.format(Double.parseDouble(totstamt)));
//		ret.setTot_amt(decim.format(Double.parseDouble(totamt)));
//		ret.setGrant_tot_amt(decim.format(Double.parseDouble(grandtot)));
				
		if (actn != null)
		{
			((MiscellaneousChargesAction) actn).setBean(ret);			
		}
       
		
		
		String vesselNo = ret.getVessel_no();
		
		
		
		
		if(vesselNo==null)
		{
			ret.setVessel_name("");
			ret.setAgent("");
			ret.setMv_mt_flag("");
			ret.setGrt("");
			ret.setNrt("");
			ret.setLoa("");
			ret.setVoyagestatus("C");
			ret.setVcn("");
			
		}
		else{
			
				    ArrayList<Object> list = (ArrayList<Object>)objLocalRemote.getVesselNameAndMTMVFlagAgent(vesselNo);
                for(int i=0;list!=null && i<list.size();i++)
                {
                	Object[] obj =(Object[])list.get(i);
                	if(obj==null)
                	{
                		ret.setVessel_name("");
            			ret.setAgent("");
            			ret.setMv_mt_flag("");
            			ret.setGrt("");
            			ret.setNrt("");
            			ret.setLoa("");
            			ret.setVoyagestatus("C");
            			ret.setVcn("");
                	}
                	else
                	{
                		ret.setVessel_name(obj[0].toString());
            			ret.setMv_mt_flag(obj[1].toString());
            			ret.setAgent(obj[2].toString());
            			ret.setGrt(obj[3].toString());
            			ret.setNrt(obj[4].toString());
            			ret.setLoa(obj[5].toString());
            			ret.setVoyagestatus(obj[6].toString());
            			ret.setVcn(obj[7].toString());
                	}
               
                }

		}
			
		ArrayList miscellaneousChargesDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getMiscellaneousChargesDetailEBean().toArray(), MiscellaneousChargesDetailEBean.class.getName());
		if(miscellaneousChargesDetailList==null)
        {
        	ret.setMiscellaneousChargesDetailEBean(null);
        }
        else{ 
        if(miscellaneousChargesDetailList.size()!=0)
		{
			for(int i=0; i<miscellaneousChargesDetailList.size();i++)
			{
		
				MiscellaneousChargesDetailEBean mcdBean =(MiscellaneousChargesDetailEBean)miscellaneousChargesDetailList.get(i);
				
				String stamt=mcdBean.getSt_amt();
				String amt=mcdBean.getAmt();
				String tot=mcdBean.getTot_amt();
				
				 Boolean detailflag= controller.util.ControllerUtil.multiEntryIsGridSpecificFieldEntryFound(request,"MiscellaneousChargesDetail_grid_id","st_amt");
				 if(detailflag)
				 {
					 if(stamt==null ||stamt.length()<=0)
					 {
						 stamt="0.00";
					 }
					
				 }
				
				if(amt==null ||tot==null ||amt.length()<=0||tot.length()<=0)
				{
					
					amt="0.00";
					tot="0.00";
				}
// commented by priyanka because service_cd is deleted from table :starts//
				
//				if(stamt!=null) // Priyanka Added
//					mcdBean.setSt_amt(decim.format(Double.parseDouble(stamt)));
//				mcdBean.setAmt(decim.format(Double.parseDouble(amt)));
//				mcdBean.setTot_amt(decim.format(Double.parseDouble(tot)));
			    
//				String servicecd = mcdBean.getService_cd();
//				if(servicecd==null)
//				{
//					mcdBean.setServicedesc("");
//					//mcdBean.setServicetypedesc("");
//					mcdBean.setService_type_cd("");
//			
//				}
//				else{
//						ArrayList<Object> servicedetail = (ArrayList<Object>)objLocalRemote.getServiceDescription(servicecd);
//						 for(int j=0;servicedetail!=null && j<servicedetail.size();j++)
//			                {
//			                	Object[] obj =(Object[])servicedetail.get(j);
//			                	if(obj==null)
//			                	{
//			                		mcdBean.setServicedesc("");
//			                		//mcdBean.setServicetypedesc("");
//			        				mcdBean.setService_type_cd("");
//			                	}
//			                	else
//			                	{
//			                		
//			                		//mcdBean.setServicetypedesc(obj[0].toString());
//			        				mcdBean.setServicedesc(obj[0].toString());
//			        				mcdBean.setService_type_cd(obj[1].toString());
//			                	}
//			                } 
//						 
//				}

// commented by priyanka because service_cd is deleted from table :ends//
				//-----------------------------------------------------------------------------------
//				if(mcdBean.getSt_appli_flag()==null || mcdBean.getSt_appli_flag().trim().equals(""))
//				{
//					mcdBean.setSt_appli_flag("false");
//				}
//				else if(mcdBean.getSt_appli_flag().equals("N"))
//				{
//					mcdBean.setSt_appli_flag("false");
//				}
//				else if(mcdBean.getSt_appli_flag().equals("Y"))
//				{
//					mcdBean.setSt_appli_flag("true");
//				}
				
			}
			
		}
		ret.setMiscellaneousChargesDetailEBean(null);
        }
		
		

       if (ret != null) {
			
			
			ControllerUtil.setShowPageGridData(request,"MiscellaneousChargesDetail_grid_id",miscellaneousChargesDetailList,MiscellaneousChargesDetailEBean.class.getName());
			
		}
		ControllerUtil.multiEntryArrangeAll("MiscellaneousChargesDetail_grid_id", request, miscellaneousChargesDetailList,actn);// M.E. ************************
	
	           ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	           ControllerUtil.enableViewMode(request);// Priyanka Added  		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((MiscellaneousChargesAction) actn).getBean();
		}
		
		MiscellaneousChargesEBean oldBean = (MiscellaneousChargesEBean) objLocalRemote.getByPK(bean.getBill_misc_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		/********************************
		 * MULTI ENTRY START
		 *********************************/
//				
//		@SuppressWarnings("rawtypes")
//		ArrayList MiscellaneousChargesDetailList = ControllerUtil.multiEntryCollectAll("MiscellaneousChargesDetail_grid_id",request);// M.E. ************************
//		bean.setMiscellaneousChargesDetailEBean(MiscellaneousChargesDetailList);
		
		
		
		ArrayList miscellaneousChargesDetailList = ControllerUtil.multiEntryCollectAll("MiscellaneousChargesDetail_grid_id",request);// M.E. ************************
	
		if(miscellaneousChargesDetailList.size()!=0)
		{
			for(int i=0; i<miscellaneousChargesDetailList.size();i++)
			{
				MiscellaneousChargesDetailEBean mcdBean =(MiscellaneousChargesDetailEBean)miscellaneousChargesDetailList.get(i);
			
			//------------------------------------------------------------------------------------------------	
				if(mcdBean.getSt_appli_flag()==null)
				{
					mcdBean.setSt_appli_flag("N");
				}			
				if(mcdBean.getSt_appli_flag().equals("true"))
				{
					mcdBean.setSt_appli_flag("Y");
				}
				else if(mcdBean.getSt_appli_flag().equals("false"))
				{
					mcdBean.setSt_appli_flag("N");
				}
			
			}
		}
		
		bean.setMiscellaneousChargesDetailEBean(miscellaneousChargesDetailList);
	
		//---------------------------------------------------------------------------------
		
		
			
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			           ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		           ControllerUtil.setPageSuccessMessage(request,
							"Miscellaneous Charges Modified Successfully");
		      			
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
	
				ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForMiscellaneousChargesDetailOnAddPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Vessel Assessment Detail Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForMiscellaneousChargesDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		
		String ret = onOkClickForMiscellaneousChargesDetails(request,response,actn);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return ret;
		
	}	
	
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForMiscellaneousChargesDetailOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Vessel Assessment Detail Tab Detail  Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForMiscellaneousChargesDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		
		String ret = onOkClickForMiscellaneousChargesDetails(request,response,actn);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			getArrayListFromLinkedHashMap
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				to get value to arraylist from LinkedHashMap
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	private static ArrayList getArrayListFromLinkedHashMap(LinkedHashMap lmap) {
		ArrayList list = new ArrayList();
		if (lmap == null) {
			return list;
		}
		Iterator iter = lmap.keySet().iterator();
		while (iter.hasNext()) {
			list.add(lmap.get(iter.next()));
		}
		return list;
	}
	/*********************************************************************
	*
	* Method Name:			onOkClickForMiscellaneousChargesDetails
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForMiscellaneousChargesDetailOnAddPage() and onOkClickForMiscellaneousChargesDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	
	@SuppressWarnings("rawtypes")
	private String onOkClickForMiscellaneousChargesDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String stamt=null;
		String educess=null;
		String heducess=null;
		String amt=null;
		String tot=null;
		Double grandTot=0.00;
	//	Double totalSTamt=0.00;
		Double totalAmt=0.00;
		DecimalFormat decim = new DecimalFormat("#0.00");
 		String[] otherGridIds = null;
		String[] otherEBeans = null;
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"MiscellaneousChargesDetail_grid_id",request,
		MiscellaneousChargesDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
		ArrayList<MiscellaneousChargesDetailEBean> list = new ArrayList<MiscellaneousChargesDetailEBean>();
		
        detailBean = ((MiscellaneousChargesAction) actn).getDetailBean();
		
		bean = ((MiscellaneousChargesAction) actn).getBean();
	 	    
	//	Boolean flag= controller.util.ControllerUtil.multiEntryIsGridSpecificFieldEntryFound(request,"MiscellaneousChargesDetail_grid_id","st_amt");
		String flag=detailBean.getSt_appli_flag();
	 	
	 		LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
					"_SYS_MULTI_ENTRY_DETAIL_LIST_" + "MiscellaneousChargesDetail_grid_id");
			ArrayList tmpLst = getArrayListFromLinkedHashMap(lmap);	
			if(flag.equals("Y"))
			{		
						for(int i=0;tmpLst!=null && i< tmpLst.size();i++)
						{
							MiscellaneousChargesDetailEBean mcdBean= (MiscellaneousChargesDetailEBean)tmpLst.get(i);
							amt=mcdBean.getAmt();
			 				tot=mcdBean.getTot_amt();
			 				stamt=mcdBean.getSt_amt();
			 				educess=mcdBean.getEdu_cess();
			 				heducess=mcdBean.getH_edu_cess();
			 					
			 					   
					 				if(stamt==null || stamt.length()<=0)
									{
					 					mcdBean.setSt_amt("0.00");
					 					
									}
									else
									{
										mcdBean.setSt_amt(decim.format(Double.parseDouble(stamt)));
									}
					 				
					 				if(educess==null || educess.length()<=0)
									{
					 					mcdBean.setEdu_cess("0.00");
					 					
									}
									else
									{
										mcdBean.setEdu_cess(decim.format(Double.parseDouble(educess)));
									}
					 				
					 				if(heducess==null || heducess.length()<=0)
									{
					 					mcdBean.setH_edu_cess("0.00");
					 					
									}
									else
									{
										mcdBean.setH_edu_cess(decim.format(Double.parseDouble(heducess)));
									}
					 				
					 				
					 				
			 			 				
			 				
			 				
			 				if(amt==null || amt.length()<=0)
							{
			 					mcdBean.setAmt("0.00");
							}
							else
							{
								mcdBean.setAmt(decim.format(Double.parseDouble(amt)));
							}
			 				if(tot==null || tot.length()<=0)
							{
			 					mcdBean.setTot_amt("0.00");
							}
							else
							{
								mcdBean.setTot_amt(decim.format(Double.parseDouble(tot)));
							}
			 				list.add(mcdBean);
			 				
			 				
						}
						
						if(list.size()!=0)
						{
							ControllerUtil.setShowPageGridData(request,"MiscellaneousChargesDetail_grid_id",list,MiscellaneousChargesDetailEBean.class.getName());
							
						}
						ControllerUtil.multiEntryArrangeAll("MiscellaneousChargesDetail_grid_id", request, list,actn);// M.E. ************************
			    
				    ArrayList totAmtlist=(ArrayList)ControllerUtil.collectMultiGridSpecificFieldEntry( request,"MiscellaneousChargesDetail_grid_id","amt");
				    for(int i=0;totAmtlist!=null && i<totAmtlist.size();i++)
				    {
				    	String val=totAmtlist.get(i).toString();
				    	if(val.length()<=0)
				    	{
				    		val="0.00";
				    	}
				    	totalAmt+=Double.parseDouble(val);
				    }
				    
				    ArrayList grandTotAmtlist=(ArrayList)ControllerUtil.collectMultiGridSpecificFieldEntry( request,"MiscellaneousChargesDetail_grid_id","tot_amt");
				    for(int i=0;grandTotAmtlist!=null && i<grandTotAmtlist.size();i++)
				    {
				    	String val=grandTotAmtlist.get(i).toString();
				    	if(val.length()<=0)
				    	{
				    		val="0.00";
				    	}
				    	grandTot+=Double.parseDouble(val);
				    }
		
				
//				bean.setGrant_tot_amt(decim.format(grandTot));//commenting as per instruction of suvashis da because these are deleted from db //
//				bean.setTot_amt(decim.format(totalAmt));//commenting as per instruction of suvashis da because these are deleted from db //
				

 	      }
	 	else
	 	{
	 		       
	 		//------- FOR CALCULATION OF HEADER:STARTS------------------------------------------
	 		  ArrayList totAmtlist=(ArrayList)ControllerUtil.collectMultiGridSpecificFieldEntry( request,"MiscellaneousChargesDetail_grid_id","amt");
			    for(int i=0;totAmtlist!=null && i<totAmtlist.size();i++)
			    {
			    	String val=totAmtlist.get(i).toString();
			    	if(val.length()<=0)
			    	{
			    		val="0.00";
			    	}
			    	totalAmt+=Double.parseDouble(val);
			    }
			    
			    ArrayList grandTotAmtlist=(ArrayList)ControllerUtil.collectMultiGridSpecificFieldEntry( request,"MiscellaneousChargesDetail_grid_id","tot_amt");
			    for(int i=0;grandTotAmtlist!=null && i<grandTotAmtlist.size();i++)
			    {
			    	String val=grandTotAmtlist.get(i).toString();
			    	if(val.length()<=0)
			    	{
			    		val="0.00";
			    	}
			    	grandTot+=Double.parseDouble(val);
			    }
		  //--------------------- END ---------------------------------------------------	
					
//	 				Boolean gridFlag= controller.util.ControllerUtil.multiEntryIsGridSpecificFieldEntryFound(request,"MiscellaneousChargesDetail_grid_id","st_amt");
//	 				if(gridFlag)
//	 				{
//	 					detailBean.setSt_amt("0.00");
//	 					detailBean.setEdu_cess("0.00");
//	 					detailBean.setH_edu_cess("0.00");
//	 				}
	 				//-----------------------------------------------------------------------------------		
//				    bean.setTot_amt(decim.format(totalAmt));//commenting as per instruction of suvashis da because these are deleted from db //
				//	detailBean.setAmt(decim.format(Double.parseDouble(amt)));
//					bean.setGrant_tot_amt(decim.format(grandTot));//commenting as per instruction of suvashis da because these are deleted from db //
				//	detailBean.setTot_amt(decim.format(Double.parseDouble(tot)));
		
	 	}
			
			((MiscellaneousChargesAction) actn).setDetailBean(null);
			
			ControllerUtil.setActiveTag(request, "1");
			return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	/*********************************************************************
	*
	* Method Name:			onGridClickForMiscellaneousChargesDetails
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForMiscellaneousChargesDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((MiscellaneousChargesAction)actn).getDetailBean(), "MiscellaneousChargesDetail_grid_id", "bean", "detailBean", request);//SB:ME
		ControllerUtil.setActiveTag(request, "0");
		String strPKs = (String) request.getParameter("pk");
		if(strPKs.equals(","))
		{
			 ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//			 return "validateAdd";
			 return "add";
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//     	return "validateEdit";
		
		ControllerUtil.enableViewMode(request);//Priyanka Added
		return "edit";
    }
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		
		 
		String vesselNo= request.getParameter("vessel_no_rs");
		String vesselTypeNm= request.getParameter("vessel_name_rs");
		String agent=request.getParameter("agent_rs");
		String bill_misc_no =request.getParameter("bill_misc_no_rs");
		String bill_misc_dt_s=request.getParameter("bill_misc_dt_s_rs");
		String billing_mode_flag_desc= request.getParameter("billing_mode_flag_desc_rs");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				vesselTypeNm,
				agent,
				bill_misc_no,
				bill_misc_dt_s,
				billing_mode_flag_desc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),
						  };
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,MiscellaneousChargesEBean.class.getName());
		}
	
	 	ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	


	
	@SuppressWarnings("rawtypes")
	public String lookUpService(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
				
		ArrayList ret = (ArrayList) objLocalRemote.lookUpService(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, MiscellaneousChargesDetailEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}	
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	


	
	@SuppressWarnings("rawtypes")
	public String lookUpVesselNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
				
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVesselNumber(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, MiscellaneousChargesEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}	
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	@SuppressWarnings("rawtypes")
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");		
		ArrayList ret = (ArrayList) objLocalRemote.lookUpAgent(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, MiscellaneousChargesEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}	
	
	/*********************************************************************
	*
	* Method Name:			lookUpIncomeCd
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	@SuppressWarnings("rawtypes")
	public String lookUpIncomeCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");			
		ArrayList ret = (ArrayList) objLocalRemote.lookUpIncomeCd(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, MiscellaneousChargesDetailEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}	
	
	
	
	public MiscellaneousChargesEBean getBean() {
		return bean;
	}

	public void setBean(MiscellaneousChargesEBean bean) {
		this.bean = bean;
	}
	
	public MiscellaneousChargesDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(MiscellaneousChargesDetailEBean detailBean) {
		this.detailBean = detailBean;
	}
	
	public ArrayList<CntCombo> getBillingmodeflaglist() {
		return billingmodeflaglist;
	}

	public void setBillingmodeflaglist(ArrayList<CntCombo> billingmodeflaglist) {
		this.billingmodeflaglist = billingmodeflaglist;
	}
	
	public ArrayList<CntCombo> getEndorFlagList() {
		return endorFlagList;
	}

	public void setEndorFlagList(ArrayList<CntCombo> endorFlagList) {
		this.endorFlagList = endorFlagList;
	}

	public ArrayList<CntCombo> getServiceTaxflaglist() {
		return serviceTaxflaglist;
	}

	public void setServiceTaxflaglist(ArrayList<CntCombo> serviceTaxflaglist) {
		this.serviceTaxflaglist = serviceTaxflaglist;
	}
	
	/*********************************************************************
	*
	* Method Name:			process
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To calculate service tax
	*
	********************************************************************/

	@SuppressWarnings("rawtypes")
	public String process(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String billamt=request.getParameter("bill_amount").toString();
		String serviceflag=request.getParameter("st_appli_flag").toString();
		String voyagestatus=request.getParameter("voyagestatus").toString();
//		String serviceCd=request.getParameter("service_cd").toString(); // comment by priyanka as per instruction of suvashis da //
		
		Gson gson = new GsonBuilder().serializeNulls().create();
//		Object param[]={billamt,serviceflag,voyagestatus,serviceCd};  // comment by priyanka as per instruction of suvashis da //
		Object param[]={billamt,serviceflag,voyagestatus};
		ArrayList dataSet=(ArrayList)objLocalRemote.getserviceTax(param);
		request.setAttribute("AjaxData",gson.toJson(dataSet) );
		return "ajaxReturn"; // Forward name

	}

	public ArrayList<CntCombo> getTdsSppliFlagDesc() {
		return tdsSppliFlagDesc;
	}

	public void setTdsSppliFlagDesc(ArrayList<CntCombo> tdsSppliFlagDesc) {
		this.tdsSppliFlagDesc = tdsSppliFlagDesc;
	}

}
