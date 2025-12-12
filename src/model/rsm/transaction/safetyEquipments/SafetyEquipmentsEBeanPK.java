package model.rsm.transaction.safetyEquipments;

import java.io.Serializable;

public class SafetyEquipmentsEBeanPK implements Serializable {
	
	private String vcn;
	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	private String equipment_type_cd;
	private String imdg_un_no;
	
	public String getImdg_un_no() {
		return imdg_un_no;
	}

	public void setImdg_un_no(String imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

		
	private static final long serialVersionUID = 1L;

	public SafetyEquipmentsEBeanPK() {
		super();
	}
	
	public SafetyEquipmentsEBeanPK(String vcn, String  imdg_un_no, String equipment_type_cd) {
		this.vcn = vcn;
		this.imdg_un_no = imdg_un_no;
		this.equipment_type_cd = equipment_type_cd;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		if ( ! (o instanceof SafetyEquipmentsEBeanPK)) {
			return false;
		}
		SafetyEquipmentsEBeanPK other = (SafetyEquipmentsEBeanPK) o;
		return (this.imdg_un_no == other.imdg_un_no);
	}

	public String getEquipment_type_cd() {
		return equipment_type_cd;
	}

	public void setEquipment_type_cd(String equipment_type_cd) {
		this.equipment_type_cd = equipment_type_cd;
	}

	

}
