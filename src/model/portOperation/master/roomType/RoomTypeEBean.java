/*********************************************************************
*
* File Name:				RoomTypeEBean.java
* Date of Creation:		    11-JAN-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/


package model.portOperation.master.roomType;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity
@Table(name="PO_M_ROOM_TYPE")

public class RoomTypeEBean implements IAuditEBean, Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id private String room_id_code; // PK
	
	private String room_no;
	private String room_desc;
	private String room_rate_code;
	private String room_rate;
	private String room_rate_desc;
	private String authorised_by;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	/* Non-DB Fields */
//	@Transient
//	private String short_name;
//	@Transient
//	private String descript;
//	@Transient
//	private String remarks;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "room_rate_code")
	@Transient private RoomTypeViewEBean room;
	
	public String getRoom_id_code() {
		return room_id_code;
	}
	public void setRoom_id_code(String room_id_code) {
		this.room_id_code = room_id_code;
	}
	public String getRoom_no() {
		return room_no;
	}
	public void setRoom_no(String room_no) {
		this.room_no = room_no;
	}
	public String getRoom_desc() {
		return room_desc;
	}
	public void setRoom_desc(String room_desc) {
		this.room_desc = room_desc;
	}
	public String getRoom_rate_code() {
		return room_rate_code;
	}
	public void setRoom_rate_code(String room_rate_code) {
		this.room_rate_code = room_rate_code;
	}
	public String getRoom_rate() {
		return room_rate;
	}
	public void setRoom_rate(String room_rate) {
		this.room_rate = room_rate;
	}
	public String getRoom_rate_desc() {
		return room_rate_desc;
	}
	public void setRoom_rate_desc(String room_rate_desc) {
		this.room_rate_desc = room_rate_desc;
	}
	public String getAuthorised_by() {
		return authorised_by;
	}
	public void setAuthorised_by(String authorised_by) {
		this.authorised_by = authorised_by;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public RoomTypeViewEBean getRoom() {
		return room;
	}
	public void setRoom(RoomTypeViewEBean room) {
		this.room = room;
	}
	
	
}
