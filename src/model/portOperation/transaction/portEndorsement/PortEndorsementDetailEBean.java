package model.portOperation.transaction.portEndorsement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.vessel.master.uom.UOMEBean;
import model.view.PortEndorsementImportExportApplicationViewEBean;

@Entity
@IdClass(PortEndorsementDetailPK.class)
@Table(name="PO_TD_ENDORSEMENT")
public class PortEndorsementDetailEBean implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String endorsement_no; 
	@Id private String endorsement_dtl_serial; 
	
	@Temporal(TemporalType.DATE)
	private Date endorsement_date;
	@Transient private String endorsement_date_s;
	
	private String party_code; 
	@Transient private String party_name;
	
	private String ia_ea_no; 
	private String item_no; 
	private String fob_cif;
	
	private String cargo_cd; 
	@Transient private String cargo_name;
	
	private String trade_type;
	private String quantity_weight;
	
	private String quantity_uom;
	@Transient private String quantity_uom_name;
	
	private String endorse_amount; 
	private String service_tax_en; 
	private String tds_amt_en;
	private String net_endorse_amount;
	private String assessment_amount;
	private String service_tax_ass;
	private String tds_amt_en_ass;
	private String refund_amt;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
		
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	private String modified_by;

	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="endorsement_no",referencedColumnName="endorsement_no",insertable=false, updatable=false)
				  }
				)
	private PortEndorsementHeaderEBean endorsementHeader;
	
	// Ayan Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_code", insertable = false, updatable = false)
	private AgentRegistrationEBean  agent;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean  cargo;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "quantity_uom", insertable = false, updatable = false)
	private UOMEBean  quantityUom;
	
	// Ayan
	public String getEndorsement_no() {
		return endorsement_no;
	}

	public void setEndorsement_no(String endorsement_no) {
		this.endorsement_no = endorsement_no;
	}

	public String getEndorsement_dtl_serial() {
		return endorsement_dtl_serial;
	}

	public void setEndorsement_dtl_serial(String endorsement_dtl_serial) {
		this.endorsement_dtl_serial = endorsement_dtl_serial;
	}

	public Date getEndorsement_date() {
		return endorsement_date;
	}

	public void setEndorsement_date(Date endorsement_date) {
		this.endorsement_date = endorsement_date;
	}

	public String getEndorsement_date_s() {
		return endorsement_date_s;
	}

	public void setEndorsement_date_s(String endorsement_date_s) {
		this.endorsement_date_s = endorsement_date_s;
	}

	public String getParty_code() {
		return party_code;
	}

	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public String getFob_cif() {
		return fob_cif;
	}

	public void setFob_cif(String fob_cif) {
		this.fob_cif = fob_cif;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getTrade_type() {
		return trade_type;
	}

	public void setTrade_type(String trade_type) {
		this.trade_type = trade_type;
	}

	public String getQuantity_weight() {
		return quantity_weight;
	}

	public void setQuantity_weight(String quantity_weight) {
		this.quantity_weight = quantity_weight;
	}

	public String getQuantity_uom() {
		return quantity_uom;
	}

	public void setQuantity_uom(String quantity_uom) {
		this.quantity_uom = quantity_uom;
	}

	public String getEndorse_amount() {
		return endorse_amount;
	}

	public void setEndorse_amount(String endorse_amount) {
		this.endorse_amount = endorse_amount;
	}

	public String getService_tax_en() {
		return service_tax_en;
	}

	public void setService_tax_en(String service_tax_en) {
		this.service_tax_en = service_tax_en;
	}

	public String getTds_amt_en() {
		return tds_amt_en;
	}

	public void setTds_amt_en(String tds_amt_en) {
		this.tds_amt_en = tds_amt_en;
	}

	public String getNet_endorse_amount() {
		return net_endorse_amount;
	}

	public void setNet_endorse_amount(String net_endorse_amount) {
		this.net_endorse_amount = net_endorse_amount;
	}

	public String getAssessment_amount() {
		return assessment_amount;
	}

	public void setAssessment_amount(String assessment_amount) {
		this.assessment_amount = assessment_amount;
	}

	public String getService_tax_ass() {
		return service_tax_ass;
	}

	public void setService_tax_ass(String service_tax_ass) {
		this.service_tax_ass = service_tax_ass;
	}

	public String getTds_amt_en_ass() {
		return tds_amt_en_ass;
	}

	public void setTds_amt_en_ass(String tds_amt_en_ass) {
		this.tds_amt_en_ass = tds_amt_en_ass;
	}

	public String getRefund_amt() {
		return refund_amt;
	}

	public void setRefund_amt(String refund_amt) {
		this.refund_amt = refund_amt;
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

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public PortEndorsementHeaderEBean getEndorsementHeader() {
		return endorsementHeader;
	}

	public void setEndorsementHeader(PortEndorsementHeaderEBean endorsementHeader) {
		this.endorsementHeader = endorsementHeader;
	}

	public String getParty_name() {
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return party_name;
	}

	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}

	public String getQuantity_uom_name() {
		if(this.quantityUom != null)
			return this.quantityUom.getUom_desc();
		return quantity_uom_name;
	}

	public void setQuantity_uom_name(String quantity_uom_name) {
		this.quantity_uom_name = quantity_uom_name;
	}

	public String getCargo_name() {
		if(this.cargo != null)
			return this.cargo.getCargo_cd_desc();
		return cargo_name;
	}

	public void setCargo_name(String cargo_name) {
		this.cargo_name = cargo_name;
	}

	public CargoEBean getCargo() {
		return cargo;
	}

	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}

	public UOMEBean getQuantityUom() {
		return quantityUom;
	}

	public void setQuantityUom(UOMEBean quantityUom) {
		this.quantityUom = quantityUom;
	}

	public AgentRegistrationEBean getAgent() {
		return agent;
	}

	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}
}
