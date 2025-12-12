/*********************************************************************
*
* File Name:				GatePassView181EBean.java
* Date of Creation:		    17-August-2012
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
package model.portOperation.transaction.dockChallan;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.calinf.CALINFHeaderEBean;

@Entity
@Table(name="PO_GATE_PASS_VW_181") 

public class GatePassView181EBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String gate_pass_document_number;
	private String gate_pass_holder;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "gate_pass_document_number")
	@Transient private DockChallanEBean dockChallanInBatchEBean;	
	
	public DockChallanEBean getDockChallanInBatchEBean() {
		return dockChallanInBatchEBean;
	}
	public void setDockChallanInBatchEBean(DockChallanEBean dockChallanInBatchEBean) {
		this.dockChallanInBatchEBean = dockChallanInBatchEBean;
	}
	
	public String getGate_pass_document_number() {
		return gate_pass_document_number;
	}
	public void setGate_pass_document_number(String gate_pass_document_number) {
		this.gate_pass_document_number = gate_pass_document_number;
	}
	public String getGate_pass_holder() {
		return gate_pass_holder;
	}
	public void setGate_pass_holder(String gate_pass_holder) {
		this.gate_pass_holder = gate_pass_holder;
	}
	
	
}
