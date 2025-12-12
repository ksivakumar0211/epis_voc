package model.equipment.transaction.refund;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.vessel.transaction.servicePlan.ServicePlanHdrEBean;
@Entity
@IdClass(RefundDtlPK.class)
@Table(name="EQ_TD_REFUND")
public class RefundDtlEBean implements Serializable,IAuditEBean {
    private static final long serialVersionUID = 1L;
	@Id
	private String refund_no;
	@Id
	private String eq_hire_assm_id; 
	private String cfs_no;
	private String vcn; 
	private String refund_amt;
	private String refund_ser_tax;
	private String refunded;
	
	  private String created_by;
	  @Temporal(TemporalType.TIMESTAMP)
	  private Date created_on;
	  private String modified_by;
	  @Temporal(TemporalType.TIMESTAMP)
	  private Date modified_on;
	  @Transient
	  private String vessel_name,vessel_no;
	  
	  @ManyToOne
		@JoinColumn(name = "refund_no", insertable = false, updatable = false)
		private RefundHdrEBean refundHdrEBean;
	  
	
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
	public String getCfs_no() {
		return cfs_no;
	}
	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getRefund_amt() {
		return refund_amt;
	}
	public void setRefund_amt(String refund_amt) {
		this.refund_amt = refund_amt;
	}
	public String getRefund_ser_tax() {
		return refund_ser_tax;
	}
	public void setRefund_ser_tax(String refund_ser_tax) {
		this.refund_ser_tax = refund_ser_tax;
	}
	public String getRefunded() {
		return refunded;
	}
	public void setRefunded(String refunded) {
		this.refunded = refunded;
	} 
	
	 
	

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public RefundHdrEBean getRefundHdrEBean() {
		return refundHdrEBean;
	}
	public void setRefundHdrEBean(RefundHdrEBean refundHdrEBean) {
		this.refundHdrEBean = refundHdrEBean;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	
	
}
