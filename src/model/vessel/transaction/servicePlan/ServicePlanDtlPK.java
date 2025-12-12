package model.vessel.transaction.servicePlan;

import java.io.Serializable;

import javax.persistence.Embeddable;


@Embeddable
public class ServicePlanDtlPK implements Serializable {
   
	private static final long serialVersionUID = 1L;
	
    private String calinv_vcn;
    
    private String serv_req_id;
    
    private String serv_req_amendment_no;


	public ServicePlanDtlPK() {super();}

    public ServicePlanDtlPK(String calinv_vcn, String serv_req_id, String serv_req_amendment_no) {
    	super();
        this.calinv_vcn = calinv_vcn;
        this.serv_req_id = serv_req_id;
        this.serv_req_amendment_no = serv_req_amendment_no;
    }

    
  
    public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}

	public String getServ_req_id() {
		return serv_req_id;
	}

	public void setServ_req_id(String serv_req_id) {
		this.serv_req_id = serv_req_id;
	}

	public String getServ_req_amendment_no() {
		return serv_req_amendment_no;
	}

	public void setServ_req_amendment_no(String serv_req_amendment_no) {
		this.serv_req_amendment_no = serv_req_amendment_no;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (calinv_vcn != null ? calinv_vcn.hashCode() : 0);
        hash += (serv_req_id != null ? serv_req_id.hashCode() : 0);
        hash += (serv_req_amendment_no != null ? serv_req_amendment_no.hashCode() : 0);
      
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ServicePlanDtlPK)) {
            return false;
        }
        ServicePlanDtlPK other = (ServicePlanDtlPK) object;
        if ((this.calinv_vcn == null && other.calinv_vcn != null) || (this.calinv_vcn != null && !this.calinv_vcn.equals(other.calinv_vcn))) {
            return false;
        }
        if ((this.serv_req_id == null && other.serv_req_id != null) || (this.serv_req_id != null && !this.serv_req_id.equals(other.serv_req_id))) {
            return false;
        }
        if (this.serv_req_amendment_no != other.serv_req_amendment_no) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "P2.VsTdServicePlanPK[ calinv_vcn=" + calinv_vcn + ", serv_req_id=" + serv_req_id + ", serv_req_amendment_no=" + serv_req_amendment_no + " ]";
    }
    
}
