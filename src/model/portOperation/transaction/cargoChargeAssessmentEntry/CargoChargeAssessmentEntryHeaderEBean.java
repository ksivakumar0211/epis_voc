package model.portOperation.transaction.cargoChargeAssessmentEntry;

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
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.CargoOccupancyWareHouseTypeViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(AssessHdrPK.class)
@Table(name="PO_TH_CHARGE_ASSESS_TR")
public class CargoChargeAssessmentEntryHeaderEBean implements IAuditEBean,Serializable{

	private static final long serialVersionUID = 1L;

	@Id private String assess_document_number;
	@Id private String reqcoc_document_number;
	@Id private String reqcoc_amendment_number;
	
	@Temporal(TemporalType.DATE)
	private Date assess_date;
	@Transient private String assess_date_s;
	
	private String vcn;
	private String igm_no;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient private String igm_date_s;
	
	
	private String rotation_number;
	
	@Temporal(TemporalType.DATE)
	private Date rotation_date;
	@Transient private String rotation_date_s;
	
	private String appl_type_flag;
	@Transient private String applTypeFlagDesc;
	
	private String ia_ea_no;
	private String line_no;
	private String sub_line_no;
	private String bl_no;
	private String sb_number;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date;
	@Transient private String sb_date_s;
	
	private String service_category;
	
	private String party_code;
	@Transient private String party_name;
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_code", insertable = false, updatable = false)
	private PartyViewEBean partyView;
	
	private String bill_party_code;
	@Transient private String bill_party_nm;
	//For Bill To Party Code Lookup (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "bill_party_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationForBillToPartyEBean;
	//For Bill To Party Code Lookup (starts)
	
	private String cargo_trade;
	@Transient private String cargoTradeDesc;
	
	private String tds_to_deducted;
	private String status_flag;
	private String assess_closure;
	private String assess_activity;
	private String assessed_zone;
	private String assessed_amount;
	private String bill_amount;
	private String remarks;
	private String created_by;
	
	@Temporal(TemporalType.DATE)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.DATE)
	private Date modified_on;
	
	private String zone_id;
	
	private String cargo_code;
	@Transient private String cargo_cd_desc;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_code", insertable = false, updatable = false)
	private CargoViewEBean cargoView;
	
	//Detail Starts
	@OneToMany(mappedBy="cargoChargeAssEntHeader",cascade=CascadeType.ALL)
	private List<CargoChargeAssessmentEntryDetailEBean> cargoChargeAssEntDetail;
	//Detail Ends
	
	// Zone_id LOV has been added by PROSENJIT on 27.08.2012, as instructed by Subhabrata da.
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="zone_id",insertable=false,updatable=false)
	private ZoneEBean zoneBean;
	@Transient private String zoneDesc;
	// End of LOV Addition.
	
	private String warehouse_type; //Priyanka Added
	@Transient private String warehouseTypeName; //Priyanka Added
	//Priyanka Starts
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "warehouse_type", insertable = false, updatable = false)
	private CargoOccupancyWareHouseTypeViewEBean  wareHouseTypeBean;
	//Priyanka Ends
	
	public String getAssess_document_number() {
		return assess_document_number;
	}
	public void setAssess_document_number(String assess_document_number) {
		this.assess_document_number = assess_document_number;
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
	public String getRotation_number() {
		return rotation_number;
	}
	public void setRotation_number(String rotation_number) {
		this.rotation_number = rotation_number;
	}
	public String getAppl_type_flag() {
		return appl_type_flag;
	}
	public void setAppl_type_flag(String appl_type_flag) {
		this.appl_type_flag = appl_type_flag;
	}
	
	public String getApplTypeFlagDesc() {
		if(this.appl_type_flag != null)
		{
			if(this.appl_type_flag.equals("I"))
				return "Import";
			else 
				if(this.appl_type_flag.equals("E"))
					return "Export";
					else
						if(this.appl_type_flag.equals("T"))
							return "Transhipment";
								else
									return "...";
		}
		return applTypeFlagDesc;
	}
	public void setApplTypeFlagDesc(String applTypeFlagDesc) {
		this.applTypeFlagDesc = applTypeFlagDesc;
	}
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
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
	public String getSb_number() {
		return sb_number;
	}
	public void setSb_number(String sb_number) {
		this.sb_number = sb_number;
	}
	public String getService_category() {
		return service_category;
	}
	public void setService_category(String service_category) {
		this.service_category = service_category;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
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
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getAssess_closure() {
		return assess_closure;
	}
	public void setAssess_closure(String assess_closure) {
		this.assess_closure = assess_closure;
	}
	public String getAssess_activity() {
		return assess_activity;
	}
	public void setAssess_activity(String assess_activity) {
		this.assess_activity = assess_activity;
	}
	public String getAssessed_zone() {
		return assessed_zone;
	}
	public void setAssessed_zone(String assessed_zone) {
		this.assessed_zone = assessed_zone;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public Date getAssess_date() {
		return assess_date;
	}
	public void setAssess_date(Date assess_date) {
		this.assess_date = assess_date;
	}
	public Date getIgm_date() {
		return igm_date;
	}
	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}
	
	public String getIgm_date_s() {
		igm_date_s=ModelUtil.dateTimeYYYYToString(this.igm_date);
		return igm_date_s;
	}
	
	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=ModelUtil.stringToDateTimeYYYY(igm_date_s);
	}
	
	public Date getRotation_date() {
		return rotation_date;
	}
	public void setRotation_date(Date rotation_date) {
		this.rotation_date = rotation_date;
	}
	
	public String getRotation_date_s() {
		rotation_date_s=ModelUtil.dateTimeYYYYToString(this.rotation_date);
		return igm_date_s;
		
	}
	
	public void setRotation_date_s(String rotation_date_s) {
		this.rotation_date_s = rotation_date_s;
		this.rotation_date=ModelUtil.stringToDateTimeYYYY(rotation_date_s);
		
	}
	
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	
	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateTimeYYYYToString(this.sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDateTimeYYYY(sb_date_s);
	}
	
	public List<CargoChargeAssessmentEntryDetailEBean> getCargoChargeAssEntDetail() {
		return cargoChargeAssEntDetail;
	}
	public void setCargoChargeAssEntDetail(
			List<CargoChargeAssessmentEntryDetailEBean> cargoChargeAssEntDetail) {
		this.cargoChargeAssEntDetail = cargoChargeAssEntDetail;
	}
	public String getAssessed_amount() {
		return assessed_amount;
	}
	public void setAssessed_amount(String assessed_amount) {
		this.assessed_amount = assessed_amount;
	}
	public String getBill_amount() {
		return bill_amount;
	}
	public void setBill_amount(String bill_amount) {
		this.bill_amount = bill_amount;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getAssess_date_s() {
		assess_date_s=ModelUtil.dateTimeYYYYToString(this.assess_date);
		return assess_date_s;
	}
	public void setAssess_date_s(String assess_date_s) {
		this.assess_date_s = assess_date_s;
		this.assess_date=ModelUtil.stringToDateTimeYYYY(assess_date_s);
	}
	public String getCargo_cd_desc() {
		if (this.cargoView != null)
		{
			return this.cargoView.getCargo_cd_desc();
		}
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}
	public String getParty_name() {
		if (this.partyView != null)
		{
			return this.partyView.getAgent_nm();
		}
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public PartyViewEBean getPartyView() {
		return partyView;
	}
	public void setPartyView(PartyViewEBean partyView) {
		this.partyView = partyView;
	}
	public CargoViewEBean getCargoView() {
		return cargoView;
	}
	public void setCargoView(CargoViewEBean cargoView) {
		this.cargoView = cargoView;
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

	public AgentRegistrationEBean getAgentRegistrationForBillToPartyEBean() {
		return agentRegistrationForBillToPartyEBean;
	}

	public void setAgentRegistrationForBillToPartyEBean(
			AgentRegistrationEBean agentRegistrationForBillToPartyEBean) {
		this.agentRegistrationForBillToPartyEBean = agentRegistrationForBillToPartyEBean;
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
	public String getWarehouse_type() {
		return warehouse_type;
	}
	public void setWarehouse_type(String warehouse_type) {
		this.warehouse_type = warehouse_type;
	}
	public String getWarehouseTypeName() {
		if(this.wareHouseTypeBean != null)
			return this.wareHouseTypeBean.getDescript();
		return warehouseTypeName;
	}
	public void setWarehouseTypeName(String warehouseTypeName) {
		this.warehouseTypeName = warehouseTypeName;
	}
	public CargoOccupancyWareHouseTypeViewEBean getWareHouseTypeBean() {
		return wareHouseTypeBean;
	}
	public void setWareHouseTypeBean(
			CargoOccupancyWareHouseTypeViewEBean wareHouseTypeBean) {
		this.wareHouseTypeBean = wareHouseTypeBean;
	}
	
}
