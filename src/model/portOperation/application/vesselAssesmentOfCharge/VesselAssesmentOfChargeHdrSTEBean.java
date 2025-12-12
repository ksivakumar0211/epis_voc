
package model.portOperation.application.vesselAssesmentOfCharge;

import java.io.File;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;



@Entity
@IdClass(VesselAssesmentOfChargeHdrPK.class)
@Table(name="PO_TH_REQVAC_PCS_ST")
public class VesselAssesmentOfChargeHdrSTEBean implements IAuditEBean, Serializable 
{
	private static final long serialVersionUID = 1L;
	
	@Id private String reqvac_document_number; 
	@Id private String reqvac_amendment_number; 
		
	private String record_type; 
	private String pcs_ref_no_of_calinf; 
	private String vcn; 

//	@Transient private String vslName;	
	
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "vcn", insertable = false, updatable = false)
//	private CalinvVCNViewEBean vcnViewEBean;
	
	private String igm_no; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date; 
	@Transient String igm_date_s; 
	
	private String rotation_number; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date rotation_date; 
	@Transient String rotation_date_s; 
	
	private String service_category; 
	private String currency_code;

//	@Transient private String currencyCd;
//	
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "currency_code", insertable = false, updatable = false)
//	private CountryEBean countryCDEBean;

	
	private String agency_qualifier_code;	
		
//	@Transient private String partyFuncCode;		
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "agency_qualifier_code", insertable = false, updatable = false)
//	private PartyFunctionCodeEBean partyFuncCodeEBean;
	
//	@Transient private String pcsPartyFuncCode;		
	
	private String agency_code;
	
//	@Transient private String agencyCode;		
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "agency_code", insertable = false, updatable = false)
//	private AgentRegistrationEBean agentRegistrationEBean;
	
//	@Transient private String pcsPartyCode;		
	
	private String trade; 
	private String trade_status; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date expct_status_change_date; 
	@Transient String expct_status_change_date_s; 
	
	private String tds_deducted; 
	private String terminal_dock_code; 
	private String payment_mode; 
	private String pd_account_no; 
	private String expect_stay_of_vessel;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_of_last_visit_vessel; 
	@Transient String date_of_last_visit_vessel_s; 
	
	private String tonnage_on_deck;
	private String harbour_type;
	private String channel_route;
	private String aplicnt_bank_micr_code;
	private String aplicnt_bank_ifcs_code;
	private String aplicnt_bank_accnt;
	private String enter_in_ballast;
	private String berth_type;
	private String operation;
	
	private String party_code;
	
//	@Transient private String partyCode;		
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "party_code", insertable = false, updatable = false)
//	private AgentRegistrationEBean agentRegistrationEBeanForParty;

//	@Transient private String pcsPartyCode2;		
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time; 
	@Transient String pcs_client_time_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;	
	@Transient String msg_trailer_date_s; 
	
	private String status_flag; 	
	private String reqvac_closure;
	private String reqvac_activity;
	
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;
	private String common_ref_number;			// new field added on 23.11.2012
	
	//Fields added for XML file parsing.
		@Transient private String xmlPath_msg;
		@Transient private File xmlPath;
		@Transient private String xmlPathContentType;
		@Transient private String xmlPathFileName;
		@Transient private String xmlPath_file;
		
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	
	@Transient
	private static DateFormat pcsDateTimeFormat = new SimpleDateFormat("ddMMyyyy:hh:mm");
	
	private String pcsDateFormatString(Date date) {
		if (date == null)
			return "";
		String s = pcsDateFormat.format(date);
		return s;
	}
	
	private Date stringPcsDateFormat(String date_s) {
		Date date = null;
		try {
			date = pcsDateFormat.parse(date_s);
		} catch (Exception e) {						// ParsingException has been commented.
		}
		return date;
	}
	
	private String pcsDateTimeFormatString(Date date) {
		if (date == null)
			return "";
		String s = pcsDateTimeFormat.format(date);
		return s;
	}
	
	private Date stringPcsDateTimeFormat(String date_s) {
		Date date = null;
		try {
			date = pcsDateTimeFormat.parse(date_s);
		} catch (Exception e) {						// ParsingException has been commented.
		}
		return date;
	}
	
	
	/* *****************************************
	 * Detail Part Mapping Start
	 * *****************************************/
		// Vessel Detail
		@OneToMany(mappedBy="vesselHeaderEBean",cascade=CascadeType.ALL)
		private List<VesselAssesmentOfChargeDtlSTEBean> vesselDetailLstEBean;
		
		public List<VesselAssesmentOfChargeDtlSTEBean> getVesselDetailLstEBean() {
			return vesselDetailLstEBean;
		}
		public void setVesselDetailLstEBean(
				List<VesselAssesmentOfChargeDtlSTEBean> vesselDetailLstEBean) {
			this.vesselDetailLstEBean = vesselDetailLstEBean;
		}
		
		
		// Route Detail
		@OneToMany(mappedBy="routeHeaderEBean",cascade=CascadeType.ALL)
	    private List<VesselAssesmentOfChargeDtlRouteSTEBean> routeDetailLstEBean;
				
		public List<VesselAssesmentOfChargeDtlRouteSTEBean> getRouteDetailLstEBean() {
			return routeDetailLstEBean;
		}
		public void setRouteDetailLstEBean(
				List<VesselAssesmentOfChargeDtlRouteSTEBean> routeDetailLstEBean) {
			this.routeDetailLstEBean = routeDetailLstEBean;
		}
		
	/* *******************************************
	 * Detail Part Mapping End
	 * *******************************************/
	
		
	/////////////// One to One Mapping start for LOV show-edit	//////////////
				
//		public String getVslName() {
//			if (this.vcnViewEBean != null)
//			{
//				return this.vcnViewEBean.getVessel_name();
//			}
//			return vslName;
//		}
//		public void setVslName(String vslName) {
//			this.vslName = vslName;
//		}
//		public CalinvVCNViewEBean getVcnViewEBean() {
//			return vcnViewEBean;
//		}
//		public void setVcnViewEBean(CalinvVCNViewEBean vcnViewEBean) {
//			this.vcnViewEBean = vcnViewEBean;
//		}	
//		//----------------------------------------------
//		public String getPartyFuncCode() {
//			if (this.partyFuncCodeEBean != null)
//			{
//				return this.partyFuncCodeEBean.getParty_func_qualifier_desc();
//			}
//			return partyFuncCode;
//		}
//		public void setPartyFuncCode(String partyFuncCode) {
//			this.partyFuncCode = partyFuncCode;
//		}
//		public PartyFunctionCodeEBean getPartyFuncCodeEBean() {
//			return partyFuncCodeEBean;
//		}
//		public void setPartyFuncCodeEBean(PartyFunctionCodeEBean partyFuncCodeEBean) {
//			this.partyFuncCodeEBean = partyFuncCodeEBean;
//		}
//		public String getPcsPartyFuncCode() {
//			if (this.partyFuncCodeEBean != null)
//			{
//				return this.partyFuncCodeEBean.getPcs_party_func_qualifier_code();
//			}
//			return pcsPartyFuncCode;
//		}
//		public void setPcsPartyFuncCode(String pcsPartyFuncCode) {
//			this.pcsPartyFuncCode = pcsPartyFuncCode;
//		}
//		//----------------------------------------------
//		
//		public String getAgencyCode() {
//			if (this.agentRegistrationEBean != null)
//			{
//				return this.agentRegistrationEBean.getAgent_nm();
//			}
//			return agencyCode;
//		}
//		public void setAgencyCode(String agencyCode) {
//			this.agencyCode = agencyCode;
//		}
//		public AgentRegistrationEBean getAgentRegistrationEBean() {
//			return agentRegistrationEBean;
//		}
//		public void setAgentRegistrationEBean(AgentRegistrationEBean agentRegistrationEBean) {
//			this.agentRegistrationEBean = agentRegistrationEBean;
//		}
//		public String getPcsPartyCode() {
//			if (this.agentRegistrationEBean != null)
//			{
//				return this.agentRegistrationEBean.getPcs_party_cd();
//			}
//			return pcsPartyCode;
//		}
//		public void setPcsPartyCode(String pcsPartyCode) {
//			this.pcsPartyCode = pcsPartyCode;
//		}
//		//----------------------------------------------
//		
//		public String getPartyCode() {
//			if (this.agentRegistrationEBeanForParty != null)
//			{
//				return this.agentRegistrationEBeanForParty.getAgent_nm();
//			}
//			return partyCode;
//		}
//		public void setPartyCode(String partyCode) {
//			this.partyCode = partyCode;
//		}
//		public AgentRegistrationEBean getAgentRegistrationEBeanForParty() {
//			return agentRegistrationEBeanForParty;
//		}
//		public void setAgentRegistrationEBeanForParty(AgentRegistrationEBean agentRegistrationEBeanForParty) {
//			this.agentRegistrationEBeanForParty = agentRegistrationEBeanForParty;
//		}
//		public String getPcsPartyCode2() {
//			if (this.agentRegistrationEBeanForParty != null)
//			{
//				return this.agentRegistrationEBeanForParty.getPcs_party_cd();
//			}
//			return pcsPartyCode2;
//		}
//		public void setPcsPartyCode2(String pcsPartyCode2) {
//			this.pcsPartyCode2 = pcsPartyCode2;
//		}
		
	/////////////// One to One Mapping end for LOV show-edit  //////////////

		
		/****************Date Field - String TypeCast**************************/
	
		public String getIgm_date_s() {
			igm_date_s=this.pcsDateTimeFormatString(this.igm_date);
			return igm_date_s;
		}
		public void setIgm_date_s(String igm_date_s) {
			this.igm_date_s = igm_date_s;
			this.igm_date=this.stringPcsDateTimeFormat(igm_date_s);
		}		
		public String getRotation_date_s() {
			//return ModelUtil.dateTimeToString(this.rotation_date);
			rotation_date_s=this.pcsDateTimeFormatString(this.rotation_date);
			return rotation_date_s;
		}
		public void setRotation_date_s(String rotation_date_s) {
			//this.rotation_date=ModelUtil.stringToDateTime(rotation_date_s);
			this.rotation_date_s = rotation_date_s;
			this.rotation_date=this.stringPcsDateTimeFormat(rotation_date_s);
		}
		public String getExpct_status_change_date_s() {
			//return ModelUtil.dateTimeToString(this.expct_status_change_date);
			expct_status_change_date_s=this.pcsDateTimeFormatString(this.expct_status_change_date);
			return expct_status_change_date_s;
		}
		public void setExpct_status_change_date_s(String expct_status_change_date_s) {
			//this.expct_status_change_date=ModelUtil.stringToDateTime(expct_status_change_date_s);
			this.expct_status_change_date_s = expct_status_change_date_s;
			this.expct_status_change_date=this.stringPcsDateTimeFormat(expct_status_change_date_s);
		}
		public String getDate_of_last_visit_vessel_s() {
			//return ModelUtil.dateTimeToString(this.date_of_last_visit_vessel);
			date_of_last_visit_vessel_s=this.pcsDateTimeFormatString(this.date_of_last_visit_vessel);
			return date_of_last_visit_vessel_s;
		}
		public void setDate_of_last_visit_vessel_s(String date_of_last_visit_vessel_s) {
			//this.date_of_last_visit_vessel=ModelUtil.stringToDateTime(date_of_last_visit_vessel_s);
			this.date_of_last_visit_vessel_s = date_of_last_visit_vessel_s;
			this.date_of_last_visit_vessel=this.stringPcsDateTimeFormat(date_of_last_visit_vessel_s);
		}
		public String getPcs_client_time_s() {
			//return ModelUtil.dateTimeToString(this.pcs_client_time);
			pcs_client_time_s=this.pcsDateTimeFormatString(this.pcs_client_time);
			return pcs_client_time_s;
		}
		public void setPcs_client_time_s(String pcs_client_time_s) {
			//this.pcs_client_time=ModelUtil.stringToDateTime(pcs_client_time_s);	
			this.pcs_client_time_s = pcs_client_time_s;
			this.pcs_client_time=this.stringPcsDateTimeFormat(pcs_client_time_s);
		}
		public String getMsg_trailer_date_s() {
			//return ModelUtil.dateTimeToString(this.msg_trailer_date);
			msg_trailer_date_s=this.pcsDateTimeFormatString(this.msg_trailer_date);
			return msg_trailer_date_s;
		}
		public void setMsg_trailer_date_s(String msg_trailer_date_s) {
			//this.msg_trailer_date=ModelUtil.stringToDateTime(msg_trailer_date_s);
			this.msg_trailer_date_s = msg_trailer_date_s;
			this.msg_trailer_date=this.stringPcsDateTimeFormat(msg_trailer_date_s);
		}
			
		
	/* *****************************************
	* Drop Down List Start
	* *****************************************/
		
		@Transient
		private String statusDesc;
		
		public String getStatusDesc() {
			if(this.status_flag != null)
			{
				if(this.status_flag.equals("D"))
					return "Draft";	
				else 
					if(this.status_flag.equals("S"))
						return "Submit";				
					else
						return "...";
			}
			return statusDesc;
		}

		public void setStatusDesc(String statusDesc) {
			this.statusDesc = statusDesc;
		}
		
		@Transient
		private String serviceCategoryDesc;
		
		public String getServiceCategoryDesc() {
			if(this.service_category != null)
			{
				if(this.service_category.equals("I"))
					return "Import";
				else 
					if(this.service_category.equals("E"))
						return "Export";
					else 
						if(this.service_category.equals("B"))
							return "Both";
						else 
							if(this.service_category.equals("T"))
								return "Transshipment";
					else
						return "...";
			}
			return serviceCategoryDesc;
		}

		public void setServiceCategoryDesc(String serviceCategoryDesc) {
			this.serviceCategoryDesc = serviceCategoryDesc;
		}
		
		@Transient
		private String tradeTypeDesc;
		
		public String getTradeTypeDesc() {
			if(this.trade != null)
			{
				if(this.trade.equals("F"))
					return "Foreign";
				else 
					if(this.trade.equals("C"))
						return "Coastal";
					else 
						if(this.trade.equals("I"))
							return "IWT";
					else
						return "...";
			}
			return tradeTypeDesc;
		}

		public void setTradeTypeDesc(String tradeTypeDesc) {
			this.tradeTypeDesc = tradeTypeDesc;
		}
		
		@Transient
		private String tradeStatusDesc;
		
		public String getTradeStatusDesc() {
			if(this.trade_status != null)
			{
				if(this.trade_status.equals("F"))
					return "Yes";
				else 
					if(this.trade_status.equals("C"))
						return "No";
					else
						return "...";
			}
			return tradeStatusDesc;
		}

		public void setTradeStatusDesc(String tradeStatusDesc) {
			this.tradeStatusDesc = tradeStatusDesc;
		}
		
		@Transient
		private String tdsDeductedDesc;
		
		public String getTdsDeductedDesc() {
			if(this.tds_deducted != null)
			{
				if(this.tds_deducted.equals("Y"))
					return "Yes";
				else 
					if(this.tds_deducted.equals("N"))
						return "No";
					else
						return "...";
			}
			return tdsDeductedDesc;
		}

		public void setTdsDeductedDesc(String tdsDeductedDesc) {
			this.tdsDeductedDesc = tdsDeductedDesc;
		}
		
		@Transient
		private String paymentModeDesc;
		
		public String getPaymentModeDesc() {
			if(this.payment_mode != null)
			{
				if(this.payment_mode.equals("E"))
					return "E-Payment";
				else 
					if(this.payment_mode.equals("P"))
						return "PD-Account";
					else
						return "...";
			}
			return paymentModeDesc;
		}

		public void setPaymentModeDesc(String paymentModeDesc) {
			this.paymentModeDesc= paymentModeDesc;
		}
		
		@Transient
		private String entryBallastDesc;
		
		public String getEntryBallastDesc() {
			if(this.enter_in_ballast != null)
			{
				if(this.enter_in_ballast.equals("N"))
					return "No";
				else 
					if(this.enter_in_ballast.equals("Y"))
						return "Yes";
					else
						return "...";
			}
			return entryBallastDesc;
		}

		public void setEntryBallastDesc(String entryBallastDesc) {
			this.entryBallastDesc = entryBallastDesc;
		}
		
		
	
	
	//////////////////// Getter -Setter methods start ///////////////////////
	public String getReqvac_document_number() {
		return reqvac_document_number;
	}
	public void setReqvac_document_number(String reqvac_document_number) {
		this.reqvac_document_number = reqvac_document_number;
	}
	public String getReqvac_amendment_number() {
		return reqvac_amendment_number;
	}
	public void setReqvac_amendment_number(String reqvac_amendment_number) {
		this.reqvac_amendment_number = reqvac_amendment_number;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getPcs_ref_no_of_calinf() {
		return pcs_ref_no_of_calinf;
	}
	public void setPcs_ref_no_of_calinf(String pcs_ref_no_of_calinf) {
		this.pcs_ref_no_of_calinf = pcs_ref_no_of_calinf;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public Date getIgm_date() {
		return igm_date;
	}
	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}
//	public String getIgm_date_s() {
//		return igm_date_s;
//	}
//	public void setIgm_date_s(String igm_date_s) {
//		this.igm_date_s = igm_date_s;
//	}
	public Date getRotation_date() {
		return rotation_date;
	}
	public void setRotation_date(Date rotation_date) {
		this.rotation_date = rotation_date;
	}
	public Date getExpct_status_change_date() {
		return expct_status_change_date;
	}
	public void setExpct_status_change_date(Date expct_status_change_date) {
		this.expct_status_change_date = expct_status_change_date;
	}
	public Date getDate_of_last_visit_vessel() {
		return date_of_last_visit_vessel;
	}
	public void setDate_of_last_visit_vessel(Date date_of_last_visit_vessel) {
		this.date_of_last_visit_vessel = date_of_last_visit_vessel;
	}
	public Date getPcs_client_time() {
		return pcs_client_time;
	}
	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}
	public String getRotation_number() {
		return rotation_number;
	}
	public void setRotation_number(String rotation_number) {
		this.rotation_number = rotation_number;
	}
	
	public String getService_category() {
		return service_category;
	}
	public void setService_category(String service_category) {
		this.service_category = service_category;
	}
	public String getCurrency_code() {
		return currency_code;
	}
	public void setCurrency_code(String currency_code) {
		this.currency_code = currency_code;
	}
	public String getAgency_qualifier_code() {
		return agency_qualifier_code;
	}
	public void setAgency_qualifier_code(String agency_qualifier_code) {
		this.agency_qualifier_code = agency_qualifier_code;
	}
	public String getAgency_code() {
		return agency_code;
	}
	public void setAgency_code(String agency_code) {
		this.agency_code = agency_code;
	}
	public String getTrade() {
		return trade;
	}
	public void setTrade(String trade) {
		this.trade = trade;
	}
	public String getTrade_status() {
		return trade_status;
	}
	public void setTrade_status(String trade_status) {
		this.trade_status = trade_status;
	}
	
	public String getTds_deducted() {
		return tds_deducted;
	}
	public void setTds_deducted(String tds_deducted) {
		this.tds_deducted = tds_deducted;
	}
	public String getTerminal_dock_code() {
		return terminal_dock_code;
	}
	public void setTerminal_dock_code(String terminal_dock_code) {
		this.terminal_dock_code = terminal_dock_code;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getPd_account_no() {
		return pd_account_no;
	}
	public void setPd_account_no(String pd_account_no) {
		this.pd_account_no = pd_account_no;
	}
	public String getExpect_stay_of_vessel() {
		return expect_stay_of_vessel;
	}
	public void setExpect_stay_of_vessel(String expect_stay_of_vessel) {
		this.expect_stay_of_vessel = expect_stay_of_vessel;
	}
	
	public String getTonnage_on_deck() {
		return tonnage_on_deck;
	}
	public void setTonnage_on_deck(String tonnage_on_deck) {
		this.tonnage_on_deck = tonnage_on_deck;
	}
	public String getHarbour_type() {
		return harbour_type;
	}
	public void setHarbour_type(String harbour_type) {
		this.harbour_type = harbour_type;
	}
	public String getChannel_route() {
		return channel_route;
	}
	public void setChannel_route(String channel_route) {
		this.channel_route = channel_route;
	}
	public String getAplicnt_bank_micr_code() {
		return aplicnt_bank_micr_code;
	}
	public void setAplicnt_bank_micr_code(String aplicnt_bank_micr_code) {
		this.aplicnt_bank_micr_code = aplicnt_bank_micr_code;
	}
	public String getAplicnt_bank_ifcs_code() {
		return aplicnt_bank_ifcs_code;
	}
	public void setAplicnt_bank_ifcs_code(String aplicnt_bank_ifcs_code) {
		this.aplicnt_bank_ifcs_code = aplicnt_bank_ifcs_code;
	}
	public String getAplicnt_bank_accnt() {
		return aplicnt_bank_accnt;
	}
	public void setAplicnt_bank_accnt(String aplicnt_bank_accnt) {
		this.aplicnt_bank_accnt = aplicnt_bank_accnt;
	}
	public String getEnter_in_ballast() {
		return enter_in_ballast;
	}
	public void setEnter_in_ballast(String enter_in_ballast) {
		this.enter_in_ballast = enter_in_ballast;
	}
	public String getBerth_type() {
		return berth_type;
	}
	public void setBerth_type(String berth_type) {
		this.berth_type = berth_type;
	}
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation) {
		this.operation = operation;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	
	public String getReqvac_closure() {
		return reqvac_closure;
	}
	public void setReqvac_closure(String reqvac_closure) {
		this.reqvac_closure = reqvac_closure;
	}
	public String getReqvac_activity() {
		return reqvac_activity;
	}
	public void setReqvac_activity(String reqvac_activity) {
		this.reqvac_activity = reqvac_activity;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getXmlPath_msg() {
		return xmlPath_msg;
	}
	public void setXmlPath_msg(String xmlPath_msg) {
		this.xmlPath_msg = xmlPath_msg;
	}
	public File getXmlPath() {
		return xmlPath;
	}
	public void setXmlPath(File xmlPath) {
		this.xmlPath = xmlPath;
	}
	public String getXmlPathContentType() {
		return xmlPathContentType;
	}
	public void setXmlPathContentType(String xmlPathContentType) {
		this.xmlPathContentType = xmlPathContentType;
	}
	public String getXmlPathFileName() {
		return xmlPathFileName;
	}
	public void setXmlPathFileName(String xmlPathFileName) {
		this.xmlPathFileName = xmlPathFileName;
	}
	public String getXmlPath_file() {
		return xmlPath_file;
	}
	public void setXmlPath_file(String xmlPath_file) {
		this.xmlPath_file = xmlPath_file;
	}
	public String getCommon_ref_number() {
		return common_ref_number;
	}
	public void setCommon_ref_number(String common_ref_number) {
		this.common_ref_number = common_ref_number;
	}
	
	
}