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
		
			    <s:form action="EquipmentDetailsAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="equipment.master.equipdetails.add" text="Click here to add new Equipment Type" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Equipment Type List:"
			detailLinkAccessID="equipment.master.equipdetails.show.grid.hyperlink"
	        fieldNames="equip_type_cd,equip_type_desc,delFlagDesc"
			columnNames="Equipment Type Code,Description,Active"
			columnLengths="30,60,10"
			hyperLinkdField="equip_type_cd" primaryKeys="equip_type_cd"
			actionName="EquipmentDetailsAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"	
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
