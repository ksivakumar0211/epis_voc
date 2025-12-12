package model.portOperation.transaction.gateInOut;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;



public class GateInoutIdViewPk implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String gate_id;
    private String shift;
    @Temporal(TemporalType.TIMESTAMP)
    private Date gate_operation_date;
    
    public GateInoutIdViewPk() {super();}

	public GateInoutIdViewPk(String gate_id, String shift, Date gate_operation_date) {
		super();
		this.gate_id = gate_id;
		this.shift = shift;
		this.gate_operation_date = gate_operation_date;
	}
	
	public int hashCode() {
        return (int) gate_id.hashCode() + shift.hashCode() + gate_operation_date.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof GateInoutIdViewPk)) return false;
        GateInoutIdViewPk pk = (GateInoutIdViewPk) obj;
        return pk.gate_id.equals(gate_id) && pk.shift.equals(shift) && pk.gate_operation_date.equals(gate_operation_date);
    }

	public String getGate_id() {
		return gate_id;
	}

	public void setGate_id(String gate_id) {
		this.gate_id = gate_id;
	}

	public String getShift() {
		return shift;
	}

	public void setShift(String shift) {
		this.shift = shift;
	}

	public Date getGate_operation_date() {
		return gate_operation_date;
	}

	public void setGate_operation_date(Date gate_operation_date) {
		this.gate_operation_date = gate_operation_date;
	}

	


}
