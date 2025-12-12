package controller.util.tags;

import java.io.IOException;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

public class LookupTag extends TagSupport {

	private static final long serialVersionUID = 1L;
	String lookupTitle="";
	String lookupID="";
	String columnNames;
	String fieldNames;
	String textFieldNames;
	String actionName;
	String task;
	String paramLists = "null";
	String paramFieldNames = "null";
	String width;
	String height;
	String isParamListsNullable = "default";
	String highlightedColumnName="";
	String highlightedColumnValue="";
	String paginated="";

	public int doStartTag() throws JspException {
		JspWriter out = pageContext.getOut();
		String ss=
		 "<div class=blanket id=\"blanket_"+lookupID+"\"  style=\"display:none;overflow:none\">"+
		 "</div>"+
		 "<div class=popUpDiv id=\"popUpDiv_"+lookupID+"\" style=\"display:none;overflow:none\">"+
	 	 " </div>"+
	
		 "<input type=\"button\" id=\"b_"+lookupID+"\" name=\"b_"+lookupID+"\" value=\"...\" "+
		 " onclick=\"showLookup('" + columnNames + "','" + fieldNames
					+ "','" + textFieldNames + "','" + actionName + "','" + task
					+ "','" + paramLists + "','" + paramFieldNames + "','" + lookupTitle + "','" + width + "','" + height + "','" + lookupID + "','"+isParamListsNullable+"','"+highlightedColumnName+"','"+highlightedColumnValue+"','"+paginated+"');\"";
		try {
			out.println(ss);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return super.doStartTag();
	}

	@Override
	public int doEndTag() throws JspException {
		return super.doEndTag();
	}

	public String getColumnNames() {
		return columnNames;
	}

	public void setColumnNames(String columnNames) {
		this.columnNames = columnNames;
	}

	public String getFieldNames() {
		return fieldNames;
	}

	public void setFieldNames(String fieldNames) {
		this.fieldNames = fieldNames;
	}

	public String getTextFieldNames() {
		return textFieldNames;
	}

	public void setTextFieldNames(String textFieldNames) {
		this.textFieldNames = textFieldNames;
	}

	public String getActionName() {
		return actionName;
	}

	public void setActionName(String actionName) {
		this.actionName = actionName;
	}

	public String getTask() {
		return task;
	}

	public void setTask(String task) {
		this.task = task;
	}

	public String getParamLists() {
		return paramLists;
	}

	public void setParamLists(String paramLists) {
		this.paramLists = paramLists;
	}

	public String getParamFieldNames() {
		return paramFieldNames;
	}

	public void setParamFieldNames(String paramFieldNames) {
		this.paramFieldNames = paramFieldNames;
	}

	public String getLookupTitle() {
		return lookupTitle;
	}

	public void setLookupTitle(String lookupTitle) {
		this.lookupTitle = lookupTitle;
	}

	public String getWidth() {
		return width;
	}

	public void setWidth(String width) {
		this.width = width;
	}

	public String getHeight() {
		return height;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public String getLookupID() {
		return lookupID;
	}

	public void setLookupID(String lookupID) {
		this.lookupID = lookupID;
	}

	public String getIsParamListsNullable() {
		return isParamListsNullable;
	}

	public void setIsParamListsNullable(String isParamListsNullable) {
		this.isParamListsNullable = isParamListsNullable;
	}

	public String getHighlightedColumnName() {
		return highlightedColumnName;
	}

	public void setHighlightedColumnName(String highlightedColumnName) {
		this.highlightedColumnName = highlightedColumnName;
	}

	public String getHighlightedColumnValue() {
		return highlightedColumnValue;
	}

	public void setHighlightedColumnValue(String highlightedColumnValue) {
		this.highlightedColumnValue = highlightedColumnValue;
	}

	public String getPaginated() {
		return paginated;
	}

	public void setPaginated(String paginated) {
		this.paginated = paginated;
	}

	
	
}
