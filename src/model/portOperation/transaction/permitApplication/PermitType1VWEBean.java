/*********************************************************************
*
* File Name:				PermitType1VWEBean.java
* Date of Creation:		    03-July-2012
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

package model.portOperation.transaction.permitApplication;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PERMIT_TYPE_ID_1VW")

public class PermitType1VWEBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String permit_type_id;
	private String permit_type_desc;
	private String active_flag;
	
	public String getPermit_type_id() {
		return permit_type_id;
	}
	public void setPermit_type_id(String permit_type_id) {
		this.permit_type_id = permit_type_id;
	}
	public String getPermit_type_desc() {
		return permit_type_desc;
	}
	public void setPermit_type_desc(String permit_type_desc) {
		this.permit_type_desc = permit_type_desc;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
}
