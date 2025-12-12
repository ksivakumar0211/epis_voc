package model.rsm.master.equipmentRequired;

import java.io.Serializable;

public class EquipmentRequiredEBeanPK implements Serializable {
	
	public String getImdg_un_no() {
		return imdg_un_no;
	}

	public void setImdg_un_no(String imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	private String imdg_un_no;

	private String equipment_id;
	
	public String getEquipment_id() {
		return equipment_id;
	}

	public void setEquipment_id(String equipment_id) {
		this.equipment_id = equipment_id;
	}

	private static final long serialVersionUID = 1L;

	public EquipmentRequiredEBeanPK() {
		super();
	}
	
	public EquipmentRequiredEBeanPK(String  imdg_un_no, String equipment_id) {
		this.imdg_un_no = imdg_un_no;
		this.equipment_id = equipment_id;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		if ( ! (o instanceof EquipmentRequiredEBeanPK)) {
			return false;
		}
		EquipmentRequiredEBeanPK other = (EquipmentRequiredEBeanPK) o;
		return (this.imdg_un_no == other.imdg_un_no);
	}

	

}
