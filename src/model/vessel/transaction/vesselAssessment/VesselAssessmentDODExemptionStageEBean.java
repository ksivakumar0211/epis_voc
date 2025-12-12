package model.vessel.transaction.vesselAssessment;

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
@IdClass(VesselAssessmentDetailExemptionPK.class)
@Table(name="VS_TDOFD_ASST_EXEMPTION_ST")
public class VesselAssessmentDODExemptionStageEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String bill_asst_no; 
	@Id private String asst_sl_no; 
	@Id private String exmp_sl_no; 
	
	private String rate_cd; 
	private String exem_rate_cd;
	private String exmp_amt; 
	private String terms_condt_cd;
	private String exmp_remarks; 
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String serv_req_id; 
	private String serv_req_amendment_no;
	
	@ManyToOne
	@JoinColumns({  
		@JoinColumn(name="bill_asst_no", referencedColumnName="bill_asst_no" ,insertable = false, updatable = false ),  
		@JoinColumn(name="asst_sl_no", referencedColumnName="asst_sl_no",insertable = false, updatable = false)
			})  
	private VesselAssessmentDetailStageEBean vesselAssessmentDetailStageEBean;
		
	public VesselAssessmentDetailStageEBean getVesselAssessmentDetailStageEBean() {
		return vesselAssessmentDetailStageEBean;
	}
	public void setVesselAssessmentDetailStageEBean(
			VesselAssessmentDetailStageEBean vesselAssessmentDetailStageEBean) {
		this.vesselAssessmentDetailStageEBean = vesselAssessmentDetailStageEBean;
	}
	
	
	public String getBill_asst_no() {
		return bill_asst_no;
	}
	public void setBill_asst_no(String bill_asst_no) {
		this.bill_asst_no = bill_asst_no;
	}
	public String getAsst_sl_no() {
		return asst_sl_no;
	}
	public void setAsst_sl_no(String asst_sl_no) {
		this.asst_sl_no = asst_sl_no;
	}
	public String getExmp_sl_no() {
		return exmp_sl_no;
	}
	public void setExmp_sl_no(String exmp_sl_no) {
		this.exmp_sl_no = exmp_sl_no;
	}
	public String getRate_cd() {
		return rate_cd;
	}
	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
	}
	public String getExem_rate_cd() {
		return exem_rate_cd;
	}
	public void setExem_rate_cd(String exem_rate_cd) {
		this.exem_rate_cd = exem_rate_cd;
	}
	public String getExmp_amt() {
		return exmp_amt;
	}
	public void setExmp_amt(String exmp_amt) {
		this.exmp_amt = exmp_amt;
	}
	public String getTerms_condt_cd() {
		return terms_condt_cd;
	}
	public void setTerms_condt_cd(String terms_condt_cd) {
		this.terms_condt_cd = terms_condt_cd;
	}
	public String getExmp_remarks() {
		return exmp_remarks;
	}
	public void setExmp_remarks(String exmp_remarks) {
		this.exmp_remarks = exmp_remarks;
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
	
	public String getServ_req_id() {
		return serv_req_id;
	}
	public void setServ_req_id(String serv_req_id) {
		this.serv_req_id = serv_req_id;
	}
	public String getServ_req_amendment_no() {
		return serv_req_amendment_no;
	}
	public void setServ_req_amendment_no(String serv_req_amendment_no) {
		this.serv_req_amendment_no = serv_req_amendment_no;
	}

}
