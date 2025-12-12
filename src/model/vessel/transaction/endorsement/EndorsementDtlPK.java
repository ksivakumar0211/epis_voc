package model.vessel.transaction.endorsement;

import java.io.Serializable;

import javax.persistence.Embeddable;
import javax.persistence.Id;


@Embeddable
public class EndorsementDtlPK implements Serializable {
   
	private static final long serialVersionUID = 1L;
	
    private String calinv_vcn;
    
    private String actual_serv_id;
    
    private String actual_serv_amendment_no;

   
	public EndorsementDtlPK() {super();}

    public EndorsementDtlPK(String calinv_vcn, String actual_serv_id, String actual_serv_amendment_no) {
    	super();
        this.calinv_vcn = calinv_vcn;
        this.actual_serv_id = actual_serv_id;
        this.actual_serv_amendment_no = actual_serv_amendment_no;
    }

    
  
    public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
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

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (calinv_vcn != null ? calinv_vcn.hashCode() : 0);
        hash += (actual_serv_id != null ? actual_serv_id.hashCode() : 0);
        hash += (actual_serv_amendment_no != null ? actual_serv_amendment_no.hashCode() : 0);
      
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof EndorsementDtlPK)) {
            return false;
        }
        EndorsementDtlPK other = (EndorsementDtlPK) object;
        if ((this.calinv_vcn == null && other.calinv_vcn != null) || (this.calinv_vcn != null && !this.calinv_vcn.equals(other.calinv_vcn))) {
            return false;
        }
        if ((this.actual_serv_id == null && other.actual_serv_id != null) || (this.actual_serv_id != null && !this.actual_serv_id.equals(other.actual_serv_id))) {
            return false;
        }
        if (this.actual_serv_amendment_no != other.actual_serv_amendment_no) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "P2.VsTdServicePlanPK[ calinv_vcn=" + calinv_vcn + ", actual_serv_id=" + actual_serv_id + ", actual_serv_amendment_no=" + actual_serv_amendment_no + " ]";
    }
    
}
