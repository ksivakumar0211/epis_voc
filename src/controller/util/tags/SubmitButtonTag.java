package controller.util.tags;

import java.io.IOException;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

import model.util.SessionInfo;

public class SubmitButtonTag  extends TagSupport {
	
	private static final long serialVersionUID = 1L;
	private String buttonLabel;
	private String buttonId;
	private String classStyle;
	private String tabindex;
	
	@Override
	public int doStartTag() throws JspException {
		

		String tbidx = "";
		if(tabindex!=null && tabindex.length()>0)tbidx=" tabindex=\""+tabindex+"\"";
		
		if(classStyle==null)
			classStyle="button_example";
		
		SessionInfo sessInfo = 
			(SessionInfo)pageContext.getSession().getAttribute("sessionInfo");
		boolean tf = sessInfo.haveAccess(buttonId);
		
		JspWriter out = pageContext.getOut();
		try {
			if(tf)
			{
				
				out.println("<table width=\"100%\"");
				out.println("<tr><td align=\"center\">");
				
				out.println("<input id=\"_submitButton\" name=\"_submitButton\" type=\"submit\" "+tbidx+" class=\""+classStyle+"\" value=\""+buttonLabel+"\"   onclick=\"this.disabled=true;this.form.submit();\">");
				
				out.println("</td></tr></table>");
			}
			else
			{
				out.println("<table width=\"100%\"");
				out.println("<tr><td align=\"center\">");
				
				out.println("<input id=\"_submitButton\" name=\"_submitButton\" type=\"submit\" value=\""+buttonLabel+"\" disabled=\"disabled\" class=\"disabledButton\">");
				
				out.println("</td></tr></table>");
			}
				
		} catch (IOException e) {
			e.printStackTrace();
		}

		return super.doStartTag();
	}

	@Override
	public int doEndTag() throws JspException {
		return super.doEndTag();
	}

	public String getButtonLabel() {
		return buttonLabel;
	}

	public void setButtonLabel(String buttonLabel) {
		this.buttonLabel = buttonLabel;
	}

	public String getButtonId() {
		return buttonId;
	}

	public void setButtonId(String buttonId) {
		this.buttonId = buttonId;
	}

	public String getClassStyle() {
		return classStyle;
	}

	public void setClassStyle(String classStyle) {
		this.classStyle = classStyle;
	}

	public String getTabindex() {
		return tabindex;
	}

	public void setTabindex(String tabindex) {
		this.tabindex = tabindex;
	}

}
