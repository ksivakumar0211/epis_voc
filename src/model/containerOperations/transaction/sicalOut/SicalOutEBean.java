package model.containerOperations.transaction.sicalOut;

import java.io.File;
import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;


@Entity
@Table(name = "CT_T_CTO_ST")
public class SicalOutEBean implements  Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String cto_srl_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date tran_date;
	@Transient private String tran_date_s;
	
	private String container_no;
	private String container_size;
	private String loading_status;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sical_out_date_time;
	@Transient private String sical_out_date_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sical_landing_date_time;
	@Transient private String sical_landing_date_time_s;
	
	
	private String sical_voyage_no;
	private String sical_vessel_name;
	private String sical_line_code;
	private String sical_line_name;
	private String sical_vessel_no;
	private String sical_agent_code;
	private String sical_agent_name;
	
	// For File Upload : Start
	
	@Transient private String path_msg;
	@Transient private File path;
	@Transient private String pathContentType;
	@Transient private String pathFileName;
	@Transient private String path_file;
	
	// For File Upload : End
	
	/* Achintya Start - 17012013 
	 * Reason: To sync with DB and to create a Drop Down in page. */
	private String terminal_operator;
	
	/* Achintya End - 17012013 */
	
	/* Achintya Start - 23022013 
	 * Reason: Added new attributes to sync with DB; DB altered by Supratim Da */	
	private String imp_exp_trns;
	private String foreign_coastal_flag;
	/* Achintya End - 23022013 */
	
	
	public String getCto_srl_no() {
		return cto_srl_no;
	}
	public void setCto_srl_no(String cto_srl_no) {
		this.cto_srl_no = cto_srl_no;
	}
	public Date getTran_date() {
		return tran_date;
	}
	public void setTran_date(Date tran_date) {
		this.tran_date = tran_date;
	}
	public String getTran_date_s() {
		tran_date_s=ModelUtil.dateTimeYYYYToString(this.tran_date);
		return tran_date_s;
	}
	public void setTran_date_s(String tran_date_s) {
		this.tran_date_s = tran_date_s;
		this.tran_date=ModelUtil.stringToDateTimeYYYY(tran_date_s);
	}
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	public String getContainer_size() {
		return container_size;
	}
	public void setContainer_size(String container_size) {
		this.container_size = container_size;
	}
	public String getLoading_status() {
		return loading_status;
	}
	public void setLoading_status(String loading_status) {
		this.loading_status = loading_status;
	}
	public Date getSical_out_date_time() {
		return sical_out_date_time;
	}
	public void setSical_out_date_time(Date sical_out_date_time) {
		this.sical_out_date_time = sical_out_date_time;
	}
	public String getSical_out_date_time_s() {
		sical_out_date_time_s=ModelUtil.dateTimeYYYYToString(this.sical_out_date_time);
		return sical_out_date_time_s;
	}
	public void setSical_out_date_time_s(String sical_out_date_time_s) {
		this.sical_out_date_time_s = sical_out_date_time_s;
		this.sical_out_date_time=ModelUtil.stringToDateTimeYYYY(sical_out_date_time_s);
	}
	public Date getSical_landing_date_time() {
		return sical_landing_date_time;
	}
	public void setSical_landing_date_time(Date sical_landing_date_time) {
		this.sical_landing_date_time = sical_landing_date_time;
	}
	public String getSical_landing_date_time_s() {
		sical_landing_date_time_s=ModelUtil.dateTimeYYYYToString(this.sical_landing_date_time);
		return sical_landing_date_time_s;
	}
	public void setSical_landing_date_time_s(String sical_landing_date_time_s) {
		this.sical_landing_date_time_s = sical_landing_date_time_s;
		this.sical_landing_date_time=ModelUtil.stringToDateTimeYYYY(sical_landing_date_time_s);
	}
	public String getSical_voyage_no() {
		return sical_voyage_no;
	}
	public void setSical_voyage_no(String sical_voyage_no) {
		this.sical_voyage_no = sical_voyage_no;
	}
	public String getSical_vessel_name() {
		return sical_vessel_name;
	}
	public void setSical_vessel_name(String sical_vessel_name) {
		this.sical_vessel_name = sical_vessel_name;
	}
	public String getSical_line_code() {
		return sical_line_code;
	}
	public void setSical_line_code(String sical_line_code) {
		this.sical_line_code = sical_line_code;
	}
	public String getSical_line_name() {
		return sical_line_name;
	}
	public void setSical_line_name(String sical_line_name) {
		this.sical_line_name = sical_line_name;
	}
	public String getSical_vessel_no() {
		return sical_vessel_no;
	}
	public void setSical_vessel_no(String sical_vessel_no) {
		this.sical_vessel_no = sical_vessel_no;
	}
	public String getSical_agent_code() {
		return sical_agent_code;
	}
	public void setSical_agent_code(String sical_agent_code) {
		this.sical_agent_code = sical_agent_code;
	}
	public String getSical_agent_name() {
		return sical_agent_name;
	}
	public void setSical_agent_name(String sical_agent_name) {
		this.sical_agent_name = sical_agent_name;
	}
	public String getPath_msg() {
		return path_msg;
	}
	public void setPath_msg(String path_msg) {
		this.path_msg = path_msg;
	}
	public File getPath() {
		return path;
	}
	public void setPath(File path) {
		this.path = path;
	}
	public String getPathContentType() {
		return pathContentType;
	}
	public void setPathContentType(String pathContentType) {
		this.pathContentType = pathContentType;
	}
	public String getPathFileName() {
		return pathFileName;
	}
	public void setPathFileName(String pathFileName) {
		this.pathFileName = pathFileName;
	}
	public String getPath_file() {
		return path_file;
	}
	public void setPath_file(String path_file) {
		this.path_file = path_file;
	}
	public String getTerminal_operator() {
		return terminal_operator;
	}
	public void setTerminal_operator(String terminal_operator) {
		this.terminal_operator = terminal_operator;
	}
	public String getImp_exp_trns() {
		return imp_exp_trns;
	}
	public void setImp_exp_trns(String imp_exp_trns) {
		this.imp_exp_trns = imp_exp_trns;
	}
	public String getForeign_coastal_flag() {
		return foreign_coastal_flag;
	}
	public void setForeign_coastal_flag(String foreign_coastal_flag) {
		this.foreign_coastal_flag = foreign_coastal_flag;
	}
	
}
