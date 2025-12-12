package model.equipment.application.equipmentRequisition;

import java.io.Serializable;

public class ResourceIndentEquipmentDetailPK implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String resource_indent_id;

    private String equip_srl_no;
    
    public ResourceIndentEquipmentDetailPK() {super();}

	public ResourceIndentEquipmentDetailPK(String resource_indent_id, String equip_srl_no) {
		super();
		this.resource_indent_id = resource_indent_id;
		this.equip_srl_no = equip_srl_no;
	}
	
	public int hashCode() {
        return (int) resource_indent_id.hashCode() + equip_srl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ResourceIndentEquipmentDetailPK)) return false;
        ResourceIndentEquipmentDetailPK pk = (ResourceIndentEquipmentDetailPK) obj;
        return pk.resource_indent_id.equals(resource_indent_id) && pk.equip_srl_no.equals(equip_srl_no);
    }

	public String getResource_indent_id() {
		return resource_indent_id;
	}

	public void setResource_indent_id(String resource_indent_id) {
		this.resource_indent_id = resource_indent_id;
	}

	public String getEquip_srl_no() {
		return equip_srl_no;
	}

	public void setEquip_srl_no(String equip_srl_no) {
		this.equip_srl_no = equip_srl_no;
	}

}
