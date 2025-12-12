package model.vessel.transaction.endorsement;

import java.io.Serializable;

import javax.persistence.Embeddable;
import javax.persistence.Id;


@Embeddable
public class EndorsementDtlOfDtlPK implements Serializable {
   
	private static final long serialVersionUID = 1L;
	
    private String calinv_vcn;
    
    private String actual_serv_id;
    
    private String actual_serv_amendment_no;
   
    private String serv_actual_sl;
    
  

	public EndorsementDtlOfDtlPK() {super();}

    public EndorsementDtlOfDtlPK(String calinv_vcn, String actual_serv_id, String actual_serv_amendment_no,String serv_actual_sl) {
    	super();
        this.calinv_vcn = calinv_vcn;
        this.actual_serv_id = actual_serv_id;
        this.actual_serv_amendment_no = actual_serv_amendment_no;
        this.serv_actual_sl=serv_actual_sl;
    }

    
  
    public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}

	
	@Override
    public int hashCode() {
        int hash = 0;
        hash += (calinv_vcn != null ? calinv_vcn.hashCode() : 0);
        hash += (actual_serv_id != null ? actual_serv_id.hashCode() : 0);
        hash += (actual_serv_amendment_no != null ? actual_serv_amendment_no.hashCode() : 0);
        hash += (serv_actual_sl != null ? serv_actual_sl.hashCode() : 0);
      
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof EndorsementDtlPK)) {
            return false;
        }
        EndorsementDtlOfDtlPK other = (EndorsementDtlOfDtlPK) object;
        if ((this.calinv_vcn == null && other.calinv_vcn != null) || (this.calinv_vcn != null && !this.calinv_vcn.equals(other.calinv_vcn))) {
            return false;
        }
        if ((this.actual_serv_id == null && other.actual_serv_id != null) || (this.actual_serv_id != null && !this.actual_serv_id.equals(other.actual_serv_id))) {
            return false;
        }
        if (this.actual_serv_amendment_no != other.actual_serv_amendment_no) {
            return false;
        }
        if (this.serv_actual_sl != other.serv_actual_sl) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "P2.VsTdServicePlanPK[ calinv_vcn=" + calinv_vcn + ", actual_serv_id=" + actual_serv_id + ", actual_serv_amendment_no=" + actual_serv_amendment_no + " , serv_actual_sl=" + serv_actual_sl + "]";
    }

	public String getActual_serv_id() {
		return actual_serv_id;
	}

	public void setActual_serv_id(String actual_serv_id) {
		this.actual_serv_id = actual_serv_id;
	}

	public String getActual_serv_amendment_no() {
		return actual_serv_amendment_no;
	}

	public void setActual_serv_amendment_no(String actual_serv_amendment_no) {
		this.actual_serv_amendment_no = actual_serv_amendment_no;
	}

	public String getServ_actual_sl() {
		return serv_actual_sl;
	}

	public void setServ_actual_sl(String serv_actual_sl) {
		this.serv_actual_sl = serv_actual_sl;
	}
    
    
}
