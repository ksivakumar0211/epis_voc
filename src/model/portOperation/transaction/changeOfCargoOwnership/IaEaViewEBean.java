package model.portOperation.transaction.changeOfCargoOwnership;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.gateIn.GateInEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="PO_TH_IA_EA_VW_OCI")
public class IaEaViewEBean implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id private String ia_ea_no; //PK
	
	private String item_no;
	private String purpose;
	private String application_type;
	private String agent_name;
	private String party_cd;
	private String cargo_cd;
	private String cargo_cd_desc;
	private String cargo_type_desc;
	private String cargo_type_cd;
	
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
	public String getApplication_type() {
		return application_type;
	}
	public void setApplication_type(String application_type) {
		this.application_type = application_type;
	}
	public String getAgent_name() {
		return agent_name;
	}
	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	public String getPurpose() {
		return purpose;
	}
	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}
	public String getCargo_type_desc() {
		return cargo_type_desc;
	}
	public void setCargo_type_desc(String cargo_type_desc) {
		this.cargo_type_desc = cargo_type_desc;
	}
	public String getCargo_type_cd() {
		return cargo_type_cd;
	}
	public void setCargo_type_cd(String cargo_type_cd) {
		this.cargo_type_cd = cargo_type_cd;
	}
}
