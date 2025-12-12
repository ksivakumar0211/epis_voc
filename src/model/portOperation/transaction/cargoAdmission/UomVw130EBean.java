package model.portOperation.transaction.cargoAdmission;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import model.portOperation.transaction.cargoRelease.CargoReleaseEBean;
import model.portOperation.transaction.loadListGeneration.LoadListGenerationEBean;


@Entity
@Table(name="VS_M_UOM_VW130")
public class UomVw130EBean implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id private String uom_cd; 
	
	private String uom_desc; 
	private String active_flag;
	
	/* Achintya Start - Mapped with LoadListGenerationEBean (1:1) */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private LoadListGenerationEBean loadListGenerationEBean;
	/* Achintya End - Mapped with LoadListGenerationEBean (1:1) */
	
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	
	public LoadListGenerationEBean getLoadListGenerationEBean() {
		return loadListGenerationEBean;
	}
	public void setLoadListGenerationEBean(
			LoadListGenerationEBean loadListGenerationEBean) {
		this.loadListGenerationEBean = loadListGenerationEBean;
	}
	

}
