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
		
			    <s:form action="VesselAllowBerthProgAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				
		
			    <g:QuickLink linkAccessId="vessel.transaction.vesselAllowBerthProg.add" text="Click here to add new Vessel Allow Berth Prog" 
				     task="add" />
				     </s:form>		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Vessel Allow Berth Prog:"
			detailLinkAccessID="vessel.transaction.vesselAllowBerthProg.show.grid.hyperlink"
	        fieldNames="vessel_no,calinv_vcn,flagVslAllowWithoutAsstDesc"
	       	columnNames="Vessel No,VCN,Vessel Allowed"
			columnLengths="10,10,10"
			hyperLinkdField="vessel_no" 
			primaryKeys="calinv_vcn"
			actionName="VesselAllowBerthProgAction.action" task="edit" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="VesselAllowBerthProgAction.action"
			rootSearchActionTask="filteredShow"	/>
			
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
