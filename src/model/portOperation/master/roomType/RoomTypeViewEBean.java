package model.portOperation.master.roomType;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.master.store.StoreHdrEBean;

@Entity
@Table(name = "PO_TABDET_ROOM_TYPE_VW")
public class RoomTypeViewEBean implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id private String short_name;
	private String descript;
	private String remarks;
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "short_name")
//	@Transient private StoreHdrEBean store;
	
	public String getShort_name() {
		return short_name;
	}
	public void setShort_name(String short_name) {
		this.short_name = short_name;
	}
	public String getDescript() {
		return descript;
	}
	public void setDescript(String descript) {
		this.descript = descript;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
}
