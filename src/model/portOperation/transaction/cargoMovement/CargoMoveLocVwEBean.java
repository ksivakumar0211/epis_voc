package model.portOperation.transaction.cargoMovement;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.cargoOperation.transaction.transitIn.TransitMovementEBean;

@Entity
@Table(name = "PO_CARGO_MOVE_LOC_VW")
public class CargoMoveLocVwEBean implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id	private String location_cd; 
	
	private String location_name;
	private String loc_cat_desc;
	private String man_loc_cd;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="location_cd",insertable=false, updatable=false)
	@Transient private TransitMovementEBean TransitMovement;
	
	public String getLocation_cd() {
		return location_cd;
	}
	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}
	public String getLocation_name() {
		return location_name;
	}
	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}
	public String getLoc_cat_desc() {
		return loc_cat_desc;
	}
	public void setLoc_cat_desc(String loc_cat_desc) {
		this.loc_cat_desc = loc_cat_desc;
	}
	public TransitMovementEBean getTransitMovement() {
		return TransitMovement;
	}
	public void setTransitMovement(TransitMovementEBean transitMovement) {
		TransitMovement = transitMovement;
	}
	public String getMan_loc_cd() {
		return man_loc_cd;
	}
	public void setMan_loc_cd(String man_loc_cd) {
		this.man_loc_cd = man_loc_cd;
	}
	
	
}
