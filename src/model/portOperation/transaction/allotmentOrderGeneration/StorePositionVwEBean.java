package model.portOperation.transaction.allotmentOrderGeneration;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="STORE_POSITION_VW103")
public class StorePositionVwEBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String position_id;
	private String warehouse_desc;
	private String bay_desc;
	private String active_flag;
	@Transient private String activeFlagDesc;
	
	public String getPosition_id() {
		return position_id;
	}
	public void setPosition_id(String position_id) {
		this.position_id = position_id;
	}
	public String getWarehouse_desc() {
		return warehouse_desc;
	}
	public void setWarehouse_desc(String warehouse_desc) {
		this.warehouse_desc = warehouse_desc;
	}
	public String getBay_desc() {
		return bay_desc;
	}
	public void setBay_desc(String bay_desc) {
		this.bay_desc = bay_desc;
	}
	
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public String getActiveFlagDesc() {
		if (this.active_flag != null) {
			if (this.active_flag.equals("Y"))
				return "Yes";
			else if (this.active_flag.equals("N"))
				return "No";
			else
				return "...";
		}
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(String activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	
	
	//Amritava Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "position_id")
	@Transient private AllotmentOrderGenerationEBean allotmentOrderGenEBean;

	public AllotmentOrderGenerationEBean getAllotmentOrderGenEBean() {
		return allotmentOrderGenEBean;
	}
	public void setAllotmentOrderGenEBean(
			AllotmentOrderGenerationEBean allotmentOrderGenEBean) {
		this.allotmentOrderGenEBean = allotmentOrderGenEBean;
	}
	
	//Amritava End
	
	
}
