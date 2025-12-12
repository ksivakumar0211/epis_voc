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
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity
@IdClass(VesselEndoresmentDetailLevyPK.class)
@Table(name="VS_TDOFD_ENDR_LEVY_ST")
public class VesselEndorsementDetaiLevyStageEBean implements IAuditEBean, Serializable {
	
private static final long serialVersionUID = 1L;
	
	@Id private String bill_endr_no,endr_sl_no,levy_sl_no; 
	private String rate_cd; 
	private String levy_cd;
	private String levy_amt; 
	private String terms_condt_cd; 
	private String levy_remarks;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String actual_serv_id; 
	//private String serv_req_amendment_no;
	
	
	@Transient
	private String levy_detail;
	
	
	@ManyToOne
	@JoinColumns({  
		@JoinColumn(name="bill_endr_no", referencedColumnName="bill_endr_no" ,insertable = false, updatable = false ),  
		@JoinColumn(name="endr_sl_no", referencedColumnName="endr_sl_no",insertable = false, updatable = false) 
			})  
	private VesselEndorsementDetailStageEBean vesselEndorsementDetailStageEBean;

	public String getLevy_detail() {
		return levy_detail;
	}
	public void setLevy_detail(String levy_detail) {
		this.levy_detail = levy_detail;
	}
	
	public VesselEndorsementDetailStageEBean getVesselEndorsementDetailStageEBean() {
		return vesselEndorsementDetailStageEBean;
	}
	public void setVesselEndorsementDetailStageEBean(
			VesselEndorsementDetailStageEBean vesselEndorsementDetailStageEBean) {
		this.vesselEndorsementDetailStageEBean = vesselEndorsementDetailStageEBean;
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
	public String getLevy_sl_no() {
		return levy_sl_no;
	}
	public void setLevy_sl_no(String levy_sl_no) {
		this.levy_sl_no = levy_sl_no;
	}
	public String getRate_cd() {
		return rate_cd;
	}
	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
	}
	public String getLevy_cd() {
		return levy_cd;
	}
	public void setLevy_cd(String levy_cd) {
		this.levy_cd = levy_cd;
	}
	public String getLevy_amt() {
		return levy_amt;
	}
	public void setLevy_amt(String levy_amt) {
		this.levy_amt = levy_amt;
	}
	public String getTerms_condt_cd() {
		return terms_condt_cd;
	}
	public void setTerms_condt_cd(String terms_condt_cd) {
		this.terms_condt_cd = terms_condt_cd;
	}
	public String getLevy_remarks() {
		return levy_remarks;
	}
	public void setLevy_remarks(String levy_remarks) {
		this.levy_remarks = levy_remarks;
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
//	public String getServ_req_id() {
//		return serv_req_id;
//	}
//	public void setServ_req_id(String serv_req_id) {
//		this.serv_req_id = serv_req_id;
//	}
//	public String getServ_req_amendment_no() {
//		return serv_req_amendment_no;
//	}
//	public void setServ_req_amendment_no(String serv_req_amendment_no) {
//		this.serv_req_amendment_no = serv_req_amendment_no;
//	}
	public String getActual_serv_id() {
		return actual_serv_id;
	}
	public void setActual_serv_id(String actual_serv_id) {
		this.actual_serv_id = actual_serv_id;
	}

}
