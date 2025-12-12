package model.portOperation.transaction.calinf.logTable;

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

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.portOperation.transaction.calinf.CALINFDetailPk;
import model.portOperation.transaction.calinf.CALINFHeaderEBean;
import model.util.IAuditEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(CALINFDetailPk.class)
@Table(name="PO_TD_CALINF_PCS_LT")
public class CALINFDetailLTEBean implements IAuditEBean, Serializable {
private static final long serialVersionUID = 1L;
	
	@Id private String calinf_dtl_srl_no;
	@Id private String calinf_document_number; 
	@Id private String calinf_amendment_number;	 				
	
	private String barge_tug_imo_num; 
	private String record_type; 
	private String cargo_type; 	 			
	@Transient String cargoDesc;
	
	@Transient String pcsCargoType;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_type", insertable = false, updatable = false)
	private POScargoTypeEBean posCargoTypeEBean;
	
	
	private String ie_code; 	 			
	@Transient
	String agentName;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ie_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;

	@Transient private String pcsPartyCd;		
	
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	////////////Many to One Mapping for Detail - Header  //////////////	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="calinf_document_number", referencedColumnName="calinf_document_number", insertable=false, updatable=false),
			@JoinColumn(name="calinf_amendment_number", referencedColumnName="calinf_amendment_number", insertable=false, updatable=false)
				})
    private CALINFHeaderLTEBean calinfHeaderEBean;
	
	public CALINFHeaderLTEBean getCalinfHeaderEBean() {
		return calinfHeaderEBean;
	}
	public void setCalinfHeaderEBean(CALINFHeaderLTEBean calinfHeaderEBean) {
		this.calinfHeaderEBean = calinfHeaderEBean;
	}
	
	
	//////////// One to One Mapping start for LOV  show-edit//////////////	
	
	public String getAgentName() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}	
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
	public String getPcsPartyCd() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getPcs_party_cd();
		}
		return pcsPartyCd;
	}
	public void setPcsPartyCd(String pcsPartyCd) {
		this.pcsPartyCd = pcsPartyCd;
	}
	//------------------------------------------
	public String getCargoDesc() {
		if (this.posCargoTypeEBean != null)
		{
			return this.posCargoTypeEBean.getCargo_type_desc();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	
	public POScargoTypeEBean getPosCargoTypeEBean() {
		return posCargoTypeEBean;
	}
	public void setPosCargoTypeEBean(POScargoTypeEBean posCargoTypeEBean) {
		this.posCargoTypeEBean = posCargoTypeEBean;
	}
	public String getPcsCargoType() {
		if (this.posCargoTypeEBean != null)
		{
			return this.posCargoTypeEBean.getPcs_cargo_type_cd();
		}
		return pcsCargoType;
	}
	public void setPcsCargoType(String pcsCargoType) {
		this.pcsCargoType = pcsCargoType;
	}
	
	////////// One to One Mapping end for LOV   show-edit//////////////	
	
	
	//Getter Setter methods
	public String getCalinf_dtl_srl_no() {
		return calinf_dtl_srl_no;
	}
	public void setCalinf_dtl_srl_no(String calinf_dtl_srl_no) {
		this.calinf_dtl_srl_no = calinf_dtl_srl_no;
	}
	public String getCalinf_document_number() {
		return calinf_document_number;
	}
	public void setCalinf_document_number(String calinf_document_number) {
		this.calinf_document_number = calinf_document_number;
	}
	public String getCalinf_amendment_number() {
		return calinf_amendment_number;
	}
	public void setCalinf_amendment_number(String calinf_amendment_number) {
		this.calinf_amendment_number = calinf_amendment_number;
	}
	public String getBarge_tug_imo_num() {
		return barge_tug_imo_num;
	}
	public void setBarge_tug_imo_num(String barge_tug_imo_num) {
		this.barge_tug_imo_num = barge_tug_imo_num;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getCargo_type() {
		return cargo_type;
	}
	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
	}
	public String getIe_code() {
		return ie_code;
	}
	public void setIe_code(String ie_code) {
		this.ie_code = ie_code;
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
		
	
}
