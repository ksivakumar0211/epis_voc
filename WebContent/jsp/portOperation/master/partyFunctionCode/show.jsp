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
		
			    <s:form action="PartyFunctionCodeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.partyFunctionCode.add" text="Click here to Add new Party Function Code" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Party Function Code:"
			detailLinkAccessID="portOperation.master.partyFunctionCode.show.grid.hyperlink"
	        fieldNames="party_func_qualifier_desc,party_func_qualifier_code,man_code,cmb_srl_no,pcs_party_func_qualifier_code,delFlagDesc"
			columnNames="Party Function Description,Party Function Code,Existing Code,Priority Sequence,PCS Party Func QC,Active"
			columnLengths="20,20,20,20,20,20"
			hyperLinkdField="party_func_qualifier_desc" primaryKeys="party_func_qualifier_code"
			actionName="PartyFunctionCodeAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"			
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
