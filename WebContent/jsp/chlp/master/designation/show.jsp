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
		
			    <s:form action="CHLPDesignationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
				</s:form>
		
			    <!--  g:QuickLink linkAccessId="chlp.master.desig.add" text="Click here to add new Designation"
				     task="add" />	-->	 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Designation:"
			detailLinkAccessID="chlp.master.desig.show.grid.hyperlink"
	        fieldNames="designation_name,short_desg,actDeactFlagDesc"
			columnNames="Designation Name,Short Designation,Active"
			columnLengths="10,10,5"
			hyperLinkdField="NA" primaryKeys="designation_id"
			actionName="CHLPDesignationAction.action" task="edit"
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
