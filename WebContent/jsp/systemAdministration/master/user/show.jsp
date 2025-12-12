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
		
			    <s:form action="UserAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> 
				</s:form>
		
			    <g:QuickLink linkAccessId="systemAdministration.master.user.add" text="Click here to add new User" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="User:"
			detailLinkAccessID="systemAdministration.master.user.show.grid.hyperlink"
	        fieldNames="login_id,user_name,designation_name,employeeRollOrAgentCd,ext_int_flagDesc,themeDesc,activeFlagDesc"
			columnNames="Login ID,User Name,Designation,Employee Roll,User Type,Theme,Active"
			columnLengths="20,20,20,20,20,20,20,20"
			hyperLinkdField="login_id" primaryKeys="user_id"
			actionName="UserAction.action" task="edit" 
			tableHeightInPx="380"
			
			searchPageResultName="show"
			
			conditionalFormatting="activeFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
