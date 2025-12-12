package controller.util.tags;

import java.io.IOException;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

public class TextTag extends TagSupport {
	
	private static final long serialVersionUID = 1L;
	public TextTag() {
		super();
	}

	private boolean isDate;
	private String lookupText = "";

	public void release() {
		super.release();
		this.isDate = false;
		this.lookupText = "";
	}

	public int doStartTag() throws JspException {
		JspWriter out = pageContext.getOut();
		try {
			out.write("Hello Wrld");
		} catch (IOException e) {
			e.printStackTrace();
		}
		return 0;
	}

	public int doEndTag() {
		return 0;
	}

	public void setIsDate(boolean value) {
		isDate = value;
	}

	public boolean getIsDate() {
		return isDate;
	}

	public void setLookupText(String value) {
		lookupText = value;
	}

	public String getLookupText() {
		return lookupText;
	}

}