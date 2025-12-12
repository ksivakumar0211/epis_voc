package model.portOperation.transaction.cargoAllocation;

import java.io.Serializable;

import model.portOperation.transaction.cargoOccupancy.CargoOccupancyDetailPK;

public class CargoStoragePlanDetailPK implements Serializable {

	private static final long serialVersionUID = 1L;
	private String plan_id;
	private String plan_alloc_id;
	
	
	public CargoStoragePlanDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}


	public CargoStoragePlanDetailPK(String plan_id, String plan_alloc_id) {
		super();
		this.plan_id = plan_id;
		this.plan_alloc_id = plan_alloc_id;
	}


	public String getPlan_id() {
		return plan_id;
	}


	public void setPlan_id(String plan_id) {
		this.plan_id = plan_id;
	}


	public String getPlan_alloc_id() {
		return plan_alloc_id;
	}


	public void setPlan_alloc_id(String plan_alloc_id) {
		this.plan_alloc_id = plan_alloc_id;
	}


	@Override
	public int hashCode() {
		 return (int) plan_id.hashCode() + plan_alloc_id.hashCode();
	}


	@Override
	public boolean equals(Object obj) {
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoOccupancyDetailPK)) return false;
        CargoStoragePlanDetailPK pk = (CargoStoragePlanDetailPK) obj;
        return pk.plan_id.equals(plan_id) && pk.plan_alloc_id.equals(plan_alloc_id);
	}
	
	
	
}
