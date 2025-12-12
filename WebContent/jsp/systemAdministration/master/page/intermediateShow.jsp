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
		
			    <s:form action="PageAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="systemAdministration.master.page.add" text="Click here to add new Page" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Page:"
			detailLinkAccessID="systemAdministration.master.page.show.grid.hyperlink"
	        fieldNames="english,moduleDesc"
			columnNames="Page,Module"
			columnLengths="40,15"
			hyperLinkdField="english" primaryKeys="pageid"
			actionName="PageAction.action" task="edit" 
			tableHeightInPx="380"
			
			searchPageResultName="showPages"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
