/*********************************************************************
*
* File Name:				AccessKeyEBean.java
* Date of Creation:		    15-MAY-2012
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


package model.systemAdministration.master.accessKey;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.systemAdministration.master.module.ModuleEBean;
import model.systemAdministration.master.page.PageEBean;

@Entity
@Table(name = "TC_M_ACCESS_KEY_MASTER")
public class AccessKeyEBean implements  Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String access_key; // PK
	
	private String master_id;	
	private String access_key_desc;
	private String pageid;
	private String module_id;
	
	@Transient
	private String moduleDesc,status,pageDesc,parentPageID,parentPageDesc,loginId,subModuleId,subModuleDesc;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "module_id", insertable = false, updatable = false)
	private ModuleEBean moduleEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "access_key")
	@Transient private PageEBean pageEBean;
	
	
	@Transient
	private String grantAccessKeyStatus,userId,srlNo,userName,paramPageID,grantAccessChkBox;
	
	/* Required for Role based control - Start */
	@Transient
	private String roleID,roleDesc;
	/* Required for Role based control - End */
	
	public String getAccess_key() {
		return access_key;
	}
	public void setAccess_key(String access_key) {
		this.access_key = access_key;
	}
	public String getMaster_id() {
		return master_id;
	}
	public void setMaster_id(String master_id) {
		this.master_id = master_id;
	}
	public String getAccess_key_desc() {
		return access_key_desc;
	}
	public void setAccess_key_desc(String access_key_desc) {
		this.access_key_desc = access_key_desc;
	}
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
	public String getStatus() {
		if(this.pageid != null)
		{
			return "Used";
		}
		else if(this.pageid == null)
		{
			return "Un-Used";
		}			
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}	
	public String getParentPageID() {
		return parentPageID;
	}
	public void setParentPageID(String parentPageID) {
		this.parentPageID = parentPageID;
	}
	public String getParentPageDesc() {
		return parentPageDesc;
	}
	public void setParentPageDesc(String parentPageDesc) {
		this.parentPageDesc = parentPageDesc;
	}
	public String getPageDesc() {
		return pageDesc;
	}
	public void setPageDesc(String pageDesc) {
		this.pageDesc = pageDesc;
	}
	public PageEBean getPageEBean() {
		return pageEBean;
	}
	public void setPageEBean(PageEBean pageEBean) {
		this.pageEBean = pageEBean;
	}
	
	public String getGrantAccessKeyStatus() {
		if(this.grantAccessKeyStatus != null)
		{
			if(this.grantAccessKeyStatus.equals("0"))
			{
				return "No";
			}
			else if(!(this.grantAccessKeyStatus.equals("0")))
			{
					return "Yes";
			}
			else
			{
				return "...";
			}
		}		
		return grantAccessKeyStatus;
	}
	
	public void setGrantAccessKeyStatus(String grantAccessKeyStatus) {
		this.grantAccessKeyStatus = grantAccessKeyStatus;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getSrlNo() {
		return srlNo;
	}
	public void setSrlNo(String srlNo) {
		this.srlNo = srlNo;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getParamPageID() {
		return paramPageID;
	}
	public void setParamPageID(String paramPageID) {
		this.paramPageID = paramPageID;
	}
	public String getLoginId() {
		return loginId;
	}
	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}
	public String getSubModuleId() {
		return subModuleId;
	}
	public void setSubModuleId(String subModuleId) {
		this.subModuleId = subModuleId;
	}
	public String getSubModuleDesc() {
		return subModuleDesc;
	}
	public void setSubModuleDesc(String subModuleDesc) {
		this.subModuleDesc = subModuleDesc;
	}
	public String getRoleID() {
		return roleID;
	}
	public void setRoleID(String roleID) {
		this.roleID = roleID;
	}
	public String getRoleDesc() {
		return roleDesc;
	}
	public void setRoleDesc(String roleDesc) {
		this.roleDesc = roleDesc;
	}
	public String getGrantAccessChkBox() {
		if(this.grantAccessKeyStatus!=null && this.grantAccessKeyStatus.equals("1"))
		{
			return "<input type=\"checkbox\" name=\"access_right\" value=\""+ this.access_key+ ":" + this.srlNo +"\" checked>";
		}
		else
		{
			return "<input type=\"checkbox\" name=\"access_right\" value=\""+ this.access_key+ ":" + this.srlNo +"\" >";
		}
	}
	
	public void setGrantAccessChkBox(String grantAccessChkBox) {
		this.grantAccessChkBox = grantAccessChkBox;
	}
}
