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
		
			    <s:form action="AccessKeyAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="systemAdministration.master.accessKey.add" text="Click here to add new Page" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Access Key:"
			detailLinkAccessID="systemAdministration.master.accessKey.show.grid.hyperlink"
	        fieldNames="access_key,access_key_desc,moduleDesc,status"
			columnNames="Access Key,Access Key Description,Module,Status"
			columnLengths="54,35,10,20"
			hyperLinkdField="access_key" primaryKeys="access_key"
			actionName="AccessKeyAction.action" task="edit" 
			tableHeightInPx="380"
			
			searchPageResultName="show"
			
			conditionalFormatting="status:SEE,Used,,Green@SEE,Un-Used,,Red"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
