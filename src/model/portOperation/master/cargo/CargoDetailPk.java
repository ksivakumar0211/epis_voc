package model.portOperation.master.cargo;

import java.io.Serializable;



public class CargoDetailPk implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String  cargo_cd;
	private String  cargo_uom;
	public CargoDetailPk() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CargoDetailPk(String cargo_cd, String cargo_uom) {
		super();
		this.cargo_cd = cargo_cd;
		this.cargo_uom = cargo_uom;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_uom() {
		return cargo_uom;
	}
	public void setCargo_uom(String cargo_uom) {
		this.cargo_uom = cargo_uom;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((cargo_cd == null) ? 0 : cargo_cd.hashCode());
		result = prime * result
				+ ((cargo_uom == null) ? 0 : cargo_uom.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CargoDetailPk other = (CargoDetailPk) obj;
		if (cargo_cd == null) {
			if (other.cargo_cd != null)
				return false;
		} else if (!cargo_cd.equals(other.cargo_cd))
			return false;
		if (cargo_uom == null) {
			if (other.cargo_uom != null)
				return false;
		} else if (!cargo_uom.equals(other.cargo_uom))
			return false;
		return true;
	}
	
}
