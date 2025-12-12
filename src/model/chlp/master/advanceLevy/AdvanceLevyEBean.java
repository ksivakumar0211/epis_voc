package model.chlp.master.advanceLevy;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.chlp.master.cargooperation.CHLPCargoOperationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="CHLP_M_ADV_LEVY_CHG")
public class AdvanceLevyEBean implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String rate_cd; 
	
	private String activity_zone_flag; 
	@Transient private String activity_zone_flag_desc;
	
	private String op_flag; 
	@Transient private String op_flag_desc;
	
	private String cargo_cd; 
	@Transient private String cargo_name;
	
	private String activity_zone_desc; 
	
	private String cargo_unit; 
	@Transient private String cargo_unit_special; 
	
	private String uom_cd; 
	@Transient private String uom_cd_special; 
	@Transient private String uom_name;
	@Transient private String uom_name_special;
	
	private String rate_amt_shr; 
	
	@Temporal(TemporalType.DATE)
	private Date eff_from_dt; 
	@Transient private String eff_from_dt_s;
	@Transient private String eff_from_dt_special_s;
	
	@Temporal(TemporalType.DATE)
	private Date eff_to_dt; 
	@Transient private String eff_to_dt_s;
	@Transient private String eff_to_dt_special_s;
	
	private String del_flag;
	@Transient private String del_flag_desc;
	
	private String created_by;
	
	@Temporal(TemporalType.DATE)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.DATE)
	private Date modified_on;
	
	private String rate_amt_stv;
	@Transient private String rate_amt_stv_special;
	
	private String pension_amt_shr;
	
	private String pension_amt_stv;
	@Transient private String pension_amt_stv_special;
	
	private String time_rate_stv;
	
	private String time_rate_shr;
	@Transient private String time_rate_shr_special;
	
	private String neture_of_cargo;
	@Transient private String neture_of_cargo_desc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_cd", insertable = false, updatable = false)
	private UOMEBean uom;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean cargo;

	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)	
	@JoinColumn(name = "neture_of_cargo", insertable = false, updatable = false)
	private CHLPCargoOperationEBean operationEBean;
	
	@Transient private String levy_rate_total;
	@Transient private String pension_rate_total;
	@Transient private String time_rate_total;
	
	
	public String getRate_cd() {
		return rate_cd;
	}

	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
	}

	public String getActivity_zone_flag() {
		return activity_zone_flag;
	}

	public void setActivity_zone_flag(String activity_zone_flag) {
		this.activity_zone_flag = activity_zone_flag;
	}

	public String getOp_flag() {
		return op_flag;
	}

	public void setOp_flag(String op_flag) {
		this.op_flag = op_flag;
	}

	public String getOp_flag_desc() {
		if(this.op_flag.equals("N"))
			return "Normal Operation";
		if(this.op_flag.equals("Y"))
			return "Special Operation";
		return op_flag_desc;
	}

	public void setOp_flag_desc(String op_flag_desc) {
		this.op_flag_desc = op_flag_desc;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getCargo_name() {
		if(this.cargo != null)
			return this.cargo.getCargo_cd_desc();
		return cargo_name;
	}

	public void setCargo_name(String cargo_name) {
		this.cargo_name = cargo_name;
	}

	public String getActivity_zone_desc() {
		return activity_zone_desc;
	}

	public void setActivity_zone_desc(String activity_zone_desc) {
		this.activity_zone_desc = activity_zone_desc;
	}

	public String getCargo_unit() {
		return cargo_unit;
	}

	public void setCargo_unit(String cargo_unit) {
		this.cargo_unit = cargo_unit;
	}

	public String getUom_cd() {
		return uom_cd;
	}

	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}

	public String getUom_name() {
		if(this.uom != null)
			return this.uom.getUom_desc();
		return uom_name;
	}

	public void setUom_name(String uom_name) {
		this.uom_name = uom_name;
	}

	public String getRate_amt_shr() {
		return rate_amt_shr;
	}

	public void setRate_amt_shr(String rate_amt_shr) {
		this.rate_amt_shr = rate_amt_shr;
	}

	public Date getEff_from_dt() {
		return eff_from_dt;
	}

	public void setEff_from_dt(Date eff_from_dt) {
		this.eff_from_dt = eff_from_dt;
	}

	public String getEff_from_dt_s() {
		eff_from_dt_s=ModelUtil.dateYYYYToString(this.eff_from_dt);
		return eff_from_dt_s;
	}

	public void setEff_from_dt_s(String eff_from_dt_s) {
		this.eff_from_dt_s = eff_from_dt_s;
		this.eff_from_dt=ModelUtil.stringToDateYYYY(eff_from_dt_s);
	}

	public Date getEff_to_dt() {
		return eff_to_dt;
	}

	public void setEff_to_dt(Date eff_to_dt) {
		this.eff_to_dt = eff_to_dt;
	}

	public String getEff_to_dt_s() {
		eff_to_dt_s=ModelUtil.dateYYYYToString(this.eff_to_dt);
		return eff_to_dt_s;
	}

	public void setEff_to_dt_s(String eff_to_dt_s) {
		this.eff_to_dt_s = eff_to_dt_s;
		this.eff_to_dt=ModelUtil.stringToDateYYYY(eff_to_dt_s);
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

	public String getRate_amt_stv() {
		return rate_amt_stv;
	}

	public void setRate_amt_stv(String rate_amt_stv) {
		this.rate_amt_stv = rate_amt_stv;
	}

	public String getPension_amt_shr() {
		return pension_amt_shr;
	}

	public void setPension_amt_shr(String pension_amt_shr) {
		this.pension_amt_shr = pension_amt_shr;
	}

	public String getPension_amt_stv() {
		return pension_amt_stv;
	}

	public void setPension_amt_stv(String pension_amt_stv) {
		this.pension_amt_stv = pension_amt_stv;
	}

	public String getTime_rate_stv() {
		return time_rate_stv;
	}

	public void setTime_rate_stv(String time_rate_stv) {
		this.time_rate_stv = time_rate_stv;
	}

	public String getTime_rate_shr() {
		return time_rate_shr;
	}

	public void setTime_rate_shr(String time_rate_shr) {
		this.time_rate_shr = time_rate_shr;
	}

	public String getNeture_of_cargo() {
		return neture_of_cargo;
	}

	public void setNeture_of_cargo(String neture_of_cargo) {
		this.neture_of_cargo = neture_of_cargo;
	}

	public UOMEBean getUom() {
		return uom;
	}

	public void setUom(UOMEBean uom) {
		this.uom = uom;
	}

	public CargoEBean getCargo() {
		return cargo;
	}

	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}

	public String getActivity_zone_flag_desc() {
	 if(this.activity_zone_flag != null){
		if(this.activity_zone_flag.equals("A"))
			return "Activity";
		if(this.activity_zone_flag.equals("Z"))
			return "Zone";
		if(this.activity_zone_flag.equals(""))
			return "NA";
		}
		return activity_zone_flag_desc;
	}

	public void setActivity_zone_flag_desc(String activity_zone_flag_desc) {
		this.activity_zone_flag_desc = activity_zone_flag_desc;
	}

	public String getDel_flag_desc() {
		if(this.del_flag != null){
			if(this.del_flag.equals("N"))
				return "Yes";
			if(this.del_flag.equals("Y"))
				return "No";
		}
		return del_flag_desc;
	}
	

	public void setDel_flag_desc(String del_flag_desc) {
		this.del_flag_desc = del_flag_desc;
	}

	public String getEff_from_dt_special_s() {
		
		return eff_from_dt_special_s;
	}

	public void setEff_from_dt_special_s(String eff_from_dt_special_s) {
		this.eff_from_dt_special_s = eff_from_dt_special_s;
		
	}

	public String getEff_to_dt_special_s() {
		
		return eff_to_dt_special_s;
	}

	public void setEff_to_dt_special_s(String eff_to_dt_special_s) {
		this.eff_to_dt_special_s = eff_to_dt_special_s;
		
	}

	public String getRate_amt_stv_special() {
		return rate_amt_stv_special;
	}

	public void setRate_amt_stv_special(String rate_amt_stv_special) {
		this.rate_amt_stv_special = rate_amt_stv_special;
	}

	public String getPension_amt_stv_special() {
		return pension_amt_stv_special;
	}

	public void setPension_amt_stv_special(String pension_amt_stv_special) {
		this.pension_amt_stv_special = pension_amt_stv_special;
	}

	public String getUom_name_special() {
		return uom_name_special;
	}

	public void setUom_name_special(String uom_name_special) {
		this.uom_name_special = uom_name_special;
	}

	public String getUom_cd_special() {
		return uom_cd_special;
	}

	public void setUom_cd_special(String uom_cd_special) {
		this.uom_cd_special = uom_cd_special;
	}

	public String getCargo_unit_special() {
		return cargo_unit_special;
	}

	public void setCargo_unit_special(String cargo_unit_special) {
		this.cargo_unit_special = cargo_unit_special;
	}

	public String getTime_rate_shr_special() {
		return time_rate_shr_special;
	}

	public void setTime_rate_shr_special(String time_rate_shr_special) {
		this.time_rate_shr_special = time_rate_shr_special;
	}

	public CHLPCargoOperationEBean getOperationEBean() {
		return operationEBean;
	}

	public void setOperationEBean(CHLPCargoOperationEBean operationEBean) {
		this.operationEBean = operationEBean;
	}

	public String getNeture_of_cargo_desc() {
		if(this.operationEBean != null)
			return this.operationEBean.getOperation_desc();
		return neture_of_cargo_desc;
	}

	public void setNeture_of_cargo_desc(String neture_of_cargo_desc) {
		this.neture_of_cargo_desc = neture_of_cargo_desc;
	}

	public String getLevy_rate_total() {
			return ModelUtil.getFormattedMoney(Double.parseDouble(rate_amt_stv!=null?rate_amt_stv:"0") 
					                        + Double.parseDouble(rate_amt_shr!=null?rate_amt_shr:"0"));	
	}

	public void setLevy_rate_total(String levy_rate_total) {
		this.levy_rate_total = levy_rate_total;
	}

	public String getPension_rate_total() {
		return ModelUtil.getFormattedMoney(Double.parseDouble(pension_amt_stv!=null?pension_amt_stv:"0") 
				                          + Double.parseDouble(pension_amt_shr!=null?pension_amt_shr:"0"));
	}

	public void setPension_rate_total(String pension_rate_total) {
		this.pension_rate_total = pension_rate_total;
	}

	public String getTime_rate_total() {
		return ModelUtil.getFormattedMoney(Double.parseDouble(time_rate_stv!=null?time_rate_stv:"0") 
				                            + Double.parseDouble(time_rate_shr!=null?time_rate_shr:"0"));
	}

	public void setTime_rate_total(String time_rate_total) {
		this.time_rate_total = time_rate_total;
	}
	
}
