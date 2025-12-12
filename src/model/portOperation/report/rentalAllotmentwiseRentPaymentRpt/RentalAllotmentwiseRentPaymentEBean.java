package model.portOperation.report.rentalAllotmentwiseRentPaymentRpt;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="PO_T_ALLOT_ORDER_po250_VW")
public class RentalAllotmentwiseRentPaymentEBean  implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String allotment_order_no;
	
	@Temporal(TemporalType.DATE)
	private Date allotment_order_date;
	
	@Transient private String allotment_order_date_s;
	
	private String agent_code;
	private String agent_name;
	private String location_desc;
	private String warehouse_id;
	private String location;
	private String position;
	
	public String getAllotment_order_date_s() {
		allotment_order_date_s = ModelUtil.dateYYYYToString(this.allotment_order_date);
		return allotment_order_date_s;
	}
	public void setAllotment_order_date_s(String allotment_order_date_s) {
		this.allotment_order_date_s = allotment_order_date_s;
		this.allotment_order_date = ModelUtil.stringToDateYYYY(allotment_order_date_s);
	}
	
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	public Date getAllotment_order_date() {
		return allotment_order_date;
	}
	public void setAllotment_order_date(Date allotment_order_date) {
		this.allotment_order_date = allotment_order_date;
	}
	public String getAgent_code() {
		return agent_code;
	}
	public void setAgent_code(String agent_code) {
		this.agent_code = agent_code;
	}
	public String getAgent_name() {
		return agent_name;
	}
	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	public String getLocation_desc() {
		return location_desc;
	}
	public void setLocation_desc(String location_desc) {
		this.location_desc = location_desc;
	}
	public String getWarehouse_id() {
		return warehouse_id;
	}
	public void setWarehouse_id(String warehouse_id) {
		this.warehouse_id = warehouse_id;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getPosition() {
		return position;
	}
	public void setPosition(String position) {
		this.position = position;
	}
	
	
}
