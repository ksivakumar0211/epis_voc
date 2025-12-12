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
		
			    <s:form action="CHLPAgentIndentAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="chlp.application.agentIndent.add" 
			    			  	text="Click here to add new Indent" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Indent Application:"
					detailLinkAccessID="chlp.application.agentIndent.show.grid.hyperlink"
			        fieldNames="indent_code,expected_date_of_work_s,shift_asked,vcn,stevedor_agent_name,typeOfIndentDesc"
					columnNames="Indent Code,Expected Date Of Work,Shift Asked,VCN,Stevedore Agent,Type of Indent"
					columnLengths="8,10,10,12,20,20"
					hyperLinkdField="indent_code" 
					primaryKeys="indent_code"
					actionName="CHLPAgentIndentAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					
					rootSearchActionName="CHLPAgentIndentAction.action"
					rootSearchActionTask="filteredShow"
					
					deleteLinkAccessID="chlp.application.agentIndent.delete"
					deleteLink="CHLPAgentIndentAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>