package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@IdClass(CHLPNonAllocatedReliverPK.class)
@Table(name="CHLP_NON_ALLOCATED_REL_ST_VW") 
public class CHLPNonAllocatedReliverStageViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String berth_gang_allot_id; 
	@Id private String designation_id; 
	private String vcn; 
	private String designation_name;
	
	
	public String getBerth_gang_allot_id() {
		return berth_gang_allot_id;
	}
	public void setBerth_gang_allot_id(String berth_gang_allot_id) {
		this.berth_gang_allot_id = berth_gang_allot_id;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getDesignation_id() {
		return designation_id;
	}
	public void setDesignation_id(String designation_id) {
		this.designation_id = designation_id;
	}
	public String getDesignation_name() {
		return designation_name;
	}
	public void setDesignation_name(String designation_name) {
		this.designation_name = designation_name;
	}

}
