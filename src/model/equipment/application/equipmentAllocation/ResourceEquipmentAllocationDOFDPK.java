package model.equipment.application.equipmentAllocation;

import java.io.Serializable;


public class ResourceEquipmentAllocationDOFDPK implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String resource_indent_id;

    private String equip_srl_no;
    
    private String specific_equip_srl_no;
    
    public ResourceEquipmentAllocationDOFDPK() {super();}

	public ResourceEquipmentAllocationDOFDPK(String resource_indent_id, String equip_srl_no, String specific_equip_srl_no) {
		super();
		this.resource_indent_id = resource_indent_id;
		this.equip_srl_no = equip_srl_no;
		this.specific_equip_srl_no = specific_equip_srl_no;
	}
	
	public int hashCode() {
        return (int) resource_indent_id.hashCode() + equip_srl_no.hashCode() + specific_equip_srl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ResourceEquipmentAllocationDOFDPK)) return false;
        ResourceEquipmentAllocationDOFDPK pk = (ResourceEquipmentAllocationDOFDPK) obj;
        return pk.resource_indent_id.equals(resource_indent_id) && pk.equip_srl_no.equals(equip_srl_no) && pk.equip_srl_no.equals(specific_equip_srl_no);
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

	public String getSpecific_equip_srl_no() {
		return specific_equip_srl_no;
	}

	public void setSpecific_equip_srl_no(String specific_equip_srl_no) {
		this.specific_equip_srl_no = specific_equip_srl_no;
	}

}
