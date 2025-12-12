<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g" %>

<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>

<body>
<jsp:include page="/jsp/common/header.jsp" />

<table width="100%">
 		<tr>
		    <td align="right">
		
			    <s:form action="LinerPartyMappingAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.master.linerPartyMapping.add" text="Click here to add new Line Party Mapping" 
				     task="add" />		 
		    </td>
	    </tr>
</table>

<!-- Access key modified on 16.09.2013,according to the Access allocation (nirmalendu da)-->
<g:Grid tableLabel="Liner Party Mapping:"
	    
		detailLinkAccessID="containerOperations.master.linerPartyMapping.show.grid.hyperlink"
	    
	    fieldNames="sical_line_code,party_cd,sap_line_cd,sap_paying_party_cd,sap_line_name,sap_paying_party_name"
		columnNames="Old Line Code,Old Paying Party Code,New Line Code,New Paying Party Code,New Line Name,New Paying Party Name"
		columnLengths="10,10,10,10,35,35"
		hyperLinkdField="sical_line_code" primaryKeys="sical_line_code"
		actionName="LinerPartyMappingAction.action" task="edit" 
		
		tableHeightInPx="290" 		
		
		rootSearchActionName="LinerPartyMappingAction.action"
		rootSearchActionTask="filteredShow"			
		
	/>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>