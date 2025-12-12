package model.portOperation.transaction.tollChargeEntryScreen;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;




@Entity
@Table(name = "VEHICLE_TYPE_VW98")
public class VehicleTypeView98EBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String veh_type_id;
	private String veh_type;
	public String getVeh_type_id() {
		return veh_type_id;
	}
	public void setVeh_type_id(String veh_type_id) {
		this.veh_type_id = veh_type_id;
	}
	public String getVeh_type() {
		return veh_type;
	}
	public void setVeh_type(String veh_type) {
		this.veh_type = veh_type;
	}
	
	

}
