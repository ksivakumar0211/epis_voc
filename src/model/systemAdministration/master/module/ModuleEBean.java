/*********************************************************************
*
* File Name:				ModuleEBean.java
* Date of Creation:		    18-MAY-2012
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


package model.systemAdministration.master.module;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.systemAdministration.master.accessKey.AccessKeyEBean;
import model.systemAdministration.master.page.PageEBean;
import model.systemAdministration.transaction.moduleAllocation.ModuleAllocationEBean;


@Entity
@Table(name = "TC_SA_MH_MODULES")
public class ModuleEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String module_id;
	
	private String english;
	private String morder;
	private String murl;
	private String malay;
	private String visibility;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "module_id")
	@Transient private PageEBean pageEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "module_id")
	@Transient private AccessKeyEBean accessKeyEBean;
	
	@OneToMany(mappedBy="moduleEBean",cascade=CascadeType.ALL)
	private List<ModuleAllocationEBean> moduleAllocationEBean;
	
	public String getModule_id() {
		return module_id;
	}
	public void setModule_id(String module_id) {
		this.module_id = module_id;
	}
	public String getEnglish() {
		return english;
	}
	public void setEnglish(String english) {
		this.english = english;
	}
	public String getMorder() {
		return morder;
	}
	public void setMorder(String morder) {
		this.morder = morder;
	}
	public String getMurl() {
		return murl;
	}
	public void setMurl(String murl) {
		this.murl = murl;
	}
	public String getMalay() {
		return malay;
	}
	public void setMalay(String malay) {
		this.malay = malay;
	}
	public String getVisibility() {
		return visibility;
	}
	public void setVisibility(String visibility) {
		this.visibility = visibility;
	}
	public PageEBean getPageEBean() {
		return pageEBean;
	}
	public void setPageEBean(PageEBean pageEBean) {
		this.pageEBean = pageEBean;
	}
	public AccessKeyEBean getAccessKeyEBean() {
		return accessKeyEBean;
	}
	public void setAccessKeyEBean(AccessKeyEBean accessKeyEBean) {
		this.accessKeyEBean = accessKeyEBean;
	}
	public List<ModuleAllocationEBean> getModuleAllocationEBean() {
		return moduleAllocationEBean;
	}
	public void setModuleAllocationEBean(
			List<ModuleAllocationEBean> moduleAllocationEBean) {
		this.moduleAllocationEBean = moduleAllocationEBean;
	}
	
}
