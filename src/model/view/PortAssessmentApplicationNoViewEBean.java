package model.view;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.transaction.demurrageEndorsement.DemurrageEndorsementHdrEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_TH_ASSESSMENT_APPL_NO_VW")
public class PortAssessmentApplicationNoViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String appl_name;
	@Transient private String appl_name_desc; //Added by Rittwika on 31-10-2012
	@Id private String appl_no;
	
	private String appl_type; 
	@Transient private String appl_type_desc;
	
	private String vcn; 
	private String vessel_no;
	private String vessel_name;
	private String agent_customer_id;
	private String party_name;
	private String zone_id; 
	private String zone_desc;
	
	private String assess_qty;
	private String actual_qty;
	private String location_type;
	
	/* New DB fields added by Soumita on 02.07.2013 as per CARGO_PRE_UAT_observations */
	@Temporal(TemporalType.DATE)
	private Date application_date;
	@Transient String application_date_s; 
	private String cargo_desc;
	private String filed_quantity;
	private String quantity_uom;
	private String free_period;
	private String message_field;
	
	/* Adding Ends : Soumita */ 
	
	/***********Prosenjit Start Mapping for DemurrageEndorsementHdrEBean *************/	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "appl_no")
	@Transient private DemurrageEndorsementHdrEBean demEndorsmntHeaderEBean;	
	
	public DemurrageEndorsementHdrEBean getDemEndorsmntHeaderEBean() {
		return demEndorsmntHeaderEBean;
	}
	public void setDemEndorsmntHeaderEBean(
			DemurrageEndorsementHdrEBean demEndorsmntHeaderEBean) {
		this.demEndorsmntHeaderEBean = demEndorsmntHeaderEBean;
	}
	/***********Prosenjit End Mapping for DemurrageEndorsementHdrEBean *************/
	
	
	public String getAppl_name() {
		return appl_name;
	}
	public void setAppl_name(String appl_name) {
		this.appl_name = appl_name;
	}
	public String getAppl_no() {
		return appl_no;
	}
	public void setAppl_no(String appl_no) {
		this.appl_no = appl_no;
	}
	public String getAppl_type() {
		return appl_type;
	}
	public void setAppl_type(String appl_type) {
		this.appl_type = appl_type;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getAgent_customer_id() {
		return agent_customer_id;
	}
	public void setAgent_customer_id(String agent_customer_id) {
		this.agent_customer_id = agent_customer_id;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getZone_desc() {
		return zone_desc;
	}
	public void setZone_desc(String zone_desc) {
		this.zone_desc = zone_desc;
	}
	public String getAppl_type_desc() {
		if(this.appl_type != null)
		{
			if(this.appl_type.equals("I"))
				return "Import";
			if(this.appl_type.equals("E"))
				return "Export";
			if(this.appl_type.equals("T"))
				return "Transhipment";
		}
		return appl_type_desc;
	}
	public void setAppl_type_desc(String appl_type_desc) {
		this.appl_type_desc = appl_type_desc;
	}
	public String getAppl_name_desc() {
		if(this.appl_name != null)
		{
			if(this.appl_name.equals("IA_EA"))
				return "Import/Export Application";
			if(this.appl_name.equals("REQCOC"))
				return "Wharfage Charges";
		}
		return appl_name_desc;
	}
	public void setAppl_name_desc(String appl_name_desc) {
		this.appl_name_desc = appl_name_desc;
	}
	public String getAssess_qty() {
		return assess_qty;
	}
	public void setAssess_qty(String assess_qty) {
		this.assess_qty = assess_qty;
	}
	public String getActual_qty() {
		return actual_qty;
	}
	public void setActual_qty(String actual_qty) {
		this.actual_qty = actual_qty;
	}
	public String getLocation_type() {
		return location_type;
	}
	public void setLocation_type(String location_type) {
		this.location_type = location_type;
	}
	public Date getApplication_date() {
		return application_date;
	}
	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}
	public String getApplication_date_s() {
		return ModelUtil.dateYYYYToString(this.application_date);	
	}
	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date = ModelUtil.stringToDateYYYY(application_date_s);
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getFiled_quantity() {
		return filed_quantity;
	}
	public void setFiled_quantity(String filed_quantity) {
		this.filed_quantity = filed_quantity;
	}
	public String getQuantity_uom() {
		return quantity_uom;
	}
	public void setQuantity_uom(String quantity_uom) {
		this.quantity_uom = quantity_uom;
	}
	public String getFree_period() {
		return free_period;
	}
	public void setFree_period(String free_period) {
		this.free_period = free_period;
	}
	public String getMessage_field() {
		return message_field;
	}
	public void setMessage_field(String message_field) {
		this.message_field = message_field;
	}
		
	
}
