package model.portOperation.transaction.cargoOccupancy;

import java.io.Serializable;

public class CargoOccupancyDetailPK implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String occupancy_id; 
	private String occupancy_alloc_id;
	public CargoOccupancyDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CargoOccupancyDetailPK(String occupancy_id, String occupancy_alloc_id) {
		super();
		this.occupancy_id = occupancy_id;
		this.occupancy_alloc_id = occupancy_alloc_id;
	}
	
	public int hashCode() {
        return (int) occupancy_id.hashCode() + occupancy_alloc_id.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoOccupancyDetailPK)) return false;
        CargoOccupancyDetailPK pk = (CargoOccupancyDetailPK) obj;
        
        return pk.occupancy_id.equals(occupancy_id) && pk.occupancy_alloc_id.equals(occupancy_alloc_id);
    }
	
	public String getOccupancy_id() {
		return occupancy_id;
	}
	public void setOccupancy_id(String occupancy_id) {
		this.occupancy_id = occupancy_id;
	}
	public String getOccupancy_alloc_id() {
		return occupancy_alloc_id;
	}
	public void setOccupancy_alloc_id(String occupancy_alloc_id) {
		this.occupancy_alloc_id = occupancy_alloc_id;
	} 

}
