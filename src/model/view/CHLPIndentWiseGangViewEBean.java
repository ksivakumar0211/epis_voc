package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="CHLP_CARGO_MANSCALE_INDENT_VW") 
public class CHLPIndentWiseGangViewEBean implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String gang_number;
//	private String obs; 
	private String tc; 
	private String mai; 
	private String wm; 
	private String sm;
	private String maz;
	public String getGang_number() {
		return gang_number;
	}
	public void setGang_number(String gang_number) {
		this.gang_number = gang_number;
	}
//	public String getObs() {
//		return obs;
//	}
//	public void setObs(String obs) {
//		this.obs = obs;
//	}
	public String getTc() {
		return tc;
	}
	public void setTc(String tc) {
		this.tc = tc;
	}
	public String getMai() {
		return mai;
	}
	public void setMai(String mai) {
		this.mai = mai;
	}
	public String getWm() {
		return wm;
	}
	public void setWm(String wm) {
		this.wm = wm;
	}
	public String getSm() {
		return sm;
	}
	public void setSm(String sm) {
		this.sm = sm;
	}
	public String getMaz() {
		return maz;
	}
	public void setMaz(String maz) {
		this.maz = maz;
	} 
	

}
