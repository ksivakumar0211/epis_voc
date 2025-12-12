<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="UnclaimedCargoAuctionDetailsAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
			<table>
				<tr>
				<!-- 1 -->
					<td><g:Fieldlabel text="Unclaim No" isRequired="true"/></td>
					<td>
						<s:fielderror fieldName="bean.unclaim_no" /> 
						<s:textfield name="bean.unclaim_no" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
												
						<g:Lookup 
							  lookupID="lookupUnclaimNo"
					          fieldNames="unclaim_no,unclaim_date_s,allotment_no,allotment_date_s,cargo_desc,cargo_cd"
							  columnNames="Unclaim No,Unclaim Date,Allotment No,Allotment Date,Cargo"
						      textFieldNames="bean.unclaim_no,bean.unclaim_date_s,bean.allotment_no,bean.allotment_date_s,bean.cargoDesc,bean.cargo_code"
						      actionName="UnclaimedCargoAuctionDetailsAction.action" 
						      task="lookupUnclaimNo" 
							  lookupTitle="Unclaim No."
						      height="200"
						      width="800"
						/>
					</td>
				
					<td><g:Fieldlabel text="Unclaim Date" /></td>
					<td width="250">
						<s:fielderror fieldName="bean.unclaim_date_s" /> 
						<s:textfield name="bean.unclaim_date_s" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
						
					</td>	
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Allotment No" /></td>
					<td>
						<s:fielderror fieldName="bean.allotment_no" /> 
						<s:textfield name="bean.allotment_no" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Allotment Date"/></td>
					<td>
						<s:fielderror fieldName="bean.allotment_date_s" /> 
						<s:textfield name="bean.allotment_date_s" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
						
					</td>	
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>				
					<td><g:Fieldlabel text="Cargo"/></td>
					<td>
						<s:fielderror fieldName="bean.cargoDesc" /> 
						<s:textfield name="bean.cargoDesc" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo_code" />
					</td>
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>				
					<td><g:Fieldlabel text="Tender Notice No." /></td>
					<td>
						<s:fielderror fieldName="bean.tender_notice_no" /> 
						<s:textfield name="bean.tender_notice_no" size="30" maxlength="30"/>
					</td>
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>				
					<td><g:Fieldlabel text="Auction Date" /></td>
					<td>
						<s:fielderror fieldName="bean.auction_date_s" /> 
						<s:textfield name="bean.auction_date_s" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.auction_date_s',true,'dd-mm-yyyy')" >
					</td>
				</tr>
				<!-- 5 -->
				
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Delivered To"/></td>
					<td>
						<s:fielderror fieldName="bean.delivered_to" />
						<s:textarea name="bean.delivered_to" cols="30" rows="5" onkeypress="imposeTextAreaMaxLength(event, this, 500);" /> 
					</td>
				</tr>
				<!-- 6 -->
				
				<!-- 7 -->
				
				<tr>
				<td><g:Fieldlabel text="Vacated Date" /></td>
					<td>
					<s:fielderror fieldName="bean.vacated_date_s" /> 
					<s:textfield name="bean.vacated_date_s" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.vacated_date_s',true,'dd-mm-yyyy')" >
				</td>	
				</tr>
				<!-- 7 -->
				
				<!-- 8 -->
				<tr>
					<td><g:Fieldlabel text="Reference"/></td>
					<td>
						<s:fielderror fieldName="bean.auc_reference" />
						<s:textfield name="bean.auc_reference" size="30" maxlength="30"/>
					</td>
				</tr>
				<!-- 8 -->
				
			</table>
	<table width="100%">
		<tr>			
			<td align="center">
					<g:SubmitButton buttonId="cargoOperation.transaction.unclaimedCargoAuctionDetails.add.save" 
									buttonLabel="Save" classStyle = "button_example"/>
			</td>
		</tr>
	</table>	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Unclaimed Cargo Auction Details Show" 
						     linkAccessId="cargoOperation.transaction.unclaimedCargoAuctionDetails.show"
						     task="show" />	          
			</td>
		</tr>
	</table>
	<g:Grid tableLabel="Unclaimed Cargo Auction Details: "
		    fieldNames="unclaim_no,allotment_no,cargo_code,auction_date_s"
			columnNames="Unclaim No,Allotment No,Cargo,Auction Date"
			columnLengths="20,20,40,20"
			hyperLinkdField="unclaim_no" primaryKeys="unclaim_no"
			actionName="UnclaimedCargoAuctionDetailsAction.action" task="edit" 
				
			tableHeightInPx="140"
		/>
		
<%-- 			deleteLinkAccessID="cargoOperation.transaction.unclaimedCargoAuctionDetails.delete" --%>
<%-- 			deleteLink="UnclaimedCargoAuctionDetailsAction.action" --%>
<%-- 			deleteLinkTask="delete" --%>
<%-- 			deleteLinkToolTip="Click to delete this Record" --%>
<%-- 			deleteLinkConfirmationMsg="Are you sure to delete?"		 --%>

		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

</html>