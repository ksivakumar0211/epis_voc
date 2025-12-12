package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="CHLP_NON_ALLOCATED_REL_VW") 
public class CHLPNonAllocatedReliverViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String berth_gang_allot_id; 
	private String vcn; 
	
	
	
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
}
