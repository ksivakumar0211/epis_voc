<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%-- <%
String param1 = request.getSession().getAttribute("locParam").toString();
//String param2=request.getSession().getAttribute("PARAM2").toString();
System.out.println(param1);
//System.out.println(param2);
%> --%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<script>var gateLoc = '<%=request.getSession().getAttribute("locParam")==null?request.getParameter("param"):(String)request.getSession().getAttribute("locParam")%>';</script>

<body>
	<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="AgentGatepassCollectionAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />	
				</s:form>
		
			    <g:QuickLink linkAccessId="agent.application.agentGatepassCollection.add" text="Click here to Add new Agent Gatepass Collection" 
				     task="add" params="'+gateLoc+'"/>		 
		    </td>
	    </tr>
	    
	    <%-- <tr>
    		<td>
    			<input type="hidden" name="location2" value="<%=param1 %>" />
				<input type="hidden" name="rpt_path" value="<%=param2 %>" />
    		</td>
    	</tr> --%>
    </table>
    
	<g:Grid tableLabel="Agent Gatepass Collection :"
			detailLinkAccessID="agent.application.agentGatepassCollection.show.grid.hyperlink"
	        fieldNames="gatepass_no,cfs_date_s,passrate_code,rate,no_of_person,vehicle_pvt_equip,valid_from_s,valid_to_s,locationDesc,tot_amount"
			columnNames="Gate Pass Number,Gatepass&nbspDate&nbspTime,Pass&nbspRate&nbspCode,Rate,No of Person,Vehicle&nbspNo,Valid&nbspFrom,Valid&nbspUpto,Location,Amount"
			columnLengths="10,10,10,6,10,12,12,10,12,20"
			hyperLinkdField="gatepass_no" primaryKeys="gatepass_license_id"
			actionName="AgentGatepassCollectionAction.action" task="edit" 
			tableHeightInPx="250" 
			
			rootSearchActionName="AgentGatepassCollectionAction.action"
			rootSearchActionTask="filteredShow"	
						
			extraHyperLinks="AgentGatepassCollectionAction.action,billGenerate,Print Report,Do you want to Print Report?,portOperation.transaction.weighmentEndorsement.show.grid.hyperlink,Click to Print Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="locationDesc,X"
		/>
			
			
			<!-- deleteLinkAccessID="cargoOperation.transaction.gatepassLicense.show.delete"
			deleteLink="GatepassLicenseAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Gatepass & License"
			deleteLinkConfirmationMsg="Sure To Delete this Gatepass & License?" -->
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"	 
		searchPageResultName="show"-->
				
			<!-- searchPageResultName="show"			 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
	
	<script type="text/javascript">
		/* locParam();
		function locParam(){
			var param1 = document.getElementsByName("location2")[0].value;
			var l = document.getElementsByTagName("g:QuickLink").toString();
			alert(l);
			if(param1=='GG'){
				
			}
			
		} */
	</script>
	
</html>
