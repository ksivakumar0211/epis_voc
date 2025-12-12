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
		
			    <s:form action="DGDescriptionAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="rsm.master.dgDescription.add" text="Click here to add new DG Description" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
    
    <g:Grid tableLabel="DG Description"
	    fieldNames="imdg_un_no,imdg_substance,imdg_code_or_page_no,class_value,packing_group,ems_no,mfag_table_no,delFlagDesc"
		columnNames="UN No,IMDG Substance,IMDG Code or Page No,Class,Packing Group,EMS No,MFAG Table No,Active"
		columnLengths="18,18,10,10,10,10,10,4"
		hyperLinkdField="imdg_un_no" primaryKeys="imdg_code_or_page_no,imdg_un_no"
		actionName="DGDescriptionAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		searchPageResultName="show"
			
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
