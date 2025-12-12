<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>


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
		
			    <s:form action="AgentConversionAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.transaction.agentConversion.add" text="Click here to add new Agent Conversion" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	
<%-- 	<g:Grid tableLabel="Agent Conversion:" --%>
<!-- 		detailLinkAccessID="vessel.transaction.agentConversion.show.grid.hyperlink" -->
<!-- 	  	fieldNames="vessel_number,vessel_name,calinv_vcn,vessel_type_name,imo_number,agentName,conv_date_s"  -->
<!-- 		columnNames="Vessel Number,Vessel  Name,VCN,Type Of Vessel,IMO Number,Converted Agent,Converted Date" -->
<!-- 		columnLengths="10,10,10,10,10,10,15" -->
<!-- 		hyperLinkdField="vessel_number" primaryKeys="calinv_vcn,calinv_amendment_number" -->
<!-- 		actionName="AgentConversionAction.action" task="edit"  -->
<!-- 		tableHeightInPx="300" 	 -->
<!-- 		conditionalFormatting="approvalStatus:SEE,Yes,,Green@SEE,No,,Red" -->
<!-- 		rootSearchActionName="AgentConversionAction.action" -->
<!-- 		rootSearchActionTask="filteredShow"	 -->
		
<!-- 		 /> -->
		 
		<g:Grid tableLabel="Agent Conversion:"
		detailLinkAccessID="vessel.transaction.agentConversion.show.grid.hyperlink"
	  	fieldNames="vessel_number,vessel_name,agentName,convAgentName,conv_date_s,remarks" 
		columnNames="Vessel Number,Vessel Name,Agent,Converted Agent,Converted Date,Remarks"
		columnLengths="10,10,10,10,10,10"
		hyperLinkdField="vessel_number" primaryKeys="calinv_vcn,calinv_amendment_number"
		actionName="AgentConversionAction.action" task="edit" 
		tableHeightInPx="300" 	
		conditionalFormatting="approvalStatus:SEE,Yes,,Green@SEE,No,,Red"
		rootSearchActionName="AgentConversionAction.action"
		rootSearchActionTask="filteredShow"	
		
		 />
		 
		 
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
