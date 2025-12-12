package model.portOperation.transaction.igm;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@Table(name="PO_IGM_VCN_VW")
/* Achintya Start - 27012014
 * Type of Change: Add Composite PK Class.
 * Reason for Change: Composite PK (imo_number,voyage_number) required as per Subhabrata Da.
 * Issue ID: CR27JAN14_0207 
 * */
@IdClass(IGMVCNViewPK.class)
public class IgmVCNViewEBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String imo_number;
	private String vessel_no;
	@Id private String voyage_number;
	private String vcn;
	private String call_sign;
	private String calinf_document_number;
	private String country_code;
	private String country_name;
	private String agent_code;
	private String agent_name;
	
	
	/*@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "imo_number")
	@Transient private IGMHeaderEBean igmHdrEBean;

	
	
	public IGMHeaderEBean getIgmHdrEBean() {
		return igmHdrEBean;
	}
	public void setIgmHdrEBean(IGMHeaderEBean igmHdrEBean) {
		this.igmHdrEBean = igmHdrEBean;
	}
	*/
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVoyage_number() {
		return voyage_number;
	}
	public void setVoyage_number(String voyage_number) {
		this.voyage_number = voyage_number;
	}
	public String getImo_number() {
		return imo_number;
	}
	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}
	public String getCall_sign() {
		return call_sign;
	}
	public void setCall_sign(String call_sign) {
		this.call_sign = call_sign;
	}
	public String getCalinf_document_number() {
		return calinf_document_number;
	}
	public void setCalinf_document_number(String calinf_document_number) {
		this.calinf_document_number = calinf_document_number;
	}
	public String getCountry_code() {
		return country_code;
	}
	public void setCountry_code(String country_code) {
		this.country_code = country_code;
	}
	public String getCountry_name() {
		return country_name;
	}
	public void setCountry_name(String country_name) {
		this.country_name = country_name;
	}
	public String getAgent_code() {
		return agent_code;
	}
	public void setAgent_code(String agent_code) {
		this.agent_code = agent_code;
	}
	public String getAgent_name() {
		return agent_name;
	}
	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	
	

}
