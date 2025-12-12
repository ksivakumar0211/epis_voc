package model.equipment.transaction.refund;

import java.io.Serializable;

import javax.persistence.Embeddable;


@Embeddable
public class RefundDtlPK implements Serializable {
   
	private static final long serialVersionUID = 1L;
	
	
	private String refund_no;
	
	private String eq_hire_assm_id; 


	public RefundDtlPK() {super();}

    public RefundDtlPK(String refund_no,String eq_hire_assm_id) {
    	super();
        this.refund_no = refund_no;
        this.eq_hire_assm_id = eq_hire_assm_id;
    }

    
  
	public String getRefund_no() {
		return refund_no;
	}

	public void setRefund_no(String refund_no) {
		this.refund_no = refund_no;
	}

	public String getEq_hire_assm_id() {
		return eq_hire_assm_id;
	}

	public void setEq_hire_assm_id(String eq_hire_assm_id) {
		this.eq_hire_assm_id = eq_hire_assm_id;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (refund_no != null ? refund_no.hashCode() : 0);
        hash += (eq_hire_assm_id != null ? eq_hire_assm_id.hashCode() : 0);
      
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RefundDtlPK)) {
            return false;
        }
        RefundDtlPK other = (RefundDtlPK) object;
        if ((this.refund_no == null && other.refund_no != null) || (this.refund_no != null && !this.refund_no.equals(other.refund_no))) {
            return false;
        }
        if ((this.eq_hire_assm_id == null && other.eq_hire_assm_id != null) || (this.eq_hire_assm_id != null && !this.eq_hire_assm_id.equals(other.eq_hire_assm_id))) {
            return false;
        }
        
        return true;
    }

    @Override
    public String toString() {
        return "P2.RefundDtlPK[ refund_no=" + refund_no + ", eq_hire_assm_id=" + eq_hire_assm_id + " ]";
    }
    
}
