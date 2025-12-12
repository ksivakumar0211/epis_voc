package model.portOperation.application.cargoChargeAssesment;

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

import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(CargoChargeAssesmentCommDODPK.class)
@Table(name="PO_TDOFD_REQCOC_COMM_PCS")
public class CargoChargeAssesmentCommDODEBean implements IAuditEBean, Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id private String reqcoc_comm_no; 
	@Id private String reqcoc_cargo_number; 
	@Id private String reqcoc_document_number; 
	@Id private String reqcoc_amendment_number; 
	
	private String record_type; 
	private String record_number; 
	
	private String comm_code;
	@Transient  String hs_comm_desc;
	@Transient  String pcsCommCode;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "comm_code", insertable = false, updatable = false)
	private CargoEBean cargoEBean;
	
	private String comm_desc; 
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="reqcoc_cargo_number",referencedColumnName="reqcoc_cargo_number",insertable=false, updatable=false),
				 	@JoinColumn(name="reqcoc_document_number",referencedColumnName="reqcoc_document_number",insertable=false, updatable=false),
				 	@JoinColumn(name="reqcoc_amendment_number",referencedColumnName="reqcoc_amendment_number",insertable=false, updatable=false)
				  }
				)
	private CargoChargeAssesmentDetailEBean cargoChargeAssesmentDetail;
	
	public String getReqcoc_comm_no() {
		return reqcoc_comm_no;
	}
	public void setReqcoc_comm_no(String reqcoc_comm_no) {
		this.reqcoc_comm_no = reqcoc_comm_no;
	}
	public String getReqcoc_cargo_number() {
		return reqcoc_cargo_number;
	}
	public void setReqcoc_cargo_number(String reqcoc_cargo_number) {
		this.reqcoc_cargo_number = reqcoc_cargo_number;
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
	public String getRecord_number() {
		return record_number;
	}
	public void setRecord_number(String record_number) {
		this.record_number = record_number;
	}
	public String getComm_code() {
		return comm_code;
	}
	public void setComm_code(String comm_code) {
		this.comm_code = comm_code;
	}
	public String getComm_desc() {
		return comm_desc;
	}
	public void setComm_desc(String comm_desc) {
		this.comm_desc = comm_desc;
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
	public CargoChargeAssesmentDetailEBean getCargoChargeAssesmentDetail() {
		return cargoChargeAssesmentDetail;
	}
	public void setCargoChargeAssesmentDetail(
			CargoChargeAssesmentDetailEBean cargoChargeAssesmentDetail) {
		this.cargoChargeAssesmentDetail = cargoChargeAssesmentDetail;
	}
	public String getHs_comm_desc() {
		if (this.cargoEBean != null)
		{
			return this.cargoEBean.getCargo_cd_desc();
		}
		return hs_comm_desc;
	}
	public void setHs_comm_desc(String hs_comm_desc) {
		this.hs_comm_desc = hs_comm_desc;
	}
	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}
	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}
	public String getPcsCommCode() {
		if (this.cargoEBean != null)
		{
			return this.cargoEBean.getPcs_cargo_cd();
		}
		return pcsCommCode;
	}
	public void setPcsCommCode(String pcsCommCode) {
		this.pcsCommCode = pcsCommCode;
	}
	
}
