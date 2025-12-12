package model.vessel.transaction.servicePlan;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.transaction.tugIndent.TugIndentEBean;

@Entity
@Table(name="VS_M_TUG")
public class TugEBean implements Serializable,IAuditEBean  {
	
	private static final long serialVersionUID = 1L;
	@Id
	private String tug_cd;
	private String man_code;
	private String tug_type;
	@Transient
	private String tugTypeDesc;
	
	private String tug_nm;
	private String tug_remarks;
	private String del_flag;
	@Transient
	private String delFlagDesc;
	
	private String created_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date created_on;
  	private String modified_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date modified_on;
	
  	@Temporal(TemporalType.DATE)
  	private Date year_of_commission;
  	@Transient private String year_of_commission_s;
  	
  	private String tug_grt; 
  	private String tug_length; 
  	private String tug_breadth; 
  	private String tug_draught; 
  	private String tug_capacity; 
  	private String details_of_main_engine; 
  	private String propulsion_system;
  	
  	// Priyanka Starts //
  	
  	/* Added By Sumoy */
  	
  	private String man_tug_cd;
  	private String ipa_tug_cd;
  	
  	/* Added By Sumoy */
  	
  	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "tug_cd")
	@Transient private TugIndentEBean tugIndent;
  	
  	// Priyanka Ends //
  	
  	/** Get-set for the transient fields of the Drop-down **/ 
  	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("Y"))
				return "No";
			 else 
				 if(this.del_flag.equals("N"))
						return "Yes";
				else
					return "...";
		}
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	public String getTugTypeDesc() {
		if(this.tug_type != null)
		{
			if(this.tug_type.equals("MT"))
				return "MT";
			 else 
				 if(this.tug_type.equals("MB"))
						return "MB";
				 else 
					 if(this.tug_type.equals("ML"))
							return "ML";
					 else 
						 if(this.tug_type.equals("FC"))
								return "FC";
				else
					return "...";
		}
		return tugTypeDesc;
	}

	public void setTugTypeDesc(String tugTypeDesc) {
		this.tugTypeDesc = tugTypeDesc;
	}
	/** End of Get-set **/ 
  	
	
//	// Ayan Start
//	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "tug_cd")
//	@Transient private IwPilotageCertifDetailEBean inward;
//	
//	// Ayan End
	
  	
  	
	/** Get-set for the db fields **/
	public String getTug_cd() {
		return tug_cd;
	}

	public void setTug_cd(String tug_cd) {
		this.tug_cd = tug_cd;
	}

	public String getMan_code() {
		return man_code;
	}

	public void setMan_code(String man_code) {
		this.man_code = man_code;
	}

	public String getTug_type() {
		return tug_type;
	}

	public void setTug_type(String tug_type) {
		this.tug_type = tug_type;
	}

	public String getTug_nm() {
		return tug_nm;
	}

	public void setTug_nm(String tug_nm) {
		this.tug_nm = tug_nm;
	}

	public String getTug_remarks() {
		return tug_remarks;
	}

	public void setTug_remarks(String tug_remarks) {
		this.tug_remarks = tug_remarks;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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

	public Date getYear_of_commission() {
		return year_of_commission;
	}

	public void setYear_of_commission(Date year_of_commission) {
		this.year_of_commission = year_of_commission;
	}

	public String getYear_of_commission_s() {
		year_of_commission_s=ModelUtil.dateYYYYToString(this.year_of_commission);
		return year_of_commission_s;
	}

	public void setYear_of_commission_s(String year_of_commission_s) {
		this.year_of_commission_s = year_of_commission_s;
		this.year_of_commission=ModelUtil.stringToDateYYYY(year_of_commission_s);
	}

	public String getTug_grt() {
		return tug_grt;
	}

	public void setTug_grt(String tug_grt) {
		this.tug_grt = tug_grt;
	}

	public String getTug_length() {
		return tug_length;
	}

	public void setTug_length(String tug_length) {
		this.tug_length = tug_length;
	}

	public String getTug_breadth() {
		return tug_breadth;
	}

	public void setTug_breadth(String tug_breadth) {
		this.tug_breadth = tug_breadth;
	}

	public String getTug_draught() {
		return tug_draught;
	}

	public void setTug_draught(String tug_draught) {
		this.tug_draught = tug_draught;
	}

	public String getTug_capacity() {
		return tug_capacity;
	}

	public void setTug_capacity(String tug_capacity) {
		this.tug_capacity = tug_capacity;
	}

	public String getDetails_of_main_engine() {
		return details_of_main_engine;
	}

	public void setDetails_of_main_engine(String details_of_main_engine) {
		this.details_of_main_engine = details_of_main_engine;
	}

	public String getPropulsion_system() {
		return propulsion_system;
	}

	public void setPropulsion_system(String propulsion_system) {
		this.propulsion_system = propulsion_system;
	}

	public TugIndentEBean getTugIndent() {
		return tugIndent;
	}

	public void setTugIndent(TugIndentEBean tugIndent) {
		this.tugIndent = tugIndent;
	}

	/* Added By Sumoy */
	
	public String getMan_tug_cd() {
		return man_tug_cd;
	}

	public void setMan_tug_cd(String man_tug_cd) {
		this.man_tug_cd = man_tug_cd;
	}

	public String getIpa_tug_cd() {
		return ipa_tug_cd;
	}

	public void setIpa_tug_cd(String ipa_tug_cd) {
		this.ipa_tug_cd = ipa_tug_cd;
	}

	/* Added By Sumoy */
	
	


}
