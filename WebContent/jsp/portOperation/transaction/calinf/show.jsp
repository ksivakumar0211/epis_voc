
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
		
			    <s:form action="CALINFAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.calinf.add" text="Click here to Add new CALINF" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="CALINF Application :"
			detailLinkAccessID="portOperation.transaction.calinf.show.grid.hyperlink"
	        fieldNames="vcn,imo_number,vslName,vslTypeName,agentName,expected_arrival_date_s,vessel_no"
			columnNames="VCN,IMO Number,Vessel Name,Type of Vessel,Shipping Agent,Expected Date & Time of Arrival,Vessel No"
			columnLengths="10,15,10,15,15,20,10"
			hyperLinkdField="vcn" primaryKeys="calinf_document_number,calinf_amendment_number,status_flag"
			actionName="CALINFAction.action" task="edit" 
			tableHeightInPx="300"			
			conditionalFormatting="statusDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"	
			
			rootSearchActionName="CALINFAction.action"
			rootSearchActionTask="filteredShow"	
									
		/>
			
			<!-- 						
			searchPageResultName="show"
			 -->
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
