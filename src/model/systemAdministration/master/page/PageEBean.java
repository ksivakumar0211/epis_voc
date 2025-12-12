/*********************************************************************
*
* File Name:				PageEBean.java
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


package model.systemAdministration.master.page;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.systemAdministration.master.accessKey.AccessKeyEBean;
import model.systemAdministration.master.module.ModuleEBean;
import model.systemAdministration.transaction.moduleAllocation.ModuleAllocationEBean;
import model.util.IAuditEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name = "TC_SA_MH_PAGES")
public class PageEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String pageid;
	
	private String module_id;
	private String parentpageid;
	private String pageurl;
	private String morder;
	private String english;
	private String visible;
	private String access_key;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@Transient
	private String moduleDesc,parentPageDesc,accessKeyDesc;
	
	@Transient
	String pageNameWithParentPageDesc; 
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "module_id", insertable = false, updatable = false)
	private ModuleEBean moduleEBean;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "access_key", insertable = false, updatable = false)
	private AccessKeyEBean accessKeyEBean;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "parentpageid", insertable = false, updatable = false)
	private PageEBean pageEBean;
	
	@OneToMany(mappedBy="pageEBean",cascade=CascadeType.ALL)
	private List<ModuleAllocationEBean> moduleAllocationEBean;
	
	public String getPageid() {
		return pageid;
	}
	public void setPageid(String pageid) {
		this.pageid = pageid;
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
	public String getPageurl() {
		return pageurl;
	}
	public void setPageurl(String pageurl) {
		this.pageurl = pageurl;
	}
	public String getMorder() {
		return morder;
	}
	public void setMorder(String morder) {
		this.morder = morder;
	}
	public String getEnglish() {
		return english;
	}
	public void setEnglish(String english) {
		this.english = english;
	}
	public String getVisible() {
		return visible;
	}
	public void setVisible(String visible) {
		this.visible = visible;
	}
	public String getAccess_key() {
		return access_key;
	}
	public void setAccess_key(String access_key) {
		this.access_key = access_key;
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
	public ModuleEBean getModuleEBean() {
		return moduleEBean;
	}
	public void setModuleEBean(ModuleEBean moduleEBean) {
		this.moduleEBean = moduleEBean;
	}
	public String getParentPageDesc() {		
		if(this.pageEBean != null)
		{
			return this.pageEBean.getEnglish();
		}
		return parentPageDesc;
	}
	public void setParentPageDesc(String parentPageDesc) {
		this.parentPageDesc = parentPageDesc;
	}
	public String getAccessKeyDesc() {
		if(this.accessKeyEBean != null)
		{
			return this.accessKeyEBean.getAccess_key_desc();
		}
		return accessKeyDesc;
	}
	public void setAccessKeyDesc(String accessKeyDesc) {
		this.accessKeyDesc = accessKeyDesc;
	}
	public AccessKeyEBean getAccessKeyEBean() {
		return accessKeyEBean;
	}
	public void setAccessKeyEBean(AccessKeyEBean accessKeyEBean) {
		this.accessKeyEBean = accessKeyEBean;
	}
	public PageEBean getPageEBean() {
		return pageEBean;
	}
	public void setPageEBean(PageEBean pageEBean) {
		this.pageEBean = pageEBean;
	}
	public String getPageNameWithParentPageDesc() {
		
		String temp = "";
		if(this.getParentPageDesc() != null)
		{
			temp = this.getParentPageDesc() + ">";
//			return this.getParentPageDesc() + ">" + this.getEnglish();
		}
		if(this.getEnglish() != null)
		{
			temp += this.getEnglish();
		}
		return temp;
//		return pageNameWithParentPageDesc;
	}
	public void setPageNameWithParentPageDesc(String pageNameWithParentPageDesc) {
		this.pageNameWithParentPageDesc = pageNameWithParentPageDesc;
	}
	public List<ModuleAllocationEBean> getModuleAllocationEBean() {
		return moduleAllocationEBean;
	}
	public void setModuleAllocationEBean(
			List<ModuleAllocationEBean> moduleAllocationEBean) {
		this.moduleAllocationEBean = moduleAllocationEBean;
	}
}
