package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="CHLP_CARGO_WISE_MANSCALE_VW") 
public class CHLPCargoWiseManScaleViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String manning_scale_id; 
	private String cargo_cd; 
	private String cargo_cd_desc; 
	private String operation_desc;
	
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}
	public String getManning_scale_id() {
		return manning_scale_id;
	}
	public void setManning_scale_id(String manning_scale_id) {
		this.manning_scale_id = manning_scale_id;
	}
	public String getOperation_desc() {
		return operation_desc;
	}
	public void setOperation_desc(String operation_desc) {
		this.operation_desc = operation_desc;
	}

}
