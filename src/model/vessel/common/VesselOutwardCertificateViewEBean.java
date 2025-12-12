package model.vessel.common;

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

import model.util.ModelUtil;
import model.vessel.transaction.outwardPilotageCertificate.OutwardPilotageCertificateEBean;
import model.vessel.transaction.pilotageCertificateForShifting.PilotageCertificateForShiftingEBean;

@Entity
@Table(name = "VS_OW_PILOTAGE_CERTF_VW")
public class VesselOutwardCertificateViewEBean implements Serializable{
	 
		private static final long serialVersionUID = 1L;

		@Id
	    private String vessel_no;//PK
		
	    private String loc_cd_from;
	    private String loc_cd_to;
	    private String loc_from_name;
	    private String loc_to_name;
	    private String captain_name;
	    private String clr_certfno;
	    private String shifting_sl_no;
	    
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date clr_certfdt;
	    @Transient private String clr_certfdt_s;
	    
	    @OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "vessel_no")
  		@Transient private OutwardPilotageCertificateEBean outPilotCertEBean;
	    
	    @OneToOne(cascade = CascadeType.ALL)
  		@JoinColumn(name = "vessel_no")
  		@Transient private PilotageCertificateForShiftingEBean pilotCertForShiftingEBean;
	    
		public String getVessel_no() {
			return vessel_no;
		}
		public void setVessel_no(String vessel_no) {
			this.vessel_no = vessel_no;
		}
		public String getLoc_cd_from() {
			return loc_cd_from;
		}
		public void setLoc_cd_from(String loc_cd_from) {
			this.loc_cd_from = loc_cd_from;
		}
		public String getLoc_cd_to() {
			return loc_cd_to;
		}
		public void setLoc_cd_to(String loc_cd_to) {
			this.loc_cd_to = loc_cd_to;
		}
		public String getCaptain_name() {
			return captain_name;
		}
		public void setCaptain_name(String captain_name) {
			this.captain_name = captain_name;
		}
		public String getLoc_from_name() {
			return loc_from_name;
		}
		public void setLoc_from_name(String loc_from_name) {
			this.loc_from_name = loc_from_name;
		}
		public String getLoc_to_name() {
			return loc_to_name;
		}
		public void setLoc_to_name(String loc_to_name) {
			this.loc_to_name = loc_to_name;
		}
		public OutwardPilotageCertificateEBean getOutPilotCertEBean() {
			return outPilotCertEBean;
		}
		public void setOutPilotCertEBean(
				OutwardPilotageCertificateEBean outPilotCertEBean) {
			this.outPilotCertEBean = outPilotCertEBean;
		}
		public PilotageCertificateForShiftingEBean getPilotCertForShiftingEBean() {
			return pilotCertForShiftingEBean;
		}
		public void setPilotCertForShiftingEBean(
				PilotageCertificateForShiftingEBean pilotCertForShiftingEBean) {
			this.pilotCertForShiftingEBean = pilotCertForShiftingEBean;
		}
		public String getClr_certfno() {
			return clr_certfno;
		}
		public void setClr_certfno(String clr_certfno) {
			this.clr_certfno = clr_certfno;
		}
		public Date getClr_certfdt() {
			return clr_certfdt;
		}
		public void setClr_certfdt(Date clr_certfdt) {
			this.clr_certfdt = clr_certfdt;
		}
		public String getClr_certfdt_s() {
			clr_certfdt_s=ModelUtil.dateTimeYYYYToString(this.clr_certfdt);
			return clr_certfdt_s;
		}
		public void setClr_certfdt_s(String clr_certfdt_s) {
			this.clr_certfdt_s = clr_certfdt_s;
			this.clr_certfdt=ModelUtil.stringToDateTimeYYYY(clr_certfdt_s);
		}
		public String getShifting_sl_no() {
			return shifting_sl_no;
		}
		public void setShifting_sl_no(String shifting_sl_no) {
			this.shifting_sl_no = shifting_sl_no;
		}
}
