package model.portOperation.transaction.cargoBlock;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_T_CARGO_BLOCK_VW139")
public class CargoBlock139ViewEBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id
	private String ia_ea_no;
	private String cargo_code;
	private String cargo_cd_desc;
	private String logsheet_id;
	private String logsheet_serial;
	private String dc_no;
	private String receive_id;
	private String blocking_from_dt;
	private String blocking_to_dt;
	private String cargo_block_id;
	private String cargo_block_date;
	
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
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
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
	public String getBlocking_from_dt() {
		return blocking_from_dt;
	}
	public void setBlocking_from_dt(String blocking_from_dt) {
		this.blocking_from_dt = blocking_from_dt;
	}
	public String getBlocking_to_dt() {
		return blocking_to_dt;
	}
	public void setBlocking_to_dt(String blocking_to_dt) {
		this.blocking_to_dt = blocking_to_dt;
	}
	public String getCargo_block_id() {
		return cargo_block_id;
	}
	public void setCargo_block_id(String cargo_block_id) {
		this.cargo_block_id = cargo_block_id;
	}
	public String getCargo_block_date() {
		return cargo_block_date;
	}
	public void setCargo_block_date(String cargo_block_date) {
		this.cargo_block_date = cargo_block_date;
	}
	
	
	
}
