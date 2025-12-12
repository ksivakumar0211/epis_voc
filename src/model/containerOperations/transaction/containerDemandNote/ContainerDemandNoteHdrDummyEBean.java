package model.containerOperations.transaction.containerDemandNote;

import java.io.Serializable;
import java.util.Date;

import model.util.ModelUtil;


public class ContainerDemandNoteHdrDummyEBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	Date bill_date;
	String bill_date_s;
	Date period_date;
	String period_date_s;
	String process_for;
	String processForDesc;
	String month;
	String monthDesc;
	String year;
	String yearDesc;
	Date start_date;
	String start_date_s;
	String availability_of_agent;
	String availabilityOfAgentDesc;
	String totalNoOfCont;
	String period;
	
	public String getPeriod() {
		return period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}
	public Date getPeriod_date() {
		return period_date;
	}
	public void setPeriod_date(Date period_date) {
		this.period_date = period_date;
	}
	public String getProcess_for() {
		return process_for;
	}
	public void setProcess_for(String process_for) {
		this.process_for = process_for;
	}
	public String getProcessForDesc() {
		return processForDesc;
	}
	public void setProcessForDesc(String processForDesc) {
		this.processForDesc = processForDesc;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getMonthDesc() {
		return monthDesc;
	}
	public void setMonthDesc(String monthDesc) {
		this.monthDesc = monthDesc;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getYearDesc() {
		return yearDesc;
	}
	public void setYearDesc(String yearDesc) {
		this.yearDesc = yearDesc;
	}
	public String getBill_date_s() {
		bill_date_s=ModelUtil.dateYYYYToString(this.bill_date);
		return bill_date_s;
	}
	public void setBill_date_s(String bill_date_s) {
		this.bill_date_s = bill_date_s;
		this.bill_date=ModelUtil.stringToDateYYYY(bill_date_s);
	}
	public String getPeriod_date_s() {
		period_date_s=ModelUtil.dateYYYYToString(this.period_date);
		return period_date_s;
	}
	public void setPeriod_date_s(String period_date_s) {
		this.period_date_s = period_date_s;
		this.period_date=ModelUtil.stringToDateYYYY(period_date_s);
	}
	public Date getStart_date() {
		return start_date;
	}
	public void setStart_date(Date start_date) {
		this.start_date = start_date;
	}
	public String getStart_date_s() {
		start_date_s=ModelUtil.dateYYYYToString(this.start_date);
		return start_date_s;
	}
	public void setStart_date_s(String start_date_s) {
		this.start_date_s = start_date_s;
		this.start_date=ModelUtil.stringToDateYYYY(start_date_s);
	}
	public Date getBill_date() {
		return bill_date;
	}
	public void setBill_date(Date bill_date) {
		this.bill_date = bill_date;
	}
	public String getAvailability_of_agent() {
		return availability_of_agent;
	}
	public void setAvailability_of_agent(String availability_of_agent) {
		this.availability_of_agent = availability_of_agent;
	}
	public String getAvailabilityOfAgentDesc() {
		return availabilityOfAgentDesc;
	}
	public void setAvailabilityOfAgentDesc(String availabilityOfAgentDesc) {
		this.availabilityOfAgentDesc = availabilityOfAgentDesc;
	}
	public String getTotalNoOfCont() {
		return totalNoOfCont;
	}
	public void setTotalNoOfCont(String totalNoOfCont) {
		this.totalNoOfCont = totalNoOfCont;
	}
	
	

}
