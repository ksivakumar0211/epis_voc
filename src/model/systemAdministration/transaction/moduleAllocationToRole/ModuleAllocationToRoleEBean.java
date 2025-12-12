/*********************************************************************
*
* File Name:				ModuleAllocationToRoleEBean.java
* Date of Creation:		    23-MAR-2013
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

package model.systemAdministration.transaction.moduleAllocationToRole;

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

import model.systemAdministration.master.module.ModuleEBean;
import model.systemAdministration.master.page.PageEBean;
import model.systemAdministration.transaction.roleCreation.RoleEBean;
import model.util.IAuditEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(ModuleAllocationToRolePK.class)
@Table(name = "TC_SA_MH_ROLEMODULE")
public class ModuleAllocationToRoleEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String role_id, module_id, parentpageid; // Composite PK.
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String active_flag;
	
	//NON-DB Field	
	@Transient
	private String roleDesc, moduleDesc, subModuleDesc;	
	
	@NotFound(action = NotFoundAction.IGNORE)
	@ManyToOne
	@JoinColumns(
			{@JoinColumn(name="role_id", insertable=false, updatable=false)}
				)
    private RoleEBean roleEBean;
	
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

	
	public String getRole_id() {
		return role_id;
	}
	public void setRole_id(String role_id) {
		this.role_id = role_id;
	}
	public String getModule_id() {
		return module_id;
	}
	public void setModule_id(String module_id) {
		this.module_id = module_id;
	}
	public String getParentpageid() {
		return parentpageid;
	}
	public void setParentpageid(String parentpageid) {
		this.parentpageid = parentpageid;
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
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	
	public String getRoleDesc() {
		if(this.roleEBean != null)
		{
			return this.roleEBean.getRole_desc();
		}		
		return roleDesc;
	}
	public void setRoleDesc(String roleDesc) {
		this.roleDesc = roleDesc;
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
	public RoleEBean getRoleEBean() {
		return roleEBean;
	}
	public void setRoleEBean(RoleEBean roleEBean) {
		this.roleEBean = roleEBean;
	}
	public ModuleEBean getModuleEBean() {
		return moduleEBean;
	}
	public void setModuleEBean(ModuleEBean moduleEBean) {
		this.moduleEBean = moduleEBean;
	}
	public PageEBean getPageEBean() {
		return pageEBean;
	}
	public void setPageEBean(PageEBean pageEBean) {
		this.pageEBean = pageEBean;
	}
}
