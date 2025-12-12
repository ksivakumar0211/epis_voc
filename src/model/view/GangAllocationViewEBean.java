package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="BERTH_WISE_GANG_VW") 
public class GangAllocationViewEBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	@Id private String berth_gang_allot_id; 
	private String indent_code; 
	private String type_of_indent; 
	private String mode_of_operation;
	
	
	public String getBerth_gang_allot_id() {
		return berth_gang_allot_id;
	}
	public void setBerth_gang_allot_id(String berth_gang_allot_id) {
		this.berth_gang_allot_id = berth_gang_allot_id;
	}
	public String getIndent_code() {
		return indent_code;
	}
	public void setIndent_code(String indent_code) {
		this.indent_code = indent_code;
	}
	public String getType_of_indent() {
		return type_of_indent;
	}
	public void setType_of_indent(String type_of_indent) {
		this.type_of_indent = type_of_indent;
	}
	public String getMode_of_operation() {
		return mode_of_operation;
	}
	public void setMode_of_operation(String mode_of_operation) {
		this.mode_of_operation = mode_of_operation;
	}
}
