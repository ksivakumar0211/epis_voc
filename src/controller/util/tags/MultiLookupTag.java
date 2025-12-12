package controller.util.tags;

import java.io.IOException;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

public class MultiLookupTag  extends TagSupport {
	
	private static final long serialVersionUID = 1L;
	String buttonLabel=":::";
	String lookupTitle="";
	String lookupID="";
	String columnNames;
	String fieldNames;
	String actionName;
	String task;
	String paramLists = "null";
	String paramFieldNames = "null";
	String width;
	String height;
	String primaryKeys;
	String isParamListsNullable = "default";

	public int doStartTag() throws JspException {
		JspWriter out = pageContext.getOut();
		pageContext.getSession().setAttribute("PK_"+lookupID, primaryKeys);
		String ss=
		 "<div class=blanket id=\"blanket_"+lookupID+"\"  style=\"display:none;overflow:none\">"+
		 "</div>"+
		 "<div class=popUpDiv id=\"popUpDiv_"+lookupID+"\" style=\"display:none;overflow:none\">"+
	 	 " </div>"+
	 	 "<input type=hidden name='txtFld_"+lookupID+"'>"+
		 "<input type=\"button\" id=\"b_"+lookupID+"\" name=\"b_"+lookupID+"\" value=\""+buttonLabel+"\" "+
		 " onclick=\"showLookup('" + columnNames + "','" + fieldNames
					+ "','txtFld_" + lookupID + "','" + actionName + "','" + task
					+ "','" + paramLists + "','" + paramFieldNames + "','" + lookupTitle + "','" + width + "','" + height + "','" + lookupID + "','"+isParamListsNullable+"','','');\"";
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

	public String getButtonLabel() {
		return buttonLabel;
	}

	public void setButtonLabel(String buttonLabel) {
		this.buttonLabel = buttonLabel;
	}

	public String getPrimaryKeys() {
		return primaryKeys;
	}

	public void setPrimaryKeys(String primaryKeys) {
		this.primaryKeys = primaryKeys;
	}

	public String getIsParamListsNullable() {
		return isParamListsNullable;
	}

	public void setIsParamListsNullable(String isParamListsNullable) {
		this.isParamListsNullable = isParamListsNullable;
	}


}
