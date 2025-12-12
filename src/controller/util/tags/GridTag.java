package controller.util.tags;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringTokenizer;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

import org.junit.runner.Request;

import controller.util.ControllerUtil;

import model.util.SessionInfo;

import java.util.Hashtable;

public class GridTag extends TagSupport {

	private static final long serialVersionUID = 1L;
	private String gridID;// grid is required you you have multiply grid on the same page
	private String detailLinkAccessID;// for access control of main link
	private String tableLabel;
	private String columnNames;
	private String columnLengths;
	private String fieldNames;
	private int rowPerpage;
	private int tableHeightInPx=0;
	private String primaryKeys;
	private String hyperLinkdField;
	private String actionName;
	private String task;
	private String searchPageResultName;
	
	private String miscLinkAccessID;
	private String miscLink;
	private String miscLinkTask;
	private String miscLinkToolTip;
	private String miscLinkConfirmationMsg;
	private String miscLinkConditionColumnName;
	private String miscLinkConditionColumnValue;
	private String extraHyperLinks,extraHyperLinksWidth,extraHyperLinksColumnConditions;
	
	
	
	private String childLinkAccessID;
	private String childLink;
	private String childLinkTask;
	private String childLinkToolTip;
	private String childLinkConfirmationMsg;
	private String childLinkConditionColumnName;
	private String childLinkConditionColumnValue;
	
	private String deleteLinkAccessID;
	private String deleteLink;
	private String deleteLinkTask;
	private String deleteLinkToolTip;
	private String deleteLinkConfirmationMsg;
	private String deleteLinkConditionColumnName;
	private String deleteLinkConditionColumnValue;
	
	private String highlightedColumnName="";
	private String highlightedColumnValue="";
	
	private String alternetText;
	private boolean isSearchRequied = false;
	
	
	private String rootSearchActionName=null;
	private String rootSearchActionTask=null;
	
	private String searchFields = null;
	
	//--------------------------
	private String conditionalFormatting = "";

	private StringTokenizer stColumnName;
	private StringTokenizer stColumnLengths;
	private StringTokenizer stFieldNames;
	private StringTokenizer stPrimaryKeys;

	private volatile int oddEvenTracker = 2;
	private String rowBGColorODD = "tableOddRow";
	private String rowBGColorEVEN = "tableEvenRow";
	private String rowBGColor = rowBGColorEVEN;
	private ArrayList<Hashtable<String, String>> valueList;
	
	private boolean haveDetailAccess=false;
	private boolean haveChildAccess=false;
	private boolean haveDeleteAccess=false;
	private boolean haveMiscAccess=false;
	
	// CONDITIONAL FORMATTING :START
	//private String[] conditionalFormattingCols=null;
	private static String STRING_EXACT_MATCH="SEE";
	private static String STRING_STARTS_WITH="SSS";
	private static String STRING_CONTAINS="SCC";
	
	private static String NUMBER_EQUAL_TO="NEE";
	private static String NUMBER_GREATER_THAN="NGG";
	private static String NUMBER_GREATER_EQUAL_TO="NGE";
	private static String NUMBER_LESS_THAN="NLL";
	private static String NUMBER_LESS_EQUAL_TO="NLE";
	
	private ArrayList conditionalFormattingCollection=new ArrayList<Object[]>();
	private Object[][] conditionalFormattingObjArr=null;
	// CONDITIONAL FORMATTING :END

	
	@Override
	public int doStartTag() throws JspException {
		//extraHyperLinksWidth="5";
		// CONDITIONAL FORMATTING :START
		
		try{
		//System.out.println("conditionalFormatting "+conditionalFormatting);
		if(conditionalFormatting!=null && conditionalFormatting.length()>0){
			//conditionalFormatting=conditionalFormatting.replaceAll(" " , "");

				StringTokenizer condFormatToken=new StringTokenizer(conditionalFormatting, "$"); 
		
				//conditionalFormattingCols = new String[condFormatToken.countTokens()];
				conditionalFormattingObjArr= new Object[condFormatToken.countTokens()][2];
				int idx=0;
				while(condFormatToken.hasMoreTokens()){
					String token=condFormatToken.nextToken();
					String ss[] =token.split(":");
					StringTokenizer valToken=new StringTokenizer(":");
					//conditionalFormattingCols[idx]=ss[0];
					conditionalFormattingObjArr[idx][0]=ss[0];
					
					ArrayList conditions=new ArrayList<String>();
					StringTokenizer conditionToken=new StringTokenizer(ss[1], "@");
					while(conditionToken.hasMoreTokens()){
						//String condition=conditionToken.nextToken();
						conditions.add(conditionToken.nextToken());
					}
					conditionalFormattingObjArr[idx][1]=conditions;
					idx++;
				}
	   }
//	   String bgFG1[]=getColorCode("gender_desc","Female");
//	   System.out.println("1: BG="+bgFG1[0]+" FG="+bgFG1[1]);
//	   String bgFG2[]=getColorCode("dept_name","1");
//	   System.out.println("2: BG="+bgFG2[0]+" FG="+bgFG2[1]);
		}catch(Exception e){
			throw new JspException("Error in format of Conditional Format field in Grid Tag");
		}
	   // CONDITIONAL FORMATTING :END
		
		SessionInfo sessInfo = ControllerUtil.getSessionInfo((HttpServletRequest)pageContext.getRequest());
		
		String isPageViewModeEnabled = (String)pageContext.getRequest().getAttribute("_PAGE_VIEW_MODE_ENABLED");
		boolean isPageViewMode=false;
		if(isPageViewModeEnabled != null && ((String)isPageViewModeEnabled).equals("true")){
			isPageViewMode=true;
		}
		if(childLinkAccessID!=null && childLinkAccessID.length()>0){
//			SessionInfo sessInfo = 
//				(SessionInfo)pageContext.getSession().getAttribute("sessionInfo");
			haveChildAccess = sessInfo.haveAccess(childLinkAccessID);
		}else haveChildAccess = true;
		
		if(deleteLinkAccessID!=null && deleteLinkAccessID.length()>0){
//			SessionInfo sessInfo = 
//				(SessionInfo)pageContext.getSession().getAttribute("sessionInfo");
			haveDeleteAccess = sessInfo.haveAccess(deleteLinkAccessID);
		}else haveDeleteAccess=true;
		
		
		if(detailLinkAccessID!=null && detailLinkAccessID.length()>0){
//			SessionInfo sessInfo = 
//				(SessionInfo)pageContext.getSession().getAttribute("sessionInfo");
			haveDetailAccess = sessInfo.haveAccess(detailLinkAccessID);
		}else haveDetailAccess=true;
		
		
		if(miscLinkAccessID!=null && miscLinkAccessID.length()>0){
//			SessionInfo sessInfo = 
//				(SessionInfo)pageContext.getSession().getAttribute("sessionInfo");
			haveMiscAccess = sessInfo.haveAccess(miscLinkAccessID);
		}else haveMiscAccess=true;
		
		
		populateData();
		String contextPath=pageContext.getServletContext().getContextPath();
		String v_them = (String)pageContext.getRequest().getAttribute("s_them");
		if(v_them == null)
			v_them="them_1";
		stColumnName = new StringTokenizer(columnNames, ",");
		if(columnLengths!=null)
		  stColumnLengths = new StringTokenizer(columnLengths, ",");
		else
			stColumnLengths=null;
		try {
			JspWriter out = pageContext.getOut();
			// *******************************************************************************************************************
			// *********************************************  AB ROOT SEARCH : START *********************************************
			// *******************************************************************************************************************			
		
			if(rootSearchActionName!=null && rootSearchActionTask!=null && searchPageResultName==null){
			
				out.println("<table class=\"gridtable\" width=\"100%\"><tr><td class=\"tableTitle\">");
				out.println("<input  type=\"button\" class=showPMButton id=\"_sys_grid_root_search_btn\" name=\"_sys_grid_root_search_btn\" value=\"+\"  onmousedown=\"if(document.getElementById('grid_root_search_div').style.display == 'none'){ document.getElementById('grid_root_search_div').style.display = 'block'; document.getElementById('_sys_grid_root_search_btn').value='-';}else{ document.getElementById('grid_root_search_div').style.display = 'none';document.getElementById('_sys_grid_root_search_btn').value='+'; }\"/>");
				
				if(pageContext.getSession().getAttribute("_sys_root_search_performed")!=null && pageContext.getSession().getAttribute("_sys_root_search_performed").equals("Y") )
					  out.println("<img border=\"0\" width=\"12\" height=\"14\" src=\""+contextPath+"/image/"+v_them+"/filterdData.png\" title=\"Filtered Data\">");
				
				
				out.println(" Search...");

				pageContext.getSession().setAttribute("_sys_root_search_performed",null);
				out.println("</td></tr>");
				out.println("<tr><td>");
				out.println("<div id=\"grid_root_search_div\" style=\"display:none\" >");
				
				int num_of_colx=stColumnName.countTokens();
				StringTokenizer stFieldNamesx = new StringTokenizer(fieldNames, ",");
				out.println("<form name=\"gridRootSearchForm\" id=\"gridRootSearchForm\" action=\""+rootSearchActionName+"\" method=\"POST\" >");
				out.println("<input type=\"hidden\" name=\"task\" value=\""+rootSearchActionTask+"\"  />");
				out.println("<input type=\"hidden\" name=\"_sys_root_search_performed\" value=\"Y\"  />");
				out.println("<input type=\"hidden\" name=\"POS\" value=\"\"  />");
				out.println("<table>");
				int x = 0;
				
				int intSearchFields = searchFields!=null && searchFields.length()>0?Integer.parseInt(searchFields):num_of_colx;
				
		    	for(int i=0;i<intSearchFields;i++){
		    		            //System.out.println("xxx("+i+"%4)="+(i%4));
		    		             x = (i%5);
					    		String val = stColumnName.nextToken();
					    		String inx = stFieldNamesx.nextToken();
					    		String oldSrchVal = (String)pageContext.getSession().getAttribute(inx);
					    		if(oldSrchVal==null)oldSrchVal="";
					    		pageContext.getSession().setAttribute(inx,null);
					    		if(x==0)
					    		 out.println("<tr>");
					    		out.println("<td>"+val+"</td>");
					    		out.println("<td>");
					    		out.println("<input type=\"text\" name=\""+inx+"_rs"+"\"  value=\""+oldSrchVal+"\"/>");
					    		out.println("</td>");
					    		if(x==4)
					    			out.println("</tr>");
					    		
					    		//out.println(val+"<input type=\"text\" name=\""+inx+"\" />"); 
				}
		    	if(x!=4)
		    	out.println("</tr>");
		    	out.println("<tr>");
		    	out.println("<td>");
		    	out.println("<input id=\"search_"+rootSearchActionTask+"\" type=\"submit\" value=\"Search\"/>");
		    	out.println("</td>");

		    	out.println("<td>");
				out.println("<input  type=\"button\" id=\"clear_"+rootSearchActionTask+"\" value=\"Clear\"  onmousedown=\"clearRootSearchCriteria()\"/>");
		    	out.println("</td>");
		    	out.println("</tr>");
		    	
		    	out.println("</table>");
		    	out.println("</form>");
				out.println("</div>");
				out.println("</td></tr>");
				out.println("</table>");
				
				out.println("<script>");
				out.println("function clearRootSearchCriteria(){" );
				out.println("  var x=document.getElementById(\"gridRootSearchForm\");" );
				out.println("  for (var i=0;i<x.length;i++){" );
				out.println("   if( x.elements[i].name!=\"\" && x.elements[i].name!=\"task\"  && x.elements[i].name!=\"_sys_root_search_performed\"  ){" );
				out.println("     x.elements[i].value=\"\";" );
				out.println("   }" );
				out.println("  }" );
				out.println("}");
				
				// Added By KB 7/9/2012
				if (valueList == null)out.println("document.getElementById('grid_root_search_div').style.display = 'block'; document.getElementById('_sys_grid_root_search_btn').value='-';");
				
				out.println("</script>");
				
				
				out.println("<br>");
				
				stColumnName = new StringTokenizer(columnNames, ",");
			}
			// *******************************************************************************************************************			
			// ********************************************** AB:ROOT SEARCH :END ************************************************
			// *******************************************************************************************************************			
			
			
			
   		    out.println("<table class=\"gridtable\" width=\"100%\" cellpadding=\"0\" cellspacing=\"0\">");   //outer table 
			// TABLE TITLE *******************************************************************
   		
   		    if(tableLabel!=null && tableLabel.length()>0){
				out.println("<tr><td>"); 					             //outer table tr td
				    out.println("<table width=\"100%\" cellpadding=\"0\" cellspacing=\"0\">"); //inner table 1 	
					out.println("<tr><td border='0' class=\"tableTitle\" align='left'>"+tableLabel+"</td></tr>");
					out.println("</table>");                                //inner table 1 end
				out.println("</td></tr>");                               //outer table /td /tr
				
			
			}
   		 out.println("</table>");   //outer table
// ************************************************************************************************************		
// *****************************************     FOR SEARCH : START *********************************************  
// ************************************************************************************************************
   		
   		 if( gridID == null && searchPageResultName!=null && searchPageResultName.length()>0 && rootSearchActionName==null && rootSearchActionTask==null)	{
   			
   			boolean isFilteredData=false; 
   			
   		    pageContext.getSession().setAttribute("_SYS_PAGE_FORWARD_NAME",searchPageResultName);
   		    String pageName =(String)ControllerUtil.getPageName(pageContext.getRequest());
   		    String search_optn_key =(String)pageContext.getRequest().getAttribute("_sys_grid_search_optn_key");
   		    String search_optn_val =(String)pageContext.getRequest().getAttribute("_sys_grid_search_optn_val");
   		    String condType =(String)pageContext.getRequest().getAttribute("_sys_grid_search_cond_type");
   		    
   		    search_optn_key = (search_optn_key==null)?"":search_optn_key;
   		    search_optn_val = (search_optn_val==null)?"":search_optn_val;
   		    condType = (condType==null)?"":condType;
   		 
   		    out.println("<tr><td>"); 					             
		    out.println("<table width=\"100%\" cellpadding=\"0\" cellspacing=\"0\">");  	
		    
		    int num_of_col=stColumnName.countTokens();
		    stFieldNames = new StringTokenizer(fieldNames, ",");

		        out.println("<tr><td>");
		    	    
			        out.println("<form name=\"gridSearchForm\">");
			    			out.println("<input type=\"hidden\" name=\"_sys_grid_search_cond_val\"/>"); 
			    			out.println("<input type=\"hidden\" name=\"_sys_grid_search_task\"/>");
			    			out.println("<input type=\"hidden\" name=\"_sys_grid_search_page_label\" value=\""+pageName+"\"/>");
			        out.println("</form>");
			        
			    	out.println("Search:");
		    		out.println("<select name=\"search_col_nm\">");
				    	for(int i=0;i<num_of_col;i++){
				    		String val = stColumnName.nextToken();
				    		String inx = stFieldNames.nextToken();
				    		
				    		 if(search_optn_key.equals(inx)){ 
				    			 isFilteredData=true;
				    			 out.println("<option value=\""+inx+"\" selected=\"selected\"  >"+val+"</option>");
				    		 }
				    		 else{
				    		     out.println("<option value=\""+inx+"\">"+val+"</option>");
				    		 }
				    	}
				    out.println("</select>");
				    
				    out.println("&nbsp&nbsp");
				    out.println("<select name=\"search_type_nm\">");
				    
				    
				    if(condType!=null && condType.equals("i"))
			    	  out.println("<option value=\"i\" selected=\"selected\">Includes</option>");
				    else
				    	out.println("<option value=\"i\">Includes</option>");
				    
				    
				    if(condType!=null && condType.equals("s"))
			    	  out.println("<option value=\"s\"  selected=\"selected\">Starts with</option>");
				    else
				    	out.println("<option value=\"s\" >Starts with</option>");
				    
				    
			    	out.println("</select>");
			    	out.println("&nbsp&nbsp");
				    out.println("<input type=\"text\" name=\"search_col_val_nm\" size=\"25\" value=\""+search_optn_val+"\" onkeypress=\"enterKeyPressed(event)\"/>"); 

					if(isFilteredData)
						  out.println("<img border=\"0\" width=\"12\" height=\"14\" src=\""+contextPath+"/image/"+v_them+"/filterdData.png\" title=\"Filtered Data\">");

				    
				    out.println("<a href=\"javascript:submitGridSearch('search_col_nm,search_col_val_nm,search_type_nm','_sYS_PerformSearch');\"> Search</a>");
				    out.println("&nbsp&nbsp");
					out.println("<a href=\"javascript:submitGridSearch('null','_sYS_RemoveSearch');\"> Clear Search </a>");
					
					out.println("</td>"); 
					out.println("<td>");
					out.println("Total Record:"+ ((valueList==null)? 0:valueList.size())); 
		        out.println("</td></tr>"); 
			out.println("</table>");                                
		out.println("</td></tr>"); 
		
		out.println("<script type=\"text/javascript\" language=\"javascript\">");
		out.println("function enterKeyPressed(e){");
		out.println("	if (e.keyCode == 13) {");
		out.println("	  javascript:submitGridSearch('search_col_nm,search_col_val_nm,search_type_nm','_sYS_PerformSearch');");
		out.println("   }");
		out.println("}");
		out.println("</script>");
		
		
		
   	}
// ************************************************************************************************************		
// *****************************************     FOR SEARCH : END *********************************************  
// ************************************************************************************************************
		
//			stColumnName.countTokens();
			
			stColumnName = new StringTokenizer(columnNames, ",");

			// SHOW TABLE START ************************************************************
			
			
			//<div style="height:250px;overflow-x:auto;overflow-y:auto;"> <table  width="100%" id="show_tbl" class="fancyTable" cellpadding="0" cellspacing="0">
			
			String tbl_id = "show_tbl_" + new java.util.Date().getTime();
			
			if(tableHeightInPx==0)tableHeightInPx=300;
			
			out.println("<div style=\"background-color:#DDE4FB;border:0px solid;height:"+tableHeightInPx+"px;overflow-x:auto;overflow-y:auto;\">");
			out.println("<table  width=\"100%\" id=\""+tbl_id+"\" class=\"fancyTable\" cellpadding=\"0\" cellspacing=\"0\">");
			
			// COLUMN HEADER START ************************************************************
			int colcount=0;
			out.println("<thead><tr>");
			for (; stColumnName.hasMoreTokens();) {
				colcount++;
				if(stColumnLengths!=null && stColumnLengths.countTokens()>0)
					out.println("<th class=\"tableheader\" width='"+stColumnLengths.nextToken()+"%'>");
				else
					out.println("<th class=\"tableheader\">");
				out.println(stColumnName.nextToken());
				out.println("</th>");
			}
			// EXTRA HYPER LINK-START
           if(extraHyperLinks!=null && extraHyperLinks.length()>0 && extraHyperLinksWidth!=null && extraHyperLinksWidth.length()>0){
				out.println("<th class=\"tableheader\"></th>");
				colcount++;
        	   
           }else{// EXTRA HYPER LINK-END
				if(miscLink!=null && miscLink.length()>=0){
					out.println("<th class=\"tableheader\"></th>");
					colcount++;
				}
           }// EXTRA HYPER LINK 
           if(childLink!=null && childLink.length()>=0){
				out.println("<th class=\"tableheader\"></th>");
				colcount++;
           }
           if(deleteLink!=null && deleteLink.length()>=0){
				out.println("<th class=\"tableheader\"></th>");
				colcount++;
           }
		   out.println("</tr></thead>");
		   // COLUMN HEADER END ************************************************************
		    
		   // TABLE FOOTER ************************************************************
		   String msg  = "";
			if (valueList == null || valueList.size()<=0) {
				if(alternetText!=null && alternetText.length()>0)
					msg = alternetText;
				else{
					if( pageContext.getRequest().getParameter("task")!=null && pageContext.getRequest().getParameter("task").equals("filteredShow"))msg = "No Matching Record Found...";
					if( pageContext.getRequest().getParameter("_sys_grid_search_task")!=null)msg = "No Matching Record Found...";
				}
			}
		   out.println("<tfoot><tr>");
			   out.println("<td colspan="+colcount+">"+msg+"</td>");
	       out.println("</tr></tfoot>");
		   // TABLE BODY START ************************************************************
		   out.println("<tbody>");
		   
		   
			if (valueList == null || valueList.size()<=0) {

				/*
				out.println("<tr><td>" );
				if(alternetText!=null && alternetText.length()>0)
					out.println(alternetText);
				else
				out.println("No Matching Record Found...x");
				out.println("</td></tr>");
				 */

			} else {
				// ITERATING THROUGH VALUE LIST ***************************************
				
				// FOR MULTI ENTRY : START
				Iterator iter = null;
				//LinkedHashMap lmap = (LinkedHashMap)pageContext.getSession().getAttribute("sesVer_" + this.getPrimaryKeys() );//AB:ME 
				LinkedHashMap lmap = (LinkedHashMap)pageContext.getSession().getAttribute("_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID);//AB:ME
				if(lmap!=null){
					iter = lmap.keySet().iterator();	
				}
				// FOR MULTI ENTRY : END				
				
				
				for (int i = 0; valueList != null && i < valueList.size(); i++) {
					if (oddEvenTracker == 2) {
						rowBGColor = rowBGColorEVEN;
					}
					if (oddEvenTracker == 1) {
						rowBGColor = rowBGColorODD;
					}

					Hashtable<String, String> ht = 
						(Hashtable<String, String>) valueList.get(i);
					stFieldNames = new StringTokenizer(fieldNames, ",");

					//out.println("<tr class=\"" + rowBGColor + "\" onMouseOver=this.className='tableRowHighlight' onMouseOut=this.className='"+rowBGColor+"' >");
					String cls = "";if(oddEvenTracker==1)cls="odd";
					out.println("<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className='"+cls+"'\" >");
					//out.println("<tr onMouseOver=\"this.style.backgroundColor='red'\"  >");
					
					//out.println("<tr>");
					String pkValue = "";
                    // CREATING PK VALUE *************************************************
					stPrimaryKeys = new StringTokenizer(primaryKeys, ",");
					for (; stPrimaryKeys.hasMoreTokens();) {
						String stringPKNames = (String) stPrimaryKeys
								.nextToken();

						pkValue = pkValue + "," + ht.get(stringPKNames);
					}
					// FOR MULTI ENTRY : START					
					String lpkValue = "";
					if(iter!=null)lpkValue = (String)iter.next();
					// FOR MULTI ENTRY : END					
					
					
					pkValue = removeLeadingTrailingCommas(pkValue);
                    // ITARATING FIELD VALUE **********************************************
					if(columnLengths!=null)
					  stColumnLengths = new StringTokenizer(columnLengths, ",");
					else
					  stColumnLengths=null;
					for (; stFieldNames.hasMoreTokens();) {

						String stringFieldNames = (String) stFieldNames
								.nextToken();
						// CONDITIONAL FORMATTING:START 
						// OLD CODE
//						if(stColumnLengths!=null && stColumnLengths.countTokens()>0)
//						  out.println("<td class=\"tabledataTD\" width='"+stColumnLengths.nextToken()+"%'>");
//						else
//						  out.println("<td class=\"tabledataTD\" >");
//
//						// lpk is added FOR MULTI ENTRY 
//						if (haveDetailAccess  && stringFieldNames.equals(hyperLinkdField) ) {
//							out.println("<a href=\"" + actionName + "?lpk="+lpkValue+"&pk="
//									+ pkValue + "&task=" + task + "\">"
//									+ ht.get(stringFieldNames) + "</a>");
//						} else {
//							// ADDED for Highlighting value
//							
//							if(!highlightedColumnName.equals("") && 
//						   			  highlightedColumnName.equals(stringFieldNames)&& 
//						   			    ht.get(stringFieldNames).equals(highlightedColumnValue)){// AB
//								out.println("<font color='red'>"+ ht.get(stringFieldNames)+"</font>");
//							}else{ // ADDED for Highlighting value
//						
//							out.println(ht.get(stringFieldNames));
//							
//							} // ADDED for Highlighting value
//						}
//						out.println("</td>");
 						// NEW CODE
						String bgFg[]=this.getColorCode(stringFieldNames, ht.get(stringFieldNames));
						
						if(stColumnLengths!=null && stColumnLengths.countTokens()>0){
							if(bgFg[0]!=null && bgFg[0].length()>0)
								out.println("<td class=\"tabledataTD\" bgcolor='"+bgFg[0]+"' width='"+stColumnLengths.nextToken()+"%'>");
							else
								out.println("<td class=\"tabledataTD\" width='"+stColumnLengths.nextToken()+"%'>");
						}else{
							if(bgFg[0]!=null && bgFg[0].length()>0)
						       out.println("<td class=\"tabledataTD\" bgcolor='"+bgFg[0]+"'>");
							else
								out.println("<td class=\"tabledataTD\"  >");
						}
							// lpk is added FOR MULTI ENTRY 
						
						//------- Modification By Subhajit Basak: Dated:26/07/2012 ------------------------------------------------------
						//Reason: In previous case form value was not submitted so while editing header no change refelection was showing
						
						if (haveDetailAccess  && stringFieldNames.equals(hyperLinkdField) ) {
						//---------------------------------------- Previous Code: By : Anjan Da--------------------------------------------		
//								out.println("<a href=\"" + actionName + "?lpk="+lpkValue+"&pk="
//										+ pkValue + "&task=" + task + "\">"
//										+ ht.get(stringFieldNames) + "</a>");
						//------------------------------------------- Previous Code End :Anjan DA------------------------------------------	
						//--------------------------------------- New Code Running : By Subhajit-------------------------------------------	
								out.println("<a href=\"javascript:submit( '"+ task +"','"+lpkValue+"','"+pkValue+"')\">"
										+ ht.get(stringFieldNames) + "</a>");
										
						
					 //----------------------------------------- New Code ends --------------------------------------------------------------					
							} else {
								// ADDED for Highlighting value
								
								if(!highlightedColumnName.equals("") && 
							   			  highlightedColumnName.equals(stringFieldNames)&& 
							   			    ht.get(stringFieldNames).equals(highlightedColumnValue)){// AB
									out.println("<font color='red'>"+ ht.get(stringFieldNames)+"</font>");
								}else{ // ADDED for Highlighting value
							
									if(bgFg[1]!=null && bgFg[1].length()>0)	
										out.println("<font color='"+bgFg[1]+"'>"+ ht.get(stringFieldNames)+"</font>");
									else
								       out.println(ht.get(stringFieldNames));
								
								} // ADDED for Highlighting value
							}
	                        
							out.println("</td>");
			        // CONDITIONAL FORMATTING:END 
					}
				  // EXTRA LINK INPUT CALCUTION:START
				  int noOfEntry=0;
				  String extraHyperLinkActionNames[]=null;
				  String extraHyperLinkActionTask[]=null;
				  String extraHyperLinkText[]=null;
				  String extraHyperLinkConfirmationMsg[]=null;
				  String extraHyperLinkAccessId[]=null;
				  String extraHyperLinkTooltip[]=null;
				  String extraHyperLinkCondColumnNames[]=null;
				  String extraHyperLinkCondColumnValues[]=null;
				  
				  if(extraHyperLinks!=null && extraHyperLinks.length()>0){	
					  
						  String delimeter="||";
						  String delimeterString2=",";
						  String s=extraHyperLinks;
						  
						  String actionName[]=new String[5];
						  StringTokenizer st1 =new StringTokenizer(s,delimeter);
						  noOfEntry=st1.countTokens();
						  
						  extraHyperLinkActionNames		=new String[noOfEntry];
						  extraHyperLinkActionTask		=new String[noOfEntry];
						  extraHyperLinkText			=new String[noOfEntry];
						  extraHyperLinkConfirmationMsg	=new String[noOfEntry];
						  extraHyperLinkAccessId		=new String[noOfEntry];
						  extraHyperLinkTooltip			=new String[noOfEntry];
						  
							  for(int ii=0;st1.hasMoreTokens();ii++){ 
								  String ss=st1.nextToken();
							  
								  StringTokenizer st2 =new StringTokenizer(ss,delimeterString2);
		                          if(extraHyperLinks!=null && extraHyperLinks.length()>0 && st2.countTokens()!= 6) 
		                        	  throw new Exception("Number Of Element in extraHyperLinks Attribute should be exactly 6 in GridTag");
								  for(int j=0;st2.hasMoreTokens();j++){
									  String val=st2.nextToken();
									  if(j==0)
										  extraHyperLinkActionNames[ii]=val;
										  if(j==1)
											  extraHyperLinkActionTask[ii]=val;
											  if(j==2)
												  extraHyperLinkText[ii]=val;
												  if(j==3)
													  extraHyperLinkConfirmationMsg[ii]=val;
													  if(j==4)
														  extraHyperLinkAccessId[ii]=val;
													    if(j==5)
													       extraHyperLinkTooltip[ii]=val;
									  
								  }
								  
							  }
				  }
					  // FOR to extract the value from extraHyperlinkCondition
					  if(extraHyperLinksColumnConditions!=null && extraHyperLinksColumnConditions.length()>0){
						  StringTokenizer st =new StringTokenizer(extraHyperLinksColumnConditions,"||");
						  int cnt=st.countTokens();
						  extraHyperLinkCondColumnNames=new String[cnt];
						  extraHyperLinkCondColumnValues=new String[cnt];
						  
						  for(int m=0;st.hasMoreTokens();m++){
							   String s2=st.nextToken();
							   //System.out.println(s2 + " >> "+" 1ST="+s2.substring(0,s2.indexOf(","))+" 2ND="+s2.substring(s2.indexOf(",")+1));
							   extraHyperLinkCondColumnNames[m]=s2.substring(0,s2.indexOf(","));
							   extraHyperLinkCondColumnValues[m]=s2.substring(s2.indexOf(",")+1);
							}
					  }
                    // EXTRA LINK INPUT CALCUTION:END	
				  
					// CREATING Misc Link+EXTRA LINK 
					// 1.IF extraHyperLinks is present then miscLink will be converted to hyperlink
					 if(extraHyperLinks!=null && extraHyperLinks.length()>0 && extraHyperLinksWidth!=null 
							 && extraHyperLinksWidth.length()>0){//EXTRA LINK
						 out.println("<td width='"+extraHyperLinksWidth+"%' align=\"center\">");
						 out.println("<TABLE>");
						 
							if(miscLink!=null && miscLink.length()>=0){
								out.println("<TR><td width='"+extraHyperLinksWidth+"%' align=\"center\">");
								//if(isPageViewMode || !haveMiscAccess ||(miscLinkConditionColumnName!=null && ht.get(miscLinkConditionColumnName).equals(miscLinkConditionColumnValue))){
								if(isPageViewMode || !haveMiscAccess ||conditionalColumnnameValueEvaluation(miscLinkConditionColumnName,miscLinkConditionColumnValue,ht)){
								
								//out.println("<img border=\"0\" width=\"16\" height=\"16\" src=\""+contextPath+"/image/"+v_them+"/misc_grid_icon_inactive.png\">");
									out.println("<u>"+miscLinkToolTip+"</u>");
								}else{
									// lpk is added FOR MULTI ENTRY 
									 out.println("<a href=\"" + miscLink + "?lpk="+lpkValue+"&pk="
											+ pkValue + "&task=" + miscLinkTask + "\" onclick=\"return confirmChieldLink('"+miscLinkConfirmationMsg+"')\" TITLE=\""+miscLinkToolTip+"\">");
									// out.println("<img border=\"0\" width=\"16\" height=\"16\" src=\""+contextPath+"/image/"+v_them+"/misc_grid_icon_active.png\" title=\""+miscLinkToolTip+"\">");
									 out.println(miscLinkToolTip+"</a>");
								}
								out.println("</TR></td>");
							}
						 
						  //2. NOW add extra hyperlink in the same column:START
							for(int r=0;r<noOfEntry;r++){
								out.println("<TR><td width='"+extraHyperLinksWidth+"%' align=\"center\">");
								if(sessInfo.haveAccess(extraHyperLinkAccessId[r]) && !conditionalColumnnameValueEvaluation(extraHyperLinkCondColumnNames[r],extraHyperLinkCondColumnValues[r],ht)){
									 out.println("<a href=\"" + extraHyperLinkActionNames[r] + "?lpk="+lpkValue+"&pk="
												+ pkValue + "&task=" + extraHyperLinkActionTask[r] + "\" onclick=\"return confirmChieldLink('"+extraHyperLinkConfirmationMsg[r]+"')\" TITLE=\""+extraHyperLinkTooltip[r]+"\" >");
									// out.println("<img border=\"0\" width=\"16\" height=\"16\" src=\""+contextPath+"/image/"+v_them+"/misc_grid_icon_active.png\" title=\""+miscLinkToolTip+"\">");
									 out.println(extraHyperLinkText[r]+"</a>");
										 
								}else{
									out.println("<u>"+extraHyperLinkText[r]+"</u>");
								}
								out.println("</TR></td>");
							}
						
						 //   add extra hyperlink in the same column:END
						 
						 out.println("</TABLE>");
					 
					 }else{
							if(miscLink!=null && miscLink.length()>=0){
								out.println("<td width=\"2%\" align=\"center\">");
								//if(isPageViewMode || !haveMiscAccess ||(miscLinkConditionColumnName!=null && ht.get(miscLinkConditionColumnName).equals(miscLinkConditionColumnValue))){
								if(isPageViewMode || !haveMiscAccess ||conditionalColumnnameValueEvaluation(miscLinkConditionColumnName,miscLinkConditionColumnValue,ht)){
							
								  out.println("<img border=\"0\" width=\"16\" height=\"16\" src=\""+contextPath+"/image/"+v_them+"/misc_grid_icon_inactive.png\">");
								}else{
									// lpk is added FOR MULTI ENTRY 
									out.println("<a href=\"" + miscLink + "?lpk="+lpkValue+"&pk="
										+ pkValue + "&task=" + miscLinkTask + "\" onclick=\"return confirmChieldLink('"+miscLinkConfirmationMsg+"')\">");
									out.println("<img border=\"0\" width=\"16\" height=\"16\" src=\""+contextPath+"/image/"+v_them+"/misc_grid_icon_active.png\" title=\""+miscLinkToolTip+"\">");
									out.println("</a>");
								}
								out.println("</td>");
		
							}
					 }
					
					
					// CREATING Child Link 
					if(childLink!=null && childLink.length()>=0){
						out.println("<td width=\"2%\" align=\"center\">");
						//if(isPageViewMode || !haveChildAccess ||(childLinkConditionColumnName!=null && ht.get(childLinkConditionColumnName).equals(childLinkConditionColumnValue))){
						//isPageViewMode has been deleted, it is disabling the child link in view mode - Sid :)
						if(/*isPageViewMode ||*/ !haveChildAccess ||conditionalColumnnameValueEvaluation(childLinkConditionColumnName,childLinkConditionColumnValue,ht)){
							out.println("<img border=\"0\" width=\"12\" height=\"14\" src=\""+contextPath+"/image/"+v_them+"/d_plus.gif\">");
						}else{
							// lpk is added FOR MULTI ENTRY 
							
							//------- Modification By Subhajit Basak: Dated:26/07/2012 --------------------------------------------------------------
							//Reason: In previous case form value was not submitted so while editing header no change refelection was showing
							//-----------------------------------------------------------------------------------------------------------------------
							//---------------------------------------- Previous Code: By : Anjan Da---------------------------------------------------
//							out.println("<a href=\"" + childLink + "?lpk="+lpkValue+"&pk="
//								+ pkValue + "&task=" + childLinkTask + "\" onclick=\"return confirmChieldLink('"+childLinkConfirmationMsg+"')\">");
//							
							//------------------------------------------- Previous Code End :Anjan DA------------------------------------------	
							//--------------------------------------- New Code Running : By Subhajit-------------------------------------------	
							 
							//'"+childLink+"',
							 out.println("<a href=\"javascript:submit('"+childLinkTask+"','"+lpkValue+"','"+pkValue+"')\" onclick=\"return confirmChieldLink('"+childLinkConfirmationMsg+"')\">");
						 //----------------------------------------- New Code ends --------------------------------------------------------------	
							out.println("<img border=\"0\" width=\"12\" height=\"14\" src=\""+contextPath+"/image/"+v_them+"/plus.gif\" title=\""+childLinkToolTip+"\">");
							out.println("</a>");
						}
						out.println("</td>");

					}
					// CREATING delete Link 
					if(deleteLink!=null && deleteLink.length()>=0){
						out.println("<td width=\"2%\" align=\"center\">");
						//if( isPageViewMode || !haveDeleteAccess||(deleteLinkConditionColumnName!=null && ht.get(deleteLinkConditionColumnName).equals(deleteLinkConditionColumnValue))){
						if( isPageViewMode || !haveDeleteAccess|| conditionalColumnnameValueEvaluation(deleteLinkConditionColumnName,deleteLinkConditionColumnValue,ht)){
							out.println("<img border=\"0\" width=\"12\" height=\"14\" src=\""+contextPath+"/image/"+v_them+"/d_minus.gif\">");
						}else{
							// lpk is added FOR MULTI ENTRY 
							
							//------- Modification By Subhajit Basak: Dated:26/07/2012 --------------------------------------------------------------
							//Reason: In previous case form value was not submitted so while editing header no change refelection was showing
							//-----------------------------------------------------------------------------------------------------------------------
							//---------------------------------------- Previous Code: By : Anjan Da---------------------------------------------------
//							    out.println("<a href=\"" + deleteLink + "?lpk="+lpkValue+"&pk="
//								+ pkValue + "&task=" + deleteLinkTask + "\" onclick=\"return confirmDeleteLink('"+deleteLinkConfirmationMsg+"')\" >");
							//---------------------------------------- Previous Code end: By : Anjan Da-----------------------------------------------
							//--------------------------------------- New Code Running : By Subhajit--------------------------------------------------	
							     out.println("<a href=\"javascript:submit( '"+ deleteLinkTask +"','"+lpkValue+"','"+pkValue+"')\" onclick=\"return confirmDeleteLink('"+deleteLinkConfirmationMsg+"')\">"
							    		 );
									
				         //----------------------------------------- New Code ends --------------------------------------------------------------
							out.println("<img border=\"0\" width=\"12\" height=\"14\" src="+contextPath+"/image/"+v_them+"/minus.gif title=\""+deleteLinkToolTip+"\"/>");
							out.println("</a>");
						}
						out.println("</td>");
					}					
					// new end
					out.println("</tr>");
					if (oddEvenTracker == 1) {
						oddEvenTracker = 2;
					} else {
						oddEvenTracker = 1;
					}
				}
			}
		   
			
		   out.println("</tbody>");
		   // TABLE BODY END ************************************************************
		    
		   out.println("</table>");
		   
		   out.println("</div>");
		   
		   
			out.println("<script type=\"text/javascript\" language=\"javascript\">");
			out.println("function submit(task,lpk,pk){");
//			out.println("alert(task)");
//			out.println("alert(lpk)");
//			out.println("alert(pk)");
			out.println("document.forms[0].elements['task'].value=task");
			out.println("document.forms[0].elements['lpk'].value=lpk");
			out.println("document.forms[0].elements['pk'].value=pk");
			out.println(" document.forms[0].submit() ;	 ");
			out.println("}");
			
			//if (!(valueList == null || valueList.size()<=0))
			out.println("$(document).ready(function(){$('#"+tbl_id+"').fixedHeaderTable({ altClass: 'odd',footer: true });});");
			out.println("$(window).resize(function(){$('#"+tbl_id+"').fixedHeaderTable({ altClass: 'odd',footer: true });});");
			
			out.println("</script>");

			
			//Pagination Work
			if(rootSearchActionTask!=null && rootSearchActionTask.length()>0){
				
				String[] reca = (String[])pageContext.getRequest().getAttribute("REC_CNT");
				@SuppressWarnings("unchecked")
				Map<String,String[]> params = pageContext.getRequest().getParameterMap();
				out.println("<script>");
				for(String key: params.keySet()){
					if(!key.equals("POS") && !key.equals("task"))
					out.println("if(document.getElementById('gridRootSearchForm').elements['"+key+"']!=null)document.getElementById('gridRootSearchForm').elements['"+key+"'].value=\""+((String[])params.get(key))[0].replaceAll("\"", "'") +"\"");
				}
				out.println("</script>");
				
			    if(reca!=null){
			    	
			    	int totr = Integer.parseInt(reca[1]);
			    	int nxtc = Integer.parseInt(reca[3])+1;
			    	int prev = Integer.parseInt(reca[2])-10;
			    	
			    	String pgSel = "<select onchange=\"document.getElementById('gridRootSearchForm').elements['POS'].value=this.value;document.getElementById('gridRootSearchForm').submit()\">";
			    	for(int i=1;i<=totr;i+=10){
			    		if(i==prev+10)pgSel += "<option selected=selected value='"+i+"' '>"+i+"</option>";
			    		else pgSel += "<option value='"+i+"'>"+i+"</option>"; 
			    	}
			    	pgSel += "</select>";

			    	out.print("<table style='width:100%'><tr><td style='width:50%;text-align:left'>");
			    	out.print(pgSel+ " to " +reca[3] + " of " + reca[1] + " Records");
			    	out.print("</td><td style='width:50%;text-align:right'>");
			    	
			    	if(prev>0){
			    		out.print(" <input type=button style='width:75px;height:25px;' value='<<First' onclick=\"document.getElementById('gridRootSearchForm').elements['POS'].value=1;document.getElementById('gridRootSearchForm').submit()\">");
			    		out.print(" <input type=button style='width:75px;height:25px;' value='<Previous' onclick=\"document.getElementById('gridRootSearchForm').elements['POS'].value="+prev+";document.getElementById('gridRootSearchForm').submit()\">");
			    	}
			    	else {
			    		out.print(" <input type=button style='width:75px;height:25px;background:#D2D2D2;' disabled value='<< First'>");
			    		out.print(" <input type=button style='width:75px;height:25px;background:#D2D2D2;' disabled value='< Previous'>");
			    	}
			    	if(nxtc<=totr){
			    		out.print(" <input type=button style='width:75px;height:25px;' value='Next >' onclick=\"document.getElementById('gridRootSearchForm').elements['POS'].value="+nxtc+";document.getElementById('gridRootSearchForm').submit()\">");
			    		out.print(" <input type=button style='width:75px;height:25px;' value='Last >>' onclick=\"document.getElementById('gridRootSearchForm').elements['POS'].value="+(((totr/10)*10)+1)+";document.getElementById('gridRootSearchForm').submit()\">");
			    	}
			    	else {
			    		out.print(" <input type=button style='width:75px;height:25px;background:#D2D2D2;' disabled value='Next >'>");
			    		out.print(" <input type=button style='width:75px;height:25px;background:#D2D2D2;' disabled value='Last >>'>");
			    	}
					out.print("</td></tr></table>");
			    }
				
			}
			
		    
			
			
			

			
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		oddEvenTracker=2;
		return super.doStartTag();
	}

	/**
	 * @param conditionColumnName
	 * @param conditionColumnValue
	 * @param ht
	 * @return true if Disabling is required else false
	 */
	private boolean conditionalColumnnameValueEvaluation(
			String conditionColumnName,
			String conditionColumnValue, Hashtable<String, String> ht) {
		
		  int noOfEntryInConditionalCol=0;
		
		  String condition;
		  String condColumnValue[]=null;
	
		  
		  
		  if(conditionColumnName!=null && conditionColumnName.length()>0){
			  
			  if(conditionColumnValue.indexOf(",")<0){
				 return conditionColumnName!=null && ht.get(conditionColumnName).equals(conditionColumnValue);
			  }
				  
			conditionColumnValue=conditionColumnValue+"||OR"; // to keep opening an option to use condition for more than one column name
			String s = conditionColumnValue;
			String delimeter=",";
			
			int idx=s.indexOf("||");
			int idx2=s.indexOf(",");
			if(idx<0 || idx2<0)
				 new Exception("You must have both \",\" and \"||\" in conditionColunmValue attribute for GridTag");
			
			condition=s.substring(idx+2);
			s=s.substring(0, idx);
			
			//System.out.println(s);
			
			StringTokenizer st =new StringTokenizer(s,delimeter);
			noOfEntryInConditionalCol=st.countTokens();
			condColumnValue		=new String[noOfEntryInConditionalCol];
			for(int i=0;st.hasMoreTokens();i++)
				condColumnValue[i]=st.nextToken();
			
			boolean intermediateResult=false;
			for(int k=0;k<condColumnValue.length;k++){
	//			if(condition.toUpperCase().equals("AND"))
					intermediateResult = intermediateResult || (conditionColumnName!=null && ht.get(conditionColumnName).equals(condColumnValue[k]));
	//			if(condition.toUpperCase().equals("AND"))
	//				intermediateResult = intermediateResult || (conditionColumnName!=null && ht.get(conditionColumnName).equals(condColumnValue[k]));
				
			}
			return intermediateResult;
		  }
		return false;
	}

	private String[] getColorCode(String colName,String value) throws Exception{
		// CONDITIONAL FORMATTING :START
		
		boolean isNumberValue=true;
		if(value==null || (value!=null && value.length()==0)){
			isNumberValue=false;
		}else{
			try{
				Float.valueOf(value);
			}catch(Exception eex){
				isNumberValue=false;
			}
		}
		
		try{
		String bgFG[]=new String[]{null,null};
		
		if(conditionalFormattingObjArr==null)
			return new String[]{null,null};
		boolean condColFound=false;
		for(int i=0;i<conditionalFormattingObjArr.length;i++){
				String columnNM= (String)conditionalFormattingObjArr[i][0];
				//System.out.println("COL NM> "+columnNM);
				if(columnNM!=null && columnNM.equalsIgnoreCase(colName)){//COND NAME A
					ArrayList al=(ArrayList)conditionalFormattingObjArr[i][1] ;
					for(int k=0;k<al.size();k++){
						       
								String condStr=(String)al.get(k);
								// System.out.println("Col NM= " + columnNM + " Cond= "+condStr);
								String condElements[]=condStr.split(",");
								
								if(condElements.length<4){
									String tmpCondElements[]= new String[]{condElements[0],condElements[1],condElements[2],null};
									condElements=tmpCondElements;
								}
								// ***************************************************************** 
								
								if(condStr.startsWith(GridTag.STRING_EXACT_MATCH)){
									if(condElements[1].equals(value)){
										bgFG= new String[]{condElements[2],condElements[3]};
										condColFound=true;
										continue;
									}
								}
								if(condStr.startsWith(GridTag.STRING_STARTS_WITH)){
									if(condElements[1].startsWith(value)){
										bgFG= new String[]{condElements[2],condElements[3]};
										condColFound=true;
										continue;
									}
								}
								if(condStr.startsWith(GridTag.STRING_CONTAINS)){
									if(condElements[1].contains(value)){
										bgFG= new String[]{condElements[2],condElements[3]};
										condColFound=true;
										continue;
									}
								}
								// *****************************************************************
								
								if(condStr.startsWith(GridTag.NUMBER_EQUAL_TO) && isNumberValue){
									if(Float.valueOf(condElements[1]).equals(Float.valueOf(value))){
										bgFG= new String[]{condElements[2],condElements[3]};
										condColFound=true;
										continue;
									}
								}
								// ***********************	RANGE CHECK ******************************************
								
								String[] compoundClauseArr=null;
								String firstPart,secondPartCondName,secondPartCondVal=null;
								firstPart=secondPartCondName=secondPartCondVal=null;
								String secondPartCompoundClause=null;
								String condType=null;

								if(condElements[1].contains("&&")){
								  compoundClauseArr=condElements[1].split("&&");
								  condType="&&";
								}
								else if(condElements[1].contains("||")){
									compoundClauseArr=condElements[1].split("||");
									condType="||";
								}
								if(condType!=null){
									firstPart=compoundClauseArr[0];
									secondPartCompoundClause=compoundClauseArr[1];
									
									String secondPartCompoundClauseArr[] = secondPartCompoundClause.split("%");
									secondPartCondName=secondPartCompoundClauseArr[0];
									secondPartCondVal=secondPartCompoundClauseArr[1];
								}
								if(isNumberValue){
									if(condType==null){
												if(condStr.startsWith(GridTag.NUMBER_GREATER_THAN)){
													if(Float.valueOf(value)>Float.valueOf(condElements[1])){
														bgFG= new String[]{condElements[2],condElements[3]};
														condColFound=true;
														continue;
													}
												}
												if(condStr.startsWith(GridTag.NUMBER_LESS_THAN)){
													if(Float.valueOf(value)<Float.valueOf(condElements[1])){
														bgFG= new String[]{condElements[2],condElements[3]};
														condColFound=true;
														continue;
													}
												}
												if(condStr.startsWith(GridTag.NUMBER_GREATER_EQUAL_TO)){
														if(Float.valueOf(value)>=Float.valueOf(condElements[1])){
															bgFG= new String[]{condElements[2],condElements[3]};
															condColFound=true;
															continue;
														}
												}
												if(condStr.startsWith(GridTag.NUMBER_LESS_EQUAL_TO)){
													if(Float.valueOf(value)<=Float.valueOf(condElements[1])){
														bgFG= new String[]{condElements[2],condElements[3]};
														condColFound=true;
														continue;
													}
											    }
									}else{// COMBINATION OF CONDITION:START 
										// AND CLAUSE:START
										if(condStr.startsWith(GridTag.NUMBER_LESS_THAN) && condType.equals("&&") && secondPartCondName.equals(GridTag.NUMBER_GREATER_THAN) ){
											if(Float.valueOf(value)<Float.valueOf(firstPart) && Float.valueOf(value)>Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_LESS_THAN) && condType.equals("&&") && secondPartCondName.equals(GridTag.NUMBER_GREATER_EQUAL_TO) ){
											if(Float.valueOf(value)<Float.valueOf(firstPart) && Float.valueOf(value)>=Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_GREATER_THAN) && condType.equals("&&") && secondPartCondName.equals(GridTag.NUMBER_LESS_THAN) ){
											if(Float.valueOf(value)>Float.valueOf(firstPart) && Float.valueOf(value)<Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_GREATER_THAN) && condType.equals("&&") && secondPartCondName.equals(GridTag.NUMBER_LESS_EQUAL_TO) ){
											if(Float.valueOf(value)>Float.valueOf(firstPart) && Float.valueOf(value)<=Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_LESS_EQUAL_TO) && condType.equals("&&") && secondPartCondName.equals(GridTag.NUMBER_GREATER_THAN) ){
											if(Float.valueOf(value)<=Float.valueOf(firstPart) && Float.valueOf(value)>Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_LESS_EQUAL_TO) && condType.equals("&&") && secondPartCondName.equals(GridTag.NUMBER_GREATER_EQUAL_TO) ){
											if(Float.valueOf(value)<=Float.valueOf(firstPart) && Float.valueOf(value)>=Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_GREATER_EQUAL_TO) && condType.equals("&&") && secondPartCondName.equals(GridTag.NUMBER_LESS_THAN) ){
											if(Float.valueOf(value)>=Float.valueOf(firstPart) && Float.valueOf(value)<Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_GREATER_EQUAL_TO) && condType.equals("&&") && secondPartCondName.equals(GridTag.NUMBER_LESS_EQUAL_TO) ){
											if(Float.valueOf(value)>=Float.valueOf(firstPart) && Float.valueOf(value)<=Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										// AND CLAUSE:END
										// OR CLAUSE: START
										if(condStr.startsWith(GridTag.NUMBER_EQUAL_TO) && condType.equals("||") && secondPartCondName.equals(GridTag.NUMBER_EQUAL_TO) ){
											if(Float.valueOf(value)>=Float.valueOf(firstPart) || Float.valueOf(value)<=Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										//---------------------
										if(condStr.startsWith(GridTag.NUMBER_LESS_THAN) && condType.equals("||") && secondPartCondName.equals(GridTag.NUMBER_GREATER_THAN) ){
											if(Float.valueOf(value)<Float.valueOf(firstPart) || Float.valueOf(value)>Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_LESS_THAN) && condType.equals("||") && secondPartCondName.equals(GridTag.NUMBER_GREATER_EQUAL_TO) ){
											if(Float.valueOf(value)<Float.valueOf(firstPart) || Float.valueOf(value)>=Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_GREATER_THAN) && condType.equals("||") && secondPartCondName.equals(GridTag.NUMBER_LESS_THAN) ){
											if(Float.valueOf(value)>Float.valueOf(firstPart) || Float.valueOf(value)<Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_GREATER_THAN) && condType.equals("||") && secondPartCondName.equals(GridTag.NUMBER_LESS_EQUAL_TO) ){
											if(Float.valueOf(value)>Float.valueOf(firstPart) || Float.valueOf(value)<=Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_LESS_EQUAL_TO) && condType.equals("||") && secondPartCondName.equals(GridTag.NUMBER_GREATER_THAN) ){
											if(Float.valueOf(value)<=Float.valueOf(firstPart) || Float.valueOf(value)>Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_LESS_EQUAL_TO) && condType.equals("||") && secondPartCondName.equals(GridTag.NUMBER_GREATER_EQUAL_TO) ){
											if(Float.valueOf(value)<=Float.valueOf(firstPart) || Float.valueOf(value)>=Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_GREATER_EQUAL_TO) && condType.equals("||") && secondPartCondName.equals(GridTag.NUMBER_LESS_THAN) ){
											if(Float.valueOf(value)>=Float.valueOf(firstPart) || Float.valueOf(value)<Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										if(condStr.startsWith(GridTag.NUMBER_GREATER_EQUAL_TO) && condType.equals("||") && secondPartCondName.equals(GridTag.NUMBER_LESS_EQUAL_TO) ){
											if(Float.valueOf(value)>=Float.valueOf(firstPart) || Float.valueOf(value)<=Float.valueOf(secondPartCondVal)){
												bgFG= new String[]{condElements[2],condElements[3]};
												condColFound=true;
												continue;
											}
									    }
										// OR CLAUSE: END
									}// COMBINATION OF CONDITION:END
					        }// if  isNumberValue check	
						}//INNER FOR
				    }//COND NAME A:END
				if(condColFound)
					  break;
		}//OUTER FOR

			
		
		
		
//		System.out.println("conditionalFormatting "+conditionalFormatting);
//		StringTokenizer condFormatToken=new StringTokenizer(conditionalFormatting, "$"); 
//
//		conditionalFormattingCols = new String[condFormatToken.countTokens()];
//		int idx=0;
//		while(condFormatToken.hasMoreTokens()){
//			String token=condFormatToken.nextToken();
//			String ss[] =token.split(":");
//			StringTokenizer valToken=new StringTokenizer(":");
//			conditionalFormattingCols[idx++]=ss[0];
//			
//		}
//		for(int i=0;i<conditionalFormattingCols.length;i++){
//			
//		System.out.println("Cond Format Col Name= "+conditionalFormattingCols[i]);
//		}
		
		return bgFG;
		}catch(Exception e){
			e.printStackTrace();
			throw new Exception("Error in format of Conditional Format field in Grid Tag");
			
		}
		// CONDITIONAL FORMATTING :END
	}

	@Override
	public int doEndTag() throws JspException {
		return super.doEndTag();
	}

	private String removeLeadingTrailingCommas(String pkValue) {

		if (pkValue.startsWith(","))
			pkValue = pkValue.substring(1);
		return pkValue;
	}

	private void populateData() {
		
		Object ob = null;
		if(gridID!=null && gridID.length()>0)
		  ob = pageContext.getRequest().getAttribute(gridID);
		else
		  ob = pageContext.getRequest().getAttribute("showPageGridData");
		
		if (ob != null)
			valueList = (ArrayList<Hashtable<String, String>>) ob;
		else
			valueList = null;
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

	public String getPrimaryKeys() {
		return primaryKeys;
	}

	public void setPrimaryKeys(String primaryKeys) {
		this.primaryKeys = primaryKeys;
	}

	public String getHyperLinkdField() {
		return hyperLinkdField;
	}

	public void setHyperLinkdField(String hyperLinkdField) {
		this.hyperLinkdField = hyperLinkdField;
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

	

	public String getAlternetText() {
		return alternetText;
	}

	public void setAlternetText(String alternetText) {
		this.alternetText = alternetText;
	}

	public boolean isSearchRequied() {
		return isSearchRequied;
	}

	public void setIsSearchRequied(boolean isSearchRequied) {
		this.isSearchRequied = isSearchRequied;
	}
	public void setIsSearchRequied(String isRequied) {
		if (isRequied != null && isRequied.length() > 0) {
			if (isRequied.equals("TRUE") || isRequied.equals("true")
					|| isRequied.equals("True"))
				this.isSearchRequied = true;
			else
				this.isSearchRequied = false;
		}
	}

	public String getChildLink() {
		return childLink;
	}

	public void setChildLink(String childLink) {
		this.childLink = childLink;
	}

	public String getChildLinkTask() {
		return childLinkTask;
	}

	public void setChildLinkTask(String childLinkTask) {
		this.childLinkTask = childLinkTask;
	}

	public String getChildLinkToolTip() {
		return childLinkToolTip;
	}

	public void setChildLinkToolTip(String childLinkToolTip) {
		this.childLinkToolTip = childLinkToolTip;
	}

	public String getDeleteLink() {
		return deleteLink;
	}

	public void setDeleteLink(String deleteLink) {
		this.deleteLink = deleteLink;
	}

	public String getDeleteLinkTask() {
		return deleteLinkTask;
	}

	public void setDeleteLinkTask(String deleteLinkTask) {
		this.deleteLinkTask = deleteLinkTask;
	}

	public String getDeleteLinkToolTip() {
		return deleteLinkToolTip;
	}

	public void setDeleteLinkToolTip(String deleteLinkToolTip) {
		this.deleteLinkToolTip = deleteLinkToolTip;
	}

	

	public String getTableLabel() {
		return tableLabel;
	}

	public void setTableLabel(String tableLabel) {
		this.tableLabel = tableLabel;
	}

	public int getRowPerpage() {
		return rowPerpage;
	}

	public void setRowPerpage(int rowPerpage) {
		this.rowPerpage = rowPerpage;
	}

	public String getChildLinkConditionColumnName() {
		return childLinkConditionColumnName;
	}

	public void setChildLinkConditionColumnName(String childLinkConditionColumnName) {
		this.childLinkConditionColumnName = childLinkConditionColumnName;
	}

	public String getChildLinkConditionColumnValue() {
		return childLinkConditionColumnValue;
	}

	public void setChildLinkConditionColumnValue(
			String childLinkConditionColumnValue) {
		this.childLinkConditionColumnValue = childLinkConditionColumnValue;
	}

	public String getDeleteLinkConditionColumnName() {
		return deleteLinkConditionColumnName;
	}

	public void setDeleteLinkConditionColumnName(
			String deleteLinkConditionColumnName) {
		this.deleteLinkConditionColumnName = deleteLinkConditionColumnName;
	}

	public String getDeleteLinkConditionColumnValue() {
		return deleteLinkConditionColumnValue;
	}

	public void setDeleteLinkConditionColumnValue(
			String deleteLinkConditionColumnValue) {
		this.deleteLinkConditionColumnValue = deleteLinkConditionColumnValue;
	}

	public String getColumnLengths() {
		return columnLengths;
	}

	public void setColumnLengths(String columnLengths) {
		this.columnLengths = columnLengths;
	}

	public String getChildLinkConfirmationMsg() {
		return childLinkConfirmationMsg;
	}

	public void setChildLinkConfirmationMsg(String childLinkConfirmationMsg) {
		this.childLinkConfirmationMsg = childLinkConfirmationMsg;
	}

	public String getDeleteLinkConfirmationMsg() {
		return deleteLinkConfirmationMsg;
	}

	public void setDeleteLinkConfirmationMsg(String deleteLinkConfirmationMsg) {
		this.deleteLinkConfirmationMsg = deleteLinkConfirmationMsg;
	}

	public int getTableHeightInPx() {
		return tableHeightInPx;
	}

	public void setTableHeightInPx(int tableHeightInPx) {
		this.tableHeightInPx = tableHeightInPx;
	}

	public String getChildLinkAccessID() {
		return childLinkAccessID;
	}

	public void setChildLinkAccessID(String childLinkAccessID) {
		this.childLinkAccessID = childLinkAccessID;
	}

	public void setSearchRequied(boolean isSearchRequied) {
		this.isSearchRequied = isSearchRequied;
	}

	public String getDetailLinkAccessID() {
		return detailLinkAccessID;
	}

	public void setDetailLinkAccessID(String detailLinkAccessID) {
		this.detailLinkAccessID = detailLinkAccessID;
	}

	public String getDeleteLinkAccessID() {
		return deleteLinkAccessID;
	}

	public void setDeleteLinkAccessID(String deleteLinkAccessID) {
		this.deleteLinkAccessID = deleteLinkAccessID;
	}

	public String getGridID() {
		return gridID;
	}

	public void setGridID(String gridID) {
		this.gridID = gridID;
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

	public String getSearchPageResultName() {
		return searchPageResultName;
	}

	public void setSearchPageResultName(String searchPageResultName) {
		this.searchPageResultName = searchPageResultName;
	}

	public String getMiscLinkAccessID() {
		return miscLinkAccessID;
	}

	public void setMiscLinkAccessID(String miscLinkAccessID) {
		this.miscLinkAccessID = miscLinkAccessID;
	}

	public String getMiscLink() {
		return miscLink;
	}

	public void setMiscLink(String miscLink) {
		this.miscLink = miscLink;
	}

	public String getMiscLinkTask() {
		return miscLinkTask;
	}

	public void setMiscLinkTask(String miscLinkTask) {
		this.miscLinkTask = miscLinkTask;
	}

	public String getMiscLinkToolTip() {
		return miscLinkToolTip;
	}

	public void setMiscLinkToolTip(String miscLinkToolTip) {
		this.miscLinkToolTip = miscLinkToolTip;
	}

	public String getMiscLinkConfirmationMsg() {
		return miscLinkConfirmationMsg;
	}

	public void setMiscLinkConfirmationMsg(String miscLinkConfirmationMsg) {
		this.miscLinkConfirmationMsg = miscLinkConfirmationMsg;
	}

	public String getMiscLinkConditionColumnName() {
		return miscLinkConditionColumnName;
	}

	public void setMiscLinkConditionColumnName(String miscLinkConditionColumnName) {
		this.miscLinkConditionColumnName = miscLinkConditionColumnName;
	}

	public String getMiscLinkConditionColumnValue() {
		return miscLinkConditionColumnValue;
	}

	public void setMiscLinkConditionColumnValue(String miscLinkConditionColumnValue) {
		this.miscLinkConditionColumnValue = miscLinkConditionColumnValue;
	}

	public String getConditionalFormatting() {
		return conditionalFormatting;
	}

	public void setConditionalFormatting(String conditionalFormatting) {
		this.conditionalFormatting = conditionalFormatting;
	}

	public String getExtraHyperLinks() {
		return extraHyperLinks;
	}

	public void setExtraHyperLinks(String extraHyperLinks) {
		this.extraHyperLinks = extraHyperLinks;
	}

	public String getExtraHyperLinksWidth() {
		return extraHyperLinksWidth;
	}

	public void setExtraHyperLinksWidth(String extraHyperLinksWidth) {
		this.extraHyperLinksWidth = extraHyperLinksWidth;
	}

	public String getExtraHyperLinksColumnConditions() {
		return extraHyperLinksColumnConditions;
	}

	public void setExtraHyperLinksColumnConditions(
			String extraHyperLinksColumnConditions) {
		this.extraHyperLinksColumnConditions = extraHyperLinksColumnConditions;
	}

	public String getRootSearchActionName() {
		return rootSearchActionName;
	}

	public void setRootSearchActionName(String rootSearchActionName) {
		this.rootSearchActionName = rootSearchActionName;
	}

	public String getRootSearchActionTask() {
		return rootSearchActionTask;
	}

	public void setRootSearchActionTask(String rootSearchActionTask) {
		this.rootSearchActionTask = rootSearchActionTask;
	}

	public String getSearchFields() {
		return searchFields;
	}

	public void setSearchFields(String searchFields) {
		this.searchFields = searchFields;
	}
}
