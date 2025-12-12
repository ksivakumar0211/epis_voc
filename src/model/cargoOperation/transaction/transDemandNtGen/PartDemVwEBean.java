package model.cargoOperation.transaction.transDemandNtGen;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.cargoOperation.transaction.transitIn.TransitMovementEBean;
import model.portOperation.transaction.demurrageEndorsement.DemurrageEndorsementHdrEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_IA_EA_DEMAND_VW")
public class PartDemVwEBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id private String ia_ea_no;
	
	private String vessel_no;
	private String vessel_name;
	private String party_cd;
	private String party;
	
	@Temporal(TemporalType.DATE)
	private Date application_date ;
	@Transient private String application_date_s;
	
	private String allotment_order_no;
	
	/* New DB Fields added by Soumita on 02.07.2013 as per CARGO_PRE_UAT_observations */
	private String cargo_desc;
	private String filed_quantity;
	private String quantity_uom;
	private String free_period;
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name="ia_ea_no",referencedColumnName = "allotment_order_no", insertable=false, updatable=false)
	@Transient private LicenseRentDemandNoteGenerationEBean licenseRentDemandNoteGenerationEBean;
	/* Adding Ends : Soumita */
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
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
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getParty() {
		return party;
	}
	public void setParty(String party) {
		this.party = party;
	}
	public Date getApplication_date() {
		return application_date;
	}
	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}
	public String getApplication_date_s() {
		this.application_date_s = ModelUtil.dateYYYYToString(application_date);
		return application_date_s;
	}
	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date = ModelUtil.stringToDateYYYY(application_date_s);
	}
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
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
	public LicenseRentDemandNoteGenerationEBean getLicenseRentDemandNoteGenerationEBean() {
		return licenseRentDemandNoteGenerationEBean;
	}
	public void setLicenseRentDemandNoteGenerationEBean(
			LicenseRentDemandNoteGenerationEBean licenseRentDemandNoteGenerationEBean) {
		this.licenseRentDemandNoteGenerationEBean = licenseRentDemandNoteGenerationEBean;
	}
	
	
}
