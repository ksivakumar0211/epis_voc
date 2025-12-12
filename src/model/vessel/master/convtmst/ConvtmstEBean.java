package model.vessel.master.convtmst;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.vessel.transaction.outPilotageCrt.IwPilotageCertifEBean;
import model.vessel.transaction.outwardPilotageCertificate.OutwardPilotageCertificateEBean;
import model.vessel.transaction.pilotageCertificateForShifting.PilotageCertificateForShiftingEBean;

@Entity
@Table(name="VS_M_DEPT_CONVTMST") 
public class ConvtmstEBean   implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;
	   
	@Id private String dept_convt_cd; // PK
	
	private String dept_convt_nm;
	private String del_flag;
	private String man_code;
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	//Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "dept_convt_cd")
	@Transient private IwPilotageCertifEBean in;
	
	// Ayan End
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "dept_convt_cd")
	@Transient private OutwardPilotageCertificateEBean out;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "dept_convt_cd")
	@Transient private PilotageCertificateForShiftingEBean pilotshift;
	
	
	public String getDept_convt_cd() {
		return dept_convt_cd;
	}
	public void setDept_convt_cd(String dept_convt_cd) {
		this.dept_convt_cd = dept_convt_cd;
	}
	public String getDept_convt_nm() {
		return dept_convt_nm;
	}
	public void setDept_convt_nm(String dept_convt_nm) {
		this.dept_convt_nm = dept_convt_nm;
	}
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}
	public String getMan_code() {
		return man_code;
	}
	public void setMan_code(String man_code) {
		this.man_code = man_code;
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
	public OutwardPilotageCertificateEBean getOut() {
		return out;
	}
	public void setOut(OutwardPilotageCertificateEBean out) {
		this.out = out;
	}
	public IwPilotageCertifEBean getIn() {
		return in;
	}
	public void setIn(IwPilotageCertifEBean in) {
		this.in = in;
	}
	public PilotageCertificateForShiftingEBean getPilotshift() {
		return pilotshift;
	}
	public void setPilotshift(PilotageCertificateForShiftingEBean pilotshift) {
		this.pilotshift = pilotshift;
	}
	
}