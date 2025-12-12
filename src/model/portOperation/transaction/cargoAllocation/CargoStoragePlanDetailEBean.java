package model.portOperation.transaction.cargoAllocation;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


import model.util.IAuditEBean;

@Entity
@IdClass(CargoStoragePlanDetailPK.class)
@Table(name="PO_TD_STORAGE_PLAN")
public class CargoStoragePlanDetailEBean  implements IAuditEBean, Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id private String plan_id; 
	@Id private String plan_alloc_id; 
	
	private String position_id;
	private String alloc_quantity;
	private String uom;

	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	private String modified_by;

	
	
	public String getPlan_id() {
		return plan_id;
	}

	public void setPlan_id(String plan_id) {
		this.plan_id = plan_id;
	}

	public String getPlan_alloc_id() {
		return plan_alloc_id;
	}

	public void setPlan_alloc_id(String plan_alloc_id) {
		this.plan_alloc_id = plan_alloc_id;
	}

	public String getPosition_id() {
		return position_id;
	}

	public void setPosition_id(String position_id) {
		this.position_id = position_id;
	}

	public String getAlloc_quantity() {
		return alloc_quantity;
	}

	public void setAlloc_quantity(String alloc_quantity) {
		this.alloc_quantity = alloc_quantity;
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	} 
	
	

}
