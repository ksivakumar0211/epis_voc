package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

import model.portOperation.transaction.cargologsheet.CargoLogSheetCargoDetailPK;

@Entity
@IdClass(BerthWiseVesselMovementViewEPk.class)
@Table(name="VS_BERTH_WISE_VSL_MOV_VW")
public class BerthWiseVesselMovementViewEBean implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String movement_type;
	@Id private String vessel_no;
	private String berth_to;
	private String in_time;
	private String berth_out_time;
	private String duration_in_hour;
	private String berth_type;
	
	public String getMovement_type() {
		return movement_type;
	}
	public void setMovement_type(String movement_type) {
		this.movement_type = movement_type;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getBerth_to() {
		return berth_to;
	}
	public void setBerth_to(String berth_to) {
		this.berth_to = berth_to;
	}
	public String getIn_time() {
		return in_time;
	}
	public void setIn_time(String in_time) {
		this.in_time = in_time;
	}
	public String getBerth_out_time() {
		return berth_out_time;
	}
	public void setBerth_out_time(String berth_out_time) {
		this.berth_out_time = berth_out_time;
	}
	public String getDuration_in_hour() {
		return duration_in_hour;
	}
	public void setDuration_in_hour(String duration_in_hour) {
		this.duration_in_hour = duration_in_hour;
	}
	public String getBerth_type() {
		return berth_type;
	}
	public void setBerth_type(String berth_type) {
		this.berth_type = berth_type;
	}
}
