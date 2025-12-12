/*********************************************************************
*
* File Name:				IDProof1VWEBean.java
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
@Table(name = "ID_PROOF_VW53")

public class IDProof1VWEBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String id_proof_cd;
	private String id_proof;
	private String active_flag;
	
	public String getId_proof_cd() {
		return id_proof_cd;
	}
	public void setId_proof_cd(String id_proof_cd) {
		this.id_proof_cd = id_proof_cd;
	}
	public String getId_proof() {
		return id_proof;
	}
	public void setId_proof(String id_proof) {
		this.id_proof = id_proof;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
}
