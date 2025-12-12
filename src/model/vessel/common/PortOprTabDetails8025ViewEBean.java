package model.vessel.common;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.calinv.CALINVEBean;

@Entity
@Table(name = "PO_TABDET_8025_VW")
public class PortOprTabDetails8025ViewEBean implements Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private String field_code;
	private String descript;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "field_code",referencedColumnName="purpose_of_visit",insertable = false, updatable = false)
	@Transient private CALINVEBean   calinveBean;
	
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
	public CALINVEBean getCalinveBean() {
		return calinveBean;
	}
	public void setCalinveBean(CALINVEBean calinveBean) {
		this.calinveBean = calinveBean;
	}
	
	
}
