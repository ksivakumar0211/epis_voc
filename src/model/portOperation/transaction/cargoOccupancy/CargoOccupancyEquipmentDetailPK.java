package model.portOperation.transaction.cargoOccupancy;

import java.io.Serializable;

public class CargoOccupancyEquipmentDetailPK implements Serializable { 

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String occupancy_id; 
	private String equip_log_srlno;
	public CargoOccupancyEquipmentDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CargoOccupancyEquipmentDetailPK(String occupancy_id,
			String equip_log_srlno) {
		super();
		this.occupancy_id = occupancy_id;
		this.equip_log_srlno = equip_log_srlno;
	}
	
	public int hashCode() {
        return (int) occupancy_id.hashCode() + equip_log_srlno.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoOccupancyEquipmentDetailPK)) return false;
        CargoOccupancyEquipmentDetailPK pk = (CargoOccupancyEquipmentDetailPK) obj;
        
        return pk.occupancy_id.equals(occupancy_id) && pk.equip_log_srlno.equals(equip_log_srlno);
    }
	
	public String getOccupancy_id() {
		return occupancy_id;
	}
	public void setOccupancy_id(String occupancy_id) {
		this.occupancy_id = occupancy_id;
	}
	public String getEquip_log_srlno() {
		return equip_log_srlno;
	}
	public void setEquip_log_srlno(String equip_log_srlno) {
		this.equip_log_srlno = equip_log_srlno;
	} 

}
