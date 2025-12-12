package model.vessel.transaction.vesselEndorsement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;



@Entity
@IdClass(VesselBillInternalCalculationPK.class)
@Table(name="VS_T_BILL_INTERNAL_CALC")
public class VesselBillInternalCalculationEBean implements  Serializable{
	
	private static final long serialVersionUID = 1L;

	@Id private String imo_number; 
	@Id private String service_type_cd; 
	@Id private String entry_sl_no; 
	private String calinv_vcn; 
	private String vessel_no; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date anchorage_dt; 
	private String vsl_type_cd; 
	private String status_foreign_coastal; 
	private String ballast_re_unship_flag;
	
	@Transient
	private String anchorage_dt_s;
	
	public String getImo_number() {
		return imo_number;
	}
	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}
	public String getService_type_cd() {
		return service_type_cd;
	}
	public void setService_type_cd(String service_type_cd) {
		this.service_type_cd = service_type_cd;
	}
	public String getEntry_sl_no() {
		return entry_sl_no;
	}
	public void setEntry_sl_no(String entry_sl_no) {
		this.entry_sl_no = entry_sl_no;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public Date getAnchorage_dt() {
		return anchorage_dt;
	}
	public void setAnchorage_dt(Date anchorage_dt) {
		this.anchorage_dt = anchorage_dt;
	}
	public String getVsl_type_cd() {
		return vsl_type_cd;
	}
	public void setVsl_type_cd(String vsl_type_cd) {
		this.vsl_type_cd = vsl_type_cd;
	}
	public String getStatus_foreign_coastal() {
		return status_foreign_coastal;
	}
	public void setStatus_foreign_coastal(String status_foreign_coastal) {
		this.status_foreign_coastal = status_foreign_coastal;
	}
	public String getBallast_re_unship_flag() {
		return ballast_re_unship_flag;
	}
	public void setBallast_re_unship_flag(String ballast_re_unship_flag) {
		this.ballast_re_unship_flag = ballast_re_unship_flag;
	}
	
	public String getAnchorage_dt_s() {
		anchorage_dt_s=ModelUtil.dateTimeYYYYToString(this.anchorage_dt);
		return anchorage_dt_s;
	}
	public void setAnchorage_dt_s(String anchorage_dt_s) {
		this.anchorage_dt_s = anchorage_dt_s;
		this.anchorage_dt=ModelUtil.stringToDateTimeYYYY(anchorage_dt_s);
	}
	
}
