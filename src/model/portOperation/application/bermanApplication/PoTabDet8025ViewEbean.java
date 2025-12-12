package model.portOperation.application.bermanApplication;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name = "PO_TABDET_8025_VW")
public class PoTabDet8025ViewEbean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	private String field_code;		
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "field_code")
	@Transient private BermanApplicationHdrEBean bermanApplication;
	
	private String descript;
	
	public String getField_code() {
		return field_code;
	}
	public void setField_code(String field_code) {
		this.field_code = field_code;
	}
	public String getDescript() {
		return descript;
	}
	public void setDescript(String descript) {
		this.descript = descript;
	}
	public BermanApplicationHdrEBean getBermanApplication() {
		return bermanApplication;
	}
	public void setBermanApplication(BermanApplicationHdrEBean bermanApplication) {
		this.bermanApplication = bermanApplication;
	}	
}
