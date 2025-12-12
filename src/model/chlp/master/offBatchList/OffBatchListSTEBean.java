/*********************************************************************
*
* File Name:				OffBatchListSTEBean.java
* Date of Creation:			23-JUL-2013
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

package model.chlp.master.offBatchList;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "CHLP_OFF_BATCH_LIST_ST")
public class OffBatchListSTEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private OffBatchListSTPK id; /* Composite PK.*/
	
	@Column(name="saturday")
	private String saturday_batch;
	@Column(name="sunday")
	private String sunday_batch;
	@Column(name="monday")
	private String monday_batch;
	@Column(name="tuesday")
	private String tuesday_batch;
	@Column(name="wednesday")
	private String wednesday_batch;
	@Column(name="thursday")
	private String thursday_batch;
	@Column(name="friday")
	private String friday_batch;
	
	// NON-DB field.
	@Transient
	private String designationDesc;
	public OffBatchListSTEBean()// Default constructor
	{}	
	public OffBatchListSTEBean(String designation_id,String shift_id,String saturday_batch,String sunday_batch,String monday_batch,String tuesday_batch,String wednesday_batch,String thursday_batch,String friday_batch)
	{
		this.id = new OffBatchListSTPK((designation_id==null?"":designation_id),(shift_id==null?"":shift_id));
		this.saturday_batch = (saturday_batch==null?"":saturday_batch);
		this.sunday_batch = (sunday_batch==null?"":sunday_batch);
		this.monday_batch = (monday_batch==null?"":monday_batch);
		this.tuesday_batch = (tuesday_batch==null?"":tuesday_batch);
		this.wednesday_batch = (wednesday_batch==null?"":wednesday_batch);
		this.thursday_batch = (thursday_batch==null?"":thursday_batch);
		this.friday_batch = (friday_batch==null?"":friday_batch);
	}
	
	public OffBatchListSTPK getId() {
		return id;
	}
	public void setId(OffBatchListSTPK id) {
		this.id = id;
	}
	public String getSaturday_batch() {
		return saturday_batch;
	}
	public void setSaturday_batch(String saturday_batch) {
		this.saturday_batch = saturday_batch;
	}
	public String getSunday_batch() {
		return sunday_batch;
	}
	public void setSunday_batch(String sunday_batch) {
		this.sunday_batch = sunday_batch;
	}
	public String getMonday_batch() {
		return monday_batch;
	}
	public void setMonday_batch(String monday_batch) {
		this.monday_batch = monday_batch;
	}
	public String getTuesday_batch() {
		return tuesday_batch;
	}
	public void setTuesday_batch(String tuesday_batch) {
		this.tuesday_batch = tuesday_batch;
	}
	public String getWednesday_batch() {
		return wednesday_batch;
	}
	public void setWednesday_batch(String wednesday_batch) {
		this.wednesday_batch = wednesday_batch;
	}
	public String getThursday_batch() {
		return thursday_batch;
	}
	public void setThursday_batch(String thursday_batch) {
		this.thursday_batch = thursday_batch;
	}
	public String getFriday_batch() {
		return friday_batch;
	}
	public void setFriday_batch(String friday_batch) {
		this.friday_batch = friday_batch;
	}
	public String getDesignationDesc() {
		return designationDesc;
	}
	public void setDesignationDesc(String designationDesc) {
		this.designationDesc = designationDesc;
	}
}
