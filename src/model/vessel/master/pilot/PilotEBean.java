/*********************************************************************
*
* File Name:				PilotEBean.java
* Date of Creation:		    20-APR-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.vessel.master.pilot;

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
import model.vessel.transaction.outwardPilotageCertificate.OutwardPilotageCertificateEBean;
import model.vessel.transaction.pilotageCertificateForShifting.PilotageCertificateForShiftingEBean;

@Entity
@Table(name="VS_M_PILOT") 
public class PilotEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String pilot_cd ; // PK
	
	private String pilot_nm;
	
	private String del_flag;
	
	/* Added By Sumoy */
	
	private String man_pilot_cd;
	private String ipa_pilot_cd;
	
	/* Added By Sumoy */
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String man_code; //Priyanka Added
	@Transient private String pilotCdAbb; //Priyanka Added

	// Priyanka Starts 
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "pilot_cd",referencedColumnName="pilot_cd")
	@Transient private OutwardPilotageCertificateEBean out;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "pilot_cd",referencedColumnName="addnl_pilot_cd")
	@Transient private OutwardPilotageCertificateEBean outForAddlPilot;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "pilot_cd")
	@Transient private PilotageCertificateForShiftingEBean pilotShift;
	// Priyanka ends 
	
	//Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "pilot_cd")
	@Transient private OutwardPilotageCertificateEBean addiOut;
	
	// Ayan End
	
	@Transient
	private String delFlagDesc;
	
	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	

	public String getPilot_cd() {
		return pilot_cd;
	}

	public void setPilot_cd(String pilot_cd) {
		this.pilot_cd = pilot_cd;
	}

	public String getPilot_nm() {
		return pilot_nm;
	}

	public void setPilot_nm(String pilot_nm) {
		this.pilot_nm = pilot_nm;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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

	public String getMan_code() {
		return man_code;
	}

	public void setMan_code(String man_code) {
		this.man_code = man_code;
	}

	public OutwardPilotageCertificateEBean getOut() {
		return out;
	}

	public void setOut(OutwardPilotageCertificateEBean out) {
		this.out = out;
	}

	public PilotageCertificateForShiftingEBean getPilotShift() {
		return pilotShift;
	}

	public void setPilotShift(PilotageCertificateForShiftingEBean pilotShift) {
		this.pilotShift = pilotShift;
	}

	public String getPilotCdAbb() {
		if(this.man_code!=null)
		{
			return this.man_code.substring(0,1);
		}
		return pilotCdAbb;
	}

	public void setPilotCdAbb(String pilotCdAbb) {
		this.pilotCdAbb = pilotCdAbb;
	}

	public OutwardPilotageCertificateEBean getAddiOut() {
		return addiOut;
	}

	public void setAddiOut(OutwardPilotageCertificateEBean addiOut) {
		this.addiOut = addiOut;
	}

	public OutwardPilotageCertificateEBean getOutForAddlPilot() {
		return outForAddlPilot;
	}

	public void setOutForAddlPilot(OutwardPilotageCertificateEBean outForAddlPilot) {
		this.outForAddlPilot = outForAddlPilot;
	}

	/* Added By Sumoy */
	
	public String getMan_pilot_cd() {
		return man_pilot_cd;
	}

	public void setMan_pilot_cd(String man_pilot_cd) {
		this.man_pilot_cd = man_pilot_cd;
	}

	public String getIpa_pilot_cd() {
		return ipa_pilot_cd;
	}

	public void setIpa_pilot_cd(String ipa_pilot_cd) {
		this.ipa_pilot_cd = ipa_pilot_cd;
	}

	/* Added By Sumoy */
	
	
}
