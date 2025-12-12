/*********************************************************************
*
* File Name:				PermitCategory1ViewEBean.java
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
@Table(name = "PERMIT_CATEGORY_1VW")

public class PermitCategory1ViewEBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String permit_category_cd;   //PK
	private String permit_category;
	private String active_flag;
	
	public String getPermit_category_cd() {
		return permit_category_cd;
	}
	public void setPermit_category_cd(String permit_category_cd) {
		this.permit_category_cd = permit_category_cd;
	}
	public String getPermit_category() {
		return permit_category;
	}
	public void setPermit_category(String permit_category) {
		this.permit_category = permit_category;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
}
