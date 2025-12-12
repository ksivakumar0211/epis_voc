package controller.util.tags;

import java.io.IOException;
import java.util.StringTokenizer;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

import model.util.SessionInfo;

public class QuickLinkTag  extends TagSupport {
	    
		String task,text,params;
		String linkAccessId;
		
		private boolean haveAccess=false;
		
		String pkValue="/epis";
		public int doStartTag() throws JspException {
			if(linkAccessId!=null && linkAccessId.length()>0){
				SessionInfo sessInfo = 
					(SessionInfo)pageContext.getSession().getAttribute("sessionInfo");
				haveAccess = sessInfo.haveAccess(linkAccessId);
			}else haveAccess = true;
			
			JspWriter out = pageContext.getOut();
			String contextPath=pageContext.getServletContext().getContextPath();
			pkValue=contextPath;
			if(params!=null){
				StringTokenizer stParamNames = new StringTokenizer(params, ",");
				for (; stParamNames.hasMoreTokens();) {
					String token=stParamNames.nextToken();
					String paramVal= pageContext.getRequest().getParameter(token);
					if(paramVal==null || paramVal.length()<=0)
					    pkValue=pkValue+","+token;
					else
						pkValue=pkValue+","+paramVal;
				}
			}
			if(pkValue!=null && pkValue.length()>0){
				pkValue= pkValue.substring(1);
			}
			try {
			if (!haveAccess)
				out.println("<span class=\"disabledQuickLink\">" + text + "</span>");
			else {
			//	if (params != null && params.length() > 0) {
//					out.println("<div id=\"quick_link_div\">");
//					out.println("<form id=\""+id+"\" name=\""+id+"\" method=\"post\" action=\""
//							+ contextPath + "/" + link + "\">");
//					out.println("<input type='hidden' name='task' value='"
//							+ task + "'/>");
//					out.println("<input type='hidden' name='pk' />");
//					out.println("</form>");
			   if (params != null && params.length() > 0) {
					out.println("<a href=\"javascript:submitQuickLink('"
							+ params + "','"+task+"');\">" + text + "</a>");
			   }else{
					out.println("<a href=\"javascript:submitQuickLink('null','"+task+"');\">" + text + "</a>");
			   }
					
			//   out.println("</div>");
//				} else {
//					out.println("<a href=\"javascript:submitQuickLinkWitoutParam('"
//							+ task + "');\">" + text + "</a>");
//				}
			}
			} catch (IOException e) {
				e.printStackTrace();
			}
			pkValue="";
			return super.doStartTag();
		}

		@Override
		public int doEndTag() throws JspException {
			return super.doEndTag();
		}
		public String getTask() {
			return task;
		}

		public void setTask(String task) {
			this.task = task;
		}

		public String getText() {
			return text;
		}

		public void setText(String text) {
			this.text = text;
		}

		public String getParams() {
			return params;
		}

		public void setParams(String params) {
			this.params = params;
		}

		public String getLinkAccessId() {
			return linkAccessId;
		}

		public void setLinkAccessId(String linkAccessId) {
			this.linkAccessId = linkAccessId;
		}
	}
