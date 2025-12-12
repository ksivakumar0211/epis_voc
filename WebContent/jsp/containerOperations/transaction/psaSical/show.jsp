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
		
			    <s:form action="PsaSicalAction">
					<s:hidden name="task" value="edit" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.transaction.assessment.add" text="Click here to add new PSA SICAL" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="PSA SICAL:"
		detailLinkAccessID="containerOperations.transaction.assessment.hyperlink"
	    fieldNames="container_no,container_length_in_foot,vcn,in_date_time_s,out_date_time_s"
		columnNames="Container No.,Container Length,VCN,Actual Date In,Actual Date Out"
		columnLengths="15,15,15,15,15"
		hyperLinkdField="container_no" primaryKeys="container_no,vcn"
		actionName="PsaSicalAction.action" task="edit" 
		tableHeightInPx="300" 	
		
			rootSearchActionName="PsaSicalAction.action"
			rootSearchActionTask="filteredShow"	
		
		 />
		<!--  hyperLinkdField="endorsement_no" primaryKeys="endorsement_no" -->
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
