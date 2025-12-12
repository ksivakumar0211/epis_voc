package model.portOperation.master.pcsCargoTransportType;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
@Entity
@Table(name="PO_M_CARGOTRANSTYPE_PCS")
public class PCSCargoTransportTypeEBean implements IAuditEBean, Serializable {

	@Id private String cargo_trans_type_id; // PK
	
	private String man_code;
	private String cargo_trans_type_desc;
	private String cmb_srl_no;
	
	private String del_flag;
	@Transient
	private String delFlagDesc;
	
	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	public String getCargo_trans_type_id() {
		return cargo_trans_type_id;
	}
	public void setCargo_trans_type_id(String cargo_trans_type_id) {
		this.cargo_trans_type_id = cargo_trans_type_id;
	}
	public String getMan_code() {
		return man_code;
	}
	public void setMan_code(String man_code) {
		this.man_code = man_code;
	}
	public String getCargo_trans_type_desc() {
		return cargo_trans_type_desc;
	}
	public void setCargo_trans_type_desc(String cargo_trans_type_desc) {
		this.cargo_trans_type_desc = cargo_trans_type_desc;
	}
	public String getCmb_srl_no() {
		return cmb_srl_no;
	}
	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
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
	

}
