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
		
			    <s:form action="IncidentReportAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />
				</s:form>
		
	 
		    </td>
	    </tr>
    </table>
    
    <g:Grid tableLabel="Incident"
	    fieldNames="vcn,imdg_un_no,incident_date_s"
		columnNames="VCN,UN No,Date-Time,"
		columnLengths="30,30,30"
		hyperLinkdField="vcn" primaryKeys="vcn,imdg_un_no"
		actionName="IncidentReportAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		rootSearchActionName="IncidentReportAction.action"
		rootSearchActionTask="filteredShow"
	
		
	/>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
