package model.portOperation.transaction.licenseRentDemandNoteGeneration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.transaction.transDemandNtGen.PartDemVwEBean;
import model.util.ModelUtil;

@Entity
@IdClass(LicenseRentDemandNoteGenerationDtlPK.class)
@Table(name="PO_RENT_SCHEDULE_DATA")

public class LicenseRentDemandNoteGenerationDetailEBean implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id	private String process_id;
	@Id	private String party_code;
	@Id private String schedule_id;
	@Id private String allotment_order_no;
	
	//new addition of Transient field added by Prosenjit,on 09.11.2012.
	@Transient private AgentRegistrationEBean agentRegEBean;
	@Transient private String partyDesc;
	//end of addition.
	
	
	@Temporal(TemporalType.DATE) private Date assess_date;	
	/* Added by Soumita on 04.06.2013 as instructed by Subhabrata Da */
	@Transient private String assess_date_s;
		
	@Temporal(TemporalType.DATE) private Date interval_start_date;
	@Temporal(TemporalType.DATE) private Date interval_end_date;
	
	/* Added by Soumita on 12.06.2013 for formatting date as instructed by Subhabrata Da*/
	@Transient private String interval_start_date_s;
	@Transient private String interval_end_date_s;
	/* Adding Ends: Soumita */
	
	@Transient private String cargo_desc;
	@Transient private String cargo_qty;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "allotment_order_no", referencedColumnName = "ia_ea_no", insertable = false, updatable = false)
	private PartDemVwEBean partDemVwEBean;
	
	private String interval_days;
	private String rent_rate;
	private String unit_area;
	private String rented_area;
	private String rent_amount;
	
	@Transient private String service_tax;
	@Transient private String total_rent_amount;
	
	@Temporal(TemporalType.DATE) private Date created_on;
	private String created_by;
	
	/* *************************************************************************
	 * Mapping For LicenseRentDemandNoteGenerationHdrEBean with Composite PK Starts Here
	 * *************************************************************************/
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="process_id", referencedColumnName="process_id", insertable=false, updatable=false),
			@JoinColumn(name="party_code", referencedColumnName="party_code", insertable=false, updatable=false),
			@JoinColumn(name="allotment_order_no", referencedColumnName="allotment_order_no", insertable=false, updatable=false)
				})
	
	private LicenseRentDemandNoteGenerationEBean hdrBean;
	
	public LicenseRentDemandNoteGenerationEBean getHdrBean() {
		return hdrBean;
	}
	public void setHdrBean(LicenseRentDemandNoteGenerationEBean hdrBean) {
		this.hdrBean = hdrBean;
	}
	
	/* *************************************************************************
	 * Mapping For LicenseRentDemandNoteGenerationHdrEBean with Composite PK Ends Here
	 * *************************************************************************/
	
	/** get-set for transient fields by Prosenjit on 09.11.2012. **/
	public AgentRegistrationEBean getAgentRegEBean() {
		return agentRegEBean;
	}
	public void setAgentRegEBean(AgentRegistrationEBean agentRegEBean) {
		this.agentRegEBean = agentRegEBean;
	}
	public String getPartyDesc() {
		if (this.agentRegEBean != null)
		{
			return this.agentRegEBean.getAgent_nm();
		}
		return partyDesc;
	}
	public void setPartyDesc(String partyDesc) {
		this.partyDesc = partyDesc;
	}
	/** end of transient get-set. **/
	
	/*Getter Setters Start*/
	
	public String getProcess_id() {
		return process_id;
	}
	public void setProcess_id(String process_id) {
		this.process_id = process_id;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public Date getAssess_date() {
		return assess_date;
	}
	public void setAssess_date(Date assess_date) {
		this.assess_date = assess_date;
	}
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	public String getSchedule_id() {
		return schedule_id;
	}
	public void setSchedule_id(String schedule_id) {
		this.schedule_id = schedule_id;
	}
	public Date getInterval_start_date() {
		return interval_start_date;
	}
	public void setInterval_start_date(Date interval_start_date) {
		this.interval_start_date = interval_start_date;
	}
	public Date getInterval_end_date() {
		return interval_end_date;
	}
	public void setInterval_end_date(Date interval_end_date) {
		this.interval_end_date = interval_end_date;
	}
	public String getInterval_days() {
		return interval_days;
	}
	public void setInterval_days(String interval_days) {
		this.interval_days = interval_days;
	}
	public String getRent_rate() {
		return rent_rate;
	}
	public void setRent_rate(String rent_rate) {
		this.rent_rate = rent_rate;
	}
	public String getUnit_area() {
		return unit_area;
	}
	public void setUnit_area(String unit_area) {
		this.unit_area = unit_area;
	}
	public String getRented_area() {
		return rented_area;
	}
	public void setRented_area(String rented_area) {
		this.rented_area = rented_area;
	}
	public String getRent_amount() {
		return rent_amount;
	}
	public void setRent_amount(String rent_amount) {
		this.rent_amount = rent_amount;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getService_tax() {
		return service_tax;
	}
	public void setService_tax(String service_tax) {
		this.service_tax = service_tax;
	}
	public String getTotal_rent_amount() {
		return total_rent_amount;
	}
	public void setTotal_rent_amount(String total_rent_amount) {
		this.total_rent_amount = total_rent_amount;
	}
	public String getAssess_date_s() {
		return ModelUtil.dateYYYYToString(this.assess_date);
	}
	public void setAssess_date_s(String assess_date_s) {
		this.assess_date_s = assess_date_s;
		this.assess_date=ModelUtil.stringToDateYYYY(assess_date_s);
	}
	public String getInterval_start_date_s() {
		return ModelUtil.dateYYYYToString(this.interval_start_date);
	}
	public void setInterval_start_date_s(String interval_start_date_s) {
		this.interval_start_date_s = interval_start_date_s;
		this.interval_start_date=ModelUtil.stringToDateYYYY(interval_start_date_s);
	}
	public String getInterval_end_date_s() {
		return ModelUtil.dateYYYYToString(this.interval_end_date);
	}
	public void setInterval_end_date_s(String interval_end_date_s) {
		this.interval_end_date_s = interval_end_date_s;
		this.interval_end_date=ModelUtil.stringToDateYYYY(interval_end_date_s);
	}
	public String getCargo_desc() {
		if(this.partDemVwEBean != null)
			return this.partDemVwEBean.getCargo_desc();
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public PartDemVwEBean getPartDemVwEBean() {
		return partDemVwEBean;
	}
	public void setPartDemVwEBean(PartDemVwEBean partDemVwEBean) {
		this.partDemVwEBean = partDemVwEBean;
	}
	public String getCargo_qty() {
		return cargo_qty;
	}
	public void setCargo_qty(String cargo_qty) {
		this.cargo_qty = cargo_qty;
	}
	
	
	/*Getter Setters End*/
}
