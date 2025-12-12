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
		
			    <s:form action="TugAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.master.tug.add" 
			    		text="Click here to Add new Tug" 
				     	task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Tug :"
			detailLinkAccessID="vessel.master.tug.show.grid.hyperlink"
	        fieldNames="tug_cd,man_code,tug_type,tug_nm,tug_remarks,delFlagDesc"
			columnNames="Tug Code,Reference Tug Code,Tug Type,Tug Name,Tug Detail,Active"
			columnLengths="15,10,5,20,30,10"
			hyperLinkdField="tug_cd" primaryKeys="tug_cd"
			actionName="TugAction.action" task="edit" 
			tableHeightInPx="250" 						
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			rootSearchActionName="TugAction.action"
			rootSearchActionTask="filteredShow"				
	/>
	
	<!-- searchPageResultName="show"	 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
