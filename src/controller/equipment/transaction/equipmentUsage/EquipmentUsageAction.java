package controller.equipment.transaction.equipmentUsage;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;
import model.equipment.application.equipmentAllocation.ResourceEquipmentAllocationDOFDEBean;
import model.equipment.master.equipdetails.EquipmentDetailsDetailEBean;
import model.equipment.transaction.equipmentHireCharges.EquipmentHireAssessmentDetailEBean;
import model.equipment.transaction.equipmentUsage.EquipmentUsageEBean;
import model.equipment.transaction.equipmentUsage.IEquipmentUsageSBeanGeneric;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

public class EquipmentUsageAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	IEquipmentUsageSBeanGeneric objLocalRemote = null;
	private EquipmentHireAssessmentDetailEBean bean;
	private boolean allocEqEditflag = false;
	private ArrayList<CntCombo> shiftFlagDesc; 
	private EquipmentUsageEBean equipmentUsageEBean;
	private final String EDIT_PAGE = "Equipment.Transaction.Equipment Usage.Edit";
	
	
	public EquipmentUsageAction() {
		super();		
		objLocalRemote = getSBean();
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		09-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String populateDropDown() {
		
		shiftFlagDesc = new ArrayList<CntCombo>();
		shiftFlagDesc.add(new CntCombo("1", "1st Shift"));
		shiftFlagDesc.add(new CntCombo("2", "2nd Shift"));
		shiftFlagDesc.add(new CntCombo("3", "3rd Shift"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		02-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.transaction.EquipmentUsageAction.IEquipmentUsageSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IEquipmentUsageSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("EquipmentUsageSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEquipmentUsageSBeanGeneric) obj;
	}
	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		02-MAR-2013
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
	
		
		if (vTask != null && vTask.equals("onOkClickForEquipmentUsageOnEditPage"))
		{
			return validateEquipmentAllocationDOFDForEdit(request, response, atn, "edit");
		}
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateEquipmentAllocationDOFDForEdit
	* Date of Creation:		02-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add and Edit Page of Detail of Equipment Details.  
	*
	********************************************************************/
	
	private Object validateEquipmentAllocationDOFDForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((EquipmentUsageAction) actn).getBean();
			equipmentUsageEBean = ((EquipmentUsageAction) actn).getEquipmentUsageEBean();
			
		}
		
		ArrayList equipmentUsageList = ControllerUtil.multiEntryCollectAll("equipmentUsage_grid_id",request);// M.E. ************************

		if (equipmentUsageEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			/* 'Equipment Type' Field validation Starts */
			if (bean.getPaymentRealizeFlag() != null && bean.getPaymentRealizeFlag().equals("Payment Pending")) {
				addFieldError("equipmentUsageEBean.equipTypeDesc","Usage can not be Done.Payment is Pending.");
				found = true;
			}
            /* 'Equipment Type' Field validation Ends */
			
			/* 'Equipment Type' Field validation Starts */
			if (equipmentUsageEBean.getEquipTypeDesc() == null || equipmentUsageEBean.getEquipTypeDesc().length() <= 0) {
				addFieldError("equipmentUsageEBean.equipTypeDesc","Equipment Type is required.");
				found = true;
			}
            /* 'Equipment Type' Field validation Ends */	
			
			/* 'Locatione' Field validation Starts */
//			if (equipmentUsageEBean.getLocation_cd() == null || equipmentUsageEBean.getLocation_cd().length() <= 0) {
//				addFieldError("equipmentUsageEBean.location_cd","Location is required.");
//				found = true;
//			}
            /* 'Location' Field validation Ends */	
			
			
			/* 'From Time' Field validation Starts */
			if (equipmentUsageEBean.getFrom_time() == null ) {
				addFieldError("equipmentUsageEBean.from_time_s","From Time is required.");
				found = true;
			}
            /* 'From Time ' Field validation Ends */	
			
			/* 'To Time' Field validation Starts */
			if (equipmentUsageEBean.getTo_time() == null ) {
				addFieldError("equipmentUsageEBean.to_time_s","To Time is required.");
				found = true;
			}
			 /* 'To Time ' Field validation Ends */
			
			/** below validation is added on 15.05.2014,as discussed with nirmalendu da **/
			if(bean.getTonnes_per_hoist()!=null && bean.getTonnes_per_hoist().length()>0){
				
				chkFldErrMsg = ValidateUtil.chkFld(equipmentUsageEBean.getNo_of_hoist(),"No. of Hoist","M");
				if (chkFldErrMsg != null) {				
					addFieldError("equipmentUsageEBean.no_of_hoist",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(equipmentUsageEBean.getNo_of_pack(),"No of Packages","M");
				if (chkFldErrMsg != null) {				
					addFieldError("equipmentUsageEBean.no_of_pack",chkFldErrMsg);
					found = true; 
					equipmentUsageEBean.setNo_of_hrs(null);
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(equipmentUsageEBean.getTons_handled(),"No of Tonnes","M");
				if (chkFldErrMsg != null) {				
					addFieldError("equipmentUsageEBean.tons_handled",chkFldErrMsg);
					found = true; 
				}
			}
			/** End of validation **/
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */	
			
			/* Date Field validation Starts */
			
			if (equipmentUsageEBean.getFrom_time() != null  && equipmentUsageEBean.getTo_time() != null)
			{			
				if ((equipmentUsageEBean.getFrom_time() != null ) && (equipmentUsageEBean.getFrom_time() != null )) {
					if (equipmentUsageEBean.getTo_time().before(equipmentUsageEBean.getFrom_time()) ){
						addFieldError("equipmentUsageEBean.to_time_s","To Time should not be before From Time.");
						found = true;
				    }
				}
				
				if (equipmentUsageEBean.getFrom_time() != null) {
					if (equipmentUsageEBean.getFrom_time().after(new Date())){
						addFieldError("equipmentUsageEBean.from_time_s","From Time can not be future date.");
						found = true;
				    }
				}
				
				if (equipmentUsageEBean.getTo_time() != null) {
					if (equipmentUsageEBean.getTo_time().after(new Date()) ){
						addFieldError("equipmentUsageEBean.to_time_s","To Time can not be future date.");
						found = true;
				    }
				}
			
			
			
				double t1 = Double.parseDouble( equipmentUsageEBean.getFrom_time_s().split(" ")[1].replace(':','.') );
				double t2 = Double.parseDouble( equipmentUsageEBean.getTo_time_s().split(" ")[1].replace(':','.') );
				
				if(t1<6.00)
				{
					t1 = t1 + 24;										
				}
				
				if(t2<=6.00)
				{					
					t2 = t2 + 24;					
				}
				
				String dt1 = equipmentUsageEBean.getFrom_time_s().split(" ")[0];
				String dt2 = equipmentUsageEBean.getTo_time_s().split(" ")[0];
								
				if(Integer.parseInt(equipmentUsageEBean.getShift())==1 && (t1<6.00 || t1>=14.00))
				{
					addFieldError("equipmentUsageEBean.from_time_s","From Time must within 06.00 A.M to 14.00 P.M");
					found = true;
				}
				
				if(Integer.parseInt(equipmentUsageEBean.getShift())==2 && (t1<14.00 || t1>=22.00))
				{
					addFieldError("equipmentUsageEBean.from_time_s","From Time must within 14.00 P.M to 22.00 P.M");
					found = true;
				}
				
				if(Integer.parseInt(equipmentUsageEBean.getShift())==3 && (t1<22.00 || t1>=30.00))
				{
					addFieldError("equipmentUsageEBean.from_time_s","From Time must within 22.00 P.M to 06.00 A.M");
					found = true;
				}
				
				if(Integer.parseInt(equipmentUsageEBean.getShift())==1 && (t2<=6.00 || t2>14.00))
				{
					addFieldError("equipmentUsageEBean.to_time_s","To Time must within 06.00 A.M to 14.00 P.M");
					found = true;
				}
				
				if(Integer.parseInt(equipmentUsageEBean.getShift())==2 && (t2<=14.00 || t2>22.00))
				{
					addFieldError("equipmentUsageEBean.to_time_s","To Time must within 14.00 P.M to 22.00 P.M");
					found = true;
				}
				
				if(Integer.parseInt(equipmentUsageEBean.getShift())==3 && (t2<=22.00 || t2>30.00))
				{
					addFieldError("equipmentUsageEBean.to_time_s","To Time must within 22.00 P.M to 06.00 A.M");
					found = true;	
				}
				
				if(Integer.parseInt(equipmentUsageEBean.getShift())==1 || Integer.parseInt(equipmentUsageEBean.getShift())==2)
				{
					if(!dt1.equals(dt2))
					{
						addFieldError("equipmentUsageEBean.to_time_s","To Date must be same to From Date");
						found = true;
					}
				}
				
				if(Integer.parseInt(equipmentUsageEBean.getShift())==3 && (((t1>=22.00 && t1<=23.59)&& (t2>=22.00 && t2<=23.59)) || ((t1>=24.00 && t1<=29.59)&& (t2>=24.00 && t2<=29.59))))
				{
					if(!dt1.equals(dt2))
					{
						addFieldError("equipmentUsageEBean.to_time_s","To Date must be same of From Date");
						found = true;
					}
				}else if(Integer.parseInt(equipmentUsageEBean.getShift())==3 && (t1>=22.00 && t1<=23.59) && (t2>=24.00 && t2<=29.59)){
					
					System.out.println("DIFF="+((equipmentUsageEBean.getTo_time().getTime()) - (equipmentUsageEBean.getFrom_time().getTime()))/(24*60*60*1000));
					if(((equipmentUsageEBean.getTo_time().getTime()) - (equipmentUsageEBean.getFrom_time().getTime()))/(24*60*60*1000)>0)
					{
						addFieldError("equipmentUsageEBean.to_time_s","To Date must be next Date of From Date");
						found = true;
					}
					
				}
			}
			
			/* Date Field validation End */
				
		  }
		
				
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"equipmentUsage_grid_id"};
			String[] ebeanClassName={EquipmentUsageEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
			if(pageName.equals("edit"))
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
	* Method Name:			show
	* Date of Creation:		02-Mar-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {	
		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,EquipmentUsageEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Equipment Usage.Show");
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		02-Mar-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		/* Achintya Start - 25092012*/
//		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
	//	ControllerUtil.multiEntryCleanForMultiEntryLookup(request);// M.E. ************************
		/* Achintya End - 25092012*/
		
		EquipmentHireAssessmentDetailEBean ret = (EquipmentHireAssessmentDetailEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		ret.setVesselNo(pkValArry[2]);
		ret.setAgentName(pkValArry[3]);
		ret.setVesselName(pkValArry[4]);
		ret.setPaymentRealizeFlag(pkValArry[6]);
		
		if(ret.getBalance_Usage() == null || ret.getBalance_Usage().length()<=0)
		{
			if(ret.getNo_of_shift()!= null && ret.getNo_of_shift().length()>0)
			{
				ret.setBalance_Usage(ret.getNo_of_shift());					
			}else if(ret.getNo_of_hours()!= null && ret.getNo_of_hours().length()>0){
				ret.setBalance_Usage(ret.getNo_of_hours());					
			}else if (ret.getTotal_tonnes()!= null && ret.getTotal_tonnes().length()>0){
				ret.setBalance_Usage(ret.getTotal_tonnes());
			}
			ret.setActualUsage(String.valueOf(0));
		}else{
			if(ret.getNo_of_shift()!= null && ret.getNo_of_shift().length()>0)
			{
				ret.setActualUsage(String.valueOf(Double.parseDouble(ret.getNo_of_shift())-(Double.parseDouble(ret.getBalance_Usage()))));								
			}else if(ret.getNo_of_hours()!= null && ret.getNo_of_hours().length()>0){
				ret.setActualUsage(String.valueOf(Double.parseDouble(ret.getNo_of_hours())-(Double.parseDouble(ret.getBalance_Usage()))));					
			}else if (ret.getTotal_tonnes()!= null && ret.getTotal_tonnes().length()>0){
				ret.setActualUsage(String.valueOf(Double.parseDouble(ret.getTotal_tonnes())-(Double.parseDouble(ret.getBalance_Usage()))));	
			}
		}
		
		
		ArrayList equipmentUsageList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getEquipmentUsage().toArray(), EquipmentUsageEBean.class.getName());
		
		ret.setEquipmentUsage(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"equipmentUsage_grid_id",equipmentUsageList,EquipmentUsageEBean.class.getName());
			((EquipmentUsageAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("equipmentUsage_grid_id", request, equipmentUsageList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		if(pkValArry[5].equals("Y"))
		{
			ControllerUtil.enableViewMode(request);
		}
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		02-Mar-2013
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
			bean = ((EquipmentUsageAction) actn).getBean();
		}	
		
		EquipmentHireAssessmentDetailEBean oldBean = (EquipmentHireAssessmentDetailEBean) objLocalRemote.getByPK(new String[] {bean.getEq_hire_assm_id(),bean.getHire_assm_srl_no()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Equipment Usage
		
		ArrayList equipmentUsageList = ControllerUtil.multiEntryCollectAll("equipmentUsage_grid_id",request);// M.E. ************************
		bean.setEquipmentUsage(equipmentUsageList);
		
		if(equipmentUsageList.size()< 1)
		{		
			ControllerUtil.setPageErrorMessage(request, "Atleast One Equipment Must Be Used");
			return "edit";
		}
		
		// Object ret[]={"success",""};
		
		if(Double.parseDouble(bean.getBalance_Usage())<0)
		{
			String[] gridIds={"equipmentUsage_grid_id"};
			String[] ebeanClassName={EquipmentUsageEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
			
			ArrayList al = new ArrayList();
			al.add("Balance Can not be Negetive");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			return "edit";
		}

		 Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Equipment Usage Saved Successfully");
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
	* Method Name:			lookupEquipmentDesc
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type lookup table.
	*
	********************************************************************/
	
	public String lookupEquipmentDesc(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
		StringTokenizer stPkValues = new StringTokenizer(paramLists, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}

		ArrayList ret = (ArrayList) objLocalRemote.populateEquipmentDetailsLookup(pkValArry[0]);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, EquipmentDetailsDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupLocationDesc
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Location Description .
	*
	********************************************************************/
	
	public String lookupLocationDesc(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {		

		ArrayList ret = (ArrayList) objLocalRemote.populateLocationDetailsLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentUsageOnEditPage
	* Date of Creation:		02-Mar-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForEquipmentUsageOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onOkClickForEquipmentUsage(request,response,actn);
		return ret;		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentUsage
	* Date of Creation:		02-Mar-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForEquipmentUsage() method Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForEquipmentUsage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		float grandAmount = 0;
//		DecimalFormat df = new DecimalFormat("########0.00"); 
		equipmentUsageEBean = ((EquipmentUsageAction) actn).getEquipmentUsageEBean();
		ControllerUtil.multiEntryAddEdit(actn,equipmentUsageEBean,"equipmentUsage_grid_id",request,
				EquipmentUsageEBean.class.getName(),null,null,null);// M.E.
		
		
		((EquipmentUsageAction) actn).setEquipmentUsageEBean(null);
		
		ArrayList equipmentUsageList = ControllerUtil.multiEntryCollectAll("equipmentUsage_grid_id",request);
		
  		Hashtable<String,HashSet<String>> equipUsage = new Hashtable<String,HashSet<String>>();
  		
		
		String[] times = "2,6,10,14,18,22".split(",");
		
		int total_hrs = 0;
		double total_TonnageUsage = 0;
		
		for(Object eob:equipmentUsageList){

			EquipmentUsageEBean eubean = (EquipmentUsageEBean)eob;
			
	  		HashSet<String> shifts = equipUsage.get(eubean.getEquip_no());
	  		if(shifts==null)shifts = new HashSet<String>();
			
			Date d1 = ModelUtil.stringToDateTimeYYYY(eubean.getFrom_time_s());
			Date d2 = ModelUtil.stringToDateTimeYYYY(eubean.getTo_time_s());
			
			int hrs = (int)Math.ceil( 1.0*(d2.getTime()-d1.getTime())/(1000*60*60));
			
			total_hrs +=hrs;
			
			if(eubean.getTons_handled()!=null && eubean.getTons_handled().length()>0)
			total_TonnageUsage += Double.parseDouble(eubean.getTons_handled());
					
			if(bean.getNo_of_hours()!=null && bean.getNo_of_hours().length()>0)
			eubean.setNo_of_hrs(""+hrs);
			
			int t1 = d1.getHours()*60+d1.getMinutes();
			if(t1>Integer.parseInt(times[times.length-1])*60){
				d1.setMinutes(0);d1.setHours(Integer.parseInt(times[times.length-1]));
			}
			else{
				for(int i=0;i<times.length;i++){
					int t = Integer.parseInt(times[i])*60;
					if(t1<t){
						if(i==0){
							d1.setMinutes(0);d1.setHours(Integer.parseInt(times[times.length-1]));
							d1.setTime(d1.getTime()-(1000*60*60*24));
						}
						else{
							d1.setMinutes(0);d1.setHours(Integer.parseInt(times[i-1]));
						}
						break;
					}
				}
			}
			System.out.println("From Date: "+d1);
			
			int t2 = d2.getHours()*60+d2.getMinutes();
			if(t2>Integer.parseInt(times[times.length-1])*60){
				d2.setMinutes(0);d2.setHours(Integer.parseInt(times[0]));
				d2.setTime(d2.getTime()+(1000*60*60*24));
			}
			else{
				for(int i=0;i<times.length;i++){
						int t = Integer.parseInt(times[i])*60;
						if(t2<=t){
							d2.setMinutes(0);d2.setHours(Integer.parseInt(times[i]));
							break;
						}
				}
			}
			System.out.println("To Date: "+d2);
			
			for(long t = d1.getTime();t<d2.getTime();t+=(1000*60*60*4)){
				shifts.add(""+t);
			}
			
			equipUsage.put(eubean.getEquip_no(), shifts);
		}
		
		double total_shifts = 0;
		for(String equipNo:equipUsage.keySet()){
			HashSet<String> shifts = equipUsage.get(equipNo);
			System.out.println("Equipment No:"+ equipNo +", Total Shifts: "+shifts.size()*0.5);
			total_shifts+=shifts.size()*0.5;
		}
		
		System.out.println("Shifts Total: " + total_shifts);
		System.out.println("Hours  Total: " + total_hrs);
		System.out.println("Tons   Total: " + total_TonnageUsage);
		
		if(bean.getNo_of_shift()!= null && bean.getNo_of_shift().length()>0)
		{
			bean.setBalance_Usage(String.valueOf(Double.parseDouble(bean.getNo_of_shift())-(total_shifts)));
			bean.setActualUsage(String.valueOf(total_shifts));
		}else if(bean.getNo_of_hours()!= null && bean.getNo_of_hours().length()>0){
			bean.setBalance_Usage(String.valueOf(Double.parseDouble(bean.getNo_of_hours())-(total_hrs)));	
			bean.setActualUsage(String.valueOf(total_hrs));
		}else if (bean.getTotal_tonnes()!= null && bean.getTotal_tonnes().length()>0){
			bean.setBalance_Usage(String.valueOf(Double.parseDouble(bean.getTotal_tonnes())-(total_TonnageUsage)));
			bean.setActualUsage(String.valueOf(total_TonnageUsage));
		}
		
		
		HashSet<String> equipFound = new HashSet<String>(); 
		for(Object eob:equipmentUsageList){
			EquipmentUsageEBean eubean = (EquipmentUsageEBean)eob;
			if(!equipFound.contains(eubean.getEquip_no())){

				if(bean.getNo_of_shift()!=null && bean.getNo_of_shift().length()>0)
				eubean.setNo_of_shifts(""+equipUsage.get(eubean.getEquip_no()).size()*0.5);
				equipFound.add(eubean.getEquip_no());
			}
			else eubean.setNo_of_shifts("0"); //comment out by priyanka for resolving error @ 09.12.2013//
			
			//added out by priyanka for resolving error @ 09.12.2013 : starts//
			
			if (eubean.getTons_handled() != null && eubean.getNo_of_hoist() != null && eubean.getNo_of_pack() != null && eubean.getTonnes_per_hoist() != null) 
				{
					eubean.setNo_of_shifts(null);
					eubean.setNo_of_hrs(null);
				}
				
			//added out by priyanka for resolving error @ 09.12.2013 : ends//
		}		
		//ControllerUtil.multiEntryArrangeAll("equipmentUsage_grid_id", request, equipmentUsageList,actn);// M.E. ************************
		
		String[] gridIds={"equipmentUsage_grid_id"};
		String[] ebeanClassName={EquipmentUsageEBean.class.getName()};
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			//allocEqEditflag = true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
//		double t1 = Double.parseDouble( eubean.getFrom_time_s().split(" ")[1].replace(':','.') );
//		double t2 = Double.parseDouble( eubean.getTo_time_s().split(" ")[1].replace(':','.') );
//		String dt = eubean.getFrom_time_s().split(" ")[0];
//		if(t2>t1)
//		for(int i=0;i<timeslots.length;i++){
//			String slots[] = timeslots[i].split(",");
//			if(t1>=Double.parseDouble(slots[0]) && t1<Double.parseDouble(slots[1]))shifts.add(dt+"#"+i);
//			if(t2>=Double.parseDouble(slots[0]) && t2<Double.parseDouble(slots[1]))shifts.add(dt+"#"+i);
//		}
//		
//		System.out.println("Total Shifts: " + shifts.size()*0.5);
		
// 		String[] timeslots = "2,6,10,14,18,22,26,30,36".split(",");
//		HashSet<String> shifts = new HashSet<String>();
//		
//		EquipmentUsageEBean eubean = equipmentUsageEBean;//(EquipmentUsageEBean)equipmentUsageList.get(0);
//
//		double t1 = Double.parseDouble( eubean.getFrom_time_s().split(" ")[1].replace(':','.') );
//		double t2 = Double.parseDouble( eubean.getTo_time_s().split(" ")[1].replace(':','.') );
//		String dt = eubean.getFrom_time_s().split(" ")[0];
//		
//		if(t2<t1)t2+=24;
//
//		int startShft = 0;int endShft = 0;
//		for(int i=0;i<timeslots.length;i++){
//			startShft++;
//			if(Double.parseDouble(timeslots[i])>t1)break;
//		}
//		for(int i=0;i<timeslots.length;i++){
//			endShft++;
//			if(Double.parseDouble(timeslots[i])>t2)break;
//		}
//		
//		System.out.println("Total Shifts: " + ((endShft-startShft+1)*0.5));
		
		
//        ArrayList equipmentUsageList = ControllerUtil.multiEntryCollectAll("equipmentUsage_grid_id",request);
//		
//		for(int srl = 0;equipmentUsageList != null && srl < equipmentUsageList.size();srl++)
//		{
//			EquipmentUsageEBean equipmentUsageEBean = (EquipmentUsageEBean)equipmentUsageList.get(srl);	
//			
//			grandAmount = grandAmount + Float.parseFloat(equipmentUsageEBean.getNo_of_shifts());			
//		}
//		
//		
//		bean.setGrand_amt(df.format(grandAmount));
		
//		if (actn != null)
//		{
//		  bean = ((EquipmentUsageAction) actn).getBean();
//		}
//		boolean flag = false;
//		equipmentUsageEBean = ((EquipmentUsageAction) actn).getEquipmentUsageEBean();
//	    ArrayList equipmentUsageList = ControllerUtil.multiEntryCollectAll("equipmentUsage_grid_id",request);// M.E. ************************
//		
//	    // Validation Start
//	    if(equipmentUsageList != null)
//			{	
//				for(int srl = 0;srl < equipmentUsageList.size();srl++)
//				{					
//					EquipmentUsageEBean tempEquipmentUsageEBean = (EquipmentUsageEBean)equipmentUsageList.get(srl);
//					
//					if(equipmentUsageEBean.getEquip_type_cd().equals(tempEquipmentUsageEBean.getEquip_type_cd()) 
//							&& equipmentUsageEBean.getEquip_no().equals(tempEquipmentUsageEBean.getEquip_no()))
//					{	
//						if(allocEqEditflag != true)
//						{
//							flag = true;
//							break;
//						}
//						allocEqEditflag = false;
//					}
//				}// end of for loop.
//			}
//	    
//		if ((equipmentUsageList.size()+1)>Integer.parseInt(bean.getNo_of_equip_req()) ) {
//			ArrayList al = new ArrayList();
//			al.add("No of Equipment Allocate can not more than requested No of equipment");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//			
//			String[] gridIds={"equipmentUsage_grid_id"};
//			String[] ebeanClassName={EquipmentUsageEBean.class.getName()};		
//			
//			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.			
//			// Validation End
//		}else if(flag){
//			ArrayList al = new ArrayList();
//			al.add("This Equipment is already Allocated");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//			
//			String[] gridIds={"equipmentUsage_grid_id"};
//			String[] ebeanClassName={EquipmentUsageEBean.class.getName()};		
//			
//			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.	
//			
//		}else{
//		
//		ControllerUtil.multiEntryAddEdit(actn,equipmentUsageEBean,"equipmentUsage_grid_id",request,
//				ResourceEquipmentAllocationDOFDEBean.class.getName(),null,null,null);// M.E.
//		
//		((EquipmentUsageAction) actn).setEquipmentUsageEBean(null);
//		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentUsageOnEditPage
	* Date of Creation:		02-Mar-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Usage Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForEquipmentUsageOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForEquipmentUsage(request,response,actn);
	
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentUsage
	* Date of Creation:		02-Mar-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForEquipmentUsageOnEditPage() method for Edit page.
	*
	********************************************************************/
	
	
	public String onGridClickForEquipmentUsage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((EquipmentUsageAction)actn).getEquipmentUsageEBean(), "equipmentUsage_grid_id", "bean", "equipmentUsageEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");	
		
		String[] gridIds={"equipmentUsage_grid_id"};
		String[] ebeanClassName={EquipmentUsageEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			allocEqEditflag = true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForEquipmentUsage
	* Date of Creation:		02-Mar-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Equipment Allocation Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForEquipmentUsage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, EquipmentUsageEBean.class, "equipmentUsage_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "EquipmentUsageEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Equipment Usage Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Equipment Usage");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}

	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		02-Mar-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String cfs_no= request.getParameter("cfs_no_rs");
		String cfs_date_s= request.getParameter("cfs_date_s_rs");		
		String agentName= request.getParameter("agentName_rs");
		String vesselNo= request.getParameter("vesselNo_rs");
		String paymentRealizeFlag= request.getParameter("paymentRealizeFlag_rs");
				
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String userId = sesInfo.getUserInfo().getUser_id();
				
		if(cfs_no == null)
		{
			cfs_no="";
		}
		
		if(cfs_date_s == null)
		{
			cfs_date_s="";
		}
		
		if(agentName == null)
		{
			agentName="";
		}
		
		if(vesselNo == null)
		{
			vesselNo="";
		}
		
		if(paymentRealizeFlag == null)
		{
			paymentRealizeFlag="";
		}
		
		
		String[] obArry = {
				cfs_no,
				cfs_date_s,
				agentName,
				vesselNo,
				paymentRealizeFlag				
			//	userId
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,EquipmentHireAssessmentDetailEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Equipment Usage.Show");
		
		return "show"; // Forward name

	}

	public EquipmentHireAssessmentDetailEBean getBean() {
		return bean;
	}

	public void setBean(EquipmentHireAssessmentDetailEBean bean) {
		this.bean = bean;
	}

	public EquipmentUsageEBean getEquipmentUsageEBean() {
		return equipmentUsageEBean;
	}

	public void setEquipmentUsageEBean(EquipmentUsageEBean equipmentUsageEBean) {
		this.equipmentUsageEBean = equipmentUsageEBean;
	}

	public ArrayList<CntCombo> getShiftFlagDesc() {
		return shiftFlagDesc;
	}

	public void setShiftFlagDesc(ArrayList<CntCombo> shiftFlagDesc) {
		this.shiftFlagDesc = shiftFlagDesc;
	}
	

}
