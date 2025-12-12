package model.portOperation.transaction.cargologsheet;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(CargoLogSheetTankerDetailPK.class)
@Table(name="PO_TD_LOGSHEET_TANKER_TR")
public class CargoLogSheetTankerDetailEBean  implements IAuditEBean, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String tanker_op_srlno; 
	@Id private String log_sheet_no; 
	
	private String imp_exp_trans_flg; 
	@Transient private String imp_exp_trans_flg_desc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date from_time; 
	@Transient private String from_time_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date to_time; 
	@Transient private String to_time_s; 
	
	private String cargo_code; 
	@Transient private String cargo_desc; 
	
	private String qty; 
	
	private String uom; 
	@Transient private String uom_name; 
	
	private String pressure_in_psi; 
	private String checked_by; 
	private String approved_by; 
	private String ia_ea_no; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	private String remarks;
	
	private String temparature;
	private String temp_uom;
	@Transient private String temp_uom_name;
	
	private String item_no;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="log_sheet_no",referencedColumnName="log_sheet_no",insertable=false,updatable=false)
				  }
				)
	private CargoLogSheetHdrEBean cargologSheetHeader;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="cargo_code",insertable=false,updatable=false)
	private CargoEBean cargoBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="uom",insertable=false,updatable=false)
	private UOMEBean uomBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="temp_uom",insertable=false,updatable=false)
	private UOMEBean tempUomBean;
	
	public String getTanker_op_srlno() {
		return tanker_op_srlno;
	}

	public void setTanker_op_srlno(String tanker_op_srlno) {
		this.tanker_op_srlno = tanker_op_srlno;
	}

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getImp_exp_trans_flg() {
		return imp_exp_trans_flg;
	}

	public void setImp_exp_trans_flg(String imp_exp_trans_flg) {
		this.imp_exp_trans_flg = imp_exp_trans_flg;
	}

	public Date getFrom_time() {
		return from_time;
	}

	public void setFrom_time(Date from_time) {
		this.from_time = from_time;
	}

	public String getFrom_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.from_time);	
	}

	public void setFrom_time_s(String from_time_s) {
		this.from_time_s = from_time_s;
		this.from_time=ModelUtil.stringToDateTimeYYYY(from_time_s);		
	}

	public Date getTo_time() {
		return to_time;
	}

	public void setTo_time(Date to_time) {
		this.to_time = to_time;
	}

	public String getTo_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.to_time);	
	}

	public void setTo_time_s(String to_time_s) {
		this.to_time_s = to_time_s;
		this.to_time=ModelUtil.stringToDateTimeYYYY(to_time_s);		
	}

	public String getCargo_code() {
		return cargo_code;
	}

	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}

	public String getQty() {
		return qty;
	}

	public void setQty(String qty) {
		this.qty = qty;
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public String getPressure_in_psi() {
		return pressure_in_psi;
	}

	public void setPressure_in_psi(String pressure_in_psi) {
		this.pressure_in_psi = pressure_in_psi;
	}

	public String getChecked_by() {
		return checked_by;
	}

	public void setChecked_by(String checked_by) {
		this.checked_by = checked_by;
	}

	public String getApproved_by() {
		return approved_by;
	}

	public void setApproved_by(String approved_by) {
		this.approved_by = approved_by;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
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

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getUom_name() {
		if(this.uomBean != null)
			return this.uomBean.getUom_desc();
		return uom_name;
	}

	public void setUom_name(String uom_name) {
		this.uom_name = uom_name;
	}

	public CargoLogSheetHdrEBean getCargologSheetHeader() {
		return cargologSheetHeader;
	}

	public void setCargologSheetHeader(CargoLogSheetHdrEBean cargologSheetHeader) {
		this.cargologSheetHeader = cargologSheetHeader;
	}

	public String getImp_exp_trans_flg_desc() {
		if(this.imp_exp_trans_flg.equals("I"))
			return "Import";
		if(this.imp_exp_trans_flg.equals("E"))
			return "Export";
		if(this.imp_exp_trans_flg.equals("T"))
			return "Transhipment";
		return imp_exp_trans_flg_desc;
	}

	public void setImp_exp_trans_flg_desc(String imp_exp_trans_flg_desc) {
		this.imp_exp_trans_flg_desc = imp_exp_trans_flg_desc;
	}

	public String getCargo_desc() {
		if(this.cargoBean != null)
			return this.cargoBean.getCargo_cd_desc();
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	public CargoEBean getCargoBean() {
		return cargoBean;
	}

	public void setCargoBean(CargoEBean cargoBean) {
		this.cargoBean = cargoBean;
	}

	public UOMEBean getUomBean() {
		return uomBean;
	}

	public void setUomBean(UOMEBean uomBean) {
		this.uomBean = uomBean;
	}

	public String getTemparature() {
		return temparature;
	}

	public void setTemparature(String temparature) {
		this.temparature = temparature;
	}

	public String getTemp_uom() {
		return temp_uom;
	}

	public void setTemp_uom(String temp_uom) {
		this.temp_uom = temp_uom;
	}

	public String getTemp_uom_name() {
		if(this.tempUomBean != null)
			return this.tempUomBean.getUom_desc();
		return temp_uom_name;
	}

	public void setTemp_uom_name(String temp_uom_name) {
		this.temp_uom_name = temp_uom_name;
	}

	public UOMEBean getTempUomBean() {
		return tempUomBean;
	}

	public void setTempUomBean(UOMEBean tempUomBean) {
		this.tempUomBean = tempUomBean;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

}
