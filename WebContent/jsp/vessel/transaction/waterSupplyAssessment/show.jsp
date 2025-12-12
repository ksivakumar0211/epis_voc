<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">


<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
request.getSession().setAttribute("_PARAM","all");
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
		
			    <s:form action="ServicePlanAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			 <%--    <g:QuickLink linkAccessId="vessel.transaction.servicePlan.show.grid.hyperlink" text="Click here to add new Service Planning" 
				     task="add" />		  --%>
		    </td>
	    </tr>
    </table>
    <g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
   
	<g:Grid tableLabel="Water Supply:"
					detailLinkAccessID="vessel.transaction.tugHireAssessment.hyperlink"
					fieldNames="vessel_no,vslName,calinv_vcn,imo_number,vessel_type,agentName,agentCode" 
					columnNames="Vessel Number,Vessel  Name,VCN,Type of Vessel,IMO Number,Agent Name,Agent Code"
					columnLengths="10,10,10,10,10,20,10"
					hyperLinkdField="vessel_no" primaryKeys="calinv_vcn,vessel_no,agentCode"
					tableHeightInPx="200"
					actionName="ServicePlanAction.action" task="onGridClickForDetailRecordEditWaterSupply"
					
					rootSearchActionName="ServicePlanAction.action"
					rootSearchActionTask="filteredShowWaterSupply"	/>
	
	</body>

</html>
