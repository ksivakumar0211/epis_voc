package model.chlp.transaction.incentive;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

public class IncentivePK implements Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String vcn; 
	private String emp_no; 
	
	@Temporal(TemporalType.DATE)
	private Date incentive_dt;
	
	private String stevedor_agent; 
	private String cargo; 

	public IncentivePK() {
		super();
		// TODO Auto-generated constructor stub
	}

	public IncentivePK(String vcn, String emp_no, Date incentive_dt,String stevedor_agent,String cargo) {
		super();
		this.vcn = vcn;
		this.emp_no = emp_no;
		this.incentive_dt = incentive_dt;
		this.stevedor_agent = stevedor_agent;
		this.cargo = cargo;
	}

	public int hashCode() {
        return (int) vcn.hashCode() + emp_no.hashCode() + incentive_dt.hashCode() + stevedor_agent.hashCode() + cargo.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof IncentivePK)) return false;
        IncentivePK pk = (IncentivePK) obj;
        
        return pk.vcn.equals(vcn) && pk.emp_no.equals(emp_no) && pk.incentive_dt.equals(incentive_dt) && pk.stevedor_agent.equals(stevedor_agent) && pk.cargo.equals(cargo);
    }
	
	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getEmp_no() {
		return emp_no;
	}

	public void setEmp_no(String emp_no) {
		this.emp_no = emp_no;
	}

	public Date getIncentive_dt() {
		return incentive_dt;
	}

	public void setIncentive_dt(Date incentive_dt) {
		this.incentive_dt = incentive_dt;
	}

	public String getStevedor_agent() {
		return stevedor_agent;
	}

	public void setStevedor_agent(String stevedor_agent) {
		this.stevedor_agent = stevedor_agent;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
}
