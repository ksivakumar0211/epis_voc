package controller.vessel.master.rate;

import java.math.BigDecimal;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.rate.CancellationRateDetailEBean;
import model.vessel.master.rate.DetentionRateDetailEBean;
import model.vessel.master.rate.ExemptionRateDetailEBean;
import model.vessel.master.rate.IRateSBeanGeneric;
import model.vessel.master.rate.LevyRateDetailEBean;
import model.vessel.master.rate.RateEBean;
import model.vessel.master.rate.RecursiveDetentionDODEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class RateAction extends CommonActionHandler {
	private static final long serialVersionUID = 1L;
	IRateSBeanGeneric objLocalRemote = null;
	
	/*
	 *******************************************************************************************
	 ******************* ALL DECLARATIONS IMPLEMENTATION IS DONE BELOW:STARTS ******************
	 *******************************************************************************************
	 */
	
	private RateEBean bean;
    private ExemptionRateDetailEBean exemptionRateBean;
    private LevyRateDetailEBean levyRateBean;
    private CancellationRateDetailEBean cancellationRateBean;
    private DetentionRateDetailEBean detentionRateBean;
    private ArrayList<CntCombo> delFlagDesc,freeNationalityDesc,vesselOperationDesc,nonWorkingPeriodDesc,levyAppliedflagDesc;
	


	private ArrayList<CntCombo> exemptiondelFlagDesc,ratedelFlagDesc,levydelFlagDesc,cancellationdelFlagDesc,detentiondelFlagDesc;
    
	/*
	 *******************************************************************************************
	 ******************* ALL DECLARATIONS IMPLEMENTATION IS DONE BELOW:ENDS ********************
	 *******************************************************************************************
	 */
	
	
	/*
	 *******************************************************************************************
	 ************** ALL GETER SETER METHODS IMPLEMENTATION IS DONE BELOW:STARTS ****************
	 *******************************************************************************************
	 */
    
	public RateEBean getBean() {
		return bean;
	}

	public void setBean(RateEBean bean) {
		this.bean = bean;
	}
    
	public ExemptionRateDetailEBean getExemptionRateBean() {
		return exemptionRateBean;
	}

	public void setExemptionRateBean(ExemptionRateDetailEBean exemptionRateBean) {
		this.exemptionRateBean = exemptionRateBean;
	}
	
		
	public LevyRateDetailEBean getLevyRateBean() {
		return levyRateBean;
	}

	public void setLevyRateBean(LevyRateDetailEBean levyRateBean) {
		this.levyRateBean = levyRateBean;
	}

	public CancellationRateDetailEBean getCancellationRateBean() {
		return cancellationRateBean;
	}

	public void setCancellationRateBean(
			CancellationRateDetailEBean cancellationRateBean) {
		this.cancellationRateBean = cancellationRateBean;
	}

	public DetentionRateDetailEBean getDetentionRateBean() {
		return detentionRateBean;
	}

	public void setDetentionRateBean(DetentionRateDetailEBean detentionRateBean) {
		this.detentionRateBean = detentionRateBean;
	}

	public ArrayList<CntCombo> getExemptiondelFlagDesc() {
		return exemptiondelFlagDesc;
	}

	public void setExemptiondelFlagDesc(ArrayList<CntCombo> exemptiondelFlagDesc) {
		this.exemptiondelFlagDesc = exemptiondelFlagDesc;
	}

	public ArrayList<CntCombo> getRatedelFlagDesc() {
		return ratedelFlagDesc;
	}

	public void setRatedelFlagDesc(ArrayList<CntCombo> ratedelFlagDesc) {
		this.ratedelFlagDesc = ratedelFlagDesc;
	}

	public ArrayList<CntCombo> getVesselOperationDesc() {
		return vesselOperationDesc;
	}

	public void setVesselOperationDesc(ArrayList<CntCombo> vesselOperationDesc) {
		this.vesselOperationDesc = vesselOperationDesc;
	}

	public ArrayList<CntCombo> getFreeNationalityDesc() {
		return freeNationalityDesc;
	}

	public void setFreeNationalityDesc(ArrayList<CntCombo> freeNationalityDesc) {
		this.freeNationalityDesc = freeNationalityDesc;
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public ArrayList<CntCombo> getNonWorkingPeriodDesc() {
		return nonWorkingPeriodDesc;
	}

	public void setNonWorkingPeriodDesc(ArrayList<CntCombo> nonWorkingPeriodDesc) {
		this.nonWorkingPeriodDesc = nonWorkingPeriodDesc;
	}

	public ArrayList<CntCombo> getLevyAppliedflagDesc() {
		return levyAppliedflagDesc;
	}

	public void setLevyAppliedflagDesc(ArrayList<CntCombo> levyAppliedflagDesc) {
		this.levyAppliedflagDesc = levyAppliedflagDesc;
	}

	public ArrayList<CntCombo> getLevydelFlagDesc() {
		return levydelFlagDesc;
	}

	public void setLevydelFlagDesc(ArrayList<CntCombo> levydelFlagDesc) {
		this.levydelFlagDesc = levydelFlagDesc;
	}

	public ArrayList<CntCombo> getCancellationdelFlagDesc() {
		return cancellationdelFlagDesc;
	}

	public void setCancellationdelFlagDesc(
			ArrayList<CntCombo> cancellationdelFlagDesc) {
		this.cancellationdelFlagDesc = cancellationdelFlagDesc;
	}

	public ArrayList<CntCombo> getDetentiondelFlagDesc() {
		return detentiondelFlagDesc;
	}

	public void setDetentiondelFlagDesc(ArrayList<CntCombo> detentiondelFlagDesc) {
		this.detentiondelFlagDesc = detentiondelFlagDesc;
	}
	
	/*
	 *******************************************************************************************
	 ************** ALL GETER SETER METHODS IMPLEMENTATION IS DONE BELOW:ENDS ******************
	 *******************************************************************************************
	 */

	
	/*
	 *******************************************************************************************
	 ************** MAIN OPERATION METHODS IMPLEMENTATION IS DONE BELOW:STARTS *****************
	 ******* ( ADD,EXECUTE,,SESSION BEAN,CONSTRUCTOR,POPULATEDROPDOWN,EDIT,DELETE,SHOW ) *******
	 *******************************************************************************************
	 */
	
	public RateAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		26-JUL-2011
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
	* Method Name:			populateDropDown
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {

		freeNationalityDesc = new ArrayList<CntCombo>();

		freeNationalityDesc.add(new CntCombo("", "--Please Select--"));
		freeNationalityDesc.add(new CntCombo("C", "Coastal"));
		freeNationalityDesc.add(new CntCombo("F", "Foreign"));
		
		vesselOperationDesc = new ArrayList<CntCombo>();

		vesselOperationDesc.add(new CntCombo("", "--Please Select--"));
		vesselOperationDesc.add(new CntCombo("B1", "Ballast First Trip"));
		vesselOperationDesc.add(new CntCombo("B2", "Ballast Second Trip"));
		vesselOperationDesc.add(new CntCombo("U", "ReShipment/UnShipment/Repair"));
		
		nonWorkingPeriodDesc = new ArrayList<CntCombo>();
		
		nonWorkingPeriodDesc.add(new CntCombo("", "--Please Select--"));
		nonWorkingPeriodDesc.add(new CntCombo("W", "Non Working Period"));
		nonWorkingPeriodDesc.add(new CntCombo("H", "Holiday"));
		
		levyAppliedflagDesc = new ArrayList<CntCombo>();
		
		levyAppliedflagDesc.add(new CntCombo("", "--Please Select--"));
		levyAppliedflagDesc.add(new CntCombo("G", "Gross"));
		levyAppliedflagDesc.add(new CntCombo("N", "Net"));

		exemptiondelFlagDesc = new ArrayList<CntCombo>();
		ratedelFlagDesc = new ArrayList<CntCombo>();
		levydelFlagDesc = new ArrayList<CntCombo>();
		cancellationdelFlagDesc = new ArrayList<CntCombo>();
		detentiondelFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc= new ArrayList<CntCombo>();
		
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No")); 
		ratedelFlagDesc.add(new CntCombo("N", "Yes"));
		ratedelFlagDesc.add(new CntCombo("Y", "No")); 
		exemptiondelFlagDesc.add(new CntCombo("N", "Yes"));
		exemptiondelFlagDesc.add(new CntCombo("Y", "No")); 
		levydelFlagDesc.add(new CntCombo("N", "Yes"));
		levydelFlagDesc.add(new CntCombo("Y", "No")); 
		cancellationdelFlagDesc.add(new CntCombo("N", "Yes"));
		cancellationdelFlagDesc.add(new CntCombo("Y", "No")); 
		detentiondelFlagDesc.add(new CntCombo("N", "Yes"));
		detentiondelFlagDesc.add(new CntCombo("Y", "No")); 
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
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
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		
		request.getSession().setAttribute("SaveButton","enabled");
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
		
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((RateAction) actn).getBean();
			
		}
		
		bean.setOwned_by_port_flag(request.getParameter("bean.owned_by_port_flag")==null?"N":"Y");
		bean.setVice_versa_flag(request.getParameter("bean.vice_versa_flag")==null?"N":"Y");
		bean.setIn_convt_usd_to_inr_flag(request.getParameter("bean.in_convt_usd_to_inr_flag")==null?"N":"Y");
		bean.setOut_convt_usd_to_inr_flag(request.getParameter("bean.out_convt_usd_to_inr_flag")==null?"N":"Y");
		bean.setBsd_grt_flag(request.getParameter("bean.bsd_grt_flag")==null?"N":"Y");
		bean.setBsd_occur_flag(request.getParameter("bean.bsd_occur_flag")==null?"N":"Y");
		bean.setBsd_timeperiod_flag(request.getParameter("bean.bsd_timeperiod_flag")==null?"N":"Y");
		bean.setPart_thereof_flag(request.getParameter("bean.part_thereof_flag")==null?"N":"Y");
		bean.setMore_than_10t_bola_pull_flag(request.getParameter("bean.more_than_10t_bola_pull_flag")==null?"N":"Y");
		

		/*
		 * ******************FOR EXEMPTION DETAILS*************************************
		 */
		
		ArrayList<ExemptionRateDetailEBean> ExemptionRateDetailList = ControllerUtil.multiEntryCollectAll("ExemptionRateDetail_grid_id",request);// M.E. ************************
		if(ExemptionRateDetailList.size()!=0)
		{
			for(int i=0; i<ExemptionRateDetailList.size();i++)
			{
				ExemptionRateDetailEBean exeBean =(ExemptionRateDetailEBean)ExemptionRateDetailList.get(i);
			
				if(exeBean.getNon_abvl_berth_flag().equals("true"))
				{
					exeBean.setNon_abvl_berth_flag("Y");
				}
				else if(exeBean.getNon_abvl_berth_flag().equals("false"))
				{
					exeBean.setNon_abvl_berth_flag("N");
				}
				
				if(exeBean.getShip_idle_flag().equals("true"))
				{
					exeBean.setShip_idle_flag("Y");
				}
				else if(exeBean.getShip_idle_flag().equals("false"))
				{
					exeBean.setShip_idle_flag("N");
				}
				
				if(exeBean.getTranship_flag().equals("true"))
				{
					exeBean.setTranship_flag("Y");
				}
				else if(exeBean.getTranship_flag().equals("false"))
				{
					exeBean.setTranship_flag("N");
				}
				
				if(exeBean.getWrf_crane_faclty_avl_flag().equals("true"))
				{
					exeBean.setWrf_crane_faclty_avl_flag("Y");
				}
				else if(exeBean.getWrf_crane_faclty_avl_flag().equals("false"))
				{
					exeBean.setWrf_crane_faclty_avl_flag("N");
				}
				
			}
		}
		bean.setExemptionRateDetailEBean(ExemptionRateDetailList);
		
		 /*
		 * *********************EXEMPTION DETAILS ENDS*************************************
		 */
		
		/*
		 * ******************FOR LEVY DETAILS*************************************
		 */
		
		ArrayList<LevyRateDetailEBean> LevyRateDetailList = ControllerUtil.multiEntryCollectAll("LevyRateDetail_grid_id",request);// M.E. ************************
		if(LevyRateDetailList.size()!=0)
		{
			for(int i=0; i<LevyRateDetailList.size();i++)
			{
				LevyRateDetailEBean levyBean =(LevyRateDetailEBean)LevyRateDetailList.get(i);
			
				if(levyBean.getPart_thereof_flag().equals("true"))
				{
					levyBean.setPart_thereof_flag("Y");
				}
				else if(levyBean.getPart_thereof_flag().equals("false"))
				{
					levyBean.setPart_thereof_flag("N");
				}
				
				if(levyBean.getVice_versa_flag().equals("true"))
				{
					levyBean.setVice_versa_flag("Y");
				}
				else if(levyBean.getVice_versa_flag().equals("false"))
				{
					levyBean.setVice_versa_flag("N");
				}
				
				if(levyBean.getDust_cargo_flag().equals("true"))
				{
					levyBean.setDust_cargo_flag("Y");
				}
				else if(levyBean.getDust_cargo_flag().equals("false"))
				{
					levyBean.setDust_cargo_flag("N");
				}
				
			}
		}
		bean.setLevyRateDetailEBean(LevyRateDetailList);
		
		 /*
		 * *********************LEVY DETAILS ENDS*************************************
		 */
		
		/*
		 * ******************FOR CANCELLATION DETAILS*************************************
		 */
		
		ArrayList<CancellationRateDetailEBean> CancellationRateDetailList = ControllerUtil.multiEntryCollectAll("CancellationRateDetail_grid_id",request);// M.E. ************************
		if(CancellationRateDetailList.size()!=0)
		{
			for(int i=0; i<CancellationRateDetailList.size();i++)
			{
				CancellationRateDetailEBean cancelBean =(CancellationRateDetailEBean)CancellationRateDetailList.get(i);
			
				if(cancelBean.getCalc_frm_tm_of_appln_flag().equals("true"))
				{
					cancelBean.setCalc_frm_tm_of_appln_flag("Y");
				}
				else if(cancelBean.getCalc_frm_tm_of_appln_flag().equals("false"))
				{
					cancelBean.setCalc_frm_tm_of_appln_flag("N");
				}
				
				if(cancelBean.getCalc_frm_comm_of_serv_flag().equals("true"))
				{
					cancelBean.setCalc_frm_comm_of_serv_flag("Y");
				}
				else if(cancelBean.getCalc_frm_comm_of_serv_flag().equals("false"))
				{
					cancelBean.setCalc_frm_comm_of_serv_flag("N");
				}
				
				
			}
		}
		bean.setCancellationRateDetailEBean(CancellationRateDetailList);
		
		 /*
		 * *********************CANCELLATION DETAILS ENDS*************************************
		 */
		
		/*
		 * ******************FOR DETENTION DETAILS*************************************
		 */
		
		ArrayList<DetentionRateDetailEBean> DetentionRateDetailList = ControllerUtil.multiEntryCollectAll("DetentionRateDetail_grid_id",request);// M.E. ************************
		if(DetentionRateDetailList.size()!=0)
		{
			for(int i=0; i<DetentionRateDetailList.size();i++)
			{
				DetentionRateDetailEBean detentionBean =(DetentionRateDetailEBean)DetentionRateDetailList.get(i);
			
				if(detentionBean.getPart_thereof_flag().equals("true"))
				{
					detentionBean.setPart_thereof_flag("Y");
				}
				else if(detentionBean.getPart_thereof_flag().equals("false"))
				{
					detentionBean.setPart_thereof_flag("N");
				}
				
				
				
			}
		}
		bean.setDetentionRateDetailEBean(DetentionRateDetailList);
		
		 /*
		 * *********************DETENTION DETAILS ENDS*************************************
		 */
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		ControllerUtil.setAuditInfo(request, bean);
		
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Rate Added Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			
			String[] gridIds={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","LevyRateDetail_grid_id"};
			String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
			
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
			ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
			return add(request,response,actn);
		}
		ControllerUtil.multiEntryClean(request);
		((RateAction) actn).setBean(null);
		
		
		
	
		
		return show(request,response,actn); // Forward name
	}
	
	public String copyRow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		request.getSession().setAttribute("COPYROW","copyrow");
		return edit(request,response,actn);
	}

	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		String strPK = (String) request.getParameter("pk");
        
		
		request.getSession().setAttribute("SaveButton","enabled");
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		RateEBean ret = (RateEBean) objLocalRemote.getByPK(strPK);
		
		/*
		 * ******************FOR HEADER*************************************
		 */
		String closerflag=ret.getCloser_flag();
		request.getSession().setAttribute("flag",closerflag);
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
				request.getSession().setAttribute("SaveButton", "disabled");
			//	request.getSession().setAttribute("flag",closerflag );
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
				ret.setCloser_flag("");
			}
		}
		
		
		//--------------------------------------------------------------------
		//code1:---------------
		if(ret.getOwned_by_port_flag()==null ||ret.getOwned_by_port_flag().trim().equals("") )
		{
			ret.setOwned_by_port_flag("false");
		}
		else if(ret.getOwned_by_port_flag().equals("Y"))
		{
			ret.setOwned_by_port_flag("true");
		}
		else if(ret.getOwned_by_port_flag().equals("N"))
		{
			ret.setOwned_by_port_flag("false");
		}
		//--------------------------------------------------------------------
		if(ret.getVice_versa_flag()==null ||ret.getVice_versa_flag().trim().equals(""))
		{
			ret.setVice_versa_flag("false");
		}
		else if(ret.getVice_versa_flag().equals("N"))
		{
			ret.setVice_versa_flag("false");
		}
		else if(ret.getVice_versa_flag().equals("Y"))
		{
			ret.setVice_versa_flag("true");
		}
		
		//---------------------------------------------------------------------------
		if(ret.getIn_convt_usd_to_inr_flag()==null ||ret.getIn_convt_usd_to_inr_flag().trim().equals(""))
		{
			ret.setIn_convt_usd_to_inr_flag("false");
		}
		else if(ret.getIn_convt_usd_to_inr_flag().equals("N"))
		{
			ret.setIn_convt_usd_to_inr_flag("false");
		}
		else if(ret.getIn_convt_usd_to_inr_flag().equals("Y"))
		{
			ret.setIn_convt_usd_to_inr_flag("true");
		}
		//--------------------------------------------------------------------------
		if(ret.getOut_convt_usd_to_inr_flag()==null ||ret.getOut_convt_usd_to_inr_flag().trim().equals(""))
		{
			ret.setOut_convt_usd_to_inr_flag("false");
		}
		else if(ret.getOut_convt_usd_to_inr_flag().equals("N"))
		{
			ret.setOut_convt_usd_to_inr_flag("false");
		}
		else if(ret.getOut_convt_usd_to_inr_flag().equals("Y"))
		{
			ret.setOut_convt_usd_to_inr_flag("true");
		}
		//--------------------------------------------------------------------------
		if(ret.getBsd_grt_flag()==null ||ret.getBsd_grt_flag().trim().equals(""))
		{
			ret.setBsd_grt_flag("false");
		}
		else if(ret.getBsd_grt_flag().equals("N"))
		{
			ret.setBsd_grt_flag("false");
		}
		else if(ret.getBsd_grt_flag().equals("Y"))
		{
			ret.setBsd_grt_flag("true");
		}
		//-------------------------------------------------------------------------------
		if(ret.getBsd_occur_flag()==null ||ret.getBsd_occur_flag().trim().equals("") )
		{
			ret.setBsd_occur_flag("false");
		}
		else if(ret.getBsd_occur_flag().equals("N"))
		{
			ret.setBsd_occur_flag("false");
		}
		else if(ret.getBsd_occur_flag().equals("Y"))
		{
			ret.setBsd_occur_flag("true");
		}
		//-----------------------------------------------------------------------------
		if(ret.getBsd_timeperiod_flag()==null ||ret.getBsd_timeperiod_flag().trim().equals(""))
		{
			ret.setBsd_timeperiod_flag("false");
		}
		else if(ret.getBsd_timeperiod_flag().equals("N"))
		{
			ret.setBsd_timeperiod_flag("false");
		}
		else if(ret.getBsd_timeperiod_flag().equals("Y"))
		{
			ret.setBsd_timeperiod_flag("true");
		}
		//-------------------------------------------------------------------------------
		if(ret.getPart_thereof_flag()==null ||ret.getPart_thereof_flag().trim().equals("") )
		{
			ret.setPart_thereof_flag("false");
		}
		else if(ret.getPart_thereof_flag().equals("N"))
		{
			ret.setPart_thereof_flag("false");
		}
		else if(ret.getPart_thereof_flag().equals("Y"))
		{
			ret.setPart_thereof_flag("true");
		}
		
		//----------------------------------------------------------------------------------
		if(ret.getMore_than_10t_bola_pull_flag()==null ||ret.getMore_than_10t_bola_pull_flag().trim().equals(""))
		{
			ret.setMore_than_10t_bola_pull_flag("false");
		}
		else if(ret.getMore_than_10t_bola_pull_flag().equals("N"))
		{
			ret.setMore_than_10t_bola_pull_flag("false");
		}
		else if(ret.getMore_than_10t_bola_pull_flag().equals("Y"))
		{
			ret.setMore_than_10t_bola_pull_flag("true");
		}
		/// Transient variable for look up
		
		///service lookup 1
		Object servicecd = ret.getService_cd();
		if(servicecd==null)
		{
			ret.setService_desc("");
		}
		else{
				String service_Desc = (String)objLocalRemote.getServicename(servicecd);
				ret.setService_desc(service_Desc);
				
		}
		
		///servicelookup 1 for service type key
				 servicecd = ret.getService_cd();
				if(servicecd==null)
				{
					ret.setService_type_key("");
				}
				else{
						String service_key = (String)objLocalRemote.getServicekey(servicecd);
						ret.setService_type_key(service_key);
						
				}
				
		///Vessel Type lookup 2
				Object vesselcd = ret.getVsl_type_cd();
				if(vesselcd==null)
				{
					ret.setVesseltype("");
				}
				else{
						String vesselname = (String)objLocalRemote.getVesselname(vesselcd);
						ret.setVesseltype(vesselname);
					
				}
	///Location Category From lookup 3
				Object locCatfrom = ret.getLoc_cat_from();
				if(locCatfrom==null)
				{
					ret.setLoc_catName_from("");
				}
				else{
											
						String locCatFromname = (String)objLocalRemote.getLocCatname(locCatfrom);
						ret.setLoc_catName_from(locCatFromname);
						
				}
	///Location Category To lookup 4
				Object locCatto = ret.getLoc_cat_to();
				if(locCatto==null)
				{
					ret.setLoc_catName_to("");
				}
				else{
											
						String locCatToname = (String)objLocalRemote.getLocCatname(locCatto);
						ret.setLoc_catName_to(locCatToname);
						
				}
	///Location From lookup 5
				
				Object locfrom = ret.getLoc_cd_from();
				if(locfrom==null)
				{
					ret.setLoc_name_from("");
				}
				else{
											
						String locFromname = (String)objLocalRemote.getLocname(locfrom);
						ret.setLoc_name_from(locFromname);
						
				}
				///Location To lookup 6
				Object locto = ret.getLoc_cd_to();
				if(locto==null)
				{
					ret.setLoc_name_to("");
				}
				else{
											
						String locToname = (String)objLocalRemote.getLocname(locto);
						ret.setLoc_name_to(locToname);
						
				}
				
				///UOM lookup 7
				Object UOMCD = ret.getUom_cd();
				if(UOMCD==null)
				{
					ret.setUom_desc("");
				}
				else{
					String UOM_Desc = (String)objLocalRemote.getUOMname(UOMCD);
					ret.setUom_desc(UOM_Desc);	
				}
				///Applicable Rate Code lookup 8
				Object ratecd = ret.getRate_cd();
				if(ratecd==null)
				{
					ret.setRate_details("");
				}
				else{
				       
						String ratedetails = (String)objLocalRemote.getRatename(ratecd);
						ret.setRate_details(ratedetails);
						
				}
				///service lookup 9
				Object freeUomcd = ret.getFree_period_uom_cd();
				if(freeUomcd==null)
				{
					ret.setFree_uom_desc("");
				}
				else{
				        String freeUomdesc = (String)objLocalRemote.getUOMname(freeUomcd);
						ret.setFree_uom_desc(freeUomdesc);
					}
				
				
		
		/// Transient Flag Handling for magic div panel	
				// panel 1 flag 
				if(ret.getVsl_type_cd()!=null ||ret.getOwned_by_port_flag().equals("true")||ret.getBsd_grt_flag().equals("true") ||
						ret.getMin_size()!=null	||ret.getMax_size()!=null)
				{
					
						ret.setVessel_type_flag("true");
					
				}
		
				// panel 2 flag 
				if(ret.getLoc_cat_from()!=null || ret.getLoc_cat_to()!=null ||ret.getLoc_cd_from()!=null ||
						ret.getLoc_cd_to()!=null	)
				{
					
					ret.setLocation_flag("true");
					
				}
				// panel 3 flag
				if(ret.getUnit_applicable_per()!=null ||ret.getPart_thereof_flag().equals("true")||ret.getApplicable_rate_cd()!=null ||
						ret.getUom_cd()!=null	||ret.getUnit_applicable_upto()!=null)
				{
					
					ret.setUnit_flag("true");
					
				}
				// panel 4 flag	
				
				if(ret.getFree_period_nationality()==null)
				{
					ret.setFree_period_nationality("");
				}
				if(ret.getFree_period()!=null ||ret.getFree_period_uom_cd()!=null ||
						ret.getFree_period_nationality().equals("C")||ret.getFree_period_nationality().equals("F")	)
				{
					
					
					ret.setDuration_flag("true");
					
				}
				// panel 6 flag	
				
				if(ret.getDouble_bank_percent()!=null )
				{
					
					ret.setDouble_banking_flag("true");
					
				}
				// panel 7 flag	
				
				if(ret.getNot_utilized_inr()!=null	||ret.getNot_utilized_usd()!=null)
				{
					
					ret.setNotutilized_flag("true");
					
				}		
				
		/*
		 * ****************** END FOR HEADER*************************************
		 */
		
		if (actn != null)
		{
			((RateAction) actn).setBean(ret);			
		}
		
		/*
		 * ******************FOR EXEMPTION DETAILS*************************************
		 */
	       
			ArrayList ExemptionRateDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getExemptionRateDetailEBean().toArray(), ExemptionRateDetailEBean.class.getName());
       
	        if(ExemptionRateDetailList==null)
	        {
	        	ret.setExemptionRateDetailEBean(null);
	        }
	        else{ 
	        if(ExemptionRateDetailList.size()!=0)
			{
				for(int i=0; i<ExemptionRateDetailList.size();i++)
				{
					
					
					ExemptionRateDetailEBean exeBean =(ExemptionRateDetailEBean)ExemptionRateDetailList.get(i);
					
					///	Port  lookup 1
					Object portcd = exeBean.getNext_last_port_call();
					if(portcd==null)
					{
						exeBean.setNext_last_port_call_Desc("");
					}
					else{
				            String portname = (String)objLocalRemote.getPortname(portcd);
				            exeBean.setNext_last_port_call_Desc(portname);
						
					}
					///UOM lookup 2
					Object UOMcd = exeBean.getUom_cd();
					if(UOMcd==null)
					{
						exeBean.setUom_desc("");
					}
					else{
				            String uom_Desc = (String)objLocalRemote.getUOMname(UOMcd);
				            exeBean.setUom_desc(uom_Desc);
						
					}
					///free UOM lookup 3
					Object freeuomcd = exeBean.getFree_period_uom_cd();
					if(freeuomcd==null)
					{
						exeBean.setFree_uom_desc("");
					}
					else{
				            String freeuomdesc = (String)objLocalRemote.getUOMname(freeuomcd);
				            exeBean.setFree_uom_desc(freeuomdesc);
						
					}
					//-----------------------------------------------------------------------------------
					if(exeBean.getNon_abvl_berth_flag()==null || exeBean.getNon_abvl_berth_flag().trim().equals(""))
					{
						exeBean.setNon_abvl_berth_flag("false");
					}
					else if(exeBean.getNon_abvl_berth_flag().equals("N"))
					{
						exeBean.setNon_abvl_berth_flag("false");
					}
					else if(exeBean.getNon_abvl_berth_flag().equals("Y"))
					{
						exeBean.setNon_abvl_berth_flag("true");
					}
					//-----------------------------------------------------------------------------------
					if(exeBean.getShip_idle_flag()==null || exeBean.getShip_idle_flag().trim().equals(""))
					{
						exeBean.setShip_idle_flag("false");
					}
					else if(exeBean.getShip_idle_flag().equals("N"))
					{
						exeBean.setShip_idle_flag("false");
					}
					else if(exeBean.getShip_idle_flag().equals("Y"))
					{
						exeBean.setShip_idle_flag("true");
					}
					
					//-----------------------------------------------------------------------------------
					if(exeBean.getTranship_flag()==null || exeBean.getTranship_flag().trim().equals(""))
					{
						exeBean.setTranship_flag("false");
					}
					else if(exeBean.getTranship_flag().equals("N"))
					{
						exeBean.setTranship_flag("false");
					}
					else if(exeBean.getTranship_flag().equals("Y"))
					{
						exeBean.setTranship_flag("true");
					}
					//-----------------------------------------------------------------------------------
					if(exeBean.getWrf_crane_faclty_avl_flag()==null || exeBean.getWrf_crane_faclty_avl_flag().trim().equals(""))
					{
						exeBean.setWrf_crane_faclty_avl_flag("false");
					}
					else if(exeBean.getWrf_crane_faclty_avl_flag().equals("N"))
					{
						exeBean.setWrf_crane_faclty_avl_flag("false");
					}
					else if(exeBean.getWrf_crane_faclty_avl_flag().equals("Y"))
					{
						exeBean.setWrf_crane_faclty_avl_flag("true");
					}
					
					
					

				}
				
			}
			ret.setExemptionRateDetailEBean(null);
	        }
			
			if (ret != null) {
				
				
				ControllerUtil.setShowPageGridData(request,"ExemptionRateDetail_grid_id",ExemptionRateDetailList,ExemptionRateDetailEBean.class.getName());
				
			}
			
			ControllerUtil.multiEntryArrangeAll("ExemptionRateDetail_grid_id", request, ExemptionRateDetailList,actn);// M.E. ************************
			
			
		
		/*
		 * *********************EXEMPTION DETAILS ENDS*************************************
		 */
		
		
			
			/*
			 * ******************FOR LEVY DETAILS*************************************
			 */
		        
				ArrayList LevyRateDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getLevyRateDetailEBean().toArray(), LevyRateDetailEBean.class.getName());
	       
		        if(LevyRateDetailList==null)
		        {
		        	ret.setLevyRateDetailEBean(null);
		        }
		        else{ 
		        if(LevyRateDetailList.size()!=0)
				{
					for(int i=0; i<LevyRateDetailList.size();i++)
					{
						
						
						LevyRateDetailEBean levyBean =(LevyRateDetailEBean)LevyRateDetailList.get(i);
						
						///	Call from  lookup 1
						Object portcd = levyBean.getPort_call_from();
						if(portcd==null)
						{
							levyBean.setCallingfrom("");
						}
						else{
					            String portname = (String)objLocalRemote.getPortname(portcd);
					            levyBean.setCallingfrom(portname);
							
						}
						
						///	Call to  lookup 2
						Object portcd2 = levyBean.getPort_call_to();
						if(portcd2==null)
						{
							levyBean.setCallingto("");
						}
						else{
					            String portname = (String)objLocalRemote.getPortname(portcd2);
					            levyBean.setCallingto(portname);
							
						}
						///UOM lookup 3
						Object UOMcd = levyBean.getUom_cd();
						if(UOMcd==null)
						{
							levyBean.setUom_desc("");
						}
						else{
					            String uom_Desc = (String)objLocalRemote.getUOMname(UOMcd);
					            levyBean.setUom_desc(uom_Desc);
							
						}
						///free UOM lookup 4
						Object freeuomcd = levyBean.getFree_period_uom_cd();
						if(freeuomcd==null)
						{
							levyBean.setFree_uom_desc("");
						}
						else{
					            String freeuomdesc = (String)objLocalRemote.getUOMname(freeuomcd);
					            levyBean.setFree_uom_desc(freeuomdesc);
							
						}
						
						///Location Category From lookup 5
						Object locCatfromlevy = levyBean.getLoc_cat_from();
						if(locCatfromlevy==null)
						{
							levyBean.setLoc_catName_from("");
						}
						else{
													
								String locCatFromname = (String)objLocalRemote.getLocCatname(locCatfromlevy);
								levyBean.setLoc_catName_from(locCatFromname);
								
						}
			            ///Location Category To lookup 6
						Object locCattolevy = levyBean.getLoc_cat_to();
						if(locCattolevy==null)
						{
							ret.setLoc_catName_to("");
						}
						else{
													
								String locCatToname = (String)objLocalRemote.getLocCatname(locCattolevy);
								levyBean.setLoc_catName_to(locCatToname);
								
						}
			           ///Location From lookup 7
						
						Object locfromlevy = levyBean.getLoc_cd_from();
						if(locfromlevy==null)
						{
							levyBean.setLoc_name_from("");
						}
						else{
													
								String locFromname = (String)objLocalRemote.getLocname(locfromlevy);
								levyBean.setLoc_name_from(locFromname);
								
						}
						///Location To lookup 8
						Object loctolevy = levyBean.getLoc_cd_to();
						if(loctolevy==null)
						{
							levyBean.setLoc_name_to("");
						}
						else{
													
								String locToname = (String)objLocalRemote.getLocname(loctolevy);
								levyBean.setLoc_name_to(locToname);
								
						}
//						///Cargo Type To lookup 9
//						Object cargolevy = levyBean.getCargo_type();
//						if(cargolevy==null)
//						{
//							levyBean.setCargo_type_name("");
//						}
//						else{
//													
//								String cargoname = (String)objLocalRemote.getCargotypenow(cargolevy);
//								levyBean.setCargo_type_name(cargoname);
//								
//						}
						///Levy Class To lookup 10
						Object levyclass = levyBean.getLavy_class_cd();
						if(levyclass==null)
						{
							levyBean.setLevy_class_details("");
						}
						else{
													
								String levyclassname = (String)objLocalRemote.getLevyname(levyclass);
								levyBean.setLevy_class_details(levyclassname);
								
						}
						
						///Levy Other To lookup 11
						Object levyother = levyBean.getApplied_levy_cd();
						if(levyother==null)
						{
							levyBean.setApplied_levy_cd("");
						}
						else{
													
								String levyothername = (String)objLocalRemote.getLevyratename(levyother);
								levyBean.setApplied_levy_cd(levyothername);
								
						}
						
						///Vessel Type To lookup 12
						Object vesselcdlevy = levyBean.getVessel_type_cd();
						if(vesselcdlevy==null)
						{
							levyBean.setVesseltype("");
						}
						else{
								String vesselname = (String)objLocalRemote.getVesselname(vesselcdlevy);
								levyBean.setVesseltype(vesselname);
							
						}
						///Applicable Rate Code lookup 13
						Object ratecdlevy = levyBean.getApplicable_rate_cd();
						if(ratecdlevy==null)
						{
							levyBean.setApplication_rate_detail("");
						}
						else{
						       
								String ratedetails = (String)objLocalRemote.getRatename(ratecdlevy);
								levyBean.setApplication_rate_detail(ratedetails);
								
						}
						//----------------------------------------------------------------------------------
						if(levyBean.getPart_thereof_flag()==null ||levyBean.getPart_thereof_flag().trim().equals("") )
						{
							levyBean.setPart_thereof_flag("false");
						}
						else if(levyBean.getPart_thereof_flag().equals("N"))
						{
							levyBean.setPart_thereof_flag("false");
						}
						else if(levyBean.getPart_thereof_flag().equals("Y"))
						{
							levyBean.setPart_thereof_flag("true");
						}
						//----------------------------------------------------------------------------------
						if(levyBean.getVice_versa_flag()==null ||levyBean.getVice_versa_flag().trim().equals(""))
						{
							levyBean.setVice_versa_flag("false");
						}
						else if(levyBean.getVice_versa_flag().equals("N"))
						{
							levyBean.setVice_versa_flag("false");
						}
						else if(levyBean.getVice_versa_flag().equals("Y"))
						{
							levyBean.setVice_versa_flag("true");
						}
					//-------------------------------------------------------------------------------------------							
						if(levyBean.getDust_cargo_flag()==null ||levyBean.getDust_cargo_flag().trim().equals(""))
						{
							levyBean.setDust_cargo_flag("false");
						}
						else if(levyBean.getDust_cargo_flag().equals("N"))
						{
							levyBean.setDust_cargo_flag("false");
						}
						else if(levyBean.getDust_cargo_flag().equals("Y"))
						{
							levyBean.setDust_cargo_flag("true");
						}
					//------------------------------------------------------------------------------------------------	

					}
					
				}
				ret.setLevyRateDetailEBean(null);
		        }
				
				if (ret != null) {
					
					
					ControllerUtil.setShowPageGridData(request,"LevyRateDetail_grid_id",LevyRateDetailList,LevyRateDetailEBean.class.getName());
					
				}
				
				ControllerUtil.multiEntryArrangeAll("LevyRateDetail_grid_id", request, LevyRateDetailList,actn);// M.E. ************************
				
			
			
			/*
			 * *********************LEVY DETAILS ENDS*************************************
			 */
				
			
				/*
				 * ******************FOR CANCELLATION DETAILS*************************************
				 */
			       
					ArrayList CancellationRateDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getCancellationRateDetailEBean().toArray(), CancellationRateDetailEBean.class.getName());
		       
			        if(CancellationRateDetailList==null)
			        {
			        	ret.setCancellationRateDetailEBean(null);
			        }
			        else{ 
			        if(CancellationRateDetailList.size()!=0)
					{
						for(int i=0; i<CancellationRateDetailList.size();i++)
						{
							
							
							CancellationRateDetailEBean cancellationBean =(CancellationRateDetailEBean)CancellationRateDetailList.get(i);
							
							
							///UOM lookup 3
							Object UOMcd = cancellationBean.getUom_cd();
							if(UOMcd==null)
							{
								cancellationBean.setUom_desc("");
							}
							else{
						            String uom_Desc = (String)objLocalRemote.getUOMname(UOMcd);
						            cancellationBean.setUom_desc(uom_Desc);
								
							}
							///free UOM lookup 4
							Object maxuomcd = cancellationBean.getMax_perd_limit_uom_cd();
							if(maxuomcd==null)
							{
								cancellationBean.setPeriod_uom_desc("");
							}
							else{
						            String maxuomdesc = (String)objLocalRemote.getUOMname(maxuomcd);
						            cancellationBean.setPeriod_uom_desc(maxuomdesc);
								
							}
							
							

						}
						
					}
					ret.setCancellationRateDetailEBean(null);
			        }
					
					if (ret != null) {
						
						
						ControllerUtil.setShowPageGridData(request,"CancellationRateDetail_grid_id",CancellationRateDetailList,CancellationRateDetailEBean.class.getName());
						
					}
					
					ControllerUtil.multiEntryArrangeAll("CancellationRateDetail_grid_id", request, CancellationRateDetailList,actn);// M.E. ************************
					
				
				
				/*
				 * ********************* CANCELLATION DETAILS ENDS *************************************
				 */	
					
				
					/*
					 * ******************FOR DETENTION DETAILS*************************************
					 */
				      
						ArrayList DetentionRateDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getDetentionRateDetailEBean().toArray(), DetentionRateDetailEBean.class.getName());
			       
				        if(DetentionRateDetailList==null)
				        {
				        	ret.setDetentionRateDetailEBean(null);
				        }
				        else{ 
				        if(DetentionRateDetailList.size()!=0)
						{
							for(int i=0; i<DetentionRateDetailList.size();i++)
							{
							    DetentionRateDetailEBean detentionBean =(DetentionRateDetailEBean)DetentionRateDetailList.get(i);
								///UOM lookup 3
								Object UOMcd = detentionBean.getUom_cd();
								if(UOMcd==null)
								{
									detentionBean.setUom_desc("");
								}
								else{
							            String uom_Desc = (String)objLocalRemote.getUOMname(UOMcd);
							            detentionBean.setUom_desc(uom_Desc);
									}
								if(detentionBean.getPart_thereof_flag().equals("Y"))
								{
									detentionBean.setPart_thereof_flag("true");
								}
								
								
							}
							
						}
						ret.setDetentionRateDetailEBean(null);
				        }
						
						if (ret != null) {
							
							
							ControllerUtil.setShowPageGridData(request,"DetentionRateDetail_grid_id",DetentionRateDetailList,DetentionRateDetailEBean.class.getName());
							
						}
						
						ControllerUtil.multiEntryArrangeAll("DetentionRateDetail_grid_id", request, DetentionRateDetailList,actn);// M.E. ************************
						
						
					
					/*
					 * ********************* DETENTION DETAILS ENDS *************************************
					 */		
						
						/*
						 * ******************FOR DETENTION DOD DETAILS*************************************
						 * ****************** RECURSIVE DOD DETAILS ****************************************
						 */
						if(DetentionRateDetailList != null)
						{
							for(int i = 0; i < DetentionRateDetailList.size(); i++)
							{
								DetentionRateDetailEBean detentionEBean = (DetentionRateDetailEBean)DetentionRateDetailList.get(i);
							
							
								ArrayList detentionDODList= (ArrayList)ModelUtil.getArrayListFromPersistanceBag(detentionEBean.getRecursiveDetentionDODEBean().toArray(), RecursiveDetentionDODEBean.class.getName());
								detentionEBean.setRecursiveDetentionDODEBean(detentionDODList);
							}
						}
	    copyrow=(String)request.getSession().getAttribute("COPYROW");				
		if(copyrow==null||copyrow.equals("null"))
		{
			String savebutton=(String)request.getSession().getAttribute("SaveButton");
		if(savebutton.equals("disabled"))
			{
			    ControllerUtil.setPageName(request, "Vessel.Master.Rate.View");	
		    }else
		        ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");	
		
		}
		else if(copyrow.equals("copyrow"))
		{
			ControllerUtil.setPageName(request, "Vessel.Master.Rate.Copy Row");	
		}
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	
	/*********************************************************************
	*
	* Method Name:			closerOkedit
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String closerOkedit(HttpServletRequest request,
			HttpServletResponse response, Object actn,Object pk) throws Exception {

		
		String strPK = (String) pk;
        
		
	//	request.getSession().setAttribute("SaveButton","enabled");
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		RateEBean ret = (RateEBean) objLocalRemote.getByPK(strPK);
		
		/*
		 * ******************FOR HEADER*************************************
		 */
		String closerflag=ret.getCloser_flag();
		request.getSession().setAttribute("flag",closerflag);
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
				request.getSession().setAttribute("SaveButton", "disabled");
			//	request.getSession().setAttribute("flag",closerflag );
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
				ret.setCloser_flag("");
			}
		}
		
		
		//--------------------------------------------------------------------
		//code1:---------------
		if(ret.getOwned_by_port_flag()==null ||ret.getOwned_by_port_flag().trim().equals("") )
		{
			ret.setOwned_by_port_flag("false");
		}
		else if(ret.getOwned_by_port_flag().equals("Y"))
		{
			ret.setOwned_by_port_flag("true");
		}
		else if(ret.getOwned_by_port_flag().equals("N"))
		{
			ret.setOwned_by_port_flag("false");
		}
		//--------------------------------------------------------------------
		if(ret.getVice_versa_flag()==null ||ret.getVice_versa_flag().trim().equals(""))
		{
			ret.setVice_versa_flag("false");
		}
		else if(ret.getVice_versa_flag().equals("N"))
		{
			ret.setVice_versa_flag("false");
		}
		else if(ret.getVice_versa_flag().equals("Y"))
		{
			ret.setVice_versa_flag("true");
		}
		
		//---------------------------------------------------------------------------
		if(ret.getIn_convt_usd_to_inr_flag()==null ||ret.getIn_convt_usd_to_inr_flag().trim().equals(""))
		{
			ret.setIn_convt_usd_to_inr_flag("false");
		}
		else if(ret.getIn_convt_usd_to_inr_flag().equals("N"))
		{
			ret.setIn_convt_usd_to_inr_flag("false");
		}
		else if(ret.getIn_convt_usd_to_inr_flag().equals("Y"))
		{
			ret.setIn_convt_usd_to_inr_flag("true");
		}
		//--------------------------------------------------------------------------
		if(ret.getOut_convt_usd_to_inr_flag()==null ||ret.getOut_convt_usd_to_inr_flag().trim().equals(""))
		{
			ret.setOut_convt_usd_to_inr_flag("false");
		}
		else if(ret.getOut_convt_usd_to_inr_flag().equals("N"))
		{
			ret.setOut_convt_usd_to_inr_flag("false");
		}
		else if(ret.getOut_convt_usd_to_inr_flag().equals("Y"))
		{
			ret.setOut_convt_usd_to_inr_flag("true");
		}
		//--------------------------------------------------------------------------
		if(ret.getBsd_grt_flag()==null ||ret.getBsd_grt_flag().trim().equals(""))
		{
			ret.setBsd_grt_flag("false");
		}
		else if(ret.getBsd_grt_flag().equals("N"))
		{
			ret.setBsd_grt_flag("false");
		}
		else if(ret.getBsd_grt_flag().equals("Y"))
		{
			ret.setBsd_grt_flag("true");
		}
		//-------------------------------------------------------------------------------
		if(ret.getBsd_occur_flag()==null ||ret.getBsd_occur_flag().trim().equals("") )
		{
			ret.setBsd_occur_flag("false");
		}
		else if(ret.getBsd_occur_flag().equals("N"))
		{
			ret.setBsd_occur_flag("false");
		}
		else if(ret.getBsd_occur_flag().equals("Y"))
		{
			ret.setBsd_occur_flag("true");
		}
		//-----------------------------------------------------------------------------
		if(ret.getBsd_timeperiod_flag()==null ||ret.getBsd_timeperiod_flag().trim().equals(""))
		{
			ret.setBsd_timeperiod_flag("false");
		}
		else if(ret.getBsd_timeperiod_flag().equals("N"))
		{
			ret.setBsd_timeperiod_flag("false");
		}
		else if(ret.getBsd_timeperiod_flag().equals("Y"))
		{
			ret.setBsd_timeperiod_flag("true");
		}
		//-------------------------------------------------------------------------------
		if(ret.getPart_thereof_flag()==null ||ret.getPart_thereof_flag().trim().equals("") )
		{
			ret.setPart_thereof_flag("false");
		}
		else if(ret.getPart_thereof_flag().equals("N"))
		{
			ret.setPart_thereof_flag("false");
		}
		else if(ret.getPart_thereof_flag().equals("Y"))
		{
			ret.setPart_thereof_flag("true");
		}
		
		//----------------------------------------------------------------------------------
		if(ret.getMore_than_10t_bola_pull_flag()==null ||ret.getMore_than_10t_bola_pull_flag().trim().equals(""))
		{
			ret.setMore_than_10t_bola_pull_flag("false");
		}
		else if(ret.getMore_than_10t_bola_pull_flag().equals("N"))
		{
			ret.setMore_than_10t_bola_pull_flag("false");
		}
		else if(ret.getMore_than_10t_bola_pull_flag().equals("Y"))
		{
			ret.setMore_than_10t_bola_pull_flag("true");
		}
		/// Transient variable for look up
		
		///service lookup 1
		Object servicecd = ret.getService_cd();
		if(servicecd==null)
		{
			ret.setService_desc("");
		}
		else{
				String service_Desc = (String)objLocalRemote.getServicename(servicecd);
				ret.setService_desc(service_Desc);
				
		}
		
		///servicelookup 1 for service type key
				 servicecd = ret.getService_cd();
				if(servicecd==null)
				{
					ret.setService_type_key("");
				}
				else{
						String service_key = (String)objLocalRemote.getServicekey(servicecd);
						ret.setService_type_key(service_key);
						
				}
				
		///Vessel Type lookup 2
				Object vesselcd = ret.getVsl_type_cd();
				if(vesselcd==null)
				{
					ret.setVesseltype("");
				}
				else{
						String vesselname = (String)objLocalRemote.getVesselname(vesselcd);
						ret.setVesseltype(vesselname);
					
				}
	///Location Category From lookup 3
				Object locCatfrom = ret.getLoc_cat_from();
				if(locCatfrom==null)
				{
					ret.setLoc_catName_from("");
				}
				else{
											
						String locCatFromname = (String)objLocalRemote.getLocCatname(locCatfrom);
						ret.setLoc_catName_from(locCatFromname);
						
				}
	///Location Category To lookup 4
				Object locCatto = ret.getLoc_cat_to();
				if(locCatto==null)
				{
					ret.setLoc_catName_to("");
				}
				else{
											
						String locCatToname = (String)objLocalRemote.getLocCatname(locCatto);
						ret.setLoc_catName_to(locCatToname);
						
				}
	///Location From lookup 5
				
				Object locfrom = ret.getLoc_cd_from();
				if(locfrom==null)
				{
					ret.setLoc_name_from("");
				}
				else{
											
						String locFromname = (String)objLocalRemote.getLocname(locfrom);
						ret.setLoc_name_from(locFromname);
						
				}
				///Location To lookup 6
				Object locto = ret.getLoc_cd_to();
				if(locto==null)
				{
					ret.setLoc_name_to("");
				}
				else{
											
						String locToname = (String)objLocalRemote.getLocname(locto);
						ret.setLoc_name_to(locToname);
						
				}
				
				///UOM lookup 7
				Object UOMCD = ret.getUom_cd();
				if(UOMCD==null)
				{
					ret.setUom_desc("");
				}
				else{
					String UOM_Desc = (String)objLocalRemote.getUOMname(UOMCD);
					ret.setUom_desc(UOM_Desc);	
				}
				///Applicable Rate Code lookup 8
				Object ratecd = ret.getRate_cd();
				if(ratecd==null)
				{
					ret.setRate_details("");
				}
				else{
				       
						String ratedetails = (String)objLocalRemote.getRatename(ratecd);
						ret.setRate_details(ratedetails);
						
				}
				///service lookup 9
				Object freeUomcd = ret.getFree_period_uom_cd();
				if(freeUomcd==null)
				{
					ret.setFree_uom_desc("");
				}
				else{
				        String freeUomdesc = (String)objLocalRemote.getUOMname(freeUomcd);
						ret.setFree_uom_desc(freeUomdesc);
					}
				
				
		
		/// Transient Flag Handling for magic div panel	
				// panel 1 flag 
				if(ret.getVsl_type_cd()!=null ||ret.getOwned_by_port_flag().equals("true")||ret.getBsd_grt_flag().equals("true") ||
						ret.getMin_size()!=null	||ret.getMax_size()!=null)
				{
					
						ret.setVessel_type_flag("true");
					
				}
		
				// panel 2 flag 
				if(ret.getLoc_cat_from()!=null || ret.getLoc_cat_to()!=null ||ret.getLoc_cd_from()!=null ||
						ret.getLoc_cd_to()!=null	)
				{
					
					ret.setLocation_flag("true");
					
				}
				// panel 3 flag
				if(ret.getUnit_applicable_per()!=null ||ret.getPart_thereof_flag().equals("true")||ret.getApplicable_rate_cd()!=null ||
						ret.getUom_cd()!=null	||ret.getUnit_applicable_upto()!=null)
				{
					
					ret.setUnit_flag("true");
					
				}
				// panel 4 flag	
				
				if(ret.getFree_period_nationality()==null)
				{
					ret.setFree_period_nationality("");
				}
				if(ret.getFree_period()!=null ||ret.getFree_period_uom_cd()!=null ||
						ret.getFree_period_nationality().equals("C")||ret.getFree_period_nationality().equals("F")	)
				{
					
					
					ret.setDuration_flag("true");
					
				}
				// panel 6 flag	
				
				if(ret.getDouble_bank_percent()!=null )
				{
					
					ret.setDouble_banking_flag("true");
					
				}
				// panel 7 flag	
				
				if(ret.getNot_utilized_inr()!=null	||ret.getNot_utilized_usd()!=null)
				{
					
					ret.setNotutilized_flag("true");
					
				}		
				
		/*
		 * ****************** END FOR HEADER*************************************
		 */
		
		if (actn != null)
		{
			((RateAction) actn).setBean(ret);			
		}
		
		/*
		 * ******************FOR EXEMPTION DETAILS*************************************
		 */
	       
			ArrayList ExemptionRateDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getExemptionRateDetailEBean().toArray(), ExemptionRateDetailEBean.class.getName());
       
	        if(ExemptionRateDetailList==null)
	        {
	        	ret.setExemptionRateDetailEBean(null);
	        }
	        else{ 
	        if(ExemptionRateDetailList.size()!=0)
			{
				for(int i=0; i<ExemptionRateDetailList.size();i++)
				{
					
					
					ExemptionRateDetailEBean exeBean =(ExemptionRateDetailEBean)ExemptionRateDetailList.get(i);
					
					///	Port  lookup 1
					Object portcd = exeBean.getNext_last_port_call();
					if(portcd==null)
					{
						exeBean.setNext_last_port_call_Desc("");
					}
					else{
				            String portname = (String)objLocalRemote.getPortname(portcd);
				            exeBean.setNext_last_port_call_Desc(portname);
						
					}
					///UOM lookup 2
					Object UOMcd = exeBean.getUom_cd();
					if(UOMcd==null)
					{
						exeBean.setUom_desc("");
					}
					else{
				            String uom_Desc = (String)objLocalRemote.getUOMname(UOMcd);
				            exeBean.setUom_desc(uom_Desc);
						
					}
					///free UOM lookup 3
					Object freeuomcd = exeBean.getFree_period_uom_cd();
					if(freeuomcd==null)
					{
						exeBean.setFree_uom_desc("");
					}
					else{
				            String freeuomdesc = (String)objLocalRemote.getUOMname(freeuomcd);
				            exeBean.setFree_uom_desc(freeuomdesc);
						
					}
					//-----------------------------------------------------------------------------------
					if(exeBean.getNon_abvl_berth_flag()==null || exeBean.getNon_abvl_berth_flag().trim().equals(""))
					{
						exeBean.setNon_abvl_berth_flag("false");
					}
					else if(exeBean.getNon_abvl_berth_flag().equals("N"))
					{
						exeBean.setNon_abvl_berth_flag("false");
					}
					else if(exeBean.getNon_abvl_berth_flag().equals("Y"))
					{
						exeBean.setNon_abvl_berth_flag("true");
					}
					//-----------------------------------------------------------------------------------
					if(exeBean.getShip_idle_flag()==null || exeBean.getShip_idle_flag().trim().equals(""))
					{
						exeBean.setShip_idle_flag("false");
					}
					else if(exeBean.getShip_idle_flag().equals("N"))
					{
						exeBean.setShip_idle_flag("false");
					}
					else if(exeBean.getShip_idle_flag().equals("Y"))
					{
						exeBean.setShip_idle_flag("true");
					}
					
					//-----------------------------------------------------------------------------------
					if(exeBean.getTranship_flag()==null || exeBean.getTranship_flag().trim().equals(""))
					{
						exeBean.setTranship_flag("false");
					}
					else if(exeBean.getTranship_flag().equals("N"))
					{
						exeBean.setTranship_flag("false");
					}
					else if(exeBean.getTranship_flag().equals("Y"))
					{
						exeBean.setTranship_flag("true");
					}
					//-----------------------------------------------------------------------------------
					if(exeBean.getWrf_crane_faclty_avl_flag()==null || exeBean.getWrf_crane_faclty_avl_flag().trim().equals(""))
					{
						exeBean.setWrf_crane_faclty_avl_flag("false");
					}
					else if(exeBean.getWrf_crane_faclty_avl_flag().equals("N"))
					{
						exeBean.setWrf_crane_faclty_avl_flag("false");
					}
					else if(exeBean.getWrf_crane_faclty_avl_flag().equals("Y"))
					{
						exeBean.setWrf_crane_faclty_avl_flag("true");
					}
					
					
					

				}
				
			}
			ret.setExemptionRateDetailEBean(null);
	        }
			
			if (ret != null) {
				
				
				ControllerUtil.setShowPageGridData(request,"ExemptionRateDetail_grid_id",ExemptionRateDetailList,ExemptionRateDetailEBean.class.getName());
				
			}
			
			ControllerUtil.multiEntryArrangeAll("ExemptionRateDetail_grid_id", request, ExemptionRateDetailList,actn);// M.E. ************************
			
			
		
		/*
		 * *********************EXEMPTION DETAILS ENDS*************************************
		 */
		
		
			
			/*
			 * ******************FOR LEVY DETAILS*************************************
			 */
		        
				ArrayList LevyRateDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getLevyRateDetailEBean().toArray(), LevyRateDetailEBean.class.getName());
	       
		        if(LevyRateDetailList==null)
		        {
		        	ret.setLevyRateDetailEBean(null);
		        }
		        else{ 
		        if(LevyRateDetailList.size()!=0)
				{
					for(int i=0; i<LevyRateDetailList.size();i++)
					{
						
						
						LevyRateDetailEBean levyBean =(LevyRateDetailEBean)LevyRateDetailList.get(i);
						
						///	Call from  lookup 1
						Object portcd = levyBean.getPort_call_from();
						if(portcd==null)
						{
							levyBean.setCallingfrom("");
						}
						else{
					            String portname = (String)objLocalRemote.getPortname(portcd);
					            levyBean.setCallingfrom(portname);
							
						}
						
						///	Call to  lookup 2
						Object portcd2 = levyBean.getPort_call_to();
						if(portcd2==null)
						{
							levyBean.setCallingto("");
						}
						else{
					            String portname = (String)objLocalRemote.getPortname(portcd2);
					            levyBean.setCallingto(portname);
							
						}
						///UOM lookup 3
						Object UOMcd = levyBean.getUom_cd();
						if(UOMcd==null)
						{
							levyBean.setUom_desc("");
						}
						else{
					            String uom_Desc = (String)objLocalRemote.getUOMname(UOMcd);
					            levyBean.setUom_desc(uom_Desc);
							
						}
						///free UOM lookup 4
						Object freeuomcd = levyBean.getFree_period_uom_cd();
						if(freeuomcd==null)
						{
							levyBean.setFree_uom_desc("");
						}
						else{
					            String freeuomdesc = (String)objLocalRemote.getUOMname(freeuomcd);
					            levyBean.setFree_uom_desc(freeuomdesc);
							
						}
						
						///Location Category From lookup 5
						Object locCatfromlevy = levyBean.getLoc_cat_from();
						if(locCatfromlevy==null)
						{
							levyBean.setLoc_catName_from("");
						}
						else{
													
								String locCatFromname = (String)objLocalRemote.getLocCatname(locCatfromlevy);
								levyBean.setLoc_catName_from(locCatFromname);
								
						}
			            ///Location Category To lookup 6
						Object locCattolevy = levyBean.getLoc_cat_to();
						if(locCattolevy==null)
						{
							ret.setLoc_catName_to("");
						}
						else{
													
								String locCatToname = (String)objLocalRemote.getLocCatname(locCattolevy);
								levyBean.setLoc_catName_to(locCatToname);
								
						}
			           ///Location From lookup 7
						
						Object locfromlevy = levyBean.getLoc_cd_from();
						if(locfromlevy==null)
						{
							levyBean.setLoc_name_from("");
						}
						else{
													
								String locFromname = (String)objLocalRemote.getLocname(locfromlevy);
								levyBean.setLoc_name_from(locFromname);
								
						}
						///Location To lookup 8
						Object loctolevy = levyBean.getLoc_cd_to();
						if(loctolevy==null)
						{
							levyBean.setLoc_name_to("");
						}
						else{
													
								String locToname = (String)objLocalRemote.getLocname(loctolevy);
								levyBean.setLoc_name_to(locToname);
								
						}
//						///Cargo Type To lookup 9
//						Object cargolevy = levyBean.getCargo_type();
//						if(cargolevy==null)
//						{
//							levyBean.setCargo_type_name("");
//						}
//						else{
//													
//								String cargoname = (String)objLocalRemote.getCargotypenow(cargolevy);
//								levyBean.setCargo_type_name(cargoname);
//								
//						}
						///Levy Class To lookup 10
						Object levyclass = levyBean.getLavy_class_cd();
						if(levyclass==null)
						{
							levyBean.setLevy_class_details("");
						}
						else{
													
								String levyclassname = (String)objLocalRemote.getLevyname(levyclass);
								levyBean.setLevy_class_details(levyclassname);
								
						}
						
						///Levy Other To lookup 11
						Object levyother = levyBean.getApplied_levy_cd();
						if(levyother==null)
						{
							levyBean.setApplied_levy_cd("");
						}
						else{
													
								String levyothername = (String)objLocalRemote.getLevyratename(levyother);
								levyBean.setApplied_levy_cd(levyothername);
								
						}
						
						///Vessel Type To lookup 12
						Object vesselcdlevy = levyBean.getVessel_type_cd();
						if(vesselcdlevy==null)
						{
							levyBean.setVesseltype("");
						}
						else{
								String vesselname = (String)objLocalRemote.getVesselname(vesselcdlevy);
								levyBean.setVesseltype(vesselname);
							
						}
						///Applicable Rate Code lookup 13
						Object ratecdlevy = levyBean.getApplicable_rate_cd();
						if(ratecdlevy==null)
						{
							levyBean.setApplication_rate_detail("");
						}
						else{
						       
								String ratedetails = (String)objLocalRemote.getRatename(ratecdlevy);
								levyBean.setApplication_rate_detail(ratedetails);
								
						}
						//----------------------------------------------------------------------------------
						if(levyBean.getPart_thereof_flag()==null ||levyBean.getPart_thereof_flag().trim().equals("") )
						{
							levyBean.setPart_thereof_flag("false");
						}
						else if(levyBean.getPart_thereof_flag().equals("N"))
						{
							levyBean.setPart_thereof_flag("false");
						}
						else if(levyBean.getPart_thereof_flag().equals("Y"))
						{
							levyBean.setPart_thereof_flag("true");
						}
						//----------------------------------------------------------------------------------
						if(levyBean.getVice_versa_flag()==null ||levyBean.getVice_versa_flag().trim().equals(""))
						{
							levyBean.setVice_versa_flag("false");
						}
						else if(levyBean.getVice_versa_flag().equals("N"))
						{
							levyBean.setVice_versa_flag("false");
						}
						else if(levyBean.getVice_versa_flag().equals("Y"))
						{
							levyBean.setVice_versa_flag("true");
						}
					//-------------------------------------------------------------------------------------------							
						if(levyBean.getDust_cargo_flag()==null ||levyBean.getDust_cargo_flag().trim().equals(""))
						{
							levyBean.setDust_cargo_flag("false");
						}
						else if(levyBean.getDust_cargo_flag().equals("N"))
						{
							levyBean.setDust_cargo_flag("false");
						}
						else if(levyBean.getDust_cargo_flag().equals("Y"))
						{
							levyBean.setDust_cargo_flag("true");
						}
					//------------------------------------------------------------------------------------------------	

					}
					
				}
				ret.setLevyRateDetailEBean(null);
		        }
				
				if (ret != null) {
					
					
					ControllerUtil.setShowPageGridData(request,"LevyRateDetail_grid_id",LevyRateDetailList,LevyRateDetailEBean.class.getName());
					
				}
				
				ControllerUtil.multiEntryArrangeAll("LevyRateDetail_grid_id", request, LevyRateDetailList,actn);// M.E. ************************
				
			
			
			/*
			 * *********************LEVY DETAILS ENDS*************************************
			 */
				
			
				/*
				 * ******************FOR CANCELLATION DETAILS*************************************
				 */
			       
					ArrayList CancellationRateDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getCancellationRateDetailEBean().toArray(), CancellationRateDetailEBean.class.getName());
		       
			        if(CancellationRateDetailList==null)
			        {
			        	ret.setCancellationRateDetailEBean(null);
			        }
			        else{ 
			        if(CancellationRateDetailList.size()!=0)
					{
						for(int i=0; i<CancellationRateDetailList.size();i++)
						{
							
							
							CancellationRateDetailEBean cancellationBean =(CancellationRateDetailEBean)CancellationRateDetailList.get(i);
							
							
							///UOM lookup 3
							Object UOMcd = cancellationBean.getUom_cd();
							if(UOMcd==null)
							{
								cancellationBean.setUom_desc("");
							}
							else{
						            String uom_Desc = (String)objLocalRemote.getUOMname(UOMcd);
						            cancellationBean.setUom_desc(uom_Desc);
								
							}
							///free UOM lookup 4
							Object maxuomcd = cancellationBean.getMax_perd_limit_uom_cd();
							if(maxuomcd==null)
							{
								cancellationBean.setPeriod_uom_desc("");
							}
							else{
						            String maxuomdesc = (String)objLocalRemote.getUOMname(maxuomcd);
						            cancellationBean.setPeriod_uom_desc(maxuomdesc);
								
							}
							
							

						}
						
					}
					ret.setCancellationRateDetailEBean(null);
			        }
					
					if (ret != null) {
						
						
						ControllerUtil.setShowPageGridData(request,"CancellationRateDetail_grid_id",CancellationRateDetailList,CancellationRateDetailEBean.class.getName());
						
					}
					
					ControllerUtil.multiEntryArrangeAll("CancellationRateDetail_grid_id", request, CancellationRateDetailList,actn);// M.E. ************************
					
				
				
				/*
				 * ********************* CANCELLATION DETAILS ENDS *************************************
				 */	
					
				
					/*
					 * ******************FOR DETENTION DETAILS*************************************
					 */
				      
						ArrayList DetentionRateDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getDetentionRateDetailEBean().toArray(), DetentionRateDetailEBean.class.getName());
			       
				        if(DetentionRateDetailList==null)
				        {
				        	ret.setDetentionRateDetailEBean(null);
				        }
				        else{ 
				        if(DetentionRateDetailList.size()!=0)
						{
							for(int i=0; i<DetentionRateDetailList.size();i++)
							{
							    DetentionRateDetailEBean detentionBean =(DetentionRateDetailEBean)DetentionRateDetailList.get(i);
								///UOM lookup 3
								Object UOMcd = detentionBean.getUom_cd();
								if(UOMcd==null)
								{
									detentionBean.setUom_desc("");
								}
								else{
							            String uom_Desc = (String)objLocalRemote.getUOMname(UOMcd);
							            detentionBean.setUom_desc(uom_Desc);
									}
								if(detentionBean.getPart_thereof_flag().equals("Y"))
								{
									detentionBean.setPart_thereof_flag("true");
								}
								
								
							}
							
						}
						ret.setDetentionRateDetailEBean(null);
				        }
						
						if (ret != null) {
							
							
							ControllerUtil.setShowPageGridData(request,"DetentionRateDetail_grid_id",DetentionRateDetailList,DetentionRateDetailEBean.class.getName());
							
						}
						
						ControllerUtil.multiEntryArrangeAll("DetentionRateDetail_grid_id", request, DetentionRateDetailList,actn);// M.E. ************************
						
						
					
					/*
					 * ********************* DETENTION DETAILS ENDS *************************************
					 */		
						
						/*
						 * ******************FOR DETENTION DOD DETAILS*************************************
						 * ****************** RECURSIVE DOD DETAILS ****************************************
						 */
						if(DetentionRateDetailList != null)
						{
							for(int i = 0; i < DetentionRateDetailList.size(); i++)
							{
								DetentionRateDetailEBean detentionEBean = (DetentionRateDetailEBean)DetentionRateDetailList.get(i);
							
							
								ArrayList detentionDODList= (ArrayList)ModelUtil.getArrayListFromPersistanceBag(detentionEBean.getRecursiveDetentionDODEBean().toArray(), RecursiveDetentionDODEBean.class.getName());
								detentionEBean.setRecursiveDetentionDODEBean(detentionDODList);
							}
						}
	  
		ControllerUtil.setPageName(request, "Vessel.Master.Rate.View");	
		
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
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((RateAction) actn).getBean();
		}
		
		
		bean.setOwned_by_port_flag(request.getParameter("bean.owned_by_port_flag")==null?"N":"Y");
		bean.setVice_versa_flag(request.getParameter("bean.vice_versa_flag")==null?"N":"Y");
		bean.setIn_convt_usd_to_inr_flag(request.getParameter("bean.in_convt_usd_to_inr_flag")==null?"N":"Y");
		bean.setOut_convt_usd_to_inr_flag(request.getParameter("bean.out_convt_usd_to_inr_flag")==null?"N":"Y");
		bean.setBsd_grt_flag(request.getParameter("bean.bsd_grt_flag")==null?"N":"Y");
		bean.setBsd_occur_flag(request.getParameter("bean.bsd_occur_flag")==null?"N":"Y");
		bean.setBsd_timeperiod_flag(request.getParameter("bean.bsd_timeperiod_flag")==null?"N":"Y");
		bean.setPart_thereof_flag(request.getParameter("bean.part_thereof_flag")==null?"N":"Y");
		bean.setMore_than_10t_bola_pull_flag(request.getParameter("bean.more_than_10t_bola_pull_flag")==null?"N":"Y");
			
		/********************************
		 * MULTI ENTRY START
		 *********************************/
		
		/*
		 * ******************FOR EXEMPTION DETAILS*************************************
		 */
		
	
		ArrayList<ExemptionRateDetailEBean> ExemptionRateDetailList = ControllerUtil.multiEntryCollectAll("ExemptionRateDetail_grid_id",request);// M.E. ************************
		
		if(ExemptionRateDetailList.size()!=0)
		{
			for(int i=0; i<ExemptionRateDetailList.size();i++)
			{
				ExemptionRateDetailEBean exeBean =(ExemptionRateDetailEBean)ExemptionRateDetailList.get(i);
			
			//------------------------------------------------------------------------------------------------	
				if(exeBean.getNon_abvl_berth_flag()==null)
				{
					exeBean.setNon_abvl_berth_flag("N");
				}			
				if(exeBean.getNon_abvl_berth_flag().equals("true"))
				{
					exeBean.setNon_abvl_berth_flag("Y");
				}
				else if(exeBean.getNon_abvl_berth_flag().equals("false"))
				{
					exeBean.setNon_abvl_berth_flag("N");
				}
			//-------------------------------------------------------------------------------------------------	
				
				if(exeBean.getShip_idle_flag()==null)
				{
					exeBean.setShip_idle_flag("N");
				}
				if(exeBean.getShip_idle_flag().equals("true"))
				{
					exeBean.setShip_idle_flag("Y");
				}
				else if(exeBean.getShip_idle_flag().equals("false"))
				{
					exeBean.setShip_idle_flag("N");
				}
		  //-------------------------------------------------------------------------------------------------			
				if(exeBean.getTranship_flag().equals("false"))
				{
					exeBean.setTranship_flag("N");
				}
				if(exeBean.getTranship_flag().equals("true"))
				{
					exeBean.setTranship_flag("Y");
				}
				else if(exeBean.getTranship_flag().equals("false"))
				{
					exeBean.setTranship_flag("N");
				}
		//----------------------------------------------------------------------------------------------------		
				if(exeBean.getWrf_crane_faclty_avl_flag()==null)
				{
					exeBean.setWrf_crane_faclty_avl_flag("N");
				}
				if(exeBean.getWrf_crane_faclty_avl_flag().equals("true"))
				{
					exeBean.setWrf_crane_faclty_avl_flag("Y");
				}
				else if(exeBean.getWrf_crane_faclty_avl_flag().equals("false"))
				{
					exeBean.setWrf_crane_faclty_avl_flag("N");
				}
		//-------------------------------------------------------------------------------------------------------		
			}
		}
		bean.setExemptionRateDetailEBean(ExemptionRateDetailList);	
		/*
		 * *********************EXEMPTION DETAILS ENDS*************************************
		 */
		
		/*
		 * ******************FOR LEVY DETAILS*************************************
		 */
		
		ArrayList<LevyRateDetailEBean> LevyRateDetailList = ControllerUtil.multiEntryCollectAll("LevyRateDetail_grid_id",request);// M.E. ************************
		if(LevyRateDetailList.size()!=0)
		{
			for(int i=0; i<LevyRateDetailList.size();i++)
			{
				LevyRateDetailEBean levyBean =(LevyRateDetailEBean)LevyRateDetailList.get(i);
			
			//-----------------------------------------------------------------------------------------------------					
				if(levyBean.getPart_thereof_flag()==null)
				{
					levyBean.setPart_thereof_flag("N");
				}
				if(levyBean.getPart_thereof_flag().equals("true"))
				{
					levyBean.setPart_thereof_flag("Y");
				}
				else if(levyBean.getPart_thereof_flag().equals("false"))
				{
					levyBean.setPart_thereof_flag("N");
				}
			//--------------------------------------------------------------------------------------------------------	
				if(levyBean.getVice_versa_flag()==null)
				{
					levyBean.setVice_versa_flag("N");
				}
				if(levyBean.getVice_versa_flag().equals("true"))
				{
					levyBean.setVice_versa_flag("Y");
				}
				else if(levyBean.getVice_versa_flag().equals("false"))
				{
					levyBean.setVice_versa_flag("N");
				}
	       //--------------------------------------------------------------------------------------------------------
											
				if(levyBean.getDust_cargo_flag()==null )
				{
					levyBean.setDust_cargo_flag("N");
				}
				else if(levyBean.getDust_cargo_flag().equals("false"))
				{
					levyBean.setDust_cargo_flag("N");
				}
				else if(levyBean.getDust_cargo_flag().equals("true"))
				{
					levyBean.setDust_cargo_flag("Y");
				}
			//------------------------------------------------------------------------------------------------	
				
			}
		}
		bean.setLevyRateDetailEBean(LevyRateDetailList);
		
		 /*
		 * *********************LEVY DETAILS ENDS*************************************
		 */
		
		/*
		 * ******************FOR CANCELLATION DETAILS*************************************
		 */
		
		ArrayList<CancellationRateDetailEBean> CancellationRateDetailList = ControllerUtil.multiEntryCollectAll("CancellationRateDetail_grid_id",request);// M.E. ************************
		if(CancellationRateDetailList.size()!=0)
		{
			for(int i=0; i<CancellationRateDetailList.size();i++)
			{
				CancellationRateDetailEBean cancelBean =(CancellationRateDetailEBean)CancellationRateDetailList.get(i);
			
			//--------------------------------------------------------------------------------------------------------
				if(cancelBean.getCalc_frm_tm_of_appln_flag()==null)
				{
					cancelBean.setCalc_frm_tm_of_appln_flag("N");
				}				
				if(cancelBean.getCalc_frm_tm_of_appln_flag().equals("true"))
				{
					cancelBean.setCalc_frm_tm_of_appln_flag("Y");
				}
				else if(cancelBean.getCalc_frm_tm_of_appln_flag().equals("false"))
				{
					cancelBean.setCalc_frm_tm_of_appln_flag("N");
				}
				
			//--------------------------------------------------------------------------------------------------------	
				if(cancelBean.getCalc_frm_comm_of_serv_flag()==null)
				{
					cancelBean.setCalc_frm_comm_of_serv_flag("N");
				}
				if(cancelBean.getCalc_frm_comm_of_serv_flag().equals("true"))
				{
					cancelBean.setCalc_frm_comm_of_serv_flag("Y");
				}
				else if(cancelBean.getCalc_frm_comm_of_serv_flag().equals("false"))
				{
					cancelBean.setCalc_frm_comm_of_serv_flag("N");
				}
			//--------------------------------------------------------------------------------------------------------		
			}
		}
		bean.setCancellationRateDetailEBean(CancellationRateDetailList);
		
		 /*
		 * *********************CANCELLATION DETAILS ENDS*************************************
		 */
		
		/*
		 * ******************FOR DETENTION DETAILS*************************************
		 */
		
		ArrayList<DetentionRateDetailEBean> DetentionRateDetailList = ControllerUtil.multiEntryCollectAll("DetentionRateDetail_grid_id",request);// M.E. ************************
		if(DetentionRateDetailList.size()!=0)
		{
			for(int i=0; i<DetentionRateDetailList.size();i++)
			{
				DetentionRateDetailEBean detentionBean =(DetentionRateDetailEBean)DetentionRateDetailList.get(i);
			
		    //---------------------------------------------------------------------------------------------- 
				if(detentionBean.getPart_thereof_flag()==null)
				{
					detentionBean.setPart_thereof_flag("N");
				}
				if(detentionBean.getPart_thereof_flag().equals("true"))
				{
					detentionBean.setPart_thereof_flag("Y");
				}
				else if(detentionBean.getPart_thereof_flag().equals("false"))
				{
					detentionBean.setPart_thereof_flag("N");
				}
		   //----------------------------------------------------------------------------------------------	
			}
		}
		bean.setDetentionRateDetailEBean(DetentionRateDetailList);
		
		 /*
		  * *********************DETENTION DETAILS ENDS*************************************
		  */
		
		
		RateEBean oldBean = (RateEBean) objLocalRemote.getByPK(bean.getRate_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/	
		String copyRow = (String)request.getSession().getAttribute("COPYROW");
		if(copyRow==null ||copyRow.equals("null"))
		{
				Object ret = objLocalRemote.edit(bean);
				
				if (((String[])ret)[0].equals("success"))
				{
					ControllerUtil.setPageSuccessMessage(request,
							"Rate Modified Successfully");
				}
				else
				{		
					ControllerUtil.setPageErrorMessage(request, "Error:"
							+ ((Object[]) ret)[1]);
					
					String[] gridIds={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","LevyRateDetail_grid_id"};
					String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
					
					ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
					ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");
					return edit(request, response, actn);
					
				}
		}
		else if(copyRow.equals("copyrow"))
		{
			Object ret = objLocalRemote.copyrow(bean);
			
			if (((String[])ret)[0].equals("success"))
			{
				ControllerUtil.setPageSuccessMessage(request,
						"New Rate Copied From Existed One Successfully");
			}
			else
			{		
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);
				
				String[] gridIds={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","LevyRateDetail_grid_id"};
				String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Copy Row");
				return edit(request, response, actn);
			}
			request.getSession().setAttribute("COPYROW","null");
		}
		ControllerUtil.setPageName(request, "Vessel.Master.Rate.Show");
		return show(request, response, actn);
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
			
			ControllerUtil.setShowPageGridData(request,null,ret,RateEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Vessel.Master.Rate.Show");
		return "show"; // Forward name

	}
	
	
	/*
	 *******************************************************************************************
	 ************** MAIN OPERATION METHODS IMPLEMENTATION IS DONE BELOW:STARTS *****************
	 ********* ( ADD,CONSTRUCTOR,SESSION BEAN,POPULATEDROPDOWN,,SHOW,EDIT,DELETE ) *************
	 *******************************************************************************************
	 */
		
	/*
	 *******************************************************************************************
	 ************** ALL VALIDATE METHODS IMPLEMENTATION IS DONE BELOW:STARTS *******************
	 ************** (HEADER,DETAIL) ************************************************************
	 *******************************************************************************************
	 */
	
	/*********************************************************************
	*
	* Method Name:			validateAddToAddPage
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/

	public String validateAddToAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
			{
						if (actn != null)
						{
							bean = ((RateAction) actn).getBean();
						}
					 
						
					ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
					((RateAction) actn).setBean(bean);
					return "add";
			}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		26-JUL-2011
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
		
							/* ****************************
							 * ADD PAGE VALIDATION Starts *
							 * ****************************/
				
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, atn, "validadd");
		}

		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForExemptionRateOnAddPage")) 
		{
			return validateExemptionAddEdit(request, response, atn, "validadd");
		}
		if (vTask != null && vTask.equals("onOkClickForLevyRateOnAddPage")) 
		{
			return validateLevyAddEdit(request, response, atn, "validadd");
		}
		if (vTask != null && vTask.equals("onOkClickForCancellationRateOnAddPage")) 
		{
			return validateCancellationAddEdit(request, response, atn, "validadd");
		}
		if (vTask != null && vTask.equals("onOkClickForDetentionRateOnAddPage")) 
		{
			return validateDetentionAddEdit(request, response, atn, "validadd");
		}
		
					/* ****************************
					 * Edit PAGE VALIDATION Starts *
					 * ****************************/
			
			if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
			{
			return validateAddEdit(request, response, atn, "edit");
			}
			
			/* EDIT PAGE :: DETAIL VALIDATION STARTS */
			
			if (vTask != null && vTask.equals("onOkClickForExemptionRateOnEditPage")) 
			{
			return validateExemptionAddEdit(request, response, atn, "edit");
			}
			if (vTask != null && vTask.equals("onOkClickForLevyRateOnEditPage")) 
			{
			return validateLevyAddEdit(request, response, atn, "edit");
			}
			if (vTask != null && vTask.equals("onOkClickForCancellationRateOnEditPage")) 
			{
			return validateCancellationAddEdit(request, response, atn, "edit");
			}
			if (vTask != null && vTask.equals("onOkClickForDetentionRateOnEditPage")) 
			{
			return validateDetentionAddEdit(request, response, atn, "edit");
			}

         return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateExemptionAddEdit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Validate the Add/Edit Page of Service. 
	*
	********************************************************************/
	
	//----------------------Exemption	Detail-----------------------------------------------
		private Object validateExemptionAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		boolean notInRange=false;
		boolean nan =false;	
		boolean wrongFormat =false;
  
		
		if (actn != null)
		{
			exemptionRateBean = ((RateAction) actn).getExemptionRateBean();
			bean=((RateAction) actn).getBean();
		}
		
		

		if (exemptionRateBean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			if (exemptionRateBean.getExem_rate_details() == null || exemptionRateBean.getExem_rate_details().length() <= 0) 
			{
				addFieldError("exemptionRateBean.exem_rate_details","Exemption Detail is required.");
				found = true;
			}
			
           // Date Validations:starts
        	
//        	if (exemptionRateBean.getValid_from_s() == null || exemptionRateBean.getValid_from_s().length() <= 0) 
//			{
//				addFieldError("exemptionRateBean.valid_from_s","Valid From Date is required.");
//				found = true;
//			}
//        	if (exemptionRateBean.getValid_upto_s() == null || exemptionRateBean.getValid_upto_s().length() <= 0) 
//			{
//				addFieldError("exemptionRateBean.valid_upto_s","Valid Upto Date is required.");
//				found = true;
//			}
//        	
//        	if((exemptionRateBean.getValid_from_s().isEmpty()==false || exemptionRateBean.getValid_from_s().length() > 0) && (exemptionRateBean.getValid_upto_s().isEmpty()==false || exemptionRateBean.getValid_upto_s().length() > 0))
//        	{
//        		
//        		if (exemptionRateBean.getValid_from().after(
//        				exemptionRateBean.getValid_upto())) {
//        			addFieldError(
//    						"exemptionRateBean.valid_from_s",
//    						"Valid From Date should be before Valid Upto Date.");
//    				found = true;
//    			}
//        		
//        	}
        	        	
        	// Date Validations:ends
			
			/* ***************************************
			 * NON Mandatory Field Validation Starts 
			 * *************************************** */
			if( exemptionRateBean.getUnit_applicable_per().isEmpty() == false || exemptionRateBean.getUnit_applicable_per().length() > 0)
			{
				if(exemptionRateBean.getUom_desc() == null || exemptionRateBean.getUom_desc().length() <= 0)
				{
				addFieldError("exemptionRateBean.uom_desc"," UOM is required.");
				found = true;
				}
			}
			if (exemptionRateBean.getFree_period().isEmpty() == false  || exemptionRateBean.getFree_period().length() > 0) 
			{
				if(exemptionRateBean.getFree_uom_desc() == null || exemptionRateBean.getFree_uom_desc().length() <= 0)
				{
				addFieldError("exemptionRateBean.free_uom_desc","Free Period UOM is required.");
				found = true;
				}
			}
			if( exemptionRateBean.getMax_charge_inr().isEmpty() == false || exemptionRateBean.getMax_charge_inr().length() > 0)
			{
				
				try
				{					
					BigDecimal av1 = new BigDecimal(exemptionRateBean.getMax_charge_inr());
					BigDecimal av2 = new BigDecimal("10000000000");
					if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

						notInRange = true;
					}
					//Check Format
					int size = exemptionRateBean.getMax_charge_inr().length();
				    int indexOfDecimalPt = exemptionRateBean.getMax_charge_inr().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| exemptionRateBean.getMax_charge_inr().startsWith("0")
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
					addFieldError("exemptionRateBean.max_charge_inr","Max Charge (INR) should be numeric.");
					found = true;
				}
				if(notInRange || wrongFormat)
				{
					ControllerUtil.setActiveTag(request, "1");
					addFieldError("exemptionRateBean.max_charge_inr","Max Charge (INR) must be between 0 to 9999999999.99999");
					found = true;			
				}
			}// End of If Block.
			
			
			 notInRange=wrongFormat=false;
			 nan =false;
			 
			 if( exemptionRateBean.getMin_charge_inr().isEmpty() == false || exemptionRateBean.getMin_charge_inr().length() > 0)
				{
					
					try
					{					
						BigDecimal av1 = new BigDecimal(exemptionRateBean.getMin_charge_inr());
						BigDecimal av2 = new BigDecimal("10000000000");
						if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

							notInRange = true;
						}
						//Check Format
						int size = exemptionRateBean.getMin_charge_inr().length();
					    int indexOfDecimalPt = exemptionRateBean.getMin_charge_inr().indexOf('.');
				    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| exemptionRateBean.getMin_charge_inr().startsWith("0")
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
						addFieldError("exemptionRateBean.min_charge_inr","Min Charge (INR) should be numeric.");
						found = true;
					}
					if(notInRange ||wrongFormat)
					{
						ControllerUtil.setActiveTag(request, "1");
						addFieldError("exemptionRateBean.min_charge_inr","Min Charge (INR) must be between 0 to 9999999999.99999");
						found = true;			
					}
				}// End of If Block.
				
				
				 notInRange=wrongFormat=false;
				 nan =false;
				 
							 
				 if( exemptionRateBean.getMin_charge_usd().isEmpty() == false || exemptionRateBean.getMin_charge_usd().length() > 0)
					{
						
						try
						{					
							BigDecimal av1 = new BigDecimal(exemptionRateBean.getMin_charge_usd());
							BigDecimal av2 = new BigDecimal("10000000000");
							if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

								notInRange = true;
							}
							//Check Format
							int size = exemptionRateBean.getMin_charge_usd().length();
						    int indexOfDecimalPt = exemptionRateBean.getMin_charge_usd().indexOf('.');
					    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| exemptionRateBean.getMin_charge_usd().startsWith("0")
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
							addFieldError("exemptionRateBean.min_charge_usd","Min Charge (USD) should be numeric.");
							found = true;
						}
						if(notInRange || wrongFormat )
						{
							ControllerUtil.setActiveTag(request, "1");
							addFieldError("exemptionRateBean.min_charge_usd","Min Charge (USD) must be between 0 to 9999999999.99999");
							found = true;			
						}
					}// End of If Block.
					
					
					 notInRange=wrongFormat=false;
					 nan =false;
					 
					 if( exemptionRateBean.getMax_charge_usd().isEmpty() == false || exemptionRateBean.getMax_charge_usd().length() > 0)
						{
							
							try
							{					
								BigDecimal av1 = new BigDecimal(exemptionRateBean.getMax_charge_usd());
								BigDecimal av2 = new BigDecimal("10000000000");
								if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

									notInRange = true;
								}
								//Check Format
								int size = exemptionRateBean.getMax_charge_usd().length();
							    int indexOfDecimalPt = exemptionRateBean.getMax_charge_usd().indexOf('.');
						    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| exemptionRateBean.getMax_charge_usd().startsWith("0")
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
								addFieldError("exemptionRateBean.max_charge_usd","Max Charge (USD) should be numeric.");
								found = true;
							}
							if(notInRange || wrongFormat)
							{
								ControllerUtil.setActiveTag(request, "1");
								addFieldError("exemptionRateBean.max_charge_usd","Max Charge (USD) must be between 0 to 9999999999.99999");
								found = true;			
							}
						}// End of If Block.
						
						
						 notInRange=wrongFormat=false;
						 nan =false;
						 
						 if( exemptionRateBean.getFree_period().isEmpty() == false || exemptionRateBean.getFree_period().length() > 0)
							{
								
								try
								{					
									Integer.parseInt(exemptionRateBean.getFree_period());
								}
								catch(Exception ne)
								{
									nan = true;
								}
								if(nan)
								{
									ControllerUtil.setActiveTag(request, "1");
									addFieldError("exemptionRateBean.free_period","Free Period should be numeric.");
									found = true;			
								}
							}// End Of If Block.
						 
						 nan = false;
						 
						 if( exemptionRateBean.getUnit_applicable_per().isEmpty() == false || exemptionRateBean.getUnit_applicable_per().length() > 0)
							{
								
								try
								{					
									Integer.parseInt(exemptionRateBean.getUnit_applicable_per());
								}
								catch(Exception ne)
								{
									nan = true;
								}
								if(nan)
								{
									ControllerUtil.setActiveTag(request, "1");
									addFieldError("exemptionRateBean.unit_applicable_per","Per Qty should be numeric.");
									found = true;			
								}
							}// End Of If Block.

			
		}
			
			ControllerUtil.setActiveTag(request, "1");
			
			if (bean != null) 
			{
				
				/* ***************************************
				 * Mandatory Field Validation Starts 
				 * *************************************** */
				
				
						
				/* 'Service' Field validation Starts */
				if (bean.getService_desc() == null || bean.getService_desc().length() <= 0) 
				{
					addFieldError("bean.service_desc","Service is required.");
					found = true;
					ControllerUtil.setActiveTag(request, "0");
				}
				/* 'Service ' Field validation Ends */
			}	
			
			if (found)
			{		
				String gridIds[]={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
				String ebeanClassName[]={ExemptionRateDetailEBean.class.getName(),
						LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
				
				try {
					ControllerUtil.multiEntryRefreshData(request,gridIds,ebeanClassName);// M.E.
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}			
				if(pageName.equals("validadd"))
				{
				  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");	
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
		* Method Name:			validateLevyAddEdit
		* Date of Creation:		20-APR-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				Validate the Add/Edit Page of Service. 
		*
		********************************************************************/
		
		//----------------------Levy Detail-----------------------------------------------
			private Object validateLevyAddEdit(HttpServletRequest request,
					HttpServletResponse response, Object actn, String pageName) {
			boolean found = false;
			boolean nan = false;
			boolean notInRange=false;
			boolean wrongFormat =false;
			
			if (actn != null)
			{
				levyRateBean = ((RateAction) actn).getLevyRateBean();
				bean=((RateAction) actn).getBean();
			}

			if (levyRateBean != null) {
				
				/* ***************************************
				 * Mandatory Field Validation Starts 
				 * *************************************** */
				  
				if (levyRateBean.getLevy_details() == null || levyRateBean.getLevy_details().length() <= 0) 
				{
					addFieldError("levyRateBean.levy_details","Levy Detail is required.");
					found = true;
				}
				
				// Date Validations:starts
	        	
//	        	if (levyRateBean.getValid_from_s() == null || levyRateBean.getValid_from_s().length() <= 0) 
//				{
//					addFieldError("levyRateBean.valid_from_s","Valid From Date is required.");
//					found = true;
//				}
//	        	if (levyRateBean.getValid_upto_s() == null || levyRateBean.getValid_upto_s().length() <= 0) 
//				{
//					addFieldError("levyRateBean.valid_upto_s","Valid Upto Date is required.");
//					found = true;
//				}
//	        		        	
//	        	if((levyRateBean.getValid_from_s().isEmpty()==false || levyRateBean.getValid_from_s().length() > 0) && (levyRateBean.getValid_upto_s().isEmpty()==false || levyRateBean.getValid_upto_s().length() > 0))
//	        	{
//	        		
//	        		if (levyRateBean.getValid_from().after(
//	        				levyRateBean.getValid_upto())) {
//	        			addFieldError(
//	    						"levyRateBean.valid_from_s",
//	    						"Valid From Date should be before Valid Upto Date.");
//	    				found = true;
//	    			}
//	        		
//	        	}
	        	        	
	        	// Date Validations:ends
				
				/* ***************************************
				 * NON Mandatory Field Validation Starts 
				 * *************************************** */
				
				if( levyRateBean.getUnit_applicable_per().isEmpty() == false || levyRateBean.getUnit_applicable_per().length() > 0)
				{  
				  if(levyRateBean.getUom_desc() == null || levyRateBean.getUom_desc().length() <= 0)
				  {
					addFieldError("levyRateBean.uom_desc"," UOM is required.");
					found = true;
				  }
				}
				if (levyRateBean.getFree_period().isEmpty() == false  || levyRateBean.getFree_period().length() > 0) 
				{
					 if(levyRateBean.getFree_uom_desc() == null || levyRateBean.getFree_uom_desc().length() <= 0)
					 {
						addFieldError("levyRateBean.free_uom_desc","Free Period UOM is required.");
						found = true;
					 }	
				}
				 if( levyRateBean.getLevy_rate_inr().isEmpty() == false || levyRateBean.getLevy_rate_inr().length() > 0)
					{
						
						try
						{					
							BigDecimal av1 = new BigDecimal(levyRateBean.getLevy_rate_inr());
							BigDecimal av2 = new BigDecimal("10000000000");
							if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

								notInRange = true;
							}
							//Check Format
							int size = levyRateBean.getLevy_rate_inr().length();
						    int indexOfDecimalPt = levyRateBean.getLevy_rate_inr().indexOf('.');
					    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//||levyRateBean.getLevy_rate_inr().startsWith("0")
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
							ControllerUtil.setActiveTag(request, "2");
							addFieldError("levyRateBean.levy_rate_inr","Levy Rate (INR) should be numeric.");
							found = true;
						}
						if(notInRange || wrongFormat)
						{
							ControllerUtil.setActiveTag(request, "2");
							addFieldError("levyRateBean.levy_rate_inr","Levy Rate (INR) must be between 0 to 9999999999.99999");
							found = true;			
						}
					}// End of If Block.
					
					
					 notInRange=nan=false;
					 nan =false;
					 wrongFormat =false;
					 
					 if( levyRateBean.getLevy_rate_usd().isEmpty() == false || levyRateBean.getLevy_rate_usd().length() > 0)
						{
							
							try
							{					
								BigDecimal av1 = new BigDecimal(levyRateBean.getLevy_rate_usd());
								BigDecimal av2 = new BigDecimal("10000000000");
								if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

									notInRange = true;
								}
								//Check Format
								int size = levyRateBean.getLevy_rate_usd().length();
							    int indexOfDecimalPt = levyRateBean.getLevy_rate_usd().indexOf('.');
						    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1))// ||levyRateBean.getLevy_rate_usd().startsWith("0")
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
								ControllerUtil.setActiveTag(request, "2");
								addFieldError("levyRateBean.levy_rate_usd","Levy Rate (USD) should be numeric.");
								found = true;
							}
							if(notInRange)
							{
								ControllerUtil.setActiveTag(request, "2");
								addFieldError("levyRateBean.levy_rate_usd","Levy Rate (USD) must be between 0 to 9999999999.99999");
								found = true;			
							}
						}// End of If Block.
						
						
						 notInRange=nan=false;
						 nan =false;
						
				
				 if( levyRateBean.getUnit_applicable_per().isEmpty() == false || levyRateBean.getUnit_applicable_per().length() > 0)
					{
						
						try
						{					
							Integer.parseInt(levyRateBean.getUnit_applicable_per());
						}
						catch(Exception ne)
						{
							nan = true;
						}
						if(nan)
						{
							ControllerUtil.setActiveTag(request, "2");
							addFieldError("levyRateBean.unit_applicable_per","Per Qty should be numeric.");
							found = true;			
						}
					}// End Of If Block.
				 
				 nan = false;
				 
				 if( levyRateBean.getFree_period().isEmpty() == false || levyRateBean.getFree_period().length() > 0)
					{
						
						try
						{					
							Integer.parseInt(levyRateBean.getFree_period());
						}
						catch(Exception ne)
						{
							nan = true;
						}
						if(nan)
						{
							ControllerUtil.setActiveTag(request, "2");
							addFieldError("levyRateBean.free_period","Free Period should be numeric.");
							found = true;			
						}
					}// End Of If Block.
				 
                 nan = false;
				 
				 if( levyRateBean.getPriority_berth_period().isEmpty() == false || levyRateBean.getPriority_berth_period().length() > 0)
					{
						
						try
						{					
							Integer.parseInt(levyRateBean.getPriority_berth_period());
						}
						catch(Exception ne)
						{
							nan = true;
						}
						if(nan)
						{
							ControllerUtil.setActiveTag(request, "2");
							addFieldError("levyRateBean.priority_berth_period","Priority Berth Period should be numeric.");
							found = true;			
						}
					}// End Of If Block.
				 
                 nan = false;
				 
				 if( levyRateBean.getPriority_berth_percent().isEmpty() == false || levyRateBean.getPriority_berth_percent().length() > 0)
					{
						
						try
						{					
							Integer.parseInt(levyRateBean.getPriority_berth_percent());
						}
						catch(Exception ne)
						{
							nan = true;
						}
						if(nan)
						{
							ControllerUtil.setActiveTag(request, "2");
							addFieldError("levyRateBean.priority_berth_percent","Priority Berth Charge should be numeric.");
							found = true;			
						}
					}// End Of If Block.
				 
                 nan = false;
				 
				 if( levyRateBean.getOutsting_priority_period().isEmpty() == false || levyRateBean.getOutsting_priority_period().length() > 0)
					{
						
						try
						{					
							Integer.parseInt(levyRateBean.getOutsting_priority_period());
						}
						catch(Exception ne)
						{
							nan = true;
						}
						if(nan)
						{
							ControllerUtil.setActiveTag(request, "2");
							addFieldError("levyRateBean.outsting_priority_period","Outsting Priority Berth Period should be numeric.");
							found = true;			
						}
					}// End Of If Block.
				 
                 nan = false;
				 
				 if( levyRateBean.getOutsting_priority_percent().isEmpty() == false || levyRateBean.getOutsting_priority_percent().length() > 0)
					{
						
						try
						{					
							Integer.parseInt(levyRateBean.getOutsting_priority_percent());
						}
						catch(Exception ne)
						{
							nan = true;
						}
						if(nan)
						{
							ControllerUtil.setActiveTag(request, "2");
							addFieldError("levyRateBean.outsting_priority_percent","Outsting Priority Berth Charge should be numeric.");
							found = true;			
						}
					}// End Of If Block.
				 
                 nan = false;
				 
				 if( levyRateBean.getCargo_handle_rate_per_mt().isEmpty() == false || levyRateBean.getCargo_handle_rate_per_mt().length() > 0)
					{
						
						try
						{					
							Integer.parseInt(levyRateBean.getCargo_handle_rate_per_mt());
						}
						catch(Exception ne)
						{
							nan = true;
						}
						if(nan)
						{
							ControllerUtil.setActiveTag(request, "2");
							addFieldError("levyRateBean.cargo_handle_rate_per_mt"," Cargo Handle Rate should be numeric.");
							found = true;			
						}
					}// End Of If Block.
				

			}
				
			    
				ControllerUtil.setActiveTag(request, "2");
				
				if (bean != null) 
				{
					
					/* ***************************************
					 * Mandatory Field Validation Starts 
					 * *************************************** */
					
					
							
					/* 'Service' Field validation Starts */
					if (bean.getService_desc() == null || bean.getService_desc().length() <= 0) 
					{
						addFieldError("bean.service_desc","Service is required.");
						found = true;
						ControllerUtil.setActiveTag(request, "0");
					}
					/* 'Service ' Field validation Ends */
				}	
				if (found)
				{		
					String gridIds[]={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
					String ebeanClassName[]={ExemptionRateDetailEBean.class.getName(),
							LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
					
					try {
						ControllerUtil.multiEntryRefreshData(request,gridIds,ebeanClassName);// M.E.
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}			
					if(pageName.equals("validadd"))
					{
					  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");	
					}
					else if(pageName.equals("edit"))
					{
					  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");	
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
			* Method Name:			validateCancellationAddEdit
			* Date of Creation:		20-APR-2012
			* Author Name:			Data Core India Pvt. Ltd.
			* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
			* Outputs:				java.lang.String
			* Purpose:				Validate the Add/Edit Page of Service. 
			*
			********************************************************************/
			
			//----------------------Cancellation Detail-----------------------------------------------
				private Object validateCancellationAddEdit(HttpServletRequest request,
						HttpServletResponse response, Object actn, String pageName) {
				boolean found = false;
				boolean nan = false;
				boolean notInRange=false;
				boolean	wrongFormat=false;	
		  
				
				if (actn != null)
				{
					cancellationRateBean = ((RateAction) actn).getCancellationRateBean();
					bean =((RateAction) actn).getBean();
				}

				if (cancellationRateBean != null) {
					
					/* ***************************************
					 * Mandatory Field Validation Starts 
					 * *************************************** */
					
					if (cancellationRateBean.getCancel_chrg_details() == null || cancellationRateBean.getCancel_chrg_details().length() <= 0) 
					{
						addFieldError("cancellationRateBean.cancel_chrg_details"," Cancellation Detail is required.");
						found = true;
					}
					
					// Date Validations:starts
		        	
//		        	if (cancellationRateBean.getValid_from_s() == null || cancellationRateBean.getValid_from_s().length() <= 0) 
//					{
//						addFieldError("cancellationRateBean.valid_from_s","Valid From Date is required.");
//						found = true;
//					}
//		        	if (cancellationRateBean.getValid_upto_s() == null || cancellationRateBean.getValid_upto_s().length() <= 0) 
//					{
//						addFieldError("cancellationRateBean.valid_upto_s","Valid Upto Date is required.");
//						found = true;
//					}
//		        			        	
//		        	if((cancellationRateBean.getValid_from_s().isEmpty()==false || cancellationRateBean.getValid_from_s().length() > 0) && (cancellationRateBean.getValid_upto_s().isEmpty()==false || cancellationRateBean.getValid_upto_s().length() > 0))
//		        	{
//		        		
//		        		if (cancellationRateBean.getValid_from().after(
//		        				cancellationRateBean.getValid_upto())) {
//		        			addFieldError(
//		    						"cancellationRateBean.valid_from_s",
//		    						"Valid From Date should be before Valid Upto Date.");
//		    				found = true;
//		    			}
//		        		
//		        	}
		        	        	
		        	// Date Validations:ends
					
					/* ***************************************
					 * NON Mandatory Field Validation Starts 
					 * *************************************** */
					
					if( cancellationRateBean.getMax_perd_limit_unit_appl_per().isEmpty() == false || cancellationRateBean.getMax_perd_limit_unit_appl_per().length() > 0)
					{
						if(cancellationRateBean.getPeriod_uom_desc() == null || cancellationRateBean.getPeriod_uom_desc().length() <= 0)
						{
						addFieldError("cancellationRateBean.period_uom_desc"," Limitation of Max. Period UOM is required.");
						found = true;
						}
					}
					if( cancellationRateBean.getUnit_applicable_per().isEmpty() == false || cancellationRateBean.getUnit_applicable_per().length() > 0)
					{   if(cancellationRateBean.getUom_desc() == null || cancellationRateBean.getUom_desc().length() <= 0)
							{
								addFieldError("cancellationRateBean.uom_desc"," UOM is required.");
								found = true;
							}
					}
					
					 if( cancellationRateBean.getUnit_applicable_per().isEmpty() == false || cancellationRateBean.getUnit_applicable_per().length() > 0)
						{
							
							try
							{					
								Integer.parseInt(cancellationRateBean.getUnit_applicable_per());
							}
							catch(Exception ne)
							{
								nan = true;
							}
							if(nan)
							{
								ControllerUtil.setActiveTag(request, "3");
								addFieldError("cancellationRateBean.unit_applicable_per","Per Qty should be numeric.");
								found = true;			
							}
						}// End Of If Block.
					 
					 nan = false;
					 
					 if( cancellationRateBean.getMax_perd_limit_unit_appl_per().isEmpty() == false || cancellationRateBean.getMax_perd_limit_unit_appl_per().length() > 0)
						{
							
							try
							{					
								Integer.parseInt(cancellationRateBean.getMax_perd_limit_unit_appl_per());
							}
							catch(Exception ne)
							{
								nan = true;
							}
							if(nan)
							{
								ControllerUtil.setActiveTag(request, "3");
								addFieldError("cancellationRateBean.max_perd_limit_unit_appl_per","Limitation Of Max. Period should be numeric.");
								found = true;			
							}
						}// End Of If Block.
					 
					 notInRange=wrongFormat=false;
					 nan =false;
					 
					 if( cancellationRateBean.getMin_charge_inr().isEmpty() == false || cancellationRateBean.getMin_charge_inr().length() > 0)
						{
							
							try
							{					
								BigDecimal av1 = new BigDecimal(cancellationRateBean.getMin_charge_inr());
								BigDecimal av2 = new BigDecimal("10000000000");
								if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

									notInRange = true;
								}
								//Check Format
								int size = cancellationRateBean.getMin_charge_inr().length();
							    int indexOfDecimalPt = cancellationRateBean.getMin_charge_inr().indexOf('.');
						    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| cancellationRateBean.getMin_charge_inr().startsWith("0")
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
								ControllerUtil.setActiveTag(request, "3");
								addFieldError("cancellationRateBean.min_charge_inr","Min Charge (INR) should be numeric.");
								found = true;
							}
							if(notInRange ||wrongFormat)
							{
								ControllerUtil.setActiveTag(request, "3");
								addFieldError("cancellationRateBean.min_charge_inr","Min Charge (INR) must be between 0 to 9999999999.99999");
								found = true;			
							}
						}// End of If Block.
						
					 notInRange=wrongFormat=false;
					 nan =false;
					 
					 if( cancellationRateBean.getMax_charge_inr().isEmpty() == false || cancellationRateBean.getMax_charge_inr().length() > 0)
						{
							
							try
							{					
								BigDecimal av1 = new BigDecimal(cancellationRateBean.getMax_charge_inr());
								BigDecimal av2 = new BigDecimal("10000000000");
								if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

									notInRange = true;
								}
								//Check Format
								int size = cancellationRateBean.getMax_charge_inr().length();
							    int indexOfDecimalPt = cancellationRateBean.getMax_charge_inr().indexOf('.');
						    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| cancellationRateBean.getMax_charge_inr().startsWith("0")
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
								ControllerUtil.setActiveTag(request, "3");
								addFieldError("cancellationRateBean.max_charge_inr","Max Charge (INR) should be numeric.");
								found = true;
							}
							if(notInRange ||wrongFormat)
							{
								ControllerUtil.setActiveTag(request, "3");
								addFieldError("cancellationRateBean.max_charge_inr","Max Charge (INR) must be between 0 to 9999999999.99999");
								found = true;			
							}
						}// End of If Block.
						
						
						 notInRange=wrongFormat=false;
						 nan =false;
						 
									 
						 if( cancellationRateBean.getMin_charge_usd().isEmpty() == false || cancellationRateBean.getMin_charge_usd().length() > 0)
							{
								
								try
								{					
									BigDecimal av1 = new BigDecimal(cancellationRateBean.getMin_charge_usd());
									BigDecimal av2 = new BigDecimal("10000000000");
									if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

										notInRange = true;
									}
									//Check Format
									int size = cancellationRateBean.getMin_charge_usd().length();
								    int indexOfDecimalPt = cancellationRateBean.getMin_charge_usd().indexOf('.');
							    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| cancellationRateBean.getMin_charge_usd().startsWith("0")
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
									ControllerUtil.setActiveTag(request, "3");
									addFieldError("cancellationRateBean.min_charge_usd","Min Charge (USD) should be numeric.");
									found = true;
								}
								if(notInRange || wrongFormat )
								{
									ControllerUtil.setActiveTag(request, "3");
									addFieldError("cancellationRateBean.min_charge_usd","Min Charge (USD) must be between 0 to 9999999999.99999");
									found = true;			
								}
							}// End of If Block.
							
							
							 notInRange=wrongFormat=false;
							 nan =false;
							 
							 if( cancellationRateBean.getMax_charge_usd().isEmpty() == false || cancellationRateBean.getMax_charge_usd().length() > 0)
								{
									
									try
									{					
										BigDecimal av1 = new BigDecimal(cancellationRateBean.getMax_charge_usd());
										BigDecimal av2 = new BigDecimal("10000000000");
										if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

											notInRange = true;
										}
										//Check Format
										int size = cancellationRateBean.getMax_charge_usd().length();
									    int indexOfDecimalPt = cancellationRateBean.getMax_charge_usd().indexOf('.');
								    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| cancellationRateBean.getMax_charge_usd().startsWith("0")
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
										ControllerUtil.setActiveTag(request, "3");
										addFieldError("cancellationRateBean.max_charge_usd","Max Charge (USD) should be numeric.");
										found = true;
									}
									if(notInRange || wrongFormat)
									{
										ControllerUtil.setActiveTag(request, "3");
										addFieldError("cancellationRateBean.max_charge_usd","Max Charge (USD) must be between 0 to 9999999999.99999");
										found = true;			
									}
								}// End of If Block.
	
					 
				}
					
					ControllerUtil.setActiveTag(request, "3");
					if (bean != null) 
					{
						
						/* ***************************************
						 * Mandatory Field Validation Starts 
						 * *************************************** */
						
						
								
						/* 'Service' Field validation Starts */
						if (bean.getService_desc() == null || bean.getService_desc().length() <= 0) 
						{
							addFieldError("bean.service_desc","Service is required.");
							found = true;
							ControllerUtil.setActiveTag(request, "0");
						}
						/* 'Service ' Field validation Ends */
					}	
					if (found)
					{		
						String gridIds[]={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
						String ebeanClassName[]={ExemptionRateDetailEBean.class.getName(),
								LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
						
						try {
							ControllerUtil.multiEntryRefreshData(request,gridIds,ebeanClassName);// M.E.
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}			
						if(pageName.equals("validadd"))
						{
						  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");	
						}
						else if(pageName.equals("edit"))
						{
						  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");	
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
				* Method Name:			validateDetentionAddEdit
				* Date of Creation:		20-APR-2012
				* Author Name:			Data Core India Pvt. Ltd.
				* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
				* Outputs:				java.lang.String
				* Purpose:				Validate the Add/Edit Page of Service. 
				*
				********************************************************************/
				
				//----------------------Detention Detail-----------------------------------------------
					private Object validateDetentionAddEdit(HttpServletRequest request,
							HttpServletResponse response, Object actn, String pageName) {
					
					boolean found = false;
					boolean notInRange=false;
					boolean nan =false;	
					boolean wrongFormat =false;
					
					if (actn != null)
					{
						detentionRateBean = ((RateAction) actn).getDetentionRateBean();
						bean = ((RateAction) actn).getBean();
					}

					if (detentionRateBean != null) {
						
						/* ***************************************
						 * Mandatory Field Validation Starts 
						 * *************************************** */
						

			        	if (detentionRateBean.getDeten_chrg_details() == null || detentionRateBean.getDeten_chrg_details().length() <= 0) 
						{
							addFieldError("detentionRateBean.deten_chrg_details"," Detention Detail is required.");
							found = true;
						}
			        	
			        	// Date Validations:starts
			        	
//			        	if (detentionRateBean.getValid_from_s() == null || detentionRateBean.getValid_from_s().length() <= 0) 
//						{
//							addFieldError("detentionRateBean.valid_from_s","Valid From Date is required.");
//							found = true;
//						}
//			        	if (detentionRateBean.getValid_upto_s() == null || detentionRateBean.getValid_upto_s().length() <= 0) 
//						{
//							addFieldError("detentionRateBean.valid_upto_s","Valid Upto Date is required.");
//							found = true;
//						}
//			        				        	
//			        	if((detentionRateBean.getValid_from_s().isEmpty()==false || detentionRateBean.getValid_from_s().length() > 0) && (detentionRateBean.getValid_upto_s().isEmpty()==false || detentionRateBean.getValid_upto_s().length() > 0))
//			        	{
//			        		
//			        		if (detentionRateBean.getValid_from().after(
//			        				detentionRateBean.getValid_upto())) {
//			        			addFieldError(
//			    						"detentionRateBean.valid_from_s",
//			    						"Valid From Date should be before Valid Upto Date.");
//			    				found = true;
//			    			}
//			        		
//			        	}
			        	
			        	        	
			        	// Date Validations:ends
			        	
						/* ***************************************
						 * NON Mandatory Field Validation Starts 
						 * *************************************** */
			        	if (detentionRateBean.getUnit_applicable_per().isEmpty() == false || detentionRateBean.getUnit_applicable_per().length() > 0) 
						{
			        		if(detentionRateBean.getUom_desc() == null || detentionRateBean.getUom_desc().length() <= 0)
			        		 {
								addFieldError("detentionRateBean.uom_desc"," UOM is required.");
								found = true;
			        		  }
						}
						if( detentionRateBean.getDeten_chrg_inr().isEmpty() == false || detentionRateBean.getDeten_chrg_inr().length() > 0)
						{
							
							try
							{					
								BigDecimal av1 = new BigDecimal(detentionRateBean.getDeten_chrg_inr());
								BigDecimal av2 = new BigDecimal("10000000000");
								if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

									notInRange = true;
								}
								//Check Format
								int size = detentionRateBean.getDeten_chrg_inr().length();
							    int indexOfDecimalPt = detentionRateBean.getDeten_chrg_inr().indexOf('.');
						    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| detentionRateBean.getDeten_chrg_inr().startsWith("0")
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
								ControllerUtil.setActiveTag(request, "4");
								addFieldError("detentionRateBean.deten_chrg_inr","Detention Charge (INR) should be numeric.");
								found = true;
							}
							if(notInRange ||wrongFormat )
							{
								ControllerUtil.setActiveTag(request, "4");
								addFieldError("detentionRateBean.deten_chrg_inr","Detention Charge (INR) must be between 0 to 9999999999.99999");
								found = true;			
							}
						}// End of If Block.
						
						
						 notInRange=nan=false;
						 nan =false;
						 wrongFormat =false;
						 
						 if( detentionRateBean.getDeten_chrg_usd().isEmpty() == false || detentionRateBean.getDeten_chrg_usd().length() > 0)
							{
								
								try
								{					
									BigDecimal av1 = new BigDecimal(detentionRateBean.getDeten_chrg_usd());
									BigDecimal av2 = new BigDecimal("10000000000");
									if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

										notInRange = true;
									}
									//Check Format
									int size = detentionRateBean.getDeten_chrg_usd().length();
								    int indexOfDecimalPt = detentionRateBean.getDeten_chrg_usd().indexOf('.');
							    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| detentionRateBean.getDeten_chrg_usd().startsWith("0")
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
									ControllerUtil.setActiveTag(request, "4");
									addFieldError("detentionRateBean.deten_chrg_usd","Detention Charge (USD) should be numeric.");
									found = true;
								}
								if(notInRange || wrongFormat)
								{
									ControllerUtil.setActiveTag(request, "4");
									addFieldError("detentionRateBean.deten_chrg_usd","Detention Charge (USD) must be between 0 to 9999999999.99999");
									found = true;			
								}
							}// End of If Block.
							
							
						
									 nan =false;
									 
									 if( detentionRateBean.getUnit_applicable_per().isEmpty() == false || detentionRateBean.getUnit_applicable_per().length() > 0)
										{
											
											try
											{					
												Integer.parseInt(detentionRateBean.getUnit_applicable_per());
											}
											catch(Exception ne)
											{
												nan = true;
											}
											if(nan)
											{
												ControllerUtil.setActiveTag(request, "4");
												addFieldError("detentionRateBean.unit_applicable_per","Per Qty should be numeric.");
												found = true;			
											}
										}// End Of If Block.
									 
									 nan = false;
									 
									 if( detentionRateBean.getUnit_applicable_upto().isEmpty() == false || detentionRateBean.getUnit_applicable_upto().length() > 0)
										{
											
											try
											{					
												Integer.parseInt(detentionRateBean.getUnit_applicable_upto());
											}
											catch(Exception ne)
											{
												nan = true;
											}
											if(nan)
											{
												ControllerUtil.setActiveTag(request, "4");
												addFieldError("detentionRateBean.unit_applicable_upto","Qty Applicable Upto should be numeric.");
												found = true;			
											}
										}// End Of If Block.


					}
						
						ControllerUtil.setActiveTag(request, "4");
						
						if (bean != null) 
						{
							
							/* ***************************************
							 * Mandatory Field Validation Starts 
							 * *************************************** */
							
							
									
							/* 'Service' Field validation Starts */
							if (bean.getService_desc() == null || bean.getService_desc().length() <= 0) 
							{
								addFieldError("bean.service_desc","Service is required.");
								found = true;
								ControllerUtil.setActiveTag(request, "0");
							}
							/* 'Service ' Field validation Ends */
						}	
						
						if (found)
						{		
							String gridIds[]={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
							String ebeanClassName[]={ExemptionRateDetailEBean.class.getName(),
									LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
							
							try {
								ControllerUtil.multiEntryRefreshData(request,gridIds,ebeanClassName);// M.E.
							} catch (Exception e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}			
							if(pageName.equals("validadd"))
							{
							  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");	
							}
							else if(pageName.equals("edit"))
							{
							  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");	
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
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				Validate the Add/Edit Page of Service Type.  
		*
		********************************************************************/
		//----------------------  Header -----------------------------------------------	
		private Object validateAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) 
		{
			// TODO Auto-generated method stub
			
			boolean found = false;
			boolean notInRange=false;
			boolean nan =false;
			boolean wrongFormat =false;
			
			if (actn != null)
			{
				bean = ((RateAction) actn).getBean();
			}

			if (bean != null) 
			{
				
				/* ***************************************
				 * Mandatory Field Validation Starts 
				 * *************************************** */
				
				
						
				/* 'Service' Field validation Starts */
				if (bean.getService_desc() == null || bean.getService_desc().length() <= 0) 
				{
					addFieldError("bean.service_desc","Service is required.");
					found = true;
				}
				/* 'Service ' Field validation Ends */
				
				
				if (bean.getRate_details() == null || bean.getRate_details().length() <= 0) 
				{
					addFieldError("bean.rate_details","Rate Detail is required.");
					found = true;
				}
				
				
				// Date Validations:starts
				
	        	
	        	if (bean.getValid_from_s() == null || bean.getValid_from_s().length() <= 0 ) 
				{
					addFieldError("bean.valid_from_s","'Valid From' Date is required.");
					found = true;
				}
	        	if (bean.getValid_upto_s() == null || bean.getValid_upto_s().length() <= 0) 
				{
					addFieldError("bean.valid_upto_s","'Valid Upto' Date is required.");
					found = true;
				}
	        	
	       
	        
	        	if((bean.getValid_from_s().isEmpty()==false || bean.getValid_from_s().length() > 0) && (bean.getValid_upto_s().isEmpty()==false || bean.getValid_upto_s().length() > 0))
	        	{
	        		
	        		if (bean.getValid_from().after(
	    					bean.getValid_upto())) {
	    				addFieldError(
	    						"bean.valid_from_s",
	    						"Valid From Date should be before Valid Upto Date.");
	    				found = true;
	    			}
	        		
	        	}
	        	
	        	
	            	        	
	        	// Date Validations:ends
	        	
	        	
				/* ***************************************
				 * NON Mandatory Field Validation Starts 
				 * *************************************** */
				
				if (bean.getUnit_applicable_per().isEmpty() == false  || bean.getUnit_applicable_per().length() > 0) 
				{
					if(bean.getUom_desc()==null || bean.getUom_desc().length() <= 0)
					{
						addFieldError("bean.uom_desc","UOM is required.");
						found = true;
					}
				}
				if (bean.getFree_period().isEmpty() == false  || bean.getFree_period().length() > 0) 
				{   
					if(bean.getFree_uom_desc()==null || bean.getFree_uom_desc().length() <= 0)
					{
							addFieldError("bean.free_uom_desc","Free UOM is required.");
							found = true;
					}		
				}
				if( bean.getInside_rate_inr().isEmpty() == false || bean.getInside_rate_inr().length() > 0)
				{
					
					try
					{					
						BigDecimal av1 = new BigDecimal(bean.getInside_rate_inr());
						BigDecimal av2 = new BigDecimal("10000000000");
						if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

							notInRange = true;
						}
						//Check Format
						int size = bean.getInside_rate_inr().length();
					    int indexOfDecimalPt = bean.getInside_rate_inr().indexOf('.');
				    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| bean.getInside_rate_inr().startsWith("0")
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
						ControllerUtil.setActiveTag(request, "0");
						addFieldError("bean.inside_rate_inr","Inside Rate (INR) should be numeric.");
						found = true;
					}
					if(notInRange || wrongFormat)
					{
						ControllerUtil.setActiveTag(request, "0");
						addFieldError("bean.inside_rate_inr","Inside Rate (INR) must be between 0 to 9999999999.99999");
						found = true;			
					}
				}// End of If Block.
				
				
				 notInRange=nan=false;
				 nan =false;
				 wrongFormat =false;
				 
				 if( bean.getInside_rate_usd().isEmpty() == false || bean.getInside_rate_usd().length() > 0)
					{
						
						try
						{					
							BigDecimal av1 = new BigDecimal(bean.getInside_rate_usd());
							BigDecimal av2 = new BigDecimal("10000000000");
							if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

								notInRange = true;
							}
							//Check Format
							int size = bean.getInside_rate_usd().length();
						    int indexOfDecimalPt = bean.getInside_rate_usd().indexOf('.');
					    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| bean.getInside_rate_usd().startsWith("0")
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
							ControllerUtil.setActiveTag(request, "0");
							addFieldError("bean.inside_rate_usd","Inside Rate (USD) should be numeric.");
							found = true;
						}
						if(notInRange || wrongFormat)
						{
							ControllerUtil.setActiveTag(request, "0");
							addFieldError("bean.inside_rate_usd","Inside Rate (USD) must be between 0 to 9999999999.99999");
							found = true;			
						}
					}// End of If Block.
					
					
					 notInRange=nan=false;
					 nan =false;
					 wrongFormat =false;
					 
					 if( bean.getOutside_rate_inr().isEmpty() == false || bean.getOutside_rate_inr().length() > 0)
						{
							
							try
							{					
								BigDecimal av1 = new BigDecimal(bean.getOutside_rate_inr());
								BigDecimal av2 = new BigDecimal("10000000000");
								if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

									notInRange = true;
								}
								//Check Format
								int size = bean.getOutside_rate_inr().length();
							    int indexOfDecimalPt = bean.getOutside_rate_inr().indexOf('.');
						    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| bean.getOutside_rate_inr().startsWith("0")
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
								ControllerUtil.setActiveTag(request, "0");
								addFieldError("bean.outside_rate_inr","Outside Rate (INR) should be numeric.");
								found = true;
							}
							if(notInRange || wrongFormat)
							{
								ControllerUtil.setActiveTag(request, "0");
								addFieldError("bean.outside_rate_inr","Outside Rate (INR) must be between 0 to 9999999999.99999");
								found = true;			
							}
						}// End of If Block.
						
						
						 notInRange=nan=false;
						 nan =false;
						 wrongFormat =false;
						 
					 if( bean.getOutside_rate_usd().isEmpty() == false || bean.getOutside_rate_usd().length() > 0)
						{
							
							try
							{					
								BigDecimal av1 = new BigDecimal(bean.getOutside_rate_usd());
								BigDecimal av2 = new BigDecimal("10000000000");
								if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

									notInRange = true;
								}
								//Check Format
								int size = bean.getOutside_rate_usd().length();
							    int indexOfDecimalPt = bean.getOutside_rate_usd().indexOf('.');
						    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| bean.getOutside_rate_usd().startsWith("0")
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
								ControllerUtil.setActiveTag(request, "0");
								addFieldError("bean.outside_rate_usd","Outside Rate (USD) should be numeric.");
								found = true;
							}
							if(notInRange || wrongFormat)
							{
								ControllerUtil.setActiveTag(request, "0");
								addFieldError("bean.outside_rate_usd","Outside Rate (USD) must be between 0 to 9999999999.99999");
								found = true;			
							}
						}// End of If Block.
						
						
						 notInRange=nan=false;
						 nan =false;
						 wrongFormat =false;
					
						 if( bean.getOutside_min_charge_inr().isEmpty() == false || bean.getOutside_min_charge_inr().length() > 0)
							{
								
								try
								{					
									BigDecimal av1 = new BigDecimal(bean.getOutside_min_charge_inr());
									BigDecimal av2 = new BigDecimal("10000000000");
									if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

										notInRange = true;
									}
									//Check Format
									int size = bean.getOutside_min_charge_inr().length();
								    int indexOfDecimalPt = bean.getOutside_min_charge_inr().indexOf('.');
							    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| bean.getOutside_min_charge_inr().startsWith("0")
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
									ControllerUtil.setActiveTag(request, "0");
									addFieldError("bean.outside_min_charge_inr","Outside Min. Charge (INR) should be numeric.");
									found = true;
								}
								if(notInRange || wrongFormat)
								{
									ControllerUtil.setActiveTag(request, "0");
									addFieldError("bean.outside_min_charge_inr","Outside Min. Charge  (INR) must be between 0 to 9999999999.99999");
									found = true;			
								}
							}// End of If Block.
							
							
							 notInRange=nan=false;
							 nan =false;
							 wrongFormat =false;
							 
						 if( bean.getOutside_min_charge_usd().isEmpty() == false || bean.getOutside_min_charge_usd().length() > 0)
							{
								
								try
								{					
									BigDecimal av1 = new BigDecimal(bean.getOutside_min_charge_usd());
									BigDecimal av2 = new BigDecimal("10000000000");
									if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

										notInRange = true;
									}
									//Check Format
									int size = bean.getOutside_min_charge_usd().length();
								    int indexOfDecimalPt = bean.getOutside_min_charge_usd().indexOf('.');
							    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| bean.getOutside_min_charge_usd().startsWith("0")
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
									ControllerUtil.setActiveTag(request, "0");
									addFieldError("bean.outside_min_charge_usd","Outside Min. Charge (USD) should be numeric.");
									found = true;
								}
								if(notInRange || wrongFormat)
								{
									ControllerUtil.setActiveTag(request, "0");
									addFieldError("bean.outside_min_charge_usd","Outside Min. Charge  (USD) must be between 0 to 9999999999.99999");
									found = true;			
								}
							}// End of If Block.
							
							
							 notInRange=nan=false;
							 nan =false;
							 wrongFormat =false;
							 
							 if( bean.getInside_min_charge_inr().isEmpty() == false || bean.getInside_min_charge_inr().length() > 0)
								{
									
									try
									{					
										BigDecimal av1 = new BigDecimal(bean.getInside_min_charge_inr());
										BigDecimal av2 = new BigDecimal("10000000000");
										if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

											notInRange = true;
										}
										//Check Format
										int size = bean.getInside_min_charge_inr().length();
									    int indexOfDecimalPt = bean.getInside_min_charge_inr().indexOf('.');
								    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| bean.getInside_min_charge_inr().startsWith("0")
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
										ControllerUtil.setActiveTag(request, "0");
										addFieldError("bean.inside_min_charge_inr","Inside Min. Charge (INR) should be numeric.");
										found = true;
									}
									if(notInRange || wrongFormat)
									{
										ControllerUtil.setActiveTag(request, "0");
										addFieldError("bean.inside_min_charge_inr","Inside Min. Charge (INR) must be between 0 to 9999999999.99999");
										found = true;			
									}
								}// End of If Block.
								
								
								 notInRange=nan=false;
								 nan =false;
								 wrongFormat =false;
								 
								 if( bean.getInside_min_charge_usd().isEmpty() == false || bean.getInside_min_charge_usd().length() > 0)
									{
										
										try
										{					
											BigDecimal av1 = new BigDecimal(bean.getInside_min_charge_usd());
											BigDecimal av2 = new BigDecimal("10000000000");
											if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

												notInRange = true;
											}
											//Check Format
											int size = bean.getInside_min_charge_usd().length();
										    int indexOfDecimalPt = bean.getInside_min_charge_usd().indexOf('.');
									    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| bean.getInside_min_charge_usd().startsWith("0")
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
											ControllerUtil.setActiveTag(request, "0");
											addFieldError("bean.inside_min_charge_usd","Inside Min. Charge (USD) should be numeric.");
											found = true;
										}
										if(notInRange || wrongFormat)
										{
											ControllerUtil.setActiveTag(request, "0");
											addFieldError("bean.inside_min_charge_usd","Inside Min. Charge (USD) must be between 0 to 9999999999.99999");
											found = true;			
										}
									}// End of If Block.
									
								 notInRange=nan=false;
								 nan =false;
								 wrongFormat =false;
								 
								 if( bean.getNot_utilized_inr().isEmpty() == false || bean.getNot_utilized_inr().length() > 0)
									{
										
										try
										{					
											BigDecimal av1 = new BigDecimal(bean.getNot_utilized_inr());
											BigDecimal av2 = new BigDecimal("10000000000");
											if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

												notInRange = true;
											}
											//Check Format
											int size = bean.getNot_utilized_inr().length();
										    int indexOfDecimalPt = bean.getNot_utilized_inr().indexOf('.');
									    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| bean.getNot_utilized_inr().startsWith("0")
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
											ControllerUtil.setActiveTag(request, "0");
											addFieldError("bean.not_utilized_inr","Not utilized Charge (INR)  should be numeric.");
											found = true;
										}
										if(notInRange || wrongFormat)
										{
											ControllerUtil.setActiveTag(request, "0");
											addFieldError("bean.not_utilized_inr","Not utilized Charge (INR) must be between 0 to 9999999999.99999");
											found = true;			
										}
									}// End of If Block.
									
								 
								 notInRange=nan=false;
								 nan =false;
								 wrongFormat =false;
								 
								 if( bean.getNot_utilized_usd().isEmpty() == false || bean.getNot_utilized_usd().length() > 0)
									{
										
										try
										{					
											BigDecimal av1 = new BigDecimal(bean.getNot_utilized_usd());
											BigDecimal av2 = new BigDecimal("10000000000");
											if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

												notInRange = true;
											}
											//Check Format
											int size = bean.getNot_utilized_usd().length();
										    int indexOfDecimalPt = bean.getNot_utilized_usd().indexOf('.');
									    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) )//|| bean.getNot_utilized_usd().startsWith("0")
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
											ControllerUtil.setActiveTag(request, "0");
											addFieldError("bean.not_utilized_usd","Not utilized Charge (USD) should be numeric.");
											found = true;
										}
										if(notInRange || wrongFormat)
										{
											ControllerUtil.setActiveTag(request, "0");
											addFieldError("bean.not_utilized_usd","Not utilized Charge (USD) must be between 0 to 9999999999.99999");
											found = true;			
										}
									}// End of If Block.
								 
								 
									 notInRange=nan=false;
									 nan =false;
									
									 
									 if( bean.getMax_size().isEmpty() == false || bean.getMax_size().length() > 0)
										{
											
											try
											{					
												Integer.parseInt(bean.getMax_size());
											}
											catch(Exception ne)
											{
												nan = true;
											}
											if(nan)
											{
												ControllerUtil.setActiveTag(request, "0");
												addFieldError("bean.max_size","Max Size should be numeric.");
												found = true;			
											}
										}// End Of If Block.
									 
									 nan = false;
									 
									 if( bean.getMin_size().isEmpty() == false || bean.getMin_size().length() > 0)
										{
											
											try
											{					
												Integer.parseInt(bean.getMin_size());
											}
											catch(Exception ne)
											{
												nan = true;
											}
											if(nan)
											{
												ControllerUtil.setActiveTag(request, "0");
												addFieldError("bean.min_size","Min Size should be numeric.");
												found = true;			
											}
										}// End Of If Block.
									 
									 nan = false;
//									 if( bean.getMax_size().isEmpty() == false || bean.getMax_size().length() > 0)
//										{
//											
//											try
//											{					
//												Integer.parseInt(bean.getMax_size());
//											}
//											catch(Exception ne)
//											{
//												nan = true;
//											}
//											if(nan)
//											{
//												ControllerUtil.setActiveTag(request, "0");
//												addFieldError("bean.max_size","Max Size should be numeric.");
//												found = true;			
//											}
//										}// End Of If Block.
//									 
//									 nan = false;
									 if( bean.getUnit_applicable_per().isEmpty() == false || bean.getUnit_applicable_per().length() > 0)
										{
											
											try
											{					
												Integer.parseInt(bean.getUnit_applicable_per());
											}
											catch(Exception ne)
											{
												nan = true;
											}
											if(nan)
											{
												ControllerUtil.setActiveTag(request, "0");
												addFieldError("bean.unit_applicable_per","Per Qty should be numeric.");
												found = true;			
											}
										}// End Of If Block.
									 
									 nan = false;
									 if( bean.getUnit_applicable_upto().isEmpty() == false || bean.getUnit_applicable_upto().length() > 0)
										{
											
											try
											{					
												Integer.parseInt(bean.getUnit_applicable_upto());
											}
											catch(Exception ne)
											{
												nan = true;
											}
											if(nan)
											{
												ControllerUtil.setActiveTag(request, "0");
												addFieldError("bean.unit_applicable_upto","Qty Applicable Upto should be numeric.");
												found = true;			
											}
										}// End Of If Block.
									 
									 nan = false;
									 if( bean.getFree_period().isEmpty() == false || bean.getFree_period().length() > 0)
										{
											
											try
											{					
												Integer.parseInt(bean.getFree_period());
											}
											catch(Exception ne)
											{
												nan = true;
											}
											if(nan)
											{
												ControllerUtil.setActiveTag(request, "0");
												addFieldError("bean.free_period","Free Period should be numeric.");
												found = true;			
											}
										}// End Of If Block.
									 
									 nan = false;
									 if( bean.getDouble_bank_percent().isEmpty() == false || bean.getDouble_bank_percent().length() > 0)
										{
											
											try
											{					
												Integer.parseInt(bean.getDouble_bank_percent());
											}
											catch(Exception ne)
											{
												nan = true;
											}
											if(nan)
											{
												ControllerUtil.setActiveTag(request, "0");
												addFieldError("bean.double_bank_percent","Double Banking should be numeric.");
												found = true;			
											}
										}// End Of If Block.
									 
									 nan = false;
									 if( bean.getReady_to_sail_period_hour().isEmpty() == false || bean.getReady_to_sail_period_hour().length() > 0)
										{
										
											try
											{					
												Integer.parseInt(bean.getReady_to_sail_period_hour());
											}
											catch(Exception ne)
											{
												nan = true;
											}
											if(nan)
											{
												ControllerUtil.setActiveTag(request, "0");
												addFieldError("bean.ready_to_sail_period_hour","Readiness To Sail Period should be numeric.");
												found = true;			
											}
										}// End Of If Block.
					 
				/*****************  NO CODE for BUSINESS LOGIC BELOW  **************************/
			
		 
	
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * Date and time of accident   <= Current Date */
	/*	Boolean emptyDateField =false, inValidDate = false;// Initialized flag variables to false.
				
		if(bean.getIgm_dt_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getIgm_dt().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}*/
		/* If 'IGM Date ' is less than or equal to Current Date*/
	/*	if(inValidDate)
		{
			addFieldError("bean.igm_dt_s","IGM Date should be less than or equal to Current Date.");
			found = true;
		}*/
		/* IGM Date Validation Ends*/
						 
		 
	             
			}	
		
				if (found)
				{		
					String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
					String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
					
					try {
						ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}			
					if(pageName.equals("validadd"))
					{
					  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");	
					}
					else if(pageName.equals("edit"))
					{
					  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");	
					}
					return (Object) new Object[] {pageName,getFieldErrors() };
				} 
				else
				{
					return null;
				}
				
		}		
		
		
		
		/*
		 *******************************************************************************************
		 ************** ALL VALIDATE METHODS IMPLEMENTATION IS DONE BELOW:ENDS *********************
		 ************** (HEADER,DETAIL) ************************************************************
		 *******************************************************************************************
		 */
		
		
		/*
		 *******************************************************************************************
		 ************** OTHERS/OK/GRID RELATED METHODS IMPLEMENTATION IS DONE BELOW:ENDS ***********
		 ************** (HEADER,DETAIL) ************************************************************
		 *******************************************************************************************
		 */
		
		/*
		 * *****************************************************************************************
		 * ************************ EXEMPTION DETAIL:STARTS ****************************************
		 * *****************************************************************************************
		 */
		
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForExemptionRateOnAddPage
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Exemption Tab of Add Page.
		*
		********************************************************************/
		
		public String onOkClickForExemptionRateOnAddPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"add");
			
			String ret = onOkClickForExemptionRate(request,response,actn);
			if(ret.equals("add"))
			{
				ret="validadd";
			}
			ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
			return ret;
			
		}	
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForExemptionRateOnEditPage
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Exemption Tab Detail  Tab of Edit Page.
		*
		********************************************************************/
		
		public String onOkClickForExemptionRateOnEditPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"edit");
			
			String ret = onOkClickForExemptionRate(request,response,actn);
			String copyrow=(String)request.getSession().getAttribute("COPYROW");				
			if(copyrow==null||copyrow.equals("null"))
			{
				String savebutton=(String)request.getSession().getAttribute("SaveButton");
				if(savebutton.equals("disabled"))
				{
					ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
							"use by other Vessel Applications");
					ControllerUtil.setPageName(request, "Vessel.Master.Rate.View");
				}
				else
				  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");
				
			}	
			else if(copyrow.equals("copyrow"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Copy Row");
			
			    
			return ret;
			
		}
		/*********************************************************************
		*
		* Method Name:			onOkClickForExemptionRate
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				It is a common method for onOkClickForExemptionRateOnAddPage() and onOkClickForExemptionRateOnEditPage() method for Add and Edit page respectively.
		*
		********************************************************************/
		
		private String onOkClickForExemptionRate(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
           
            exemptionRateBean = ((RateAction) actn).getExemptionRateBean();
			
			bean = ((RateAction) actn).getBean();
			String savebutton=(String)request.getSession().getAttribute("SaveButton");
			if(savebutton.equals("disabled"))
			{
				   String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
				   String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
				   ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
				   ((RateAction) actn).setBean(bean);
				   ((RateAction) actn).setExemptionRateBean(null);
					ControllerUtil.setActiveTag(request, "1");
					return closerOkedit( request,response,actn, bean.getRate_cd());
					//return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
		
			if(bean.getDel_flag()==null || bean.getDel_flag().equals("N"))
			{
				
				
				String[] otherGridIds={"LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
				String[] otherEBeans={LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryAddEdit(actn,exemptionRateBean,"ExemptionRateDetail_grid_id",request,
						ExemptionRateDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
				
				((RateAction) actn).setExemptionRateBean(null);
				ControllerUtil.setActiveTag(request, "1");
			}
			else if(bean.getDel_flag().equals("Y"))
			{
//				ControllerUtil.setPageErrorMessage(request, "New/Existing services cannot be added/activated untill Service Type"
//						+ bean.getService_type_desc() +"is Active. Please Activate it first" );	
				if(exemptionRateBean.getDel_flag().equals("Y"))
				{

					String[] otherGridIds={"LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
					String[] otherEBeans={LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
						
					ControllerUtil.multiEntryAddEdit(actn,exemptionRateBean,"ExemptionRateDetail_grid_id",request,
							ExemptionRateDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
					
					((RateAction) actn).setExemptionRateBean(null);
					ControllerUtil.setActiveTag(request, "1");
					return ControllerUtil.multiEntryGetForward(request);//M.E.
				}
				ControllerUtil.setActiveTag(request, "0");
				addFieldError("bean.del_flag","New/Existing Exemption Rate cannot be added/activated untill this Rate is Active.Please Activate it first");
			   ((RateAction) actn).setExemptionRateBean(null);
				//return edit(request,response,actn);
			   String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
			   String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
			   ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
			}
			
			
			
			return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
		/*********************************************************************
		*
		* Method Name:			onGridClickForExemptionRateDetail
		* Date of Creation:		23-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When data Selected from Grid on Page.
		*
		********************************************************************/
			
		public String onGridClickForExemptionRateDetail(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			bean = ((RateAction) actn).getBean();
			
			ControllerUtil.multiEntryGet(actn, ((RateAction)actn).getExemptionRateBean(), "ExemptionRateDetail_grid_id", "bean", "exemptionRateBean", request);//SB:ME
			ControllerUtil.setActiveTag(request, "1");
			
			 String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
			 String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
			 ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
			 
			String strPKs = (String) request.getParameter("pk");
			if(strPKs.equals(""))
			{
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
				return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
			String copyrow=(String)request.getSession().getAttribute("COPYROW");				
			if(copyrow==null||copyrow.equals("null"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");
			else if(copyrow.equals("copyrow"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Copy Row");
			String savebutton=(String)request.getSession().getAttribute("SaveButton");
			if(savebutton.equals("disabled"))
			{
				ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
						"use by other Vessel Applications");
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.View");
				return closerOkedit( request,response,actn, bean.getRate_cd());//M.E.
			}
			return ControllerUtil.multiEntryGetForward(request);//M.E.
			
		}
		
		
		/*
		 * *****************************************************************************************
		 * ************************ EXEMPTION DETAIL:ENDS ****************************************
		 * *****************************************************************************************
		 */
		
		
		/*
		 * *****************************************************************************************
		 * ************************ LEVY DETAIL:STARTS ****************************************
		 * *****************************************************************************************
		 */
		
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForLevyRateOnAddPage
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Levy Tab of Add Page.
		*
		********************************************************************/
		
		public String onOkClickForLevyRateOnAddPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"add");
			
			String ret = onOkClickForLevyRate(request,response,actn);
			if(ret.equals("add"))
			{
				ret="validadd";
			}
			ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
			return ret;
			
		}	
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForLevyRateOnEditPage
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Levy Tab Detail  Tab of Edit Page.
		*
		********************************************************************/
		
		public String onOkClickForLevyRateOnEditPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"edit");
			
			String ret = onOkClickForLevyRate(request,response,actn);
			String copyrow=(String)request.getSession().getAttribute("COPYROW");				
			
				if(copyrow==null||copyrow.equals("null"))
				{
					String savebutton=(String)request.getSession().getAttribute("SaveButton");
					if(savebutton.equals("disabled"))
					{
						ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
								"use by other Vessel Applications");
						ControllerUtil.setPageName(request, "Vessel.Master.Rate.View");
					}
					else
					  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");
					
				}	
			else if(copyrow.equals("copyrow"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Copy Row");
					
			return ret;
			
		}
		/*********************************************************************
		*
		* Method Name:			onOkClickForLevyRate
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				It is a common method for onOkClickForLevyRateOnAddPage() and onOkClickForLevyRateOnEditPage() method for Add and Edit page respectively.
		*
		********************************************************************/
		
		private String onOkClickForLevyRate(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
            levyRateBean = ((RateAction) actn).getLevyRateBean();
			
			bean = ((RateAction) actn).getBean();
			String savebutton=(String)request.getSession().getAttribute("SaveButton");
			if(savebutton.equals("disabled"))
			{
				   String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
				   String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
				   ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
				   ((RateAction) actn).setBean(bean);
				   ((RateAction) actn).setLevyRateBean(null);
					ControllerUtil.setActiveTag(request, "2");
					return closerOkedit( request,response,actn, bean.getRate_cd());
					//return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
			
			if(bean.getDel_flag()==null || bean.getDel_flag().equals("N"))
			{
								
				String[] otherGridIds={"ExemptionRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
				String[] otherEBeans={ExemptionRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryAddEdit(actn,levyRateBean,"LevyRateDetail_grid_id",request,
						LevyRateDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
				
				((RateAction) actn).setLevyRateBean(null);
				ControllerUtil.setActiveTag(request, "2");
			}
			else if(bean.getDel_flag().equals("Y"))
			{
//				ControllerUtil.setPageErrorMessage(request, "New/Existing services cannot be added/activated untill Service Type"
//						+ bean.getService_type_desc() +"is Active. Please Activate it first" );	
				if(levyRateBean.getDel_flag().equals("Y"))
				{
					String[] otherGridIds={"ExemptionRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
					String[] otherEBeans={ExemptionRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
						
					ControllerUtil.multiEntryAddEdit(actn,levyRateBean,"LevyRateDetail_grid_id",request,
							LevyRateDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
					
					((RateAction) actn).setLevyRateBean(null);
					ControllerUtil.setActiveTag(request, "2");
					return ControllerUtil.multiEntryGetForward(request);//M.E.
				}
				ControllerUtil.setActiveTag(request, "0");
				addFieldError("bean.del_flag","New/Existing Levy Rate cannot be added/activated untill this Rate is Active.Please Activate it first");
			   ((RateAction) actn).setLevyRateBean(null);
			   String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
			   String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
			   ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
			}
			
			
			
			return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
		/*********************************************************************
		*
		* Method Name:			onGridClickForLevyRateDetail
		* Date of Creation:		23-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When data Selected from Grid on Page.
		*
		********************************************************************/
			
		public String onGridClickForLevyRateDetail(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			 bean = ((RateAction) actn).getBean();
			 ControllerUtil.multiEntryGet(actn, ((RateAction)actn).getLevyRateBean(), "LevyRateDetail_grid_id", "bean", "levyRateBean", request);//SB:ME
			 ControllerUtil.setActiveTag(request, "2");
			 String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
			 String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
			 ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
			
			String strPKs = (String) request.getParameter("pk");
			if(strPKs.equals(""))
			{
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
				return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
			String copyrow=(String)request.getSession().getAttribute("COPYROW");				
			if(copyrow==null||copyrow.equals("null"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");
			else if(copyrow.equals("copyrow"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Copy Row");
			String savebutton=(String)request.getSession().getAttribute("SaveButton");
			if(savebutton.equals("disabled"))
			{
				ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
						"use by other Vessel Applications");
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.View");
				return closerOkedit( request,response,actn, bean.getRate_cd());//M.E.
			}
			return ControllerUtil.multiEntryGetForward(request);//M.E.
			
		}
		
		
		/*
		 * *****************************************************************************************
		 * ************************ LEVY DETAIL:ENDS ****************************************
		 * *****************************************************************************************
		 */
		
		
		/*
		 * *****************************************************************************************
		 * ************************ CANCELLATTION DETAIL:STARTS ****************************************
		 * *****************************************************************************************
		 */
		
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForCancellationRateOnAddPage
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Cancellation Tab of Add Page.
		*
		********************************************************************/
		
		public String onOkClickForCancellationRateOnAddPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"add");
			
			String ret = onOkClickForCancellationRate(request,response,actn);
			if(ret.equals("add"))
			{
				ret="validadd";
			}
			ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
			return ret;
			
		}	
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForCancellationRateOnEditPage
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Cancellation Tab Detail  Tab of Edit Page.
		*
		********************************************************************/
		
		public String onOkClickForCancellationRateOnEditPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"edit");
			
			String ret = onOkClickForCancellationRate(request,response,actn);
			String copyrow=(String)request.getSession().getAttribute("COPYROW");				
			
				if(copyrow==null||copyrow.equals("null"))
				{
					String savebutton=(String)request.getSession().getAttribute("SaveButton");
					if(savebutton.equals("disabled"))
					{
						ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
								"use by other Vessel Applications");
						ControllerUtil.setPageName(request, "Vessel.Master.Rate.View");
					}
					else
					  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");
					
				}	
			else if(copyrow.equals("copyrow"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Copy Row");
			
			return ret;
			
		}
		/*********************************************************************
		*
		* Method Name:			onOkClickForCancellationRate
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				It is a common method for onOkClickForCancellationRateOnAddPage() and onOkClickForCancellationRateOnEditPage() method for Add and Edit page respectively.
		*
		********************************************************************/
		
		private String onOkClickForCancellationRate(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			
            cancellationRateBean = ((RateAction) actn).getCancellationRateBean();
			
			bean = ((RateAction) actn).getBean();
			String savebutton=(String)request.getSession().getAttribute("SaveButton");
			if(savebutton.equals("disabled"))
			{
				   String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
				   String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
				   ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
				   ((RateAction) actn).setBean(bean);
				   ((RateAction) actn).setCancellationRateBean(null);
					ControllerUtil.setActiveTag(request, "3");
					return closerOkedit( request,response,actn, bean.getRate_cd());
					//return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
			
			
			if(bean.getDel_flag()==null || bean.getDel_flag().equals("N"))
			{
				
				
				String[] otherGridIds={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","DetentionRateDetail_grid_id"};
				String[] otherEBeans={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
					
				ControllerUtil.multiEntryAddEdit(actn,cancellationRateBean,"CancellationRateDetail_grid_id",request,
						CancellationRateDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
				
				((RateAction) actn).setCancellationRateBean(null);
				ControllerUtil.setActiveTag(request, "3");
			}
			else if(bean.getDel_flag().equals("Y"))
			{
//				ControllerUtil.setPageErrorMessage(request, "New/Existing services cannot be added/activated untill Service Type"
//						+ bean.getService_type_desc() +"is Active. Please Activate it first" );	
				if(exemptionRateBean.getDel_flag().equals("Y"))
				{
					String[] otherGridIds={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","DetentionRateDetail_grid_id"};
					String[] otherEBeans={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
						
					ControllerUtil.multiEntryAddEdit(actn,cancellationRateBean,"CancellationRateDetail_grid_id",request,
							CancellationRateDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
					
					((RateAction) actn).setCancellationRateBean(null);
					ControllerUtil.setActiveTag(request, "3");
					return ControllerUtil.multiEntryGetForward(request);//M.E.
				}
				ControllerUtil.setActiveTag(request, "0");
				addFieldError("bean.del_flag","New/Existing Cancellation Rate cannot be added/activated untill this Rate is Active.Please Activate it first");
			   ((RateAction) actn).setCancellationRateBean(null);
			   String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
			   String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
			   ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
			}
			
			
			
			return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
		/*********************************************************************
		*
		* Method Name:			onGridClickForCancellationRateDetail
		* Date of Creation:		23-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When data Selected from Grid on Page.
		*
		********************************************************************/
			
		public String onGridClickForCancellationRateDetail(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			bean = ((RateAction) actn).getBean();
			ControllerUtil.multiEntryGet(actn, ((RateAction)actn).getCancellationRateBean(), "CancellationRateDetail_grid_id", "bean", "cancellationRateBean", request);//SB:ME
			ControllerUtil.setActiveTag(request, "3");
			String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
			String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
			ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
			String strPKs = (String) request.getParameter("pk");
			if(strPKs.equals(""))
			{
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
				return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
			String copyrow=(String)request.getSession().getAttribute("COPYROW");				
			if(copyrow==null||copyrow.equals("null"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");
			else if(copyrow.equals("copyrow"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Copy Row");
			String savebutton=(String)request.getSession().getAttribute("SaveButton");
			if(savebutton.equals("disabled"))
			{
				ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
						"use by other Vessel Applications");
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.View");
				return closerOkedit( request,response,actn, bean.getRate_cd());//M.E.
			}
		
			return ControllerUtil.multiEntryGetForward(request);//M.E.
			
		}
		
		
		/*
		 * *****************************************************************************************
		 * ************************ CANCELLATION DETAIL:ENDS ****************************************
		 * *****************************************************************************************
		 */
		
		
		/*
		 * *****************************************************************************************
		 * ************************ DETENTION DETAIL:STARTS ****************************************
		 * *****************************************************************************************
		 */
		
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForDetentionRateOnAddPage
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Detention Tab of Add Page.
		*
		********************************************************************/
		
		public String onOkClickForDetentionRateOnAddPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"add");
			
			String ret = onOkClickForDetentionRate(request,response,actn);
			if(ret.equals("add"))
			{
				ret="validadd";
			}
			ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
			return ret;
			
		}	
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForDetentionRateOnEditPage
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Detention Tab Detail  Tab of Edit Page.
		*
		********************************************************************/
		
		public String onOkClickForDetentionRateOnEditPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"edit");
			
			String ret = onOkClickForDetentionRate(request,response,actn);
			String copyrow=(String)request.getSession().getAttribute("COPYROW");				
			
				if(copyrow==null||copyrow.equals("null"))
				{
					String savebutton=(String)request.getSession().getAttribute("SaveButton");
					if(savebutton.equals("disabled"))
					{
						ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
								"use by other Vessel Applications");
						ControllerUtil.setPageName(request, "Vessel.Master.Rate.View");
					}
					else
					  ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");
					
				}	
			else if(copyrow.equals("copyrow"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Copy Row");
			
			return ret;
			
		}
		/*********************************************************************
		*
		* Method Name:			onOkClickForDetentionRate
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				It is a common method for onOkClickForDetentionRateOnAddPage() and onOkClickForDetentionRateOnEditPage() method for Add and Edit page respectively.
		*
		********************************************************************/
		
		private String onOkClickForDetentionRate(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
           
            detentionRateBean = ((RateAction) actn).getDetentionRateBean();
			
			bean = ((RateAction) actn).getBean();
			String savebutton=(String)request.getSession().getAttribute("SaveButton");
			if(savebutton.equals("disabled"))
			{
				   String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
				   String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
				   ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
				   ((RateAction) actn).setBean(bean);
				   ((RateAction) actn).setDetentionRateBean(null);
					ControllerUtil.setActiveTag(request, "4");
					return closerOkedit( request,response,actn, bean.getRate_cd());
					//return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
			
			
			if(bean.getDel_flag()==null || bean.getDel_flag().equals("N"))
			{
				
				
				String[] otherGridIds={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id"};
				String[] otherEBeans={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName()};
					
				ControllerUtil.multiEntryAddEdit(actn,detentionRateBean,"DetentionRateDetail_grid_id",request,
						DetentionRateDetailEBean.class.getName(),"recursiveDetentionDODEBean",otherGridIds,otherEBeans);// M.E.
				
				((RateAction) actn).setDetentionRateBean(null);
				
				DetentionRateDetailEBean detentionRateDetailEBean =new 	DetentionRateDetailEBean();		
				detentionRateDetailEBean.setServicekey(bean.getService_type_key());
				((RateAction) actn).setDetentionRateBean(detentionRateDetailEBean);
				
				ControllerUtil.setActiveTag(request, "4");
			}
			else if(bean.getDel_flag().equals("Y"))
			{
//				ControllerUtil.setPageErrorMessage(request, "New/Existing services cannot be added/activated untill Service Type"
//						+ bean.getService_type_desc() +"is Active. Please Activate it first" );	
				if(detentionRateBean.getDel_flag().equals("Y"))
				{
					String[] otherGridIds={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id"};
					String[] otherEBeans={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName()};
						
					ControllerUtil.multiEntryAddEdit(actn,detentionRateBean,"DetentionRateDetail_grid_id",request,
							DetentionRateDetailEBean.class.getName(),"recursiveDetentionDODEBean",otherGridIds,otherEBeans);// M.E.
					
					((RateAction) actn).setDetentionRateBean(null);
					
					DetentionRateDetailEBean detentionRateDetailEBean =new 	DetentionRateDetailEBean();		
					detentionRateDetailEBean.setServicekey(bean.getService_type_key());
					((RateAction) actn).setDetentionRateBean(detentionRateDetailEBean);
					
					ControllerUtil.setActiveTag(request, "4");
					return ControllerUtil.multiEntryGetForward(request);//M.E.
				}
				ControllerUtil.setActiveTag(request, "0");
				addFieldError("bean.del_flag","New/Existing Detention Rate cannot be added/activated untill this Rate is Active.Please Activate it first");
			   ((RateAction) actn).setDetentionRateBean(null);
			   String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
			   String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
			   ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
			}
			
			
			
			return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
		/*********************************************************************
		*
		* Method Name:			onGridClickForDetentionRateDetail
		* Date of Creation:		23-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When data Selected from Grid on Page.
		*
		********************************************************************/
			
		public String onGridClickForDetentionRateDetail(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			bean = ((RateAction) actn).getBean();
			ControllerUtil.multiEntryGet(actn, ((RateAction)actn).getDetentionRateBean(), "DetentionRateDetail_grid_id", "bean", "detentionRateBean", request);//SB:ME
			ControllerUtil.setActiveTag(request, "4");
			
			String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
			String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
			ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
			
//			DetentionRateDetailEBean detentionRateDetailEBean =new 	DetentionRateDetailEBean();		
//			detentionRateDetailEBean.setServicekey(bean.getService_type_key());
//		    ((RateAction) actn).setDetentionRateBean(detentionRateDetailEBean);
			String strPKs = (String) request.getParameter("pk");
			if(strPKs.equals(""))
			{
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
				return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
			String copyrow=(String)request.getSession().getAttribute("COPYROW");				
			if(copyrow==null||copyrow.equals("null"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");
			else if(copyrow.equals("copyrow"))
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.Copy Row");
			String savebutton=(String)request.getSession().getAttribute("SaveButton");
			if(savebutton.equals("disabled"))
			{
				ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
						"use by other Vessel Applications");
				ControllerUtil.setPageName(request, "Vessel.Master.Rate.View");
				return closerOkedit( request,response,actn, bean.getRate_cd());//M.E.
			}
			return ControllerUtil.multiEntryGetForward(request);//M.E.
			
		}
		
		
		/*
		 * *****************************************************************************************
		 * ************************ DETENTION DETAIL:ENDS ****************************************
		 * *****************************************************************************************
		 */
		
		/*
		 *******************************************************************************************
		 ************** MISC/OK/GRID RELATED METHODS IMPLEMENTATION IS DONE BELOW:ENDS ***********
		 ************** (HEADER,DETAIL) ************************************************************
		 *******************************************************************************************
		 */
		/*********************************************************************
		*
		* Method Name:			openDofD
		* Date of Creation:		04-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				child settings from parent link 
		*
		********************************************************************/
		public void openDofD(HttpServletRequest request,
                HttpServletResponse response, Object actn) throws Exception
        {  
           
            Object headerBean = ((RateAction) actn).getBean();
            request.getSession().setAttribute("_CHANGE_STATE_ACTION_HEADER_BEAN", headerBean);
            String lpk = request.getParameter("lpk");
            String pk = request.getParameter("pk");
            response.sendRedirect("RecursiveDetentionAction?task=openDofD&lpk="+lpk+"&pk="+pk+"");
        }
		
			//////////////////////////////////////////////////////////////////////////////////////////////////////
			//Detention DOD DETAIL ENTRY START
			//////////////////////////////////////////////////////////////////////////////////////////////////////
			
			/*********************************************************************
			*
			* Method Name:			done
			* Date of Creation:		04-MAY-2012
			* Author Name:			Data Core India Pvt. Ltd.
			* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
			* Outputs:				java.lang.String
			* Purpose:				Parent settings after coming from child link
			*
			********************************************************************/
			
			@SuppressWarnings({ "rawtypes", "unchecked" })
			public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
			
			
			Object ob=ControllerUtil.multiEntryGatherDofD("DetentionRateDetail_grid_id",request);
			
			Object[] obArr=(Object[])ob;
			ArrayList detentionList=(ArrayList)obArr[1];
			RateEBean  rateEBean =(RateEBean) obArr[0];
			rateEBean.setDetentionRateDetailEBean(detentionList);
					
			DetentionRateDetailEBean detentionRateDetailEBean =new 	DetentionRateDetailEBean();		
			detentionRateDetailEBean.setServicekey(rateEBean.getService_type_key());
			((RateAction) actn).setDetentionRateBean(detentionRateDetailEBean);
			
			((RateAction)actn).setBean(rateEBean);
			
			ControllerUtil.multiEntryArrangeAll("DetentionRateDetail_grid_id", request, detentionList,actn);
			ControllerUtil.setShowPageGridData(request,"DetentionRateDetail_grid_id",detentionList,DetentionRateDetailEBean.class.getName());
			
			
			String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
			if(forwdName!=null && forwdName.equals("add"))
			{
			 ControllerUtil.setPageName(request, "Vessel.Master.Rate.Add");
			 forwdName="validadd";
			} 
			else if(forwdName!=null && forwdName.equals("edit"))
			{
				String copyrow=(String)request.getSession().getAttribute("COPYROW");				
				if(copyrow==null||copyrow.equals("null"))
				{
						 String savebutton=(String)request.getSession().getAttribute("SaveButton");
						 if(savebutton.equals("disabled"))
							{
							    ControllerUtil.setPageName(request, "Vessel.Master.Rate.View");	
						    }
						 else
						        ControllerUtil.setPageName(request, "Vessel.Master.Rate.Edit");	
				}
				else if(copyrow.equals("copyrow"))
					ControllerUtil.setPageName(request, "Vessel.Master.Rate.Copy Row");
			}
			
			String savebutton=(String)request.getSession().getAttribute("SaveButton");
			if(savebutton.equals("disabled"))
			{
				   String[] gridId={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
				   String[] ebeanClassName={ExemptionRateDetailEBean.class.getName(),LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
				   ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);
				   ((RateAction) actn).setCancellationRateBean(null);
					ControllerUtil.setActiveTag(request, "4");
					ControllerUtil.setPageErrorMessage(request, "This particular Rate can't be edited as it's been already in " +
							"use by other Vessel Applications");
					return closerOkedit( request,response,actn, rateEBean.getRate_cd());//M.E.
			}
			
			String gridIds[]={"ExemptionRateDetail_grid_id","LevyRateDetail_grid_id","CancellationRateDetail_grid_id","DetentionRateDetail_grid_id"};
			String ebeanClassName[]={ExemptionRateDetailEBean.class.getName(),
					LevyRateDetailEBean.class.getName(),CancellationRateDetailEBean.class.getName(),DetentionRateDetailEBean.class.getName()};
			
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
			ControllerUtil.setActiveTag(request, "4");
			return forwdName;//M.E.
			}
			
			//////////////////////////////////////////////////////////////////////////////////////////////////////
			//CONTAINER DOD DETAIL ENTRY END
			//////////////////////////////////////////////////////////////////////////////////////////////////////

		
		
		

		/*
		 *******************************************************************************************
		 ******************* ALL LOOK UP IMPLEMENTATION IS DONE BELOW:STARTS ***********************
		 *******************************************************************************************
		 */
		
		
	
		/*******************************************************************************
		 ************************* HEADER LOOK UP*********************	
		 ************************* RATE MASTER ************************
		 ********************************************************************************/

	/*********************************************************************
	*
	* Method Name:			lookupService
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	
	public String lookupService(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateServiceLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, RateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVesselType
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupVesselType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param ="VTR";
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVesselTypeLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, RateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupLocationCategoryFrom
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupLocationCategoryFrom(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="LCF";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, RateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLocationCategoryTo
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupLocationCategoryTo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="LCT";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, RateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLocationCategoryTo
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupLocationTo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="LT";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, RateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLocationCategoryTo
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupLocationFrom(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="LF";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, RateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupUOM
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupUOM(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="UOM";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUomLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, RateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUOM
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupUOMFree(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="UOMFree";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUomLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, RateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupRate
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupRate(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param ="Rate";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateApplicationRateLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, RateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*******************************************************************************
	 ************************* DETAIL LOOK UP*********************	
	 ************************* EXEMPTION RATE MASTER ************************
	 ********************************************************************************/
	
	
	/*********************************************************************
	*
	* Method Name:			lookupPort
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupPort(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="PE";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePortLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, ExemptionRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUOMExemption
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupUOMExemption(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="UOMExemp";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUomLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, ExemptionRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupFreeUOMExemption
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupFreeUOMExemption(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="UOMFreeExemp";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUomLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, ExemptionRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*******************************************************************************
	 ************************* DETAIL LOOK UP*********************	
	 ************************* lEVY RATE MASTER ************************
	 ********************************************************************************/
	
	/*********************************************************************
	*
	* Method Name:			lookupCallingTo
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupCallingTo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="CTL";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePortLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCallingFrom
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupCallingFrom(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="CFL";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePortLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVesselTypeLevy
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupVesselTypeLevy(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param ="VTL";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVesselTypeLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
//	/*********************************************************************
//	*
//	* Method Name:			lookupCargoLevy
//	* Date of Creation:		27-JUL-2011
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
//	* Outputs:				java.lang.String
//	* Purpose:				To display the unit lookup table.
//	*
//	********************************************************************/
//	
//	public String lookupCargoLevy(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//			
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateCargoLookUp(null);
//		if (ret != null)
//			try {
//			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupApplyRateLevy
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupApplyRateLevy(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param ="Levy";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateApplicationRateLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupLocationCategoryFromLevy
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupLocationCategoryFromLevy(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="LCFL";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLocationCategoryToLevy
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupLocationCategoryToLevy(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="LCTL";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLocationToLevy
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupLocationToLevy(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="LTL";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLocationFromLevy
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupLocationFromLevy(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="LFL";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			lookupLevyClass
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupLevyClass(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="LC";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLevyClassLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupOtherLevy
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupOtherLevy(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="OL";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLevyClassLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUOMLevy
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupUOMLevy(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="UOMLevy";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUomLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	
	/*********************************************************************
	*
	* Method Name:			lookupFreeUOMLevy
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupFreeUOMLevy(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="UOMFreeLevy";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUomLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LevyRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*******************************************************************************
	 ************************* DETAIL LOOK UP*********************	
	 ************************* CANCELLATION RATE MASTER ************************
	 ********************************************************************************/
	
	/*********************************************************************
	*
	* Method Name:			lookupUOMCancellation
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupUOMCancellation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="UOMCancellation";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUomLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, CancellationRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	
	/*********************************************************************
	*
	* Method Name:			lookupPeriodUOMcancellationMax
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupPeriodUOMcancellationMax(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="UOMMAX";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUomLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, CancellationRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*******************************************************************************
	 ************************* DETAIL LOOK UP*********************	
	 ************************* DETENTION RATE MASTER ************************
	 ********************************************************************************/
	
	
	/*********************************************************************
	*
	* Method Name:			lookupUOMDetention
	* Date of Creation:		27-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	
	public String lookupUOMDetention(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String param="UOMDetention";
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUomLookUp(param);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, DetentionRateDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	
	/*
	 *******************************************************************************************
	 ******************* ALL LOOK UP IMPLEMENTATION IS DONE BELOW:ENDS ***********************
	 *******************************************************************************************
	 */
	
	




	
	
	

}
