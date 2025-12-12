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
		
			    <s:form action="PortAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />	
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.master.port.add" text="Click here to add new Port" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
 
	
	<g:Grid tableLabel="Port:"
	detailLinkAccessID="vessel.master.port.show.grid.hyperlink"
	    fieldNames="port_nm,country_name,pcs_port_cd,delFlagDesc"
		columnNames="Port Name,Country Name,PCS Port Code,Active"
		columnLengths="20,20,20,10"
		hyperLinkdField="port_nm" primaryKeys="port_cd"
		actionName="PortAction.action" task="edit" 
		tableHeightInPx="300" 						
			searchPageResultName="show"
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		 />
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
