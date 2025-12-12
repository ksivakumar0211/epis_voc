package model.portOperation.transaction.weighment;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="WEIGHMENT_VW105")
public class WeighmentVw105EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String vehicle_no; //PK.
	
	private Date weighment_date;
	@Transient private String weighment_date_s;
	private String machine_id;
	private String empty_vehicle_wt;
	private String loaded_vehicle_wt;
	private String weighment_no;
	
	public String getVehicle_no() {
		return vehicle_no;
	}
	public void setVehicle_no(String vehicle_no) {
		this.vehicle_no = vehicle_no;
	}
	public Date getWeighment_date() {
		return weighment_date;
	}
	public void setWeighment_date(Date weighment_date) {
		this.weighment_date = weighment_date;
	}
	public String getWeighment_date_s() {
		weighment_date_s=ModelUtil.dateTimeYYYYToString(this.weighment_date);
		return weighment_date_s;
	}
	public void setWeighment_date_s(String weighment_date_s) {
		this.weighment_date_s = weighment_date_s;
		this.weighment_date=ModelUtil.stringToDateTimeYYYY(weighment_date_s);
	}
	public String getMachine_id() {
		return machine_id;
	}
	public void setMachine_id(String machine_id) {
		this.machine_id = machine_id;
	}
	public String getEmpty_vehicle_wt() {
		return empty_vehicle_wt;
	}
	public void setEmpty_vehicle_wt(String empty_vehicle_wt) {
		this.empty_vehicle_wt = empty_vehicle_wt;
	}
	public String getLoaded_vehicle_wt() {
		return loaded_vehicle_wt;
	}
	public void setLoaded_vehicle_wt(String loaded_vehicle_wt) {
		this.loaded_vehicle_wt = loaded_vehicle_wt;
	}
	public String getWeighment_no() {
		return weighment_no;
	}
	public void setWeighment_no(String weighment_no) {
		this.weighment_no = weighment_no;
	}
}
