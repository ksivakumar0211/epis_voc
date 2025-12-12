package controller.model.vessel.master.port;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="VS_M_PORT") 
public class PortBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String port_cd;
	
	private String country_cd, man_port_cd, port_nm, flag_one, flag_two, flag_three, del_flag, created_by, created_on, modified_by, modified_on, un_lo_code, cmb_srl_no, pcs_port_cd, port_side;

	public String getPort_cd() {
		return port_cd;
	}

	public void setPort_cd(String port_cd) {
		this.port_cd = port_cd;
	}

	public String getCountry_cd() {
		return country_cd;
	}

	public void setCountry_cd(String country_cd) {
		this.country_cd = country_cd;
	}

	public String getMan_port_cd() {
		return man_port_cd;
	}

	public void setMan_port_cd(String man_port_cd) {
		this.man_port_cd = man_port_cd;
	}

	public String getPort_nm() {
		return port_nm;
	}

	public void setPort_nm(String port_nm) {
		this.port_nm = port_nm;
	}

	public String getFlag_one() {
		return flag_one;
	}

	public void setFlag_one(String flag_one) {
		this.flag_one = flag_one;
	}

	public String getFlag_two() {
		return flag_two;
	}

	public void setFlag_two(String flag_two) {
		this.flag_two = flag_two;
	}

	public String getFlag_three() {
		return flag_three;
	}

	public void setFlag_three(String flag_three) {
		this.flag_three = flag_three;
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

	public String getCreated_on() {
		return created_on;
	}

	public void setCreated_on(String created_on) {
		this.created_on = created_on;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public String getModified_on() {
		return modified_on;
	}

	public void setModified_on(String modified_on) {
		this.modified_on = modified_on;
	}

	public String getUn_lo_code() {
		return un_lo_code;
	}

	public void setUn_lo_code(String un_lo_code) {
		this.un_lo_code = un_lo_code;
	}

	public String getCmb_srl_no() {
		return cmb_srl_no;
	}

	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
	}

	public String getPcs_port_cd() {
		return pcs_port_cd;
	}

	public void setPcs_port_cd(String pcs_port_cd) {
		this.pcs_port_cd = pcs_port_cd;
	}

	public String getPort_side() {
		return port_side;
	}

	public void setPort_side(String port_side) {
		this.port_side = port_side;
	}
	
	
}
