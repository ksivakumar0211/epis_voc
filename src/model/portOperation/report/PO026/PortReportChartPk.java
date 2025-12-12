package model.portOperation.report.PO026;

import java.io.Serializable;

public class PortReportChartPk implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String report_id, sub_report_id;
	
	public PortReportChartPk() {
		super();
		// TODO Auto-generated constructor stub
	}
	public PortReportChartPk(String report_id, String sub_report_id) 
	{
		super();
		this.report_id = report_id;		
		this.sub_report_id = sub_report_id;
	}
	
	public int hashCode() {
        return (int) report_id.hashCode() + sub_report_id.hashCode() ;
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof PortReportChartPk)) return false;
        PortReportChartPk pk = (PortReportChartPk) obj;
        return pk.report_id.equals(report_id) && pk.sub_report_id.equals(sub_report_id) ; 
        		
    }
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
	
}
