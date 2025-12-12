<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%
//request.getSession().setAttribute("READONLY", "noreadonly");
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
		
			    <s:form action="UOMClassAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink  text="Click here to add new UOM Class" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="UOM Class:"
			detailLinkAccessID="vessel.master.uomclass.show.grid.hyperlink"
	        fieldNames="uom_class_cd,uom_class_desc,pcs_uom_class_cd,pcs_uom_class_desc,delFlagDesc"
			columnNames="UOM Class Code,UOM Class Description,PCS UOM Class Code,PCS UOM Class Description,Active"
			columnLengths="10,10,10,10,10,20"
			hyperLinkdField="uom_class_cd" primaryKeys="uom_class_cd"
			actionName="UOMClassAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
