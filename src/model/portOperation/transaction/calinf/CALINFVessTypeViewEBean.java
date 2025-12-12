package model.portOperation.transaction.calinf;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="PO_CALINF_VESSTYPE_VW")
public class CALINFVessTypeViewEBean  implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String imo_number; 		
	private String vessel_type_code;
	private String pcs_vsl_type_cd;
	private String vessel_name;
	private String call_sign;
	private String vsl_type_name;				// field added in VIew on 18.10.2012.
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "imo_number")
	@Transient private CALINFHeaderEBean calinfHeaderEBeanForVesselType;	
	
	public CALINFHeaderEBean getCalinfHeaderEBeanForVesselType() {
		return calinfHeaderEBeanForVesselType;
	}
	public void setCalinfHeaderEBeanForVesselType(
			CALINFHeaderEBean calinfHeaderEBeanForVesselType) {
		this.calinfHeaderEBeanForVesselType = calinfHeaderEBeanForVesselType;
	}
	
	public String getImo_number() {
		return imo_number;
	}
	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}
	public String getVessel_type_code() {
		return vessel_type_code;
	}
	public void setVessel_type_code(String vessel_type_code) {
		this.vessel_type_code = vessel_type_code;
	}
	public String getPcs_vsl_type_cd() {
		return pcs_vsl_type_cd;
	}
	public void setPcs_vsl_type_cd(String pcs_vsl_type_cd) {
		this.pcs_vsl_type_cd = pcs_vsl_type_cd;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getCall_sign() {
		return call_sign;
	}
	public void setCall_sign(String call_sign) {
		this.call_sign = call_sign;
	}
	public String getVsl_type_name() {
		return vsl_type_name;
	}
	public void setVsl_type_name(String vsl_type_name) {
		this.vsl_type_name = vsl_type_name;
	}
	
	
			
}
