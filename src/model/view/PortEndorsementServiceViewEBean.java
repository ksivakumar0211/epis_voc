package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.portEndorsement.PortEndorsementHeaderEBean;

@Entity
@Table(name="PO_SERVICE_VW195")
public class PortEndorsementServiceViewEBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String service_cd; 
	private String service_desc;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "service_cd")
	@Transient private PortEndorsementHeaderEBean endorsement;
	
	public String getService_cd() {
		return service_cd;
	}
	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}
	public String getService_desc() {
		return service_desc;
	}
	public void setService_desc(String service_desc) {
		this.service_desc = service_desc;
	}
	public PortEndorsementHeaderEBean getEndorsement() {
		return endorsement;
	}
	public void setEndorsement(PortEndorsementHeaderEBean endorsement) {
		this.endorsement = endorsement;
	}

}
