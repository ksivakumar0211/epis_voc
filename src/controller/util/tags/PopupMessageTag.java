package controller.util.tags;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

public class PopupMessageTag extends TagSupport {
	private static final long serialVersionUID = 1L;
	String popupTitle="";
	String popupID="popup_msg!@#";

	String width;
	String height;
	String left;
	String top;

	public int doStartTag() throws JspException {
		JspWriter out = pageContext.getOut();
		
		String ss="";
		ArrayList alPopupMsg = 
			(ArrayList)pageContext.getSession().getAttribute("POPUP_MESSAGE");
		
		String popupMsgType = 
			(String)pageContext.getSession().getAttribute("POPUP_MESSAGE_TYPE");
		
		if(alPopupMsg!=null && alPopupMsg.size()>0){
		
			ss=	 "<div class=blanket id=\"blanket_"+popupID+"\"  style=\"display:none;overflow:none\">"+
				 "</div>"+
				 "<div class=popUpDiv id=\"popUpDiv_"+popupID+"\" style=\"display:none;overflow:none\">"+
			 	 " </div>"+
			 	 " <script> "+
				 "showPopupMessage('" + popupTitle + "','" + width + "','" + height + "','" + popupID + "','" + left + "','" + top + "');"+
			    " </script> ";
		}
		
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



	public String getPopupTitle() {
		return popupTitle;
	}

	public void setPopupTitle(String lookupTitle) {
		this.popupTitle = lookupTitle;
	}

	public String getWidth() {
		return width;
	}

	public void setWidth(String width) {
		this.width = width;
	}
	public String getPopupID() {
		return popupID;
	}

	public void setPopupID(String lookupID) {
		this.popupID = lookupID;
	}

	public String getHeight() {
		return height;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public String getLeft() {
		return left;
	}

	public void setLeft(String left) {
		this.left = left;
	}

	public String getTop() {
		return top;
	}

	public void setTop(String top) {
		this.top = top;
	}
}
