package model.cargoOperation.transaction.igmEgmClosure;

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

import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;


@Entity
@Table(name="PO_T_IGM_EGM_CLOSURE_CR") 
public class IgmEgmClosureEBean  implements IAuditEBean,Serializable {
	

	private static final long serialVersionUID = 1L;
	
	@Id	private String igm_egm_closure_id; 						// PK		 
	
	private String ia_ea_no;
	private String cha_name;	
	private String vessel_no;
	@Transient private String vesselNameDesc;
	
	private String cargo_cd;	
	@Transient private String cargoNameDesc;
	
	private String igm_sb_cust_dclr_no;
	private String ia_ea_flag;
	@Transient private String iaEaFlagDesc;	
	
	@Temporal(TemporalType.DATE)
	private Date igm_sb_cust_dclr_date;	
	@Transient String igm_sb_cust_dclr_date_s; 
	
	private String igm_sb_cust_dclr_line_no;
	private String igm_sb_cust_dclr_sub_line_no;	
	private String igm_sb_cust_dclr_quantity;
	private String actual_quantity;
	private String original_fob_cif;
	private String actual_fob_cif;
	
	private String zone_id;
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumns({
//		@JoinColumn(name="ia_ea_no", referencedColumnName="ia_ea_no", insertable=false, updatable=false),
//		@JoinColumn(name="cargo_cd", referencedColumnName="cargo_cd", insertable=false, updatable=false)
//			})
//	
//	private IgmEgmViewEBean igmEgmVwEBean;
	
	/************	get-set of LOV transient fields.	****************/
	
	public String getVesselNameDesc() {
//		if (this.igmEgmVwEBean != null)
//		{
//			return this.igmEgmVwEBean.getVessel_name();
//		}
		return vesselNameDesc;
	}
	public void setVesselNameDesc(String vesselNameDesc) {
		this.vesselNameDesc = vesselNameDesc;
	}
	//-------------------------------
	public String getCargoNameDesc() {
//		if (this.igmEgmVwEBean != null)
//		{
//			return this.igmEgmVwEBean.getCargo_cd_desc();
//		}
		return cargoNameDesc;
	}
	public void setCargoNameDesc(String cargoNameDesc) {
		this.cargoNameDesc = cargoNameDesc;
	}
	//-------------------------------
		public String getIaEaFlagDesc() {
//			if (this.igmEgmVwEBean != null)
//			{
//				return this.igmEgmVwEBean.getApplication_type();
//			}
			return iaEaFlagDesc;
		}
		public void setIaEaFlagDesc(String iaEaFlagDesc) {
			this.iaEaFlagDesc = iaEaFlagDesc;
		}
	
	
	/****************	END	***********************/
	
	/**	Date-string type cast **/
	public String getIgm_sb_cust_dclr_date_s() {
		igm_sb_cust_dclr_date_s = ModelUtil.dateYYYYToString(this.igm_sb_cust_dclr_date);
		return igm_sb_cust_dclr_date_s;
	}
	public void setIgm_sb_cust_dclr_date_s(String igm_sb_cust_dclr_date_s) {
		this.igm_sb_cust_dclr_date_s = igm_sb_cust_dclr_date_s;
		this.igm_sb_cust_dclr_date = ModelUtil.stringToDateYYYY(igm_sb_cust_dclr_date_s);
	}
	/**	Date-string type cast end **/
	
	
	/* *****************************************
	 * Drop Down List Start
	 * *****************************************/
	
//	public String getIaEaFlagDesc() {
//		if(this.ia_ea_flag != null)
//		{
//			if(this.ia_ea_flag.equals("D"))
//				return "Draft";	
//			else 
//				if(this.ia_ea_flag.equals("S"))
//					return "Submit";
//				else
//					return "...";
//		}
//		return iaEaFlagDesc;
//	}
//
//	public void setIaEaFlagDesc(String iaEaFlagDesc) {
//		this.iaEaFlagDesc = iaEaFlagDesc;
//	}
	/* *****************************************
	 * Drop Down List End
	 * *****************************************/
	
	// Get-set methods.
	public String getIgm_egm_closure_id() {
		return igm_egm_closure_id;
	}
	public void setIgm_egm_closure_id(String igm_egm_closure_id) {
		this.igm_egm_closure_id = igm_egm_closure_id;
	}
	public String getCha_name() {
		return cha_name;
	}
	public void setCha_name(String cha_name) {
		this.cha_name = cha_name;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getIgm_sb_cust_dclr_no() {
		return igm_sb_cust_dclr_no;
	}
	public void setIgm_sb_cust_dclr_no(String igm_sb_cust_dclr_no) {
		this.igm_sb_cust_dclr_no = igm_sb_cust_dclr_no;
	}
	public Date getIgm_sb_cust_dclr_date() {
		return igm_sb_cust_dclr_date;
	}
	public void setIgm_sb_cust_dclr_date(Date igm_sb_cust_dclr_date) {
		this.igm_sb_cust_dclr_date = igm_sb_cust_dclr_date;
	}
	public String getIgm_sb_cust_dclr_line_no() {
		return igm_sb_cust_dclr_line_no;
	}
	public void setIgm_sb_cust_dclr_line_no(String igm_sb_cust_dclr_line_no) {
		this.igm_sb_cust_dclr_line_no = igm_sb_cust_dclr_line_no;
	}
	public String getIgm_sb_cust_dclr_sub_line_no() {
		return igm_sb_cust_dclr_sub_line_no;
	}
	public void setIgm_sb_cust_dclr_sub_line_no(String igm_sb_cust_dclr_sub_line_no) {
		this.igm_sb_cust_dclr_sub_line_no = igm_sb_cust_dclr_sub_line_no;
	}
	public String getIgm_sb_cust_dclr_quantity() {
		return igm_sb_cust_dclr_quantity;
	}
	public void setIgm_sb_cust_dclr_quantity(String igm_sb_cust_dclr_quantity) {
		this.igm_sb_cust_dclr_quantity = igm_sb_cust_dclr_quantity;
	}
	public String getActual_quantity() {
		return actual_quantity;
	}
	public void setActual_quantity(String actual_quantity) {
		this.actual_quantity = actual_quantity;
	}
	public String getOriginal_fob_cif() {
		return original_fob_cif;
	}
	public void setOriginal_fob_cif(String original_fob_cif) {
		this.original_fob_cif = original_fob_cif;
	}
	public String getActual_fob_cif() {
		return actual_fob_cif;
	}
	public void setActual_fob_cif(String actual_fob_cif) {
		this.actual_fob_cif = actual_fob_cif;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getIa_ea_flag() {
		return ia_ea_flag;
	}
	public void setIa_ea_flag(String ia_ea_flag) {
		this.ia_ea_flag = ia_ea_flag;
	}
	
	
}
