package model.vessel.transaction.vesselEndorsement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.util.IAuditEBean;

@Entity
@IdClass(VesselEndoresmentDetailDetentionDODPK.class)
@Table(name="VS_TDOFDD_ENDR_REC_DETEN_ST")
public class VesselEndorsementDetailDetentionDODStageEBean implements IAuditEBean, Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String bill_endr_no; 
	@Id private String endr_sl_no; 
	@Id private String deten_sl_no;
	@Id private String rec_deten_sl_no;
	private String deten_chrg_cd; 
	private String recur_deten_chrg_cd; 
	private String rec_deten_amt; 
	private String terms_condt_cd; 
	private String rec_deten_remarks; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	private String actual_serv_id;
	
	public String getBill_endr_no() {
		return bill_endr_no;
	}

	public void setBill_endr_no(String bill_endr_no) {
		this.bill_endr_no = bill_endr_no;
	}

	public String getEndr_sl_no() {
		return endr_sl_no;
	}

	public void setEndr_sl_no(String endr_sl_no) {
		this.endr_sl_no = endr_sl_no;
	}

	public String getDeten_sl_no() {
		return deten_sl_no;
	}

	public void setDeten_sl_no(String deten_sl_no) {
		this.deten_sl_no = deten_sl_no;
	}

	public String getRec_deten_sl_no() {
		return rec_deten_sl_no;
	}

	public void setRec_deten_sl_no(String rec_deten_sl_no) {
		this.rec_deten_sl_no = rec_deten_sl_no;
	}

	public String getDeten_chrg_cd() {
		return deten_chrg_cd;
	}

	public void setDeten_chrg_cd(String deten_chrg_cd) {
		this.deten_chrg_cd = deten_chrg_cd;
	}

	public String getRecur_deten_chrg_cd() {
		return recur_deten_chrg_cd;
	}

	public void setRecur_deten_chrg_cd(String recur_deten_chrg_cd) {
		this.recur_deten_chrg_cd = recur_deten_chrg_cd;
	}

	public String getRec_deten_amt() {
		return rec_deten_amt;
	}

	public void setRec_deten_amt(String rec_deten_amt) {
		this.rec_deten_amt = rec_deten_amt;
	}

	public String getTerms_condt_cd() {
		return terms_condt_cd;
	}

	public void setTerms_condt_cd(String terms_condt_cd) {
		this.terms_condt_cd = terms_condt_cd;
	}

	public String getRec_deten_remarks() {
		return rec_deten_remarks;
	}

	public void setRec_deten_remarks(String rec_deten_remarks) {
		this.rec_deten_remarks = rec_deten_remarks;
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

	public String getActual_serv_id() {
		return actual_serv_id;
	}

	public void setActual_serv_id(String actual_serv_id) {
		this.actual_serv_id = actual_serv_id;
	}

	

	
	@ManyToOne
	@JoinColumns({  
		@JoinColumn(name="bill_endr_no", referencedColumnName="bill_endr_no" ,insertable = false, updatable = false ),  
		@JoinColumn(name="endr_sl_no", referencedColumnName="endr_sl_no",insertable = false, updatable = false),  
		@JoinColumn(name="deten_sl_no", referencedColumnName="deten_sl_no",insertable = false, updatable = false) 
			})  
	private VesselEndorsementDetailDetentionStageEBean vesselEndorsementDetailDetentionStageEBean;

	public VesselEndorsementDetailDetentionStageEBean getVesselEndorsementDetailDetentionStageEBean() {
		return vesselEndorsementDetailDetentionStageEBean;
	}

	public void setVesselEndorsementDetailDetentionStageEBean(
			VesselEndorsementDetailDetentionStageEBean vesselEndorsementDetailDetentionStageEBean) {
		this.vesselEndorsementDetailDetentionStageEBean = vesselEndorsementDetailDetentionStageEBean;
	}

	
}
