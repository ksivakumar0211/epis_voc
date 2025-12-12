package model.containerOperations.transaction.containerDemandNote;

import java.io.Serializable;


public class ContainerDemandNoteDtlPK implements Serializable {


	private static final long serialVersionUID = 1L;

	private String demand_note_id;
	private String chit_no;
	
	
	public ContainerDemandNoteDtlPK() {super();}

	public ContainerDemandNoteDtlPK(String demand_note_id, String chit_no) {
		super();
		this.demand_note_id = demand_note_id;
		this.chit_no = chit_no;
	}

	public String getDemand_note_id() {
		return demand_note_id;
	}

	public void setDemand_note_id(String demand_note_id) {
		this.demand_note_id = demand_note_id;
	}

	public String getChit_no() {
		return chit_no;
	}

	public void setChit_no(String chit_no) {
		this.chit_no = chit_no;
	}

	public int hashCode() {
        return (int) chit_no.hashCode() + demand_note_id.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ContainerDemandNoteDtlPK)) return false;
        ContainerDemandNoteDtlPK pk = (ContainerDemandNoteDtlPK) obj;
        return pk.chit_no.equals(chit_no) && pk.demand_note_id.equals(demand_note_id);
    }

}


