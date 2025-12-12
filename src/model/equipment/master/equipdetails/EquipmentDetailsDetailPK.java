package model.equipment.master.equipdetails;

import java.io.Serializable;

public class EquipmentDetailsDetailPK implements Serializable{
	
	private static final long serialVersionUID = 1L;

	private String equip_type_cd;

    private String equip_no;
    
    public EquipmentDetailsDetailPK() {super();}

	public EquipmentDetailsDetailPK(String equip_type_cd, String equip_no) {
		super();
		this.equip_type_cd = equip_type_cd;
		this.equip_no = equip_no;
	}
	
	public int hashCode() {
        return (int) equip_type_cd.hashCode() + equip_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof EquipmentDetailsDetailPK)) return false;
        EquipmentDetailsDetailPK pk = (EquipmentDetailsDetailPK) obj;
        return pk.equip_type_cd.equals(equip_type_cd) && pk.equip_no.equals(equip_no);
    }

	public String getEquip_type_cd() {
		return equip_type_cd;
	}

	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
	}

	public String getEquip_no() {
		return equip_no;
	}

	public void setEquip_no(String equip_no) {
		this.equip_no = equip_no;
	}

}
