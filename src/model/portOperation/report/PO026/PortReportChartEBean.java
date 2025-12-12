package model.portOperation.report.PO026;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

import model.portOperation.transaction.calinf.CALINFHeaderPk;

@Entity
@IdClass(PortReportChartPk.class)
@Table(name="GN_MD_RPT_NO_DESC_MAPPING")
public class PortReportChartEBean {
	
	private static final long serialVersionUID = 1L;
	
		
	@Id private String report_id;
	@Id private String sub_report_id;
	private String sub_report_desc;
	private String report_path;
	private String module;
	private String report_type;
	
	public String getReport_id() {
		return report_id;
	}
	public void setReport_id(String report_id) {
		this.report_id = report_id;
	}
	public String getSub_report_id() {
		return sub_report_id;
	}
	public void setSub_report_id(String sub_report_id) {
		this.sub_report_id = sub_report_id;
	}
	public String getReport_path() {
		return report_path;
	}
	public void setReport_path(String report_path) {
		this.report_path = report_path;
	}
	public String getModule() {
		return module;
	}
	public void setModule(String module) {
		this.module = module;
	}
	public String getReport_type() {
		return report_type;
	}
	public void setReport_type(String report_type) {
		this.report_type = report_type;
	}
	public String getSub_report_desc() {
		return sub_report_desc;
	}
	public void setSub_report_desc(String sub_report_desc) {
		this.sub_report_desc = sub_report_desc;
	}
	
	
	
}
