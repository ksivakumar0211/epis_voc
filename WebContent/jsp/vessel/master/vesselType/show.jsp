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
		
			    <s:form action="VesselTypeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.master.vesselType.add" text="Click here to add new Vessel Type Master" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Vessel Type Master:"
			detailLinkAccessID="vessel.master.vesselType.show.grid.hyperlink"
	        fieldNames="vsl_type_cd,vsl_type_name,pcs_vsl_type_cd,delFlagDesc"
			columnNames="Vessel Type Code,Vessel Type Name,PCS Vessel Type Code,Active"
			columnLengths="10,20,10,10"
			hyperLinkdField="vsl_type_cd" 
			primaryKeys="vsl_type_cd"
			actionName="VesselTypeAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
	/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>