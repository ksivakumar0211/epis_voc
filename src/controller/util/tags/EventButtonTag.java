package controller.util.tags;

import java.io.IOException;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

import model.util.SessionInfo;

public class EventButtonTag    extends TagSupport {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String buttonLabel;
	private String buttonId;
	private String task;
	private String gridID;
	private String buttonStyle;
	private String classStyle;
	
	/* Achintya Start - 26062013 
	 * Reason for Addition: Add Tab Index in MultiEntryButton */
	private String tabindex;
	/* Achintya End - 26062013 */
	
	@Override
	public int doStartTag() throws JspException {
		
		/* Achintya Start - 26062013 
		 * Reason for Addition: Add Tab Index in MultiEntryButton */
		String tbidx = "";
		if(tabindex!=null && tabindex.length()>0)tbidx=" tabindex=\""+tabindex+"\"";
		/* Achintya End - 26062013 */
		
		if(classStyle==null)
			classStyle="button_example";
		
		
		boolean tf=false;
		JspWriter out=null;
		String gridRowId="";
		try { // TO WITRHSTAND SESSION OUT EVENT
			SessionInfo sessInfo = 
				(SessionInfo)pageContext.getSession().getAttribute("sessionInfo");
			tf = sessInfo.haveAccess(buttonId);
			out = pageContext.getOut();
			gridRowId = (String)pageContext.getSession().getAttribute("_SYS_MULTI_ENTRY_ROW_ID_"+gridID);
		} catch (Exception e1) {
			System.out.println("SESSION OUT ENCOUNTERED AT " + this.getClass().getName());
			return 0;
		}
		
	   try {
			
//			SessionInfo sessInfo = 
//				(SessionInfo)pageContext.getSession().getAttribute("sessionInfo");
//			boolean tf = sessInfo.haveAccess(buttonId);
//			JspWriter out = pageContext.getOut();
//			String gridRowId= (String)pageContext.getSession().getAttribute("_SYS_MULTI_ENTRY_ROW_ID_"+gridID);
			
			String onclickfunc = "document.forms[0].elements['task'].value='"+task+"';document.forms[0].submit();";
			out.println("<input type=hidden name='_SYS_MULTI_ENTRY_HIDDEN_"+gridID+"' value=\""+gridRowId+"\">");
			if(tf)
			{
         //     out.println("<input id=\"_submitButton\" name=\"_submitButton\" type=\"button\" value=\""+buttonLabel+"\" onclick=\""+ onclickfunc+"\" >");
				out.println("<table width=\"100%\"");
				out.println("<tr><td align=\"center\">");
				
				/* Achintya Start - 26062013 
				 * Type of change: Block the following line and Add Tab Index in MultiEntryButton */
				//out.println("<input id=\"_submitButton\" name=\"_submitButton\" type=\"button\" value=\""+buttonLabel+"\" style=\""+buttonStyle+"\"  class=\""+classStyle+"\" onclick=\""+ onclickfunc+"\" >");
				out.println("<input id=\"_submitButton\" name=\"_submitButton\" type=\"button\" "+ tbidx +"value=\""+buttonLabel+"\" style=\""+buttonStyle+"\"  class=\""+classStyle+"\" onclick=\""+ onclickfunc+"\" >");
				/* Achintya End - 26062013 */
				
				out.println("</td></tr></table>");
			}
			else
			{
				out.println("<table width=\"100%\"");
				out.println("<tr><td align=\"center\">");
			 
				out.println("<input id=\"_submitButton\" name=\"_submitButton\" type=\"button\" value=\""+buttonLabel+"\" disabled=\"disabled\" class=\"disabledButton\">");
				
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


	public String getTask() {
		return task;
	}

	public void setTask(String task) {
		this.task = task;
	}

	public String getGridID() {
		return gridID;
	}

	public void setGridID(String gridID) {
		this.gridID = gridID;
	}

	public String getButtonStyle() {
		return buttonStyle;
	}

	public void setButtonStyle(String buttonStyle) {
		this.buttonStyle = buttonStyle;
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
