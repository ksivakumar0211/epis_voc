package model.portOperation.transaction.cargoBlock;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@Table(name="PO_T_CARGO_BLOCK_TR")
public class CargoBlockEBean implements Serializable,IAuditEBean{
	
	private static final long serialVersionUID = 1L;
	@Id
	private String cargo_block_id;
	@Temporal(TemporalType.DATE)
	private Date cargo_block_date;
	@Transient
	private String cargo_block_date_s;
	private String i_e_flag;
	private String ia_ea_no;
	private String cargo_code;
	@Transient
	private String description_of_goods;
	private String logsheet_id;
	private String logsheet_serial;
	private String dc_no;
	private String receive_id;
	@Temporal(TemporalType.DATE)
	private Date blocking_from_dt;
	@Transient
	private String blocking_from_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date blocking_to_dt;
	@Transient
	private String blocking_to_dt_s;
	
	private String blocking_by;
	private String blocking_reason;
	private String blocking_type;
	@Transient
	private String blocking_type_desc;
	private String zone_id;
	private String status_flag;
	private String cargo_block_activity;
	private String cargo_block_closure;
	
	String created_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date created_on;
  	String modified_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date modified_on;
  	
  	
  	
  	
  	
  	
  	
  	public String getCargo_block_id() {
		return cargo_block_id;
	}

	public void setCargo_block_id(String cargo_block_id) {
		this.cargo_block_id = cargo_block_id;
	}


	public String getI_e_flag() {
		return i_e_flag;
	}

	public void setI_e_flag(String i_e_flag) {
		this.i_e_flag = i_e_flag;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getCargo_code() {
		return cargo_code;
	}

	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}

	public String getLogsheet_id() {
		return logsheet_id;
	}

	public void setLogsheet_id(String logsheet_id) {
		this.logsheet_id = logsheet_id;
	}

	public String getLogsheet_serial() {
		return logsheet_serial;
	}

	public void setLogsheet_serial(String logsheet_serial) {
		this.logsheet_serial = logsheet_serial;
	}

	public String getDc_no() {
		return dc_no;
	}

	public void setDc_no(String dc_no) {
		this.dc_no = dc_no;
	}

	public String getReceive_id() {
		return receive_id;
	}

	public void setReceive_id(String receive_id) {
		this.receive_id = receive_id;
	}


	public String getBlocking_by() {
		return blocking_by;
	}

	public void setBlocking_by(String blocking_by) {
		this.blocking_by = blocking_by;
	}

	public String getBlocking_reason() {
		return blocking_reason;
	}

	public void setBlocking_reason(String blocking_reason) {
		this.blocking_reason = blocking_reason;
	}

	public String getBlocking_type() {
		return blocking_type;
	}

	public void setBlocking_type(String blocking_type) {
		this.blocking_type = blocking_type;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

	public String getCargo_block_activity() {
		return cargo_block_activity;
	}

	public void setCargo_block_activity(String cargo_block_activity) {
		this.cargo_block_activity = cargo_block_activity;
	}

	public String getCargo_block_closure() {
		return cargo_block_closure;
	}

	public void setCargo_block_closure(String cargo_block_closure) {
		this.cargo_block_closure = cargo_block_closure;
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

	public Date getCargo_block_date() {
		return cargo_block_date;
	}

	public void setCargo_block_date(Date cargo_block_date) {
		this.cargo_block_date = cargo_block_date;
	}

	public String getCargo_block_date_s() {
		cargo_block_date_s=ModelUtil.dateYYYYToString(this.cargo_block_date);
		return cargo_block_date_s;
	}

	public void setCargo_block_date_s(String cargo_block_date_s) {
		this.cargo_block_date=ModelUtil.stringToDate(cargo_block_date_s);
		this.cargo_block_date_s = cargo_block_date_s;
	}

	public Date getBlocking_from_dt() {
		return blocking_from_dt;
	}

	public void setBlocking_from_dt(Date blocking_from_dt) {
		this.blocking_from_dt = blocking_from_dt;
	}

	public String getBlocking_from_dt_s() {
		blocking_from_dt_s=ModelUtil.dateYYYYToString(this.blocking_from_dt);
		return blocking_from_dt_s;
	}

	public void setBlocking_from_dt_s(String blocking_from_dt_s) {
		this.blocking_from_dt=ModelUtil.stringToDate(blocking_from_dt_s);
		this.blocking_from_dt_s = blocking_from_dt_s;
	}

	public Date getBlocking_to_dt() {
		return blocking_to_dt;
	}

	public void setBlocking_to_dt(Date blocking_to_dt) {
		this.blocking_to_dt = blocking_to_dt;
	}

	public String getBlocking_to_dt_s() {
		blocking_to_dt_s=ModelUtil.dateYYYYToString(this.blocking_to_dt);
		return blocking_to_dt_s;
	}

	public void setBlocking_to_dt_s(String blocking_to_dt_s) {
		this.blocking_to_dt=ModelUtil.stringToDate(blocking_to_dt_s);
		this.blocking_to_dt_s = blocking_to_dt_s;
	}

	public String getBlocking_type_desc() {
		return blocking_type_desc;
	}

	public void setBlocking_type_desc(String blocking_type_desc) {
		this.blocking_type_desc = blocking_type_desc;
	}

	public String getDescription_of_goods() {
		return description_of_goods;
	}

	public void setDescription_of_goods(String description_of_goods) {
		this.description_of_goods = description_of_goods;
	}
	
	
}

