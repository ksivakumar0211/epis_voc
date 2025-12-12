package model.containerOperations.transaction.jobord;


import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;

import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="CT_JOBORD_VCN_VW")
public class JobordVcnVWEBean implements IAuditEBean, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String calinf_document_number;
	private String vcn;
	private String voyage_number;
	private String imo_number;
	private String call_sign;
	private String country_code;
	private String country_name;
	private String agent_code;
	private String agent_name;
	private String vessel_name;
	
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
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
	public String getCalinf_document_number() {
		return calinf_document_number;
	}
	public void setCalinf_document_number(String calinf_document_number) {
		this.calinf_document_number = calinf_document_number;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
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
	@Override
	public String getCreated_by() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setCreated_by(String created_by) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public String getModified_by() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setModified_by(String modified_by) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public Date getCreated_on() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setCreated_on(Date created_on) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public Date getModified_on() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setModified_on(Date modified_on) {
		// TODO Auto-generated method stub
		
	}
	
	
	

}
