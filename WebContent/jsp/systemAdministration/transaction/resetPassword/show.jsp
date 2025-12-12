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
		
			    <s:form action="ResetPasswordAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
				</s:form>
		
			    		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="User:"
	        fieldNames="login_id,user_name,email_id,themeDesc,activeFlagDesc"
			columnNames="Login ID,User Name,Email ID,Theme,Active"
			columnLengths="10,18,20,10,10"
			hyperLinkdField="" primaryKeys="user_id"
			actionName="ResetPasswordAction.action" task="edit" 
			tableHeightInPx="310"
			
			rootSearchActionName="ResetPasswordAction.action"
			rootSearchActionTask="filteredShow"
			
			extraHyperLinks="ResetPasswordAction.action,resetPassword,Reset Password,Are You sure to Reset Password?,systemAdministration.transaction.resetPassword.execute.resetPasswordHyperLink,Click to Reset Password"
			extraHyperLinksWidth="8"
			extraHyperLinksColumnConditions="activeFlagDesc,No"
			
			conditionalFormatting="activeFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
