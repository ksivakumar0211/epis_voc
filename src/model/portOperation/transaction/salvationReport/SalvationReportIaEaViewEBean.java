package model.portOperation.transaction.salvationReport;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.master.permitLicenseTollRate.PermitLicenseTollRateEBean;
import model.util.ModelUtil;


@Entity
@IdClass(SalvationReportIaEaViewPK.class)
@Table(name = "PO_TH_IA_EA_VW185")
public class SalvationReportIaEaViewEBean implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/*
	 * vcn, ia_ea_no, item_no, application_type, 
agent_name, party_cd, cargo_cd, description_of_goods, cargo_type_desc, cargo_type_cd
	 */
	
	
	@Id private String vcn, ia_ea_no; 			/* Treating as a Composite PK */
	
	private String item_no;
	
	/*@Temporal(TemporalType.DATE)
	private Date ia_ea_date;
//	FOR NON - DB Field
	@Transient
	String ia_ea_date_s;*/
	
	private String application_type;
	private String agent_name;
	private String party_cd;
	private String cargo_cd;
	private String description_of_goods;
	private String cargo_type_desc;
	private String cargo_type_cd;
	/*private String quantity_weight;
	private String quantity_uom;
	private String uom_desc;*/
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumns({
		@JoinColumn(name="vcn", referencedColumnName="vcn_no", insertable=false, updatable=false),
		@JoinColumn(name="ia_ea_no", referencedColumnName="ia_ea_no", insertable=false, updatable=false)
			})
	@Transient private SalvationReportEBean salvReportEBean;
	
	
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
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
	/*public Date getIa_ea_date() {
		return ia_ea_date;
	}
	public void setIa_ea_date(Date ia_ea_date) {
		this.ia_ea_date = ia_ea_date;
	}
	
	public String getIa_ea_date_s(){
		this.ia_ea_date_s = ModelUtil.dateYYYYToString(this.ia_ea_date);
		return ia_ea_date_s;
	}

	public void setIa_ea_date_s(String ia_ea_date_s) {
		this.ia_ea_date = ModelUtil.stringToDateYYYY(ia_ea_date_s);
		this.ia_ea_date_s = ia_ea_date_s;
	}*/
	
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
	/*public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}*/
	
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
	/*public String getQuantity_weight() {
		return quantity_weight;
	}
	public void setQuantity_weight(String quantity_weight) {
		this.quantity_weight = quantity_weight;
	}
	public String getQuantity_uom() {
		return quantity_uom;
	}
	public void setQuantity_uom(String quantity_uom) {
		this.quantity_uom = quantity_uom;
	}
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}*/
	public SalvationReportEBean getSalvReportEBean() {
		return salvReportEBean;
	}
	public void setSalvReportEBean(SalvationReportEBean salvReportEBean) {
		this.salvReportEBean = salvReportEBean;
	}
	
	
}
