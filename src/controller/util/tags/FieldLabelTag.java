package controller.util.tags;

import java.io.IOException;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

public class FieldLabelTag extends TagSupport {


	private static final long serialVersionUID = 1L;
	boolean isRequired = false;
	String userID;	String text;

	@Override
	public int doStartTag() throws JspException {
		JspWriter out = pageContext.getOut();
		try {
			if (isRequired)
				out.println("<label id=\"" + id + "\" class=\"label\">" + text
						+ "<span class=\"mandatoryLabel\">*</span>"
						+ "</label>");
			else
				out.println("<label id=\""
						+ id
						+ "\" class=\"label\">"
						+ text
						+ "<span class=\"mandatoryLabel\">&nbsp&nbsp&nbsp</span>"
						+ "</label>");

		} catch (IOException e) {
			e.printStackTrace();
		}

		return super.doStartTag();
	}

	@Override
	public int doEndTag() throws JspException {
		return super.doEndTag();
	}

	public boolean isRequired() {
		return isRequired;

	}

	public void setIsRequired(boolean isRequired) {
		this.isRequired = isRequired;
	}

	public void setIsRequired(String isRequired) {
		if (isRequired != null && isRequired.length() > 0) {
			if (isRequired.equals("TRUE") || isRequired.equals("true")
					|| isRequired.equals("True"))
				this.isRequired = true;
			else
				this.isRequired = false;
		}
	}

	public String getUserID() {
		return userID;
	}

	public void setUserID(String userID) {
		this.userID = userID;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	
}
