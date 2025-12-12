package model.portOperation.transaction.unclaimedCargo;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@IdClass(UnclaimedLogVW165PK.class)
@Table(name="PO_T_UNCLAIMED_LOG_VW165")
public class UnclaimedLogVW165EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String log_sheet_no;
	@Id private String cargo_log_srlno;

	private String logsheet_date;
	private String vcn;
	private String shift; 
	private String location_name; 
	private String purpose;
	private String cargo_desc;
	private String hazardous_flg;
	private String cargo_of_oth_port;
	
	
	public String getLog_sheet_no() {
		return log_sheet_no;
	}
	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}
	public String getCargo_log_srlno() {
		return cargo_log_srlno;
	}
	public void setCargo_log_srlno(String cargo_log_srlno) {
		this.cargo_log_srlno = cargo_log_srlno;
	}
	public String getLogsheet_date() {
		return logsheet_date;
	}
	public void setLogsheet_date(String logsheet_date) {
		this.logsheet_date = logsheet_date;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getLocation_name() {
		return location_name;
	}
	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}
	public String getPurpose() {
		return purpose;
	}
	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getHazardous_flg() {
		return hazardous_flg;
	}
	public void setHazardous_flg(String hazardous_flg) {
		this.hazardous_flg = hazardous_flg;
	}
	public String getCargo_of_oth_port() {
		return cargo_of_oth_port;
	}
	public void setCargo_of_oth_port(String cargo_of_oth_port) {
		this.cargo_of_oth_port = cargo_of_oth_port;
	}
	
}
