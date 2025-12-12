package model.portOperation.transaction.cargoAdmission;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;



@Entity
@IdClass(IaEaVw131PK.class)
@Table(name="PO_TH_IA_EA_VW131")
public class IaEaVw131EBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String ia_ea_no; 
	@Id private String item_no; 
	
	private String ia_ea_date;
	private String application_type;
	private String agent_name;
	private String party_cd;
	private String cargo_cd;
	private String description_of_goods;
	private String cargo_type_desc;
	private String cargo_type_cd;
	private String uom_cd;
	private String uom_desc;
	private String package_cd;
	private String package_desc;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumns(
			  {
			 	@JoinColumn(name="ia_ea_no",referencedColumnName="ia_ea_no",insertable=false, updatable=false),
			 	@JoinColumn(name="item_no",referencedColumnName="item_no",insertable=false, updatable=false)
			  }
			)
	@Transient private CargoAdmissionEBean cargoAdmissionEBean;
	
	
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
	public String getDescription_of_goods() {
		return description_of_goods;
	}
	public void setDescription_of_goods(String description_of_goods) {
		this.description_of_goods = description_of_goods;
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
	public String getIa_ea_date() {
		return ia_ea_date;
	}
	public void setIa_ea_date(String ia_ea_date) {
		this.ia_ea_date = ia_ea_date;
	}
	public CargoAdmissionEBean getCargoAdmissionEBean() {
		return cargoAdmissionEBean;
	}
	public void setCargoAdmissionEBean(CargoAdmissionEBean cargoAdmissionEBean) {
		this.cargoAdmissionEBean = cargoAdmissionEBean;
	}
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public String getPackage_cd() {
		return package_cd;
	}
	public void setPackage_cd(String package_cd) {
		this.package_cd = package_cd;
	}
	public String getPackage_desc() {
		return package_desc;
	}
	public void setPackage_desc(String package_desc) {
		this.package_desc = package_desc;
	}
	

}
