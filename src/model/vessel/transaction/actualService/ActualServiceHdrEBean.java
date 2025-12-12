package model.vessel.transaction.actualService;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;



public class ActualServiceHdrEBean implements Serializable,IAuditEBean {
    private static final long serialVersionUID = 1L;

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