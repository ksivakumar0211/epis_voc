package model.util;

import java.util.Date;

public interface IAuditEBean {
	public String getCreated_by();
	public void setCreated_by(String created_by);
	public String getModified_by();
	public void setModified_by(String modified_by);
	public Date getCreated_on(); 
	public void setCreated_on(Date created_on);
	public Date getModified_on();
	public void setModified_on(Date modified_on);
}
