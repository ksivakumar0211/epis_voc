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

import model.portOperation.master.containerLoad.ContainerLoadEBean;
import model.util.IAuditEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(CargoChargeAssesmentContDODPK.class)
@Table(name="PO_TDOFD_REQCOC_CONT_PCS")
public class CargoChargeAssesmentContDODEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String reqcoc_cont_no; 
	@Id private String reqcoc_cargo_number; 
	@Id private String reqcoc_document_number; 
	@Id private String reqcoc_amendment_number; 
	
	private String record_type; 
	private String record_number; 
	private String container_number;
	
	private String container_status; 
	@Transient private String container_status_desc;
	//For Container Status Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "container_status", insertable = false, updatable = false)
	private ContainerLoadEBean containerLoadEBean;
	//For Unit Of Measurement  Container Status Lookup (starts)
	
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
	
	public String getReqcoc_cont_no() {
		return reqcoc_cont_no;
	}
	public void setReqcoc_cont_no(String reqcoc_cont_no) {
		this.reqcoc_cont_no = reqcoc_cont_no;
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
	public String getContainer_number() {
		return container_number;
	}
	public void setContainer_number(String container_number) {
		this.container_number = container_number;
	}
	public String getContainer_status() {
		return container_status;
	}
	public void setContainer_status(String container_status) {
		this.container_status = container_status;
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
	public String getContainer_status_desc() {
		if (this.containerLoadEBean != null)
		{
			return this.containerLoadEBean.getCtr_load_desc();
		}
		return container_status_desc;
	}
	public void setContainer_status_desc(String container_status_desc) {
		this.container_status_desc = container_status_desc;
	}
	public ContainerLoadEBean getContainerLoadEBean() {
		return containerLoadEBean;
	}
	public void setContainerLoadEBean(ContainerLoadEBean containerLoadEBean) {
		this.containerLoadEBean = containerLoadEBean;
	}
	
	
}
