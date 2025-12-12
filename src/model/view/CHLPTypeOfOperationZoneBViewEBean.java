package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="CHLP_TYPE_OF_OP_ZONEB_VW") 
public class CHLPTypeOfOperationZoneBViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8829922247192870979L;
	
	@Id private String type_id;//pk
	private String type;
	private String operation_id;
	
	/**
	 * @return the type_id
	 */
	public String getType_id() {
		return type_id;
	}
	/**
	 * @param type_id the type_id to set
	 */
	public void setType_id(String type_id) {
		this.type_id = type_id;
	}
	/**
	 * @return the type
	 */
	public String getType() {
		return type;
	}
	/**
	 * @param type the type to set
	 */
	public void setType(String type) {
		this.type = type;
	}
	public String getOperation_id() {
		return operation_id;
	}
	public void setOperation_id(String operation_id) {
		this.operation_id = operation_id;
	}
	
	

}
