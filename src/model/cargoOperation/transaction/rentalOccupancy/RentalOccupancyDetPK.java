package model.cargoOperation.transaction.rentalOccupancy;

import java.io.Serializable;



public class RentalOccupancyDetPK implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String occupancy_id;
	private String srl_no;
	
	public RentalOccupancyDetPK(){
		super();
	}
	
	public RentalOccupancyDetPK(String occupancy_id, String srl_no){
		super();
		this.occupancy_id = occupancy_id;
		this.srl_no = srl_no;
	}

	public int hashCode()
	{
		return (int) occupancy_id.hashCode() +  srl_no.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof RentalOccupancyDetPK)) return false;
		
		RentalOccupancyDetPK pk = (RentalOccupancyDetPK) obj;
        return pk.occupancy_id.equals(occupancy_id) && pk.srl_no.equals(srl_no);
	}
	public String getOccupancy_id() {
		return occupancy_id;
	}

	public void setOccupancy_id(String occupancy_id) {
		this.occupancy_id = occupancy_id;
	}

	public String getSrl_no() {
		return srl_no;
	}

	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}
	
}
