package model.vessel.transaction.vesselConversion;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

import java.util.Date;

@Entity
@Table(name="VS_CALINV_VSL_VW")
public class VsCalinvVSLViewEBean  implements Serializable{

	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String vessel_no;
	private String calinv_vcn;
	private String calinv_amendment_number;
	private String mt_mv;
	private String vessel_name;
	private String vessel_type;
	private String party_cd;
	private String party_name;
	private String imo_number;
	@Temporal(TemporalType.TIMESTAMP)
	private Date conv_date;
	@Transient
	private String conv_date_s;
	private String zone_id; //Priyanka added as per instruction of suvashish da @ 03.04.2013//
	
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getMt_mv() {
		return mt_mv;
	}
	public void setMt_mv(String mt_mv) {
		this.mt_mv = mt_mv;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getVessel_type() {
		return vessel_type;
	}
	public void setVessel_type(String vessel_type) {
		this.vessel_type = vessel_type;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getImo_number() {
		return imo_number;
	}
	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}
	public Date getConv_date() {
		return conv_date;
	}
	public void setConv_date(Date conv_date) {
		this.conv_date = conv_date;
	}
	public String getConv_date_s() {
		
		conv_date_s=ModelUtil.dateTimeYYYYToString(conv_date);
		return conv_date_s;
	}
	public void setConv_date_s(String conv_date_s) {
		this.conv_date_s = conv_date_s;
		this.conv_date=ModelUtil.stringToDateTimeYYYY(conv_date_s);
	}
	public String getCalinv_amendment_number() {
		return calinv_amendment_number;
	}
	public void setCalinv_amendment_number(String calinv_amendment_number) {
		this.calinv_amendment_number = calinv_amendment_number;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	
	
}

