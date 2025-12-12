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
		
			    <s:form action="PermitAreaAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.permitArea.add" text="Click here to add new Permit Area" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Permit Area:"
			detailLinkAccessID="portOperation.master.permitArea.show.grid.hyperlink"
	        fieldNames="permit_area,zone,location,active_flag"
			columnNames="Permit Area,Zone,Location,Active"
			columnLengths="20,20,20,20"
			hyperLinkdField="permit_area" primaryKeys="permit_area_id"
			actionName="PermitAreaAction.action" task="edit" 
			tableHeightInPx="300" 		
			searchPageResultName="show" 
			
			conditionalFormatting="active_flag:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
