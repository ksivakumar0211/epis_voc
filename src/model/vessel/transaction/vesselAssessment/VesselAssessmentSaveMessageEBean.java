package model.vessel.transaction.vesselAssessment;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;



@Entity
@IdClass(VesselAssessmentSaveMessagePK.class)
@Table(name="VS_T_ASST_SAVE_MESSAGE")
public class VesselAssessmentSaveMessageEBean implements Serializable  {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String vsl_type_cd, zone_id; 
	private String port_dues_flag, pilotage_flag, berth_hire_flag, del_flag;
	
	public String getVsl_type_cd() {
		return vsl_type_cd;
	}
	public void setVsl_type_cd(String vsl_type_cd) {
		this.vsl_type_cd = vsl_type_cd;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getPort_dues_flag() {
		return port_dues_flag;
	}
	public void setPort_dues_flag(String port_dues_flag) {
		this.port_dues_flag = port_dues_flag;
	}
	public String getPilotage_flag() {
		return pilotage_flag;
	}
	public void setPilotage_flag(String pilotage_flag) {
		this.pilotage_flag = pilotage_flag;
	}
	public String getBerth_hire_flag() {
		return berth_hire_flag;
	}
	public void setBerth_hire_flag(String berth_hire_flag) {
		this.berth_hire_flag = berth_hire_flag;
	}
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

}
