<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>

<body>
	<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="VesselAssessmentAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<%
			    String set=(String)request.getSession().getAttribute("RESHOW");
				String param=(String)request.getSession().getAttribute("_PARAM");		
		       if(set.equals("_DISABLED"))
			    {
				    	   if(param.equals("all"))
				    	   {
			    %>
						<g:QuickLink text="Click here to add new Vessel Assessment" 
						     		 task="add" />
						     					 
			    <%
				    	   }
					    else if(param.equals("tugHire"))
					    { 
					         %>
					    	  <a href="javascript:submitQuickLnk('ServicePlanAction','add')" >Click here to add new Tug Hire Assessment</a>
					    	
					    	<%
					    	
					    }
       }
     else
    	 if(set.equals("_ENABLED"))
    	 {
     %>
         <g:QuickLink text="Click here to add new Vessel Re-Assessment" 
				     		 task="readd" />
     
     <%
    	 }
     %>			     					 
				     					 
		    </td>
	    </tr>
	   
    </table>
    
    
      <%
			   set=(String)request.getSession().getAttribute("RESHOW");
		       if(set.equals("_DISABLED"))
			    {
	    %>
			<g:Grid tableLabel="Vessel Assessment:"
					detailLinkAccessID="vessel.transaction.Vesselassessment.show.grid.hyperlink"
			        fieldNames="vessel_no,vessel_name,agent,bill_asst_no,bill_asst_dt_s,billing_mode_flag_desc,total_bill_due_amt"
					columnNames="Vessel No,Vessel Name,Agent,Assessment No,Assessment Date,Billing Mode,Total Bill Amount"
					columnLengths="10,10,10,10,10,10,10"
					hyperLinkdField="vessel_no" 
					primaryKeys="bill_asst_no"
					actionName="VesselAssessmentAction.action" 
					task="edit" 
					tableHeightInPx="250" 						
					rootSearchActionName="VesselAssessmentAction.action"
			        rootSearchActionTask="filteredShow"
			        
			        extraHyperLinks="VesselAssessmentAction.action,billGenerate,Print Report,Do you want to generate report?,vessel.transaction.Vesselassessment.show.grid.hyperlink,Click to Print Report"
					extraHyperLinksWidth="7"
					extraHyperLinksColumnConditions="billing_mode_flag_desc,z"	
	
			/>
      <%
     
		         }
		     else
		    	 if(set.equals("_ENABLED"))
		    	  {
     %>
			     <g:Grid tableLabel="Vessel Re-Assessment:"
								detailLinkAccessID="vessel.transaction.VesselReassessment.show.grid.hyperlink"
						        fieldNames="vessel_no,vessel_name,agent,bill_asst_no,bill_asst_dt_s,billing_mode_flag_desc,total_bill_due_amt"
								columnNames="Vessel No,Vessel Name,Agent,Assessment No,Assessment Date,Billing Mode,Total Bill Amount"
								columnLengths="10,10,10,10,10,10,10"
								hyperLinkdField="vessel_no" 
								primaryKeys="bill_asst_no"
								actionName="VesselAssessmentAction.action" 
								task="edit" 
								tableHeightInPx="250" 						
								rootSearchActionName="VesselAssessmentAction.action"
						        rootSearchActionTask="filteredShow"
				
						/>
     
     <%
    	 }
     %>
    
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
<script>
 function submitQuickLnk(action,task)
 {
	 document.forms[0].elements['task'].value=task;
	 document.forms[0].action=action;
	 document.forms[0].submit() ;
 }
</script>
</html>