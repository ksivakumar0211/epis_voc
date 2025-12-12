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
		
			    <s:form action="SicalSAPPartyMappingAction">
					<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.master.SicalSAPPartyMapping.add" text="Click here to add new Sical SAP Party Mapping" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Sical SAP Party Mapping:"
			detailLinkAccessID="containerOperations.master.SicalSAPPartyMapping.show.grid.hyperlink"
	        fieldNames="sical_party_cd,sical_party_name,sical_sap_party_cd,remarks"
			columnNames="Sical Party Code,Sical Party Name,SAP Party Code,Remarks"
			columnLengths="10,20,10,20"
			hyperLinkdField="sical_party_cd" 
			primaryKeys="sical_party_cd"
			actionName="SicalSAPPartyMappingAction.action" task="edit" 
			tableHeightInPx="290" 		
		
			rootSearchActionName="SicalSAPPartyMappingAction.action"
			rootSearchActionTask="filteredShow"	

	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
