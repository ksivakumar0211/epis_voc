package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;

@Entity
@Table(name="CHLP_MODE_OF_OP_ZONEB_VW") 
public class CHLPModeOfOperationZoneBViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7006388036492590745L;
	
	@Id private String mode_of_operation_id;//pk
	private String mode_of_operation;
	
	// Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "mode_of_operation_id")
	@Transient private CHLPAgentIndentHeaderEBean indentHeader;
	
	// Ayan End
	
	/**
	 * @return the mode_of_operation_id
	 */
	public String getMode_of_operation_id() {
		return mode_of_operation_id;
	}
	/**
	 * @param mode_of_operation_id the mode_of_operation_id to set
	 */
	public void setMode_of_operation_id(String mode_of_operation_id) {
		this.mode_of_operation_id = mode_of_operation_id;
	}
	/**
	 * @return the mode_of_operation
	 */
	public String getMode_of_operation() {
		return mode_of_operation;
	}
	/**
	 * @param mode_of_operation the mode_of_operation to set
	 */
	public void setMode_of_operation(String mode_of_operation) {
		this.mode_of_operation = mode_of_operation;
	}
	public CHLPAgentIndentHeaderEBean getIndentHeader() {
		return indentHeader;
	}
	public void setIndentHeader(CHLPAgentIndentHeaderEBean indentHeader) {
		this.indentHeader = indentHeader;
	}

	


}
