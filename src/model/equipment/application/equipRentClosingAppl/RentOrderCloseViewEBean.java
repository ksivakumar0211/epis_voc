package model.equipment.application.equipRentClosingAppl;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@IdClass(RentOrderCloseViewPK.class)
@Table(name="EQ_RENT_ORDER_CLOSE_VW")
public class RentOrderCloseViewEBean implements Serializable{
	
private static final long serialVersionUID = 1L;
	
	@Id	private String equip_rent_order_no;
	@Id	private String rent_order_srl_no;
	
	private String stevedor_agent,agent_nm,created_by,rent_closing_flag,equip_rent_appl_id;

	public String getEquip_rent_order_no() {
		return equip_rent_order_no;
	}

	public void setEquip_rent_order_no(String equip_rent_order_no) {
		this.equip_rent_order_no = equip_rent_order_no;
	}

	public String getRent_order_srl_no() {
		return rent_order_srl_no;
	}

	public void setRent_order_srl_no(String rent_order_srl_no) {
		this.rent_order_srl_no = rent_order_srl_no;
	}

	public String getStevedor_agent() {
		return stevedor_agent;
	}

	public void setStevedor_agent(String stevedor_agent) {
		this.stevedor_agent = stevedor_agent;
	}

	public String getAgent_nm() {
		return agent_nm;
	}

	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public String getRent_closing_flag() {
		return rent_closing_flag;
	}

	public void setRent_closing_flag(String rent_closing_flag) {
		this.rent_closing_flag = rent_closing_flag;
	}

	public String getEquip_rent_appl_id() {
		return equip_rent_appl_id;
	}

	public void setEquip_rent_appl_id(String equip_rent_appl_id) {
		this.equip_rent_appl_id = equip_rent_appl_id;
	}
	
	

}
