/*********************************************************************
*
* File Name:				LoadListGenerationNonShutOutViewEBean.java
* Date of Creation:		    20-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent a view in a database..  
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

package model.portOperation.transaction.loadListGeneration;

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
@Table(name="SB_NON_SHUTOUT_VW148")
public class LoadListGenerationNonShutOutViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String sb_no; // PK
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sb_date;
	// NON - DB Field
	@Transient
	String sb_date_s;
	
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	public String getSb_date_s() {
		return ModelUtil.dateYYYYToString(this.sb_date);
//		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date = ModelUtil.stringToDateYYYY(sb_date_s);
		this.sb_date_s = sb_date_s;
	}
	
}
