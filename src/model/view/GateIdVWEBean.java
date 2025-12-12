package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_GATE_ID_VW")

public class GateIdVWEBean implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id	private String gate_id; 
	
	private String gate_name;

	public String getGate_id() {
		return gate_id;
	}

	public void setGate_id(String gate_id) {
		this.gate_id = gate_id;
	}

	public String getGate_name() {
		return gate_name;
	}

	public void setGate_name(String gate_name) {
		this.gate_name = gate_name;
	}
}
