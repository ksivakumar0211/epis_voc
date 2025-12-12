package model.portOperation.transaction.surveyDamage;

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

import model.portOperation.master.permitLicenseTollRate.TabdetRateViewPK;
import model.util.ModelUtil;


@Entity
@IdClass(SurveyDamageViewPK.class)
@Table(name="PO_TH_IA_EA_VW_DAM")
public class SurveyDamageViewEBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String ia_ea_no; 
	@Id private String item_no; 
	private String vcn; 
				
	@Temporal(TemporalType.TIMESTAMP)
	private Date ia_ea_date;
//	@Transient
//	String ia_ea_date_s;
		
	private String igm_no;
		
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date;
	@Transient
	String igm_date_s;

	private String line_no; 
	private String sub_line_no; 
	private String sb_no;
		
	@Temporal(TemporalType.TIMESTAMP)
	private Date sb_date;
	@Transient
	String sb_date_s;
	
	private String hazardious_cargo; 
	private String trade_type; 		
	private String cargo_category; 
	private String no_of_packages;
	private String package_cd;
	//----
	private String application_type;	
	private String agent_name;	
	private String party_cd; 
	private String cargo_cd;
	private String cargo_desc; 	
	private String cargo_type_desc;				
	private String cargo_type_cd;	
	private String quantity_weight; 
	private String quantity_uom; 	
	private String uom_desc;
	
	/// One-to-one mapping start. 
	@OneToOne(cascade = CascadeType.ALL)
	
	//@JoinColumn(name="ia_ea_no")	
	///Single pk joining has been changed to Composite pk on 31.08.2012, as instructed by Subhabrata da.
	@JoinColumns({
		@JoinColumn(name="ia_ea_no", referencedColumnName="ia_ea_no", insertable=false, updatable=false),
		@JoinColumn(name="item_no", referencedColumnName="item_no", insertable=false, updatable=false)
			})
	@Transient	private SurveyDamageEBean survDamEBean;
	
	/// End of One-to-one mapping.
	
	
	/// Date-string type cast.
	public String getIgm_date_s() {			
		igm_date_s = ModelUtil.dateTimeToString(this.igm_date);				
		return igm_date_s;
	}

	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date = ModelUtil.stringToDateTime(igm_date_s);		
	}
	
	public String getSb_date_s() {
		sb_date_s = ModelUtil.dateTimeToString(this.sb_date);		
		return sb_date_s;
	}

	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date = ModelUtil.stringToDateTime(sb_date_s);		
	}
	/// End of Date-string type cast.
	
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
	public Date getIa_ea_date() {
		return ia_ea_date;
	}
	public void setIa_ea_date(Date ia_ea_date) {
		this.ia_ea_date = ia_ea_date;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public Date getIgm_date() {
		return igm_date;
	}
	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}
	public String getLine_no() {
		return line_no;
	}
	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}
	public String getSub_line_no() {
		return sub_line_no;
	}
	public void setSub_line_no(String sub_line_no) {
		this.sub_line_no = sub_line_no;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	public String getHazardious_cargo() {
		return hazardious_cargo;
	}
	public void setHazardious_cargo(String hazardious_cargo) {
		this.hazardious_cargo = hazardious_cargo;
	}
	public String getTrade_type() {
		return trade_type;
	}
	public void setTrade_type(String trade_type) {
		this.trade_type = trade_type;
	}
	public String getCargo_category() {
		return cargo_category;
	}
	public void setCargo_category(String cargo_category) {
		this.cargo_category = cargo_category;
	}
	public String getNo_of_packages() {
		return no_of_packages;
	}
	public void setNo_of_packages(String no_of_packages) {
		this.no_of_packages = no_of_packages;
	}
	public String getPackage_cd() {
		return package_cd;
	}
	public void setPackage_cd(String package_cd) {
		this.package_cd = package_cd;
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
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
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
	public String getQuantity_weight() {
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
	}
	public SurveyDamageEBean getSurvDamEBean() {
		return survDamEBean;
	}
	public void setSurvDamEBean(SurveyDamageEBean survDamEBean) {
		this.survDamEBean = survDamEBean;
	} 
	
	
	
}
