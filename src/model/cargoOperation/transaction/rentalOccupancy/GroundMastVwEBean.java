package model.cargoOperation.transaction.rentalOccupancy;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.disowingCargoDetails.DisowingCargoDetailsEBean;

@Entity
@Table(name="PO_M_GROUND_MAST_VW")
public class GroundMastVwEBean implements Serializable{
	private static final long serialVersionUID = 1L;

	@Id private String warehouse_id;
	
	private String warehouse_desc,ground_category, warehouse_type, warehouse_type_desc, unit_length, unit_width;

	
	public String getWarehouse_id() {
		return warehouse_id;
	}

	public void setWarehouse_id(String warehouse_id) {
		this.warehouse_id = warehouse_id;
	}

	public String getWarehouse_desc() {
		return warehouse_desc;
	}

	public void setWarehouse_desc(String warehouse_desc) {
		this.warehouse_desc = warehouse_desc;
	}

	public String getGround_category() {
		return ground_category;
	}

	public void setGround_category(String ground_category) {
		this.ground_category = ground_category;
	}

	public String getWarehouse_type() {
		return warehouse_type;
	}

	public void setWarehouse_type(String warehouse_type) {
		this.warehouse_type = warehouse_type;
	}

	public String getWarehouse_type_desc() {
		return warehouse_type_desc;
	}

	public void setWarehouse_type_desc(String warehouse_type_desc) {
		this.warehouse_type_desc = warehouse_type_desc;
	}

	public String getUnit_length() {
		return unit_length;
	}

	public void setUnit_length(String unit_length) {
		this.unit_length = unit_length;
	}

	public String getUnit_width() {
		return unit_width;
	}

	public void setUnit_width(String unit_width) {
		this.unit_width = unit_width;
	}
	
}
