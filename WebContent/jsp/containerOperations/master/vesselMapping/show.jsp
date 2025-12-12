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
		
			    <s:form action="VesselMappingAction">
					<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.master.vesselMapping.add" text="Click here to add new Vessel Mapping" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
    			
	<g:Grid tableLabel="Vessel Mapping between TO & POS added by this user after his/her last login"
			fieldNames="to_voyage_no,to_voyage_name,pos_voyage_no,delFlagDesc"
			columnNames="TO Voyage No, TO Vessel Name,POS Voyage NO,Active"
			columnLengths="10,20,10,10"
			hyperLinkdField="to_voyage_no"
			primaryKeys="terminal_operator,to_voyage_no"
			actionName="VesselMappingAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"

	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
