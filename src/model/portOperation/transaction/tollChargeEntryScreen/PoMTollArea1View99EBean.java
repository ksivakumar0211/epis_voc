package model.portOperation.transaction.tollChargeEntryScreen;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;




@Entity
@Table(name = "PO_M_TOLL_AREA_1VW99")
public class PoMTollArea1View99EBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String permit_area_id;
	private String permit_area;
	private String active_flag;
	public String getPermit_area_id() {
		return permit_area_id;
	}
	public void setPermit_area_id(String permit_area_id) {
		this.permit_area_id = permit_area_id;
	}
	public String getPermit_area() {
		return permit_area;
	}
	public void setPermit_area(String permit_area) {
		this.permit_area = permit_area;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	

}
