package model.portOperation.transaction.storageOrder;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="GATE_PASS_VW125")
public class GatePassVw125EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String gate_pass_document_number; //PK.
	
	private String gate_pass_holder;
	private String vehicle_no;
	
	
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
	public String getVehicle_no() {
		return vehicle_no;
	}
	public void setVehicle_no(String vehicle_no) {
		this.vehicle_no = vehicle_no;
	}

}
