package controller.agent.master.vesselProfile;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.agent.master.vesselProfile.GearEBean;
import model.agent.master.vesselProfile.IVesselProfileSBeanGeneric;
import model.agent.master.vesselProfile.InsurenceEBean;
import model.agent.master.vesselProfile.VesselProfileEBean;
import model.util.ModelUtil;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.master.vesselType.VesselTypeEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class VesselProfileAction extends CommonActionHandler 
{
	private static final long serialVersionUID = 1L;
	IVesselProfileSBeanGeneric objLocalRemote = null;
	private VesselProfileEBean bean;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Application.Vessel Profile.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Application.Vessel Profile.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Application.Vessel Profile.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Application.Vessel Profile.Show";	
	private static final String UPLOAD_PAGE_NAME="Port Operation.Application.Vessel Profile.Upload";	
	
	
	private ArrayList<CntCombo> mtMvFtDesc;
	private ArrayList<CntCombo> permanentValidityDesc;
	private ArrayList<CntCombo> ispsComplianceDesc;
	private ArrayList<CntCombo> capCertificateDesc;
	private ArrayList<CntCombo> hatchCoverTypeDesc;
	private ArrayList<CntCombo> bowThrusterDesc;
	private ArrayList<CntCombo> bulbousBowDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> sbtDesc;
	
	public VesselProfileAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*	
	* Method Name:			populateDropDown
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		mtMvFtDesc = new ArrayList<CntCombo>();
		permanentValidityDesc = new ArrayList<CntCombo>();
		ispsComplianceDesc = new ArrayList<CntCombo>();
		capCertificateDesc = new ArrayList<CntCombo>();
		hatchCoverTypeDesc = new ArrayList<CntCombo>();
		bowThrusterDesc = new ArrayList<CntCombo>();
		bulbousBowDesc = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();
		sbtDesc = new ArrayList<CntCombo>();
		
		mtMvFtDesc.add(new CntCombo("MT", "MT"));
		mtMvFtDesc.add(new CntCombo("MV", "MV")); 
		mtMvFtDesc.add(new CntCombo("FT", "FT")); 
		
		permanentValidityDesc.add(new CntCombo("Y", "Yes"));
		permanentValidityDesc.add(new CntCombo("N", "No")); 
		
		ispsComplianceDesc.add(new CntCombo("Y", "Yes"));
		ispsComplianceDesc.add(new CntCombo("N", "No")); 
		
		capCertificateDesc.add(new CntCombo("Y", "Yes"));
		capCertificateDesc.add(new CntCombo("N", "No")); 
		
		hatchCoverTypeDesc.add(new CntCombo("P", "Pontoon"));
		hatchCoverTypeDesc.add(new CntCombo("H", "Hydraulic")); 
		
		bowThrusterDesc.add(new CntCombo("Y", "Yes"));
		bowThrusterDesc.add(new CntCombo("N", "No")); 
		
		bulbousBowDesc.add(new CntCombo("Y", "Yes"));
		bulbousBowDesc.add(new CntCombo("N", "No"));  
		
		//Priyanka Commented as per instruction of suvashis da
//		statusFlagDesc.add(new CntCombo("D", "Draft"));
//		statusFlagDesc.add(new CntCombo("S", "Submit"));  
		//Priyanka Added
		
	//	statusFlagDesc.add(new CntCombo("S", "Submit"));  
	//	statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("A", "Approved")); // Changes done under the instruction of Client: Selva Maam & Subbaiah
		

		sbtDesc.add(new CntCombo("N", "No")); 
		sbtDesc.add(new CntCombo("Y", "Yes"));
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselProfileSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselProfileSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselProfileSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		14-MAY-2012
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddInsurance")) 
		{
			return validateInsuranceAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditInsurance")) 
		{
			return validateInsuranceAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddGear")) 
		{
			return validateGearAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditGear")) 
		{
			return validateGearAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("uploadSave")) 
		{
			return validateUpload(request, response, actn, "upload");
		}
		
		return null;
	}
	
	private Object validateUpload(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found=false;
		if (actn != null)
			bean = ((VesselProfileAction) actn).getBean();
		
		if (bean == null) 
		{
			addFieldError("bean.xmlPath","XML File is Required.");
			found = true;
		}
		
		if (found)
		{	
			return (Object) new Object[] { pageName , getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	private Object validateGearAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found=false;
		if (actn != null)
			gearBean = ((VesselProfileAction) actn).getGearBean();
		
		if(gearBean != null)
		{
			if(gearBean.getNo_of_vessel_gears().length()<0 || gearBean.getNo_of_vessel_gears().equals("") || gearBean.getNo_of_vessel_gears()== null)
			{
				addFieldError("gearBean.no_of_vessel_gears", "No of Vessel Gears is required");
				found = true;
			}
		}
		
		
		if (found)
		{	
			try {
				
				String gridIds[]={"INSURANCE_GRID","GEAR_GRID"};
				String ebeanClassName[]={InsurenceEBean.class.getName(),GearEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "2");
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	private Object validateInsuranceAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found=false;
		if (actn != null)
			insBean = ((VesselProfileAction) actn).getInsBean();
		
		if(insBean != null)
		{
			if(insBean.getName_of_pi_club().length()<0 || insBean.getName_of_pi_club().equals("") || insBean.getName_of_pi_club()==null)
			{
				addFieldError("insBean.name_of_pi_club", "Name of P & I Club is required");
				found = true;
			}
			if(insBean.getLocal_correspondent_pi_club().length()<0 || insBean.getLocal_correspondent_pi_club().equals("") || insBean.getLocal_correspondent_pi_club()==null)
			{
				addFieldError("insBean.local_correspondent_pi_club", "Local Correspondent of P & I Club is required");
				found = true;
			}
			
			/* Achintya Start - 01022013 
			 * Type of change: 'P & I Insurance Valid Upto' field should be accepting only 'Greater than system date', as per mail request recvd from Samya.
			 * */
			/*if(insBean.getPi_insurance_valid_upto()==null)
			{
				addFieldError("insBean.pi_insurance_valid_upto_s", "P & I Insurence Valid Upto is required");
				found = true;
			}
			else
			{
				Date sysDate= new Date();
				if(sysDate.compareTo(insBean.getPi_insurance_valid_upto()) < 0)
				{
					addFieldError("insBean.pi_insurance_valid_upto_s", "P & I Insurence Valid Upto should be less than Current Date");
					found = true;
				}
			}*/
			String chkFldErrMsg = null;  
			chkFldErrMsg = ValidateUtil.chkFld(insBean.getPi_insurance_valid_upto(),"P & I Insurance Valid Upto","MDT$GCDT",null, null);
			if (chkFldErrMsg != null)
			{
				addFieldError("insBean.pi_insurance_valid_upto_s",chkFldErrMsg);
			}
			/* Achintya End - 01022013 */
		}
		
		if (found)
		{	
			try {
				
				String gridIds[]={"INSURANCE_GRID","GEAR_GRID"};
				String ebeanClassName[]={InsurenceEBean.class.getName(),GearEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "1");
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {

		boolean found = false;
		if (actn != null)
			bean = ((VesselProfileAction) actn).getBean();
		Date sysDate=new Date();
		if(bean != null)
		{
			if(pageName.equals("add"))
			{
				if(bean.getImo_number()== null || bean.getImo_number().length()<=0)
				{
					addFieldError("bean.imo_number", "IMO Number is required");
					found = true;
				}
				else
				{
					Boolean uniqueImo=(Boolean)objLocalRemote.checkUniqueImoNumber(bean.getImo_number());
					if(!uniqueImo)
					{
						addFieldError("bean.imo_number", "IMO Number already exists");
						found = true;
					}
				}
			}
			
			if(bean.getAgency_function_code().length()<=0)
			{
				addFieldError("bean.agency_function_code", "Agency Function Code is required");
				found = true;
			}
			
			if(bean.getDate_of_delivery_s()==null || bean.getDate_of_delivery_s().length()<=0 ) // fixed by Subhajit : client  instruction
			{
				addFieldError("bean.date_of_delivery_s", "Vessel Delivery Date is required");
				found = true;
			}
			else
			{
				if(sysDate.compareTo(bean.getDate_of_delivery()) < 0)
				{
					addFieldError("bean.date_of_delivery_s", "Vessel Delivery Date should be less than Current Date");
					found = true;
				}
			}
			
			if(bean.getDate_of_keel_laying() != null)
			{
				if(sysDate.compareTo(bean.getDate_of_keel_laying()) < 0)
				{
					addFieldError("bean.date_of_keel_laying_s", "Date of Keel laying should be less than Current Date");
					found = true;
				}
			}
			
			if(bean.getHull_ins_company_validity() != null)
			{
				if(sysDate.compareTo(bean.getHull_ins_company_validity()) < 0)
				{
					addFieldError("bean.hull_ins_company_validity_s", "Hull insurance company validity should be less than Current Date");
					found = true;
				}
			}
			
			if(bean.getShip_registry_validity_date() != null)
			{
				if(sysDate.compareTo(bean.getShip_registry_validity_date()) < 0)
				{
					addFieldError("bean.ship_registry_validity_date_s", "Ship Registry validity Date should be less than Current Date");
					found = true;
				}
			}
			
			
			if(bean.getVessel_type_name().length()<=0)
			{
				addFieldError("bean.vessel_type_name", "Vessel Type is required");
				found = true;
			}
			
			
			/* Achintya Start - 01022013 
			 * Type of change: the following validation is not required any more, as per mail request recvd from Samya. */
			/*if(bean.getAgency_code().length()<=0)
			{
				addFieldError("bean.agency_name", "Agency is required");
				found = true;
			}*/
			/* Achintya End - 01022013 */
			
// Priyanka Commented for resolving bug at edit page @ 08.04.2013 :starts //
//			if(bean.getPort_of_registration().length()<=0)
//			{
//				addFieldError("bean.port_of_registration_name", "Port of Registration is required");
//				found = true;
//			}
// Priyanka Commented for resolving bug at edit page @ 08.04.2013 :ends //
			
			if(bean.getNationality_of_the_vessel().length()<=0)
			{
				addFieldError("bean.nationality_of_the_vessel_name", "Nationality of Vessel is required");
				found = true;
			}
			
			if(bean.getPort_code_name().length()<=0)
			{
				addFieldError("bean.port_code_name", "Port of Approval is required");
				found = true;
			}
			
			
			if(bean.getVessel_name()== null || bean.getVessel_name().length()<=0)
			{
				addFieldError("bean.vessel_name", "Vessel Name is required");
				found = true;
			}
		
			
			if(bean.getCall_sign()== null || bean.getCall_sign().length()<=0)
			{
				addFieldError("bean.call_sign", "Call Sign is required");
				found = true;
			}
		
			
//			if(bean.getVessel_building_date()== null )
//			{
//				addFieldError("bean.vessel_building_date_s", "Vessel Building Date is required");
//				found = true;
//			}
			
			if(bean.getShip_registry_cert_number()== null || bean.getShip_registry_cert_number().length() <=0 )
			{
				addFieldError("bean.ship_registry_cert_number", "Ship Registry Certi. Number is required");
				found = true;
			}
			
			if(bean.getSafety_mgmt_certificate()== null || bean.getSafety_mgmt_certificate().length() <=0 )
			{
				addFieldError("bean.safety_mgmt_certificate", "Safety Management Certificate is required");
				found = true;
			}
			
			/* Achintya Start - 01022013 
			 * Type of change: 'Safety Management Certificate validity dt' field should be accepting only 'Greater than system date', as per mail request recvd from Samya.
			 * */
			/*if(bean.getSafety_mgmt_cert_validity_date()== null )
			{
				addFieldError("bean.safety_mgmt_cert_validity_date_s", "Safety Management Certificate Validity Date is required");
				found = true;
			}			
			else
			{
				if(sysDate.compareTo(bean.getSafety_mgmt_cert_validity_date()) < 0)
				{
					addFieldError("bean.safety_mgmt_cert_validity_date_s", "Safety Management Certificate Validity Date should be less than Current Date");
					found = true;
				}
			}
			*/
			String chkFldErrMsg = null;  
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSafety_mgmt_cert_validity_date(),"Safety Management Certificate validity dt","MDT$GCDT",null, null);
			if (chkFldErrMsg != null)
			{
				addFieldError("bean.safety_mgmt_cert_validity_date_s",chkFldErrMsg);
			}
			/* Achintya End - 01022013 */		
			
			if(bean.getBeam_meter()== null || bean.getBeam_meter().length() <=0 )
			{
				addFieldError("bean.beam_meter", "Beam (Meter) is required");
				found = true;
			}
			else
			{
				String beamMeter=bean.getBeam_meter();
				boolean beam=false;
				try {
					Double d;
					d = Double.parseDouble(beamMeter);
					
					if(d<0 || d >= 10000)
						beam=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					beam=true;
				}
				if(beam)
				{
					addFieldError("bean.beam_meter", "Beam (Meter) value must be between 0-9999.99");
					found = true;
				}
			}
			
			// Not Mandatory
			String teuCapacity=bean.getTeu_capacity();
			if(teuCapacity.length() > 0){
				boolean teu=false;
				try {
					int d;
					d = Integer.parseInt(teuCapacity);
					if(d<0)
						teu=true;
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					teu=true;
				}
				if(teu)
				{
					addFieldError("bean.teu_capacity", "TEU Capacity should be a Positive Numeric value");
					found = true;
				}
			}
			
			String bowThNo=bean.getBow_thruster_number();
			if(bowThNo.length() > 0){
				boolean bowThn=false;
				try {
					int i=Integer.parseInt(bowThNo);
					
					if(i<=0 || i >= 1000)
						bowThn=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					bowThn=true;
				}
				if(bowThn)
				{
					addFieldError("bean.bow_thruster_number", "Bow Thruster Number should be a Positive Numeric value");
					found = true;
				}
			}
			
			
			String hstchNo=bean.getNo_of_hatches();
			if(hstchNo.length() > 0){
				boolean hatch=false;
				try {
					int i=Integer.parseInt(hstchNo);
					if(i<=0)
						hatch=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					hatch=true;
				}
				if(hatch)
				{
					addFieldError("bean.no_of_hatches", "Number of hatches should be a Positive Numeric value");
					found = true;
				}
			}
			
			String strenThNo=bean.getStern_thruster_number();
			if(strenThNo.length() > 0){
				boolean stThn=false;
				try {
					int i=Integer.parseInt(strenThNo);
					if(i<=0)
						stThn=true;
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					stThn=true;
				}
				if(stThn)
				{
					addFieldError("bean.stern_thruster_number", "Stern Thruster Number should be a Positive Numeric value");
					found = true;
				}
			}
			
			
			String noOfBay=bean.getNumber_of_bays();
			if(noOfBay.length() > 0){
				boolean noOf=false;
				try {
					int i=Integer.parseInt(noOfBay);
					if(i<=0)
						noOf=true;
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					noOf=true;
				}
				if(noOf)
				{
					addFieldError("bean.number_of_bays", "Bay Number should be a Positive Numeric value");
					found = true;
				}
			}
			
			

			String noOfRows=bean.getNumber_of_rows_on_deck();
			if(noOfRows.length() > 0){
				boolean noOfR=false;
				try {
					int i=Integer.parseInt(noOfRows);
					if(i<=0)
						noOfR=true;
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					noOfR=true;
				}
				if(noOfR)
				{
					addFieldError("bean.number_of_rows_on_deck", "No. Of Rows on the deck should be a Positive Numeric value");
					found = true;
				}
			}
			int s=bean.getBow_thruster_power_kw().length();
			if(bean.getBow_thruster_power_kw().length() > 0){
				String bowThPwr=bean.getBow_thruster_power_kw();
				boolean bowTh=false;
				try {
					Double d;
					d = Double.parseDouble(bowThPwr);
					
					if(d<0 || d >= 1000)
						bowTh=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					bowTh=true;
				}
				if(bowTh)
				{
					addFieldError("bean.bow_thruster_power_kw", "Bow Thruster Power Value must be between 0-999.9");
					found = true;
				}
			}
			if(bean.getStern_thruster_power_kw().length() > 0){
				String strnThPwr=bean.getStern_thruster_power_kw();
				boolean strnTh=false;
				try {
					Double d;
					d = Double.parseDouble(strnThPwr);
					
					if(d<=0 || d >= 1000)
						strnTh=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					strnTh=true;
				}
				if(strnTh)
				{
					addFieldError("bean.stern_thruster_power_kw", "Stren Thruster Power Value must be between 0-999.9");
					found = true;
				}
			}
			
			
			String freeBoard=bean.getFree_board();
			
			if(freeBoard.length() >0 ){
				boolean free=false;
				try {
					Double d;
					d = Double.parseDouble(freeBoard);
					
					if(d<0 || d >= 1000000)
						free=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					free=true;
				}
				if(free)
				{
					addFieldError("bean.free_board", "Value should be between 0-999999.99");
					found = true;
				}
			}	
			
			
			String distBowToMainfold=bean.getDist_bow_to_manifold_meter();
			
			if(distBowToMainfold.length() >0 ){
				boolean free=false;
				try {
					Double d;
					d = Double.parseDouble(distBowToMainfold);
					
					if(d< 0 || d >= 10000)
						free=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					free=true;
				}
				if(free)
				{
					addFieldError("bean.dist_bow_to_manifold_meter", "Dist Bow to Mainfold (Meter) Value should be between 0-999999.99");
					found = true;
				}
			}	
			
			
			
			String vslHeight = bean.getVessel_height_meter();
			if (vslHeight.length()>0) {
				
				boolean height = false;
				try {
					Double d;
					d = Double.parseDouble(vslHeight);

					if (d<0 || d >= 10000)
						height = true;

				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					height = true;
				}
				if (height) {
					addFieldError("bean.vessel_height_meter",
							"Vessel Height (Meter) should be between 0-9999.99");
					found = true;
				}
			}
			if(bean.getLoa_meter()== null || bean.getLoa_meter().length() <=0 )
			{
				addFieldError("bean.loa_meter", "LOA (Meter) is required");
				found = true;
			}
			else
			{
				String loaMeter=bean.getLoa_meter();
				boolean loa=false;
				try {
					Double d;
					d = Double.parseDouble(loaMeter);
					
					if(d<0 || d >= 10000)
						loa=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					loa=true;
				}
				if(loa)
				{
					addFieldError("bean.loa_meter", "LOA (Meter) Value must be between 0-9999.99");
					found = true;
				}
			}
			
			if(bean.getLbp_meter()== null || bean.getLbp_meter().length() <=0 )
			{
				addFieldError("bean.lbp_meter", "LBP (Meter) is required");
				found = true;
			}
			else
			{
				String lbpMeter=bean.getLbp_meter();
				boolean lbp=false;
				
				try {
					Double d;
					d = Double.parseDouble(lbpMeter);
					
					if(d<0 || d >= 10000)
						lbp=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					lbp=true;
				}
				if(lbp)
				{
					addFieldError("bean.lbp_meter", "LBP (Meter) Value must be between 0-9999.99");
					found = true;
				}
			}
			
			if(bean.getMaximum_draft_meter()== null || bean.getMaximum_draft_meter().length() <=0 )
			{
				addFieldError("bean.maximum_draft_meter", "Maximum Draft (Meter) is required");
				found = true;
			}
			else
			{
				String maxDraft=bean.getMaximum_draft_meter();
				boolean maxDrft=false;
				
				try {
					Double d;
					d = Double.parseDouble(maxDraft);
					
					if(d<0 || d >= 10000)
						maxDrft=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					maxDrft=true;
				}
				if(maxDrft)
				{
					addFieldError("bean.maximum_draft_meter", "Maximum Draft (Meter) Value must be between 0-9999.99");
					found = true;
				}
			}
			
			if(bean.getMax_maneuvering_speed_knots()== null || bean.getMax_maneuvering_speed_knots().length() <=0 )
			{
				addFieldError("bean.max_maneuvering_speed_knots", "Maximum Maneuvering Speed is required");
				found = true;
			}
			else
			{
				String maxMan=bean.getMax_maneuvering_speed_knots();
				boolean maxManSpeed=false;
				
				try {
					Double d;
					d = Double.parseDouble(maxMan);
					
					if(d<0 || d >= 1000)
						maxManSpeed=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					maxManSpeed=true;
				}
				if(maxManSpeed)
				{
					addFieldError("bean.max_maneuvering_speed_knots", "Max. Maneuvering speed (knots) Value must be between 0-999.9");
					found = true;
				}
			}
			
			if(bean.getParallel_body_length_meter()== null || bean.getParallel_body_length_meter().length() <=0 )
			{
				addFieldError("bean.parallel_body_length_meter", "Parallel body length in ballast (mts) is required");
				found = true;
			}
			else
			{
				String parallalBody=bean.getParallel_body_length_meter();
				boolean para=false;
				
				try {
					Double d;
					d = Double.parseDouble(parallalBody);
					
					if(d<0 || d >= 100000)
						para=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					para=true;
				}
				if(para)
				{
					addFieldError("bean.parallel_body_length_meter", "Parallel Body Length in Ballast Condition (Meter) Value must be between 0-99999.999");
					found = true;
				}
			}
			
			if(bean.getGrt_mt()== null || bean.getGrt_mt().length() <=0 )
			{
				addFieldError("bean.grt_mt", "G.R.T. (M.T.) is required");
				found = true;
			}
			else
			{
				String grtMtVal=bean.getGrt_mt();
				boolean grt=false;
				try {
					Double d;
					d = Double.parseDouble(grtMtVal);
					
					if(d<0 || d >= 10000000)
						grt=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					grt=true;
				}
				if(grt)
				{
					addFieldError("bean.grt_mt", "G.R.T. (M.T.) Value must be between 0-9999999.999");
					found = true;
				}
			}
			
			if(bean.getNrt_mt()== null || bean.getNrt_mt().length() <=0 )
			{
				addFieldError("bean.nrt_mt", "N.R.T. (M.T.) is required");
				found = true;
			}
			else
			{
				String nrtMtVal=bean.getNrt_mt();
				boolean nrt=false;
				boolean nrtGrt=false;
				try {
					Double d;
					d = Double.parseDouble(nrtMtVal);
					
					if(d<0 || d >= 10000000)
						nrt=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					if(!nrtGrt)
						nrt=true;
				}
				if(nrt)
				{
					addFieldError("bean.nrt_mt", "N.R.T. (M.T.) Value must be between 0-9999999.999");
					found = true;
				}
				else
				{
					try {
						if(bean.getGrt_mt() != null && Double.parseDouble(bean.getGrt_mt()) <= Double.parseDouble(bean.getNrt_mt()))
						{
							nrtGrt = true;
						}
					} catch (NumberFormatException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					if(nrtGrt)
					{
						addFieldError("bean.nrt_mt",  "N.R.T. (M.T.) Value should be lower than G.R.T. (M.T.)");
						found = true;
					}
				}
				
			}
			
			if(bean.getDwt_mt()== null || bean.getDwt_mt().length() <=0 )
			{
				addFieldError("bean.dwt_mt", "D.W.T. (M.T.) is required");
				found = true;
			}
			else
			{
				String dwtMtVal=bean.getDwt_mt();
				boolean dwt=false;
				try {
					Double d;
					d = Double.parseDouble(dwtMtVal);
					
					if(d<0 || d >= 10000000)
						dwt=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					dwt=true;
				}
				if(dwt)
				{
					addFieldError("bean.dwt_mt", "D.W.T. (M.T.) Value must be between 0-9999999.999");
					found = true;
				}
			}
			
			
			String summer=bean.getSummer_dead_weight_mt();
			if(summer.length() > 0){
				boolean summerDead=false;
				try {
					Double d;
					d = Double.parseDouble(summer);
					
					if(d<0 || d >= 10000000)
						summerDead=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					summerDead=true;
				}
				if(summerDead)
				{
					addFieldError("bean.summer_dead_weight_mt", "Summer Dead Weight (MT) value Value must be between 0-9999999.999");
					found = true;
				}
			}
			
			String sbt=bean.getSbt();
			if(sbt.equals("Y")){
				String reduced=bean.getReduced_grt_mt();
				
					boolean rGrtMt=false;
					try {
						Double d;
						d = Double.parseDouble(reduced);
						
						if(d<0 || d >= 10000000)
							rGrtMt=true;
						
					} catch (NumberFormatException e) {
						// TODO Auto-generated catch block
						rGrtMt=true;
					}
					if(rGrtMt)
					{
						addFieldError("bean.reduced_grt_mt", "Reduced G.R.T. (M.T.) value Value must be between 0-9999999.9");
						found = true;
					}
				
			}
			
			
			
			if(bean.getName_of_owner()== null || bean.getName_of_owner().length()<=0)
			{
				addFieldError("bean.name_of_owner", "Name of the owner is required");
				found = true;
			}
			
			if(bean.getEngine_type()== null || bean.getEngine_type().length()<=0)
			{
				addFieldError("bean.engine_type", "Engine Type is required");
				found = true;
			}
			
			if(bean.getNumber_of_engines()== null || bean.getNumber_of_engines().length()<=0)
			{
				addFieldError("bean.number_of_engines", "Number of Engines is required");
				found = true;
			}
			else
			{
				String noOfEngine=bean.getNumber_of_engines();
				boolean engineNo=false;
				try {
					int i=Integer.parseInt(noOfEngine);
					if(i<0)
						engineNo=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					engineNo=true;
				}
				if(engineNo)
				{
					addFieldError("bean.number_of_engines", "Engine Number is a Numeric Field");
					found = true;
				}
				
				if(bean.getPropulsion_type()== null || bean.getPropulsion_type().length()<=0)
				{
					addFieldError("bean.propulsion_type", "Propulsion Type is required");
					found = true;
				}
			}
			
			if(bean.getNumber_of_propellers()== null || bean.getNumber_of_propellers().length()<=0)
			{
				addFieldError("bean.number_of_propellers", "No of propellers is required");
				found = true;
			}
			else
			{
				String propellerNo=bean.getNumber_of_propellers();
				boolean propeller=false;
				try {
					int i;
					i=Integer.parseInt(propellerNo);
					
					
					if(i<0)
						propeller=true;
					
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					propeller=true;
				}
				if(propeller)
				{
					addFieldError("bean.number_of_propellers", "Propeller Number is a Numeric Field");
					found = true;
				}
			}
			
		}
		
		
		if (found)
		{	
			try {
				
				String gridIds[]={"INSURANCE_GRID","GEAR_GRID"};
				String ebeanClassName[]={InsurenceEBean.class.getName(),GearEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		31-MAY-2012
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
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		26-JUL-2011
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
			bean = ((VesselProfileAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME); // Priyanka Added
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME); // Priyanka Added
			return "upload";
		}
		
		((VesselProfileAction) actn).setBean(null);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		if (actn != null) {
			bean = ((VesselProfileAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		bean.setStatus_flag("A");//done under the istruction of client:subaiah & Selva Maam :Subhajit
		@SuppressWarnings("rawtypes")
		ArrayList insuranceList =ControllerUtil.multiEntryCollectAll("INSURANCE_GRID",request);// M.E. ************************
		@SuppressWarnings("rawtypes")
		ArrayList gearList =ControllerUtil.multiEntryCollectAll("GEAR_GRID",request);// M.E. ************************
		bean.setInsurance(insuranceList);
		bean.setGear(gearList);

		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Added Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((VesselProfileAction) actn).setBean(null);
		return show(request,response,actn);
		//return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		VesselProfileEBean ret = (VesselProfileEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
			((VesselProfileAction) actn).setBean(ret);
		////////////////////////////////////////
		// File Operation  : Start
		////////////////////////////////////////
		String key=pkValArry[0]+pkValArry[1];
		
		if(ret.getRegistry_tonnage()!=null){
			ControllerUtil.setFileToDownload(ret.getRegistry_tonnage(),
											ret.getCert_of_registry_tonnage(),
											key,request);
		}
		else
		{
			ret.setRegistry_tonnage_msg("No File Found");
		}
		
		if(ret.getDocCompliance() != null){
			ControllerUtil.setFileToDownload(ret.getDocCompliance(),
					ret.getDocument_of_compliance(),
					key,request);
		}
		else
		{
			ret.setDocCompliance_msg("No File Found");
		}
		if(ret.getIoppDoc() != null){
			ControllerUtil.setFileToDownload(ret.getIoppDoc(),
					ret.getIopp(),
					key,request);
		}
		else
		{
			ret.setIoppDoc_msg("No File Found");
		}
		if(ret.getLoadLine() != null){
			ControllerUtil.setFileToDownload(ret.getLoadLine(),
					ret.getLoad_line_certificate(),
					key,request);
		}
		else
		{
			ret.setLoadLine_msg("No File Found");
		}
		if(ret.getPiCert() !=null){
			ControllerUtil.setFileToDownload(ret.getPiCert(),
					ret.getPi_certificate_of_entry(),
					key,request);
		}
		else
		{
			ret.setPiCert_msg("No File Found");
		}
		if(ret.getPscFsi() !=null){
			ControllerUtil.setFileToDownload(ret.getPscFsi(),
					ret.getPsc_fsi(),
					key,request);
		}
		else
		{
			ret.setPscFsi_msg("No File Found");
		}
		if(ret.getShipSanit() !=null){
			ControllerUtil.setFileToDownload(ret.getShipSanit(),
					ret.getShip_sanit_ctrl_exemptn_cert(),
					key,request);
		}
		else
		{
			ret.setShipSanit_msg("No File Found");
		}
		if(ret.getSafetyConstruction() !=null){
			ControllerUtil.setFileToDownload(ret.getSafetyConstruction(),
					ret.getSafety_construction_cert(),
					key,request);
		}
		else
		{
			ret.setSafetyConstruction_msg("No File Found");
		}
		if(ret.getSafetyEquipment() !=null){
			ControllerUtil.setFileToDownload(ret.getSafetyEquipment(),
					ret.getSafety_equipment_certificate(),
					key,request);
		}
		else
		{
			ret.setSafetyEquipment_msg("No File Found");
		}
		if(ret.getSafetyManagement() !=null){
			ControllerUtil.setFileToDownload(ret.getSafetyManagement(),
					ret.getSafety_management_certificate(),
					key,request);
		}
		else
		{
			ret.setSafetyManagement_msg("No File Found");
		}
		if(ret.getSafetyRadio() !=null){
			ControllerUtil.setFileToDownload(ret.getSafetyRadio(),
					ret.getSafety_radio_certificate(),
					key,request);
		}
		else
		{
			ret.setSafetyRadio_msg("No File Found");
		}
		if(ret.getTonnageCert() !=null){
			ControllerUtil.setFileToDownload(ret.getTonnageCert(),
					ret.getTonnage_certificate(),
					key,request);
		}
		else
		{
			ret.setTonnageCert_msg("No File Found");
		}
		if(ret.getVslImage() !=null){
			ControllerUtil.setFileToDownload(ret.getVslImage(),
					ret.getVessel_image(),
					key,request);
		}
		else
		{
			ret.setVslImage_msg("No File Found");
		}
		////////////////////////////////////////
		// File Operation  : End
		////////////////////////////////////////
		
		ControllerUtil.multiEntryClean(request);
		
		// Insurance Tab
		@SuppressWarnings("rawtypes")
		ArrayList insurance = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getInsurance().toArray(), InsurenceEBean.class.getName());
		ret.setInsurance(null);

		// Gear Tab
		@SuppressWarnings("rawtypes")
		ArrayList gear = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getGear().toArray(), GearEBean.class.getName());
		ret.setGear(null);
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "INSURANCE_GRID",insurance,InsurenceEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "GEAR_GRID",gear,GearEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("INSURANCE_GRID", request, insurance,actn);
		ControllerUtil.multiEntryArrangeAll("GEAR_GRID", request, gear,actn);
		//ControllerUtil.enableViewMode(request);
// Priyanka Commented as per instruction of suvashis da @ 08.04.2013 //
//		if(ret.getStatus_flag().equals("D")|| bean.getStatus_flag().equals("T"))
//			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//		else
//		{
//			statusFlagDesc.add(new CntCombo("A", "Approved"));
//			statusFlagDesc.add(new CntCombo("N", "Rejected"));
//			ControllerUtil.enableViewMode(request);
//			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//		}
// Priyanka Added as per instruction of suvashis da @ 08.04.2013 :starts //	
		if(ret.getStatus_flag().equals("S"))
				{
					statusFlagDesc.add(new CntCombo("A", "Approved"));
					statusFlagDesc.add(new CntCombo("N", "Rejected"));
				}
// Priyanka Added as per instruction of suvashis da @ 08.04.2013 :ends //	
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);  // Added by Subhajit :)
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		@SuppressWarnings("rawtypes")
		ArrayList insurance =ControllerUtil.multiEntryCollectAll("INSURANCE_GRID",request);
		@SuppressWarnings("rawtypes")
		ArrayList gear =ControllerUtil.multiEntryCollectAll("GEAR_GRID",request);
		
		if (actn != null) {
			bean = ((VesselProfileAction) actn).getBean();
		}
		
		String[] pk = {bean.getVespro_document_number(),bean.getVespro_amendment_number()};
		VesselProfileEBean oldBean = (VesselProfileEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		bean.setInsurance(insurance);
		bean.setGear(gear);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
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
		
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(param);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,VesselProfileEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		14-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String docNumber=(String) request.getParameter("vespro_document_number_rs");
		String imo=(String) request.getParameter("imo_number_rs");
		String vesselType=(String) request.getParameter("vessel_type_name_rs");
		String vesselName=(String) request.getParameter("vessel_name_rs");
		String status=(String) request.getParameter("status_flag_desc_rs");
		String modeOfCreation=(String) request.getParameter("mode_of_creation_rs");
		
		if(docNumber==null)
			docNumber="";
		if(imo==null)
			imo="";
		if(vesselType==null)
			vesselType="";
		if(vesselName==null)
			vesselName="";
		if(status==null)
			status="";
		if(modeOfCreation==null)
			modeOfCreation="";
		
		String[] param={docNumber,imo,vesselType,vesselName,status,modeOfCreation};
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselProfileEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
			
			if(pkValArry[2].equals("D"))
				ret = objLocalRemote.delete(pkValArry);
			else
			{
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Only Draft Records can be deleted");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				return show(request,response,actn);
			}
		}
		
		if(ret==null){
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		return show(request,response,actn);
	}
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//INSURANCE DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	private InsurenceEBean insBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForInsurance
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForInsurance(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		insBean = ((VesselProfileAction) actn).getInsBean();
		bean= ((VesselProfileAction) actn).getBean();
		String otherGrid[]={"GEAR_GRID"};
		String otherEbean[]={GearEBean.class.getName()};

		
		ControllerUtil.multiEntryAddEdit(actn,insBean,"INSURANCE_GRID",request,
				InsurenceEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((VesselProfileAction) actn).setInsBean(null);
		ControllerUtil.setActiveTag(request, "1");
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddInsurance
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddInsurance(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForInsurance(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditInsurance
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditInsurance(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForInsurance(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickInsurance
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickInsurance(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((VesselProfileAction)actn).getInsBean(), "INSURANCE_GRID", "bean", "insBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGrid[]={"GEAR_GRID"};
		String otherEbean[]={GearEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		if (bean.getStatus_flag() != null) {
			if (bean.getStatus_flag().equals("D"))
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			else {
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
		}else {
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteInsurance
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String onGridDeleteInsurance(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, InsurenceEBean.class, "INSURANCE_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteInsurance(pkValArry);
		}
		if(ret==null)
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) 
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else 
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"INSURANCE_GRID","GEAR_GRID"};
		String ebeanClassName[]={InsurenceEBean.class.getName(),GearEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		return ControllerUtil.multiEntryGetForward(request);

	}

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//INSURANCE DETAIL ENTRY END
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//GEAR DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	private GearEBean gearBean;

	/*********************************************************************
	*
	* Method Name:			okClickForGear
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForGear(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		gearBean = ((VesselProfileAction) actn).getGearBean();
		
		String otherGrid[]={"INSURANCE_GRID"};
		String otherEbean[]={InsurenceEBean.class.getName()};

		
		ControllerUtil.multiEntryAddEdit(actn,gearBean,"GEAR_GRID",request,
				GearEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((VesselProfileAction) actn).setGearBean(null);
		ControllerUtil.setActiveTag(request, "2");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddGear
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddGear(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForGear(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditGear
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditGear(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForGear(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickGear
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickGear(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((VesselProfileAction)actn).getGearBean(), "GEAR_GRID", "bean", "gearBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGrid[]={"INSURANCE_GRID"};
		String otherEbean[]={InsurenceEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		if (bean.getStatus_flag() != null) {
			if (bean.getStatus_flag().equals("D"))
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			else {
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
		}
		else {
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteGear
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String onGridDeleteGear(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, GearEBean.class, "GEAR_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteGear(pkValArry);
		}
		if(ret==null)
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) 
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else 
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "2");
		
		String gridIds[]={"INSURANCE_GRID","GEAR_GRID"};
		String ebeanClassName[]={InsurenceEBean.class.getName(),GearEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		return ControllerUtil.multiEntryGetForward(request);

	}
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//GEAR DETAIL ENTRY END
	//////////////////////////////////////////////////////////////////////////////////////////////////////

	/*********************************************************************
	*
	* Method Name:			lookUpPort
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPort(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	
	public String lookUpAutoPort(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoPort(new String[]{"port_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	// Priyanka Starts as per instruction f suvashis da @ 09.04.2013 : ends//
	
	
	public String lookupPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		request.setAttribute("AjaxData_NoPrint","Y");
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupPort(null));
	}

	public String lookupPorts(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		request.setAttribute("AjaxData_NoPrint","Y");
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupPorts(request.getParameterMap()));
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCountry
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCountry(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCountry(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CountryEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpParty
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpParty(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpParty(params);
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
	* Method Name:			lookUpVesselType
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVesselType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	
	public VesselProfileEBean getBean() {
		return bean;
	}
	public void setBean(VesselProfileEBean bean) {
		this.bean = bean;
	}
	
	public InsurenceEBean getInsBean() {
		return insBean;
	}
	public void setInsBean(InsurenceEBean insBean) {
		this.insBean = insBean;
	}
	public GearEBean getGearBean() {
		return gearBean;
	}
	public void setGearBean(GearEBean gearBean) {
		this.gearBean = gearBean;
	}
	public ArrayList<CntCombo> getMtMvFtDesc() {
		return mtMvFtDesc;
	}
	public void setMtMvFtDesc(ArrayList<CntCombo> mtMvFtDesc) {
		this.mtMvFtDesc = mtMvFtDesc;
	}
	public ArrayList<CntCombo> getPermanentValidityDesc() {
		return permanentValidityDesc;
	}
	public void setPermanentValidityDesc(ArrayList<CntCombo> permanentValidityDesc) {
		this.permanentValidityDesc = permanentValidityDesc;
	}
	public ArrayList<CntCombo> getIspsComplianceDesc() {
		return ispsComplianceDesc;
	}
	public void setIspsComplianceDesc(ArrayList<CntCombo> ispsComplianceDesc) {
		this.ispsComplianceDesc = ispsComplianceDesc;
	}
	public ArrayList<CntCombo> getCapCertificateDesc() {
		return capCertificateDesc;
	}
	public void setCapCertificateDesc(ArrayList<CntCombo> capCertificateDesc) {
		this.capCertificateDesc = capCertificateDesc;
	}
	public ArrayList<CntCombo> getHatchCoverTypeDesc() {
		return hatchCoverTypeDesc;
	}
	public void setHatchCoverTypeDesc(ArrayList<CntCombo> hatchCoverTypeDesc) {
		this.hatchCoverTypeDesc = hatchCoverTypeDesc;
	}
	public ArrayList<CntCombo> getBowThrusterDesc() {
		return bowThrusterDesc;
	}
	public void setBowThrusterDesc(ArrayList<CntCombo> bowThrusterDesc) {
		this.bowThrusterDesc = bowThrusterDesc;
	}
	public ArrayList<CntCombo> getBulbousBowDesc() {
		return bulbousBowDesc;
	}
	public void setBulbousBowDesc(ArrayList<CntCombo> bulbousBowDesc) {
		this.bulbousBowDesc = bulbousBowDesc;
	}
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	public ArrayList<CntCombo> getSbtDesc() {
		return sbtDesc;
	}
	public void setSbtDesc(ArrayList<CntCombo> sbtDesc) {
		this.sbtDesc = sbtDesc;
	}
	

}
