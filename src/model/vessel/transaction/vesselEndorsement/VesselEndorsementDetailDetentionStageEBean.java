package model.vessel.transaction.vesselEndorsement;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.util.IAuditEBean;

@Entity
@IdClass(VesselEndoresmentDetailDetentionPK.class)
@Table(name="VS_TDOFD_ENDR_DETENTION_ST")
public class VesselEndorsementDetailDetentionStageEBean implements IAuditEBean, Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String bill_endr_no; 
	@Id private String endr_sl_no; 
	@Id private String deten_sl_no; 
	private String rate_cd; 
	private String deten_chrg_cd; 
	private String deten_amt; 
	private String terms_condt_cd; 
	private String deten_remarks; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
    private String actual_serv_id;
    
	@ManyToOne
	@JoinColumns({  
		@JoinColumn(name="bill_endr_no", referencedColumnName="bill_endr_no" ,insertable = false, updatable = false ),  
		@JoinColumn(name="endr_sl_no", referencedColumnName="endr_sl_no",insertable = false, updatable = false)  
			})  
	private VesselEndorsementDetailStageEBean vesselEndorsementDetailStageEBean;
	
	public VesselEndorsementDetailStageEBean getVesselEndorsementDetailStageEBean() {
		return vesselEndorsementDetailStageEBean;
	}
	public void setVesselEndorsementDetailStageEBean(
			VesselEndorsementDetailStageEBean vesselEndorsementDetailStageEBean) {
		this.vesselEndorsementDetailStageEBean = vesselEndorsementDetailStageEBean;
	}
	
	@OneToMany(mappedBy="vesselEndorsementDetailDetentionStageEBean",cascade=CascadeType.ALL)
	private List<VesselEndorsementDetailDetentionDODStageEBean> vesselEndorsementDetailDetentionDODStageEBean;

	public List<VesselEndorsementDetailDetentionDODStageEBean> getVesselEndorsementDetailDetentionDODStageEBean() {
		return vesselEndorsementDetailDetentionDODStageEBean;
	}
	public void setVesselEndorsementDetailDetentionDODStageEBean(
			List<VesselEndorsementDetailDetentionDODStageEBean> vesselEndorsementDetailDetentionDODStageEBean) {
		this.vesselEndorsementDetailDetentionDODStageEBean = vesselEndorsementDetailDetentionDODStageEBean;
	}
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
	public String getRate_cd() {
		return rate_cd;
	}
	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
	}
	public String getDeten_chrg_cd() {
		return deten_chrg_cd;
	}
	public void setDeten_chrg_cd(String deten_chrg_cd) {
		this.deten_chrg_cd = deten_chrg_cd;
	}
	public String getDeten_amt() {
		return deten_amt;
	}
	public void setDeten_amt(String deten_amt) {
		this.deten_amt = deten_amt;
	}
	public String getTerms_condt_cd() {
		return terms_condt_cd;
	}
	public void setTerms_condt_cd(String terms_condt_cd) {
		this.terms_condt_cd = terms_condt_cd;
	}
	public String getDeten_remarks() {
		return deten_remarks;
	}
	public void setDeten_remarks(String deten_remarks) {
		this.deten_remarks = deten_remarks;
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

    
	

}
