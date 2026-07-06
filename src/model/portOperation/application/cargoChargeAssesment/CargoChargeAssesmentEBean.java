package model.portOperation.application.cargoChargeAssesment;

import java.io.File;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.partyFunctionCode.PartyFunctionCodeEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(CargoChargeAssesmentPK.class)
@Table(name="PO_TH_REQCOC_PCS")
public class CargoChargeAssesmentEBean implements IAuditEBean, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String reqcoc_document_number;
	@Id private String reqcoc_amendment_number;
	
	private String record_type;
	
	private String vcn;
	@Transient private String vessel_name; 
	@Transient private String calinv_vcn;
	
//	//For VCN Lookup (starts)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "vcn", insertable = false, updatable = false, referencedColumnName="calinv_vcn")
//	private CALINVEBean calinvEBean;
//	
//	private VesselProfileEBean vesselProfileEBean;
	//For VCN Lookup (ends)
	
	private String igm_no;
	
	/// Date field modified by PROSENJIT on 24.08.2012, as instructed by Subhabrata da.
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient private String igm_date_s;
	/// End of modification.
	
	private String rotation_number;
	
	/// Date field modified by PROSENJIT on 24.08.2012, as instructed by Subhabrata da.
	@Temporal(TemporalType.DATE)
	private Date rotation_date;
	@Transient private String rotation_date_s;
	/// End of modification.
	
	private String appl_type_flag;
	@Transient private String applTypeFlagDesc;
	
	private String line_no;
	private String sub_line_no;
	private String bl_no;
	@Temporal(TemporalType.DATE)
	private Date bl_date;
	@Transient String bl_date_s; 
	private String sb_number;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sb_date;
	@Transient private String sb_date_s;
	
	private String service_category;
	@Transient private String serviceCategoryDesc;
	
	private String currency_code;
	
	private String agency_qualifier_code;
	@Transient private String party_func_qualifier_desc;
	//For Agency Type Qualifier Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agency_qualifier_code", insertable = false, updatable = false)
	private PartyFunctionCodeEBean partyFunctionCodeEBean;
	//For Agency Type Qualifier Lookup (ends)
	
	private String agency_code;
	@Transient private String agent_nm;
	@Transient private String pcs_agent_nm;
	//For Agency Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agency_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	//For Agency Lookup (ends)
	
	private String pd_account_no;
	
	private String bill_party_code;
	@Transient private String bill_party_nm;
	@Transient private String pcs_bill_party_nm;
	//For Bill To Party Code Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "bill_party_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationForBillToPartyEBean;
	//For Bill To Party Code Lookup (starts)
	
	private String cargo_trade;
	@Transient private String cargoTradeDesc;
	
	private String tds_to_deducted;
	@Transient private String tdsToDeductedDesc;
	
	private String tonnage_deck;
	
	private String stampduty_recovery;
	@Transient private String stampdutyRecoveryDesc;
	
	private String octroi;
	@Transient private String octroiDesc;
	
	private String bank_micr_code;
	private String bank_ifsc;
	private String bank_account_no;
	private String payment_mode;
	@Transient private String paymentModeDesc;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	@Transient private String pcs_client_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	@Transient private String msg_trailer_date_s;
	
	private String status_flag;
	@Transient private String statusFlagDesc;		// New field added on 15.01.2013 as instructed by Subhabrata da.
	
	private String reqcoc_closure;
	private String reqcoc_activity;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;
	
	private String common_ref_number;			// new field added on 23.11.2012
	
	private String shut_out;			// 2 new fields added on 24.4.2013
	@Transient  String shutOutDesc;
	private String old_ia_ea_no;			// 2 new fields added on 24.4.2013
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	//Header to Detail Mapping starts
	@OneToMany(mappedBy="cargoChargeAssesmentHeader",cascade=CascadeType.ALL)
    private List<CargoChargeAssesmentDetailEBean> detail;
	//Header to Detail Mapping ends
	
	
	// Zone_id LOV has been added by PROSENJIT on 27.08.2012, as instructed by Subhabrata da.
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch=FetchType.EAGER)
		@JoinColumn(name="zone_id",insertable=false,updatable=false)
		private ZoneEBean zoneBean;
		@Transient private String zoneDesc;
	// End of LOV Addition.
	
	
		public String getStatusFlagDesc() {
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
			return statusFlagDesc;
		}

		public void setStatusFlagDesc(String statusFlagDesc) {
			this.statusFlagDesc = statusFlagDesc;
		}
		
	
	//Getter And Setter Methods
	public String getCalinv_vcn() {
		return vcn;
	}
	
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = vcn;
	}
	
	public String getReqcoc_document_number() {
		return reqcoc_document_number;
	}
	public void setReqcoc_document_number(String reqcoc_document_number) {
		this.reqcoc_document_number = reqcoc_document_number;
	}
	public String getReqcoc_amendment_number() {
		return reqcoc_amendment_number;
	}
	public void setReqcoc_amendment_number(String reqcoc_amendment_number) {
		this.reqcoc_amendment_number = reqcoc_amendment_number;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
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
	public String getRotation_number() {
		return rotation_number;
	}
	public void setRotation_number(String rotation_number) {
		this.rotation_number = rotation_number;
	}
	public Date getRotation_date() {
		return rotation_date;
	}
	public void setRotation_date(Date rotation_date) {
		this.rotation_date = rotation_date;
	}
	public String getAppl_type_flag() {
		return appl_type_flag;
	}
	public void setAppl_type_flag(String appl_type_flag) {
		this.appl_type_flag = appl_type_flag;
	}
	public String getLine_no() {
		return line_no;
	}
	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}
	public String getSub_line_no() {
		return sub_line_no;
	}
	public void setSub_line_no(String sub_line_no) {
		this.sub_line_no = sub_line_no;
	}
	public String getBl_no() {
		return bl_no;
	}
	public void setBl_no(String bl_no) {
		this.bl_no = bl_no;
	}
	public Date getBl_date() {
	    return bl_date;
	}

	public void setBl_date(Date bl_date) {
	    this.bl_date = bl_date;
	}

	public String getBl_date_s() {
	    return bl_date_s;
	}

	public void setBl_date_s(String bl_date_s) {
	    this.bl_date_s = bl_date_s;
	}
	public String getSb_number() {
		return sb_number;
	}
	public void setSb_number(String sb_number) {
		this.sb_number = sb_number;
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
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
	public String getPd_account_no() {
		return pd_account_no;
	}
	public void setPd_account_no(String pd_account_no) {
		this.pd_account_no = pd_account_no;
	}
	public String getBill_party_code() {
		return bill_party_code;
	}
	public void setBill_party_code(String bill_party_code) {
		this.bill_party_code = bill_party_code;
	}
	public String getCargo_trade() {
		return cargo_trade;
	}
	public void setCargo_trade(String cargo_trade) {
		this.cargo_trade = cargo_trade;
	}
	public String getTds_to_deducted() {
		return tds_to_deducted;
	}
	public void setTds_to_deducted(String tds_to_deducted) {
		this.tds_to_deducted = tds_to_deducted;
	}
	public String getTonnage_deck() {
		return tonnage_deck;
	}
	public void setTonnage_deck(String tonnage_deck) {
		this.tonnage_deck = tonnage_deck;
	}
	public String getStampduty_recovery() {
		return stampduty_recovery;
	}
	public void setStampduty_recovery(String stampduty_recovery) {
		this.stampduty_recovery = stampduty_recovery;
	}
	public String getOctroi() {
		return octroi;
	}
	public void setOctroi(String octroi) {
		this.octroi = octroi;
	}
	public String getBank_micr_code() {
		return bank_micr_code;
	}
	public void setBank_micr_code(String bank_micr_code) {
		this.bank_micr_code = bank_micr_code;
	}
	public String getBank_ifsc() {
		return bank_ifsc;
	}
	public void setBank_ifsc(String bank_ifsc) {
		this.bank_ifsc = bank_ifsc;
	}
	public String getBank_account_no() {
		return bank_account_no;
	}
	public void setBank_account_no(String bank_account_no) {
		this.bank_account_no = bank_account_no;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public Date getPcs_client_time() {
		return pcs_client_time;
	}
	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getReqcoc_closure() {
		return reqcoc_closure;
	}
	public void setReqcoc_closure(String reqcoc_closure) {
		this.reqcoc_closure = reqcoc_closure;
	}
	public String getReqcoc_activity() {
		return reqcoc_activity;
	}
	public void setReqcoc_activity(String reqcoc_activity) {
		this.reqcoc_activity = reqcoc_activity;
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
	
	public String getApplTypeFlagDesc() {
		if(this.appl_type_flag != null)
		{
			if(this.appl_type_flag.equals("I"))
				return "Import";
			else 
				if(this.appl_type_flag.equals("E"))
					return "Export";
				/*else
					if(this.appl_type_flag.equals("B"))
						return "Both";
					else
						if(this.appl_type_flag.equals("T"))
							return "Transhipment";*/
								else
									return "...";
		}
		return applTypeFlagDesc;
	}
	public void setApplTypeFlagDesc(String applTypeFlagDesc) {
		this.applTypeFlagDesc = applTypeFlagDesc;
	}
	
	public String getServiceCategoryDesc() {
		if(this.service_category != null)
		{
			if(this.service_category.equals("V"))
				return "Vessel";
			else 
				if(this.service_category.equals("G"))
					return "Cargo";
						else 
							if(this.service_category.equals("C"))
								return "Container";
									else
										return "...";
		}
		return serviceCategoryDesc;
	}
	public void setServiceCategoryDesc(String serviceCategoryDesc) {
		this.serviceCategoryDesc = serviceCategoryDesc;
	}
	public String getCargoTradeDesc() {
		if(this.service_category != null)
		{
			if(this.cargo_trade.equals("F"))
				return "Foreign";
			else 
				if(this.cargo_trade.equals("C"))
					return "Costal";
						else 
							if(this.cargo_trade.equals("I"))
								return "IWT";
									else
										return "...";
		}
		return cargoTradeDesc;
	}
	public void setCargoTradeDesc(String cargoTradeDesc) {
		this.cargoTradeDesc = cargoTradeDesc;
	}
	
	public String getTdsToDeductedDesc() {
		if(this.tds_to_deducted != null)
		{
			if(this.tds_to_deducted.equals("Y"))
				return "Yes";
			else 
				if(this.tds_to_deducted.equals("N"))
					return "No";
				else
					return "...";
		}
		return tdsToDeductedDesc;
	}
	public void setTdsToDeductedDesc(String tdsToDeductedDesc) {
		this.tdsToDeductedDesc = tdsToDeductedDesc;
	}
	
	/** Drop-Down Transient fields start. **/
	public String getShutOutDesc() {				//added on 25.04.2013,by prosenjit.
		if(this.shut_out != null)
		{
			if(this.shut_out.equals("Y"))
				return "Yes";	
			else 
				if(this.shut_out.equals("N"))
					return "No";
				else
					return "...";
		}
		return shutOutDesc;
	}
	public void setShutOutDesc(String shutOutDesc) {
		this.shutOutDesc = shutOutDesc;
	}
	public String getStampdutyRecoveryDesc() {
		if(this.stampduty_recovery != null)
		{
			if(this.stampduty_recovery.equals("Y"))
				return "Yes";
			else 
				if(this.stampduty_recovery.equals("N"))
					return "No";
				else
					return "...";
		}
		return stampdutyRecoveryDesc;
	}
	public void setStampdutyRecoveryDesc(String stampdutyRecoveryDesc) {
		this.stampdutyRecoveryDesc = stampdutyRecoveryDesc;
	}
	public String getOctroiDesc() {
		if(this.octroi != null)
		{
			if(this.octroi.equals("Y"))
				return "Yes";
			else 
				if(this.octroi.equals("N"))
					return "No";
				else
					return "...";
		}
		return octroiDesc;
	}
	public void setOctroiDesc(String octroiDesc) {
		this.octroiDesc = octroiDesc;
	}
	public String getPaymentModeDesc() {
		if(this.payment_mode != null)
		{
			if(this.payment_mode.equals("E"))
				return "E";
			else 
				if(this.payment_mode.equals("P"))
					return "P";
				else
					return "...";
		}
		return paymentModeDesc;
	}
	public void setPaymentModeDesc(String paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	public List<CargoChargeAssesmentDetailEBean> getDetail() {
		return detail;
	}
	public void setDetail(List<CargoChargeAssesmentDetailEBean> detail) {
		this.detail = detail;
	}
	
	/// Date field modified by PROSENJIT on 24.08.2012, as instructed by Subhabrata da.	
	public String getIgm_date_s() {
		igm_date_s=ModelUtil.dateYYYYToString(this.igm_date);
		return igm_date_s;
	}
	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=ModelUtil.stringToDateYYYY(igm_date_s);
	}
	public String getRotation_date_s() {
		rotation_date_s=ModelUtil.dateYYYYToString(this.rotation_date);
		return rotation_date_s;
	}
	public void setRotation_date_s(String rotation_date_s) {
		this.rotation_date_s = rotation_date_s;
		this.rotation_date=ModelUtil.stringToDateYYYY(rotation_date_s);
	}
	/// End of modification.
	
	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateTimeYYYYToString(this.sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDateTimeYYYY(sb_date_s);
	}
	public String getPcs_client_time_s() {
		pcs_client_time_s=ModelUtil.dateTimeYYYYToString(this.pcs_client_time);
		return pcs_client_time_s;
	}
	public void setPcs_client_time_s(String pcs_client_time_s) {
		this.pcs_client_time_s = pcs_client_time_s;
		this.pcs_client_time=ModelUtil.stringToDateTimeYYYY(pcs_client_time_s);
	}
	public String getMsg_trailer_date_s() {
		msg_trailer_date_s=ModelUtil.dateTimeYYYYToString(this.msg_trailer_date);
		return msg_trailer_date_s;
	}
	public void setMsg_trailer_date_s(String msg_trailer_date_s) {
		this.msg_trailer_date_s = msg_trailer_date_s;
		this.msg_trailer_date=ModelUtil.stringToDateTimeYYYY(msg_trailer_date_s);
	}
	public String getVessel_name() {
//		if (this.vesselProfileEBean != null)
//		{
//			return this.vesselProfileEBean.getVessel_name();
//		}
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getParty_func_qualifier_desc() {
		if (this.partyFunctionCodeEBean != null)
		{
			return this.partyFunctionCodeEBean.getParty_func_qualifier_desc();
		}
		return party_func_qualifier_desc;
	}

	public void setParty_func_qualifier_desc(String party_func_qualifier_desc) {
		this.party_func_qualifier_desc = party_func_qualifier_desc;
	}

	public PartyFunctionCodeEBean getPartyFunctionCodeEBean() {
		return partyFunctionCodeEBean;
	}

	public void setPartyFunctionCodeEBean(
			PartyFunctionCodeEBean partyFunctionCodeEBean) {
		this.partyFunctionCodeEBean = partyFunctionCodeEBean;
	}

	public String getAgent_nm() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return agent_nm;
	}

	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}

	
	public String getPcs_agent_nm() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getPcs_party_cd();
		}
		return pcs_agent_nm;
	}

	public void setPcs_agent_nm(String pcs_agent_nm) {
		this.pcs_agent_nm = pcs_agent_nm;
	}

	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}

	public String getBill_party_nm() {
		if (this.agentRegistrationForBillToPartyEBean != null)
		{
			return this.agentRegistrationForBillToPartyEBean.getAgent_nm();
		}
		return bill_party_nm;
	}

	public void setBill_party_nm(String bill_party_nm) {
		this.bill_party_nm = bill_party_nm;
	}

	
	public String getPcs_bill_party_nm() {
		if (this.agentRegistrationForBillToPartyEBean != null)
		{
			return this.agentRegistrationForBillToPartyEBean.getPcs_party_cd();
		}
		return pcs_bill_party_nm;
	}

	public void setPcs_bill_party_nm(String pcs_bill_party_nm) {
		this.pcs_bill_party_nm = pcs_bill_party_nm;
	}

	public AgentRegistrationEBean getAgentRegistrationForBillToPartyEBean() {
		return agentRegistrationForBillToPartyEBean;
	}

	public void setAgentRegistrationForBillToPartyEBean(
			AgentRegistrationEBean agentRegistrationForBillToPartyEBean) {
		this.agentRegistrationForBillToPartyEBean = agentRegistrationForBillToPartyEBean;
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

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	
	// Get-set of Zone LOV has been added by PROSENJIT on 27.08.2012, as instructed by Subhabrata da.
		public String getZoneDesc() {
			if(this.zoneBean != null)
			{
				return this.zoneBean.getZone();
			}
			return zoneDesc;
		}

		public void setZoneDesc(String zoneDesc) {
			this.zoneDesc = zoneDesc;
		}
		public ZoneEBean getZoneBean() {
			return zoneBean;
		}

		public void setZoneBean(ZoneEBean zoneBean) {
			this.zoneBean = zoneBean;
		}
		// End of Addition by PROSENJIT.
	//Getter And Setter Methods

		public String getCommon_ref_number() {
			return common_ref_number;
		}

		public void setCommon_ref_number(String common_ref_number) {
			this.common_ref_number = common_ref_number;
		}

		public String getShut_out() {
			return shut_out;
		}

		public void setShut_out(String shut_out) {
			this.shut_out = shut_out;
		}

		public String getOld_ia_ea_no() {
			return old_ia_ea_no;
		}

		public void setOld_ia_ea_no(String old_ia_ea_no) {
			this.old_ia_ea_no = old_ia_ea_no;
		}
	
}
