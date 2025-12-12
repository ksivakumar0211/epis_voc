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
		
			    <s:form action="PaymentAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.payment.add" text="Click here to Add new Payment" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Payment:"
			detailLinkAccessID="portOperation.master.payment.show.grid.hyperlink"
	        fieldNames="chrge_desc,chrge_base,chrge_percent,upper_limit,lower_limit,effect_from_dt_s,effect_to_dt_s,service_desc,gl_account,fiscal_year,cost_center,company_code,delFlagDesc"
			columnNames="Charge Description,Charge Base,Charge %,Upper Limit,Lower Limit,Effect From Date,Effect To Date,Service Description,GL A/c,Fiscal Yr.,Cost Center,Company Code,Active"
			columnLengths="10,18,7,13,13,7,7,10,7,7,7,7,5"
			hyperLinkdField="chrge_desc" primaryKeys="chrge_id"
			actionName="PaymentAction.action" task="edit" 
			tableHeightInPx="300" 						
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			rootSearchActionName="PaymentAction.action"
			rootSearchActionTask="filteredShow"		
			/>
			
			<!-- searchPageResultName="show"			 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
