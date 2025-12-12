package model.portOperation.transaction.surveyDamage;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
//@IdClass(LicenseApplicationPK.class)
@Table(name="PO_T_SURVEY_DAMAGE_CRG")
public class SurveyDamageEBean implements IAuditEBean, Serializable 
{
	private static final long serialVersionUID = 1L;		
		
	@Id private String dam_surv_id; 
		
	@Temporal(TemporalType.DATE)
	private Date dam_dt;
	@Transient
	String dam_dt_s;
	
	private String ia_ea_no; 
	private String item_no; 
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
	private String cargo_cd;
	
	private String quantity_damage; 
	private String quantity_uom; 
	private String package_cd;
	private String dam_loc; 
				
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	
	
	/************ One-to-One mapping start **************/
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		//@JoinColumn(name = "ia_ea_no", insertable = false, updatable = false)
		
		///Single pk joining has been changed to Composite pk on 31.08.2012, as instructed by Subhabrata da.
		@JoinColumns({
			@JoinColumn(name="ia_ea_no", referencedColumnName="ia_ea_no", insertable=false, updatable=false),
			@JoinColumn(name="item_no", referencedColumnName="item_no", insertable=false, updatable=false)
				})
		private SurveyDamageViewEBean survDamVwEBean;
		
		public SurveyDamageViewEBean getSurvDamVwEBean() {
			return survDamVwEBean;
		}
		public void setSurvDamVwEBean(SurveyDamageViewEBean survDamVwEBean) {
			this.survDamVwEBean = survDamVwEBean;
		}
		
	/************ One-to-One mapping end **************/
	
		/****************Date Field - String TypeCast**************************/
		
//		public String getExpected_arrival_date_s() {
//			return ModelUtil.dateTimeToString(this.expected_arrival_date);		
//		}
//
//		public void setExpected_arrival_date_s(String expected_arrival_date_s) {
//			this.expected_arrival_date=ModelUtil.stringToDateTime(expected_arrival_date_s);		
//		}
		
		public String getDam_dt_s() {
			dam_dt_s = ModelUtil.dateYYYYToString(this.dam_dt);		
			return dam_dt_s;
		}

		public void setDam_dt_s(String dam_dt_s) {
			this.dam_dt_s = dam_dt_s;
			this.dam_dt = ModelUtil.stringToDateYYYY(dam_dt_s);		
		}
		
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
		
		/*public String getValid_till_s() {
			return ModelUtil.dateYYYYToString(this.valid_till);		
		}

		public void setValid_till_s(String valid_till_s) {
			this.valid_till=ModelUtil.stringToDateYYYY(valid_till_s);		
		}*/
	
	
		
	/* *****************************************
	 * Drop Down List Start
	 * *****************************************/
	/*@Transient
	private String statusDesc;
	
	public String getStatusDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";	
			else 
				if(this.status_flag.equals("S"))
					return "Submit";
				else
					return "...";
		}
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}
	
	@Transient
	private String concessionDesc;
	
	public String getConcessionDesc() {
		if(this.concession_flag != null)
		{
			if(this.concession_flag.equals("S"))
				return "--Select--";
			else
				if(this.concession_flag.equals("Y"))
					return "Yes";	
				else 
					if(this.concession_flag.equals("N"))
						return "No";
					else						
						return "...";
		}
		return concessionDesc;
	}

	public void setConcessionDesc(String concessionDesc) {
		this.concessionDesc = concessionDesc;
	}*/
	
	
	
	/*public String getSurrenderDesc() {
		if(this.trans_surndr_flag != null)
		{
			if(this.trans_surndr_flag.equals("S"))
				return "Surrender";	
			else 
				if(this.trans_surndr_flag.equals("T"))
					return "Termination";
				else
					return "...";
		}
		return surndrTermDesc;
	}

	public void setSurrenderDesc(String surndrTermDesc) {
		this.surndrTermDesc = surndrTermDesc;
	}*/
	
	/*@Transient
	private String terminationDesc;
	
	public String getTerminationDesc() {
		if(this.termination_flag != null)
		{
			if(this.termination_flag.equals("Y"))
				return "Yes";	
			else 
				if(this.termination_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return terminationDesc;
	}

	public void setTerminationDesc(String terminationDesc) {
		this.terminationDesc = terminationDesc;
	}*/
	/* *****************************************
	 * Drop Down List End
	 * *****************************************/
	
	
	
	
	
	
	
	
	
	
	/////////////// Get-set methods start for Transient LOV fields //////////////
		@Transient String cargoDesc;
		
	public String getCargoDesc() {
		if (this.survDamVwEBean != null)
		{
			return this.survDamVwEBean.getCargo_desc();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}	
	/*public String getLicenseCategoryActive() {
		if (this.licenseCatViewEBean != null)
		{
			return this.licenseCatViewEBean.getActive_flag();
		}
		return licenseCategoryActive;
	}
	public void setLicenseCategoryActive(String licenseCategoryActive) {
		this.licenseCategoryActive = licenseCategoryActive;
	}	*/
	//----------------------------------------------
	
	
	/////////////// Get-set methods END for Transient LOV fields //////////////
	
	
	//--------------- Getter-Setter methods -----------------
					
	public String getDam_surv_id() {
		return dam_surv_id;
	}

	public void setDam_surv_id(String dam_surv_id) {
		this.dam_surv_id = dam_surv_id;
	}

	public Date getDam_dt() {
		return dam_dt;
	}

	public void setDam_dt(Date dam_dt) {
		this.dam_dt = dam_dt;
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

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getQuantity_damage() {
		return quantity_damage;
	}

	public void setQuantity_damage(String quantity_damage) {
		this.quantity_damage = quantity_damage;
	}

	public String getQuantity_uom() {
		return quantity_uom;
	}

	public void setQuantity_uom(String quantity_uom) {
		this.quantity_uom = quantity_uom;
	}

	public String getPackage_cd() {
		return package_cd;
	}

	public void setPackage_cd(String package_cd) {
		this.package_cd = package_cd;
	}

	public String getDam_loc() {
		return dam_loc;
	}

	public void setDam_loc(String dam_loc) {
		this.dam_loc = dam_loc;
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