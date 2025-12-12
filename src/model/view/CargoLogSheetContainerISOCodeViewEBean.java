package model.view;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="CT_M_CONTAINER_ISO_VW144")
public class CargoLogSheetContainerISOCodeViewEBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String ctr_iso_cd; 
	private String pcs_ctr_iso_cd;
	private String ctr_size;
	private String active_flag;
	
	public String getCtr_iso_cd() {
		return ctr_iso_cd;
	}
	public void setCtr_iso_cd(String ctr_iso_cd) {
		this.ctr_iso_cd = ctr_iso_cd;
	}
	public String getPcs_ctr_iso_cd() {
		return pcs_ctr_iso_cd;
	}
	public void setPcs_ctr_iso_cd(String pcs_ctr_iso_cd) {
		this.pcs_ctr_iso_cd = pcs_ctr_iso_cd;
	}
	public String getCtr_size() {
		return ctr_size;
	}
	public void setCtr_size(String ctr_size) {
		this.ctr_size = ctr_size;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
}
