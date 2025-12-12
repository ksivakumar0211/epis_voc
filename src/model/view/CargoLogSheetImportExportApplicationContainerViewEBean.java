package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@IdClass(CargoLogSheetImportExportApplicationContainerViewPK.class)
@Table(name="PO_TH_IA_EA_CONT_VW")
public class CargoLogSheetImportExportApplicationContainerViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String ia_ea_no; 
	@Id private String container_srl_no;
	private String application_type;
	private String agent_name;
	private String party_cd;
	private String vcn;
	private String ctr_load_cd;
	private String ctr_load;
	private String container_no;
	private String ctr_iso_cd; 
	private String ctr_iso;
	private String number_of_container;
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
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
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getContainer_srl_no() {
		return container_srl_no;
	}
	public void setContainer_srl_no(String container_srl_no) {
		this.container_srl_no = container_srl_no;
	}
	public String getCtr_load_cd() {
		return ctr_load_cd;
	}
	public void setCtr_load_cd(String ctr_load_cd) {
		this.ctr_load_cd = ctr_load_cd;
	}
	public String getCtr_load() {
		return ctr_load;
	}
	public void setCtr_load(String ctr_load) {
		this.ctr_load = ctr_load;
	}
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	public String getCtr_iso_cd() {
		return ctr_iso_cd;
	}
	public void setCtr_iso_cd(String ctr_iso_cd) {
		this.ctr_iso_cd = ctr_iso_cd;
	}
	public String getCtr_iso() {
		return ctr_iso;
	}
	public void setCtr_iso(String ctr_iso) {
		this.ctr_iso = ctr_iso;
	}
	public String getNumber_of_container() {
		return number_of_container;
	}
	public void setNumber_of_container(String number_of_container) {
		this.number_of_container = number_of_container;
	}
}
