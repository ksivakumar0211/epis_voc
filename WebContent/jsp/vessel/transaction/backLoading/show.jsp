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
		
			    <s:form action="BackLoadingAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink text="Click here to add new Back Loading" task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Back Loading:"
					detailLinkAccessID="vessel.transaction.backLoading.show.grid.hyperlink"
			        fieldNames="vessel_no,vessel_name,imp_exp_trns_flg,pcs_cargo_desc,tot_car_tonn,sv_agent_name,cargo_dest_nm"
					columnNames="Vessel&nbsp;No,Vessel&nbsp;Name,Import/Export/Transhipment,Cargo,Cargo&nbsp;Tonnage,SV&nbsp;Agent,Cargo Destination"
					columnLengths="15,15,15,15,15,10,10,10"
					hyperLinkdField="vessel_no" 
					primaryKeys="sl_no"
					actionName="BackLoadingAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
				
					
					rootSearchActionName="BackLoadingAction.action"
					rootSearchActionTask="filteredShow"
				
					
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>