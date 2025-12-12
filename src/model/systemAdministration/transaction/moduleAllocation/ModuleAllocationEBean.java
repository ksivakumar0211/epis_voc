/*********************************************************************
*
* File Name:				ModuleAllocationEBean.java
* Date of Creation:		    17-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.systemAdministration.transaction.moduleAllocation;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.systemAdministration.master.module.ModuleEBean;
import model.systemAdministration.master.page.PageEBean;
import model.systemAdministration.master.user.UserEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(ModuleAllocationPK.class)
@Table(name = "TC_SA_MH_USERMODULE")
public class ModuleAllocationEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String user_id, module_id, parentpageid; /* Composite PK */
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@Transient
	private String userName, moduleDesc, subModuleDesc,loginId;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@ManyToOne
	@JoinColumns(
			{@JoinColumn(name="user_id", insertable=false, updatable=false)}
			)
    private UserEBean usrEBean;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@ManyToOne
	@JoinColumns(
			{@JoinColumn(name="module_id", insertable=false, updatable=false)}
			)
    private ModuleEBean moduleEBean;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@ManyToOne
	@JoinColumns(
			{@JoinColumn(name="parentpageid", insertable=false, updatable=false)}
			)
    private PageEBean pageEBean;

	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	public String getModule_id() {
		return module_id;
	}
	public void setModule_id(String module_id) {
		this.module_id = module_id;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getUserName() {
		if(this.usrEBean != null)
		{
			return this.usrEBean.getUser_name();
		}
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getModuleDesc() {
		if(this.moduleEBean != null)
		{
			return this.moduleEBean.getEnglish();
		}
		return moduleDesc;
	}
	public void setModuleDesc(String moduleDesc) {
		this.moduleDesc = moduleDesc;
	}
	public UserEBean getUsrEBean() {
		return usrEBean;
	}
	public void setUsrEBean(UserEBean usrEBean) {
		this.usrEBean = usrEBean;
	}
	public ModuleEBean getModuleEBean() {
		return moduleEBean;
	}
	public void setModuleEBean(ModuleEBean moduleEBean) {
		this.moduleEBean = moduleEBean;
	}
	public String getParentpageid() {
		return parentpageid;
	}
	public void setParentpageid(String parentpageid) {
		this.parentpageid = parentpageid;
	}
	public String getSubModuleDesc() {
		if(this.pageEBean != null)
		{
			return this.pageEBean.getEnglish();
		}
		return subModuleDesc;
	}
	public void setSubModuleDesc(String subModuleDesc) {
		this.subModuleDesc = subModuleDesc;
	}
	public PageEBean getPageEBean() {
		return pageEBean;
	}
	public void setPageEBean(PageEBean pageEBean) {
		this.pageEBean = pageEBean;
	}
	public String getLoginId() {
		if(this.usrEBean != null)
		{
			return this.usrEBean.getLogin_id();
		}
		return loginId;
	}
	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}
}
