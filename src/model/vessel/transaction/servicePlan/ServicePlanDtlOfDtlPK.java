package model.vessel.transaction.servicePlan;

import java.io.Serializable;

import javax.persistence.Embeddable;


@Embeddable
public class ServicePlanDtlOfDtlPK implements Serializable {
   
	private static final long serialVersionUID = 1L;
	
    private String calinv_vcn;
    
    private String serv_req_id;
    
    private String serv_req_amendment_no;
   
    private String serv_plan_sl;


	public ServicePlanDtlOfDtlPK() {super();}

    public ServicePlanDtlOfDtlPK(String calinv_vcn, String serv_req_id, String serv_req_amendment_no,String serv_plan_sl) {
    	super();
        this.calinv_vcn = calinv_vcn;
        this.serv_req_id = serv_req_id;
        this.serv_req_amendment_no = serv_req_amendment_no;
        this.serv_plan_sl=serv_plan_sl;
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

	public String getServ_plan_sl() {
		return serv_plan_sl;
	}

	public void setServ_plan_sl(String serv_plan_sl) {
		this.serv_plan_sl = serv_plan_sl;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (calinv_vcn != null ? calinv_vcn.hashCode() : 0);
        hash += (serv_req_id != null ? serv_req_id.hashCode() : 0);
        hash += (serv_req_amendment_no != null ? serv_req_amendment_no.hashCode() : 0);
        hash += (serv_plan_sl != null ? serv_plan_sl.hashCode() : 0);
      
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ServicePlanDtlPK)) {
            return false;
        }
        ServicePlanDtlOfDtlPK other = (ServicePlanDtlOfDtlPK) object;
        if ((this.calinv_vcn == null && other.calinv_vcn != null) || (this.calinv_vcn != null && !this.calinv_vcn.equals(other.calinv_vcn))) {
            return false;
        }
        if ((this.serv_req_id == null && other.serv_req_id != null) || (this.serv_req_id != null && !this.serv_req_id.equals(other.serv_req_id))) {
            return false;
        }
        if (this.serv_req_amendment_no != other.serv_req_amendment_no) {
            return false;
        }
        if (this.serv_plan_sl != other.serv_plan_sl) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "P2.VsTdServicePlanPK[ calinv_vcn=" + calinv_vcn + ", serv_req_id=" + serv_req_id + ", serv_req_amendment_no=" + serv_req_amendment_no + " , serv_plan_sl=" + serv_plan_sl + "]";
    }
    
}
