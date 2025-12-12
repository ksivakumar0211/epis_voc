package model.portOperation.transaction.rentRequisition;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.loadListGeneration.LoadListGenerationEBean;

@Entity
@Table(name="VS_M_CARGOMST_1vw")
public class VSMCargoMst1VwEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	private String cargo_cd;
	private String cargo_cd_desc;
	private String active_flag;
	@Transient private String activeFlagDesc;
	
	/* Achintya Start - Mapped with LoadListGenerationEBean (1:1) */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private LoadListGenerationEBean loadListGenerationEBean;
	/* Achintya End - Mapped with LoadListGenerationEBean (1:1) */
	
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
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public String getActiveFlagDesc() {
		if (this.active_flag != null) {
			if (this.active_flag.equals("Y"))
				return "Yes";
			else if (this.active_flag.equals("N"))
				return "No";
			else
				return "...";
		}
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(String activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	
	//Amritava Start
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private RentRequisitionEBean rentRequisitionEBean;

		public RentRequisitionEBean getRentRequisitionEBean() {
			return rentRequisitionEBean;
		}
		public void setRentRequisitionEBean(RentRequisitionEBean rentRequisitionEBean) {
			this.rentRequisitionEBean = rentRequisitionEBean;
		}
  //Amritava End
		public LoadListGenerationEBean getLoadListGenerationEBean() {
			return loadListGenerationEBean;
		}
		public void setLoadListGenerationEBean(
				LoadListGenerationEBean loadListGenerationEBean) {
			this.loadListGenerationEBean = loadListGenerationEBean;
		}
}
