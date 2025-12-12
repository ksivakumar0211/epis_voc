<%@ page import="org.apache.struts2.views.jsp.TagUtils"%>  
 
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="GoodsArrivalPortAction" enctype="multipart/form-data" method="POST">
		
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		<div align="center" >
			<div align="left" style="width:99%" id="tabberidx" class="tabber">
		
				<div class="tabbertab" style="height:250px;overflow:auto">
		<H2>Header</H2>
		<table>
		<s:hidden name="bean.poche06_document_number" />
		<s:hidden name="bean.poche06_amendment_number" />
		<s:hidden name="bean.message_type" />
		<s:hidden name="bean.poche06_closure" />
		<s:hidden name="bean.poche06_activity" />
			<tr>
				<td><g:Fieldlabel text="Document number" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.poche06_document_number" /> 
					<s:textfield name="bean.poche06_document_number" size="35" maxlength="10" disabled="true"/> 
				</td>
	
				<td><g:Fieldlabel text="Amendment number" /></td>
				<td>
					<s:fielderror fieldName="bean.poche06_amendment_number" /> 
					<s:textfield name="bean.poche06_amendment_number" size="35" maxlength="3" disabled="true"/> 
				</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="Status" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.status_flag" /> 
					<s:select name="bean.status_flag" label="Active"
						list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
					/>								
				</td>
			</tr>
			</table>
			
			
			
			</div>		
				<!-- *** Cargo Tab Starts Here *** -->
				<div class="tabbertab" style="height:250px;overflow:auto">
				<H2>Cargo Arrived Goods Details</H2>
					<table>
					<s:hidden name="goodsArrivalPortCargoDtlEBean.poche06_good_reg_no" />
					<s:hidden name="goodsArrivalPortCargoDtlEBean.poche06_document_number" />
					<s:hidden name="goodsArrivalPortCargoDtlEBean.poche06_amendment_number" />
					<s:hidden name="goodsArrivalPortCargoDtlEBean.message_type" />
					
						<!-- D1R1 Start -->
						<tr>
							<td><g:Fieldlabel text="Site Id" /></td>
							<td width="350">
								<s:fielderror fieldName="goodsArrivalPortCargoDtlEBean.site_id" /> 
								<s:textfield name="goodsArrivalPortCargoDtlEBean.site_id" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="SB NO" /></td>
							<td>
								<s:fielderror fieldName="goodsArrivalPortCargoDtlEBean.sb_no" /> 
								<s:textfield name="goodsArrivalPortCargoDtlEBean.sb_no" size="35" maxlength="150"/> 
							</td>
						</tr>
						<!-- D1R1 End -->
						<!-- D1R2 Start -->
						<tr>
											
							
							<td><g:Fieldlabel text="SB Date" /></td>
							<td>
								<s:fielderror fieldName="goodsArrivalPortCargoDtlEBean.sb_date_s" /> 
								<s:textfield name="goodsArrivalPortCargoDtlEBean.sb_date_s" readonly="true"
								         cssClass="readOnlyTextBox" />	
								 <input type=button class=calB onclick="g_Calendar.show(event,'goodsArrivalPortCargoDtlEBean.sb_date_s',true,'dd-mm-yyyy')"> 				 
							</td>
							
							<td><g:Fieldlabel text="Receipt Date of Goods" /></td>
							<td>
								<s:fielderror fieldName="goodsArrivalPortCargoDtlEBean.date_of_recpt_good_s" /> 
								<s:textfield name="goodsArrivalPortCargoDtlEBean.date_of_recpt_good_s" readonly="true"
								         cssClass="readOnlyTextBox" />	
								 <input type=button class=calB onclick="g_Calendar.show(event,'goodsArrivalPortCargoDtlEBean.date_of_recpt_good_s',true,'dd-mm-yyyy')"> 			 
							</td>
						</tr>
						<!-- D1R2 End -->
						<!-- D1R3 Start -->
						<tr>
							<td><g:Fieldlabel text="Nature of Cargo" /></td>
							<td width="350">
								<s:fielderror fieldName="goodsArrivalPortCargoDtlEBean.nature_of_cargo" /> 
								<s:textfield name="goodsArrivalPortCargoDtlEBean.nature_of_cargo" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Total No.of Packages" /></td>
							<td>
								<s:fielderror fieldName="goodsArrivalPortCargoDtlEBean.no_of_pack" />
								<s:textfield name="goodsArrivalPortCargoDtlEBean.no_of_pack"/>					 
							</td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Gross Weight" /></td>
							<td width="350">
								<s:fielderror fieldName="goodsArrivalPortCargoDtlEBean.gross_wt" /> 
								<s:textfield name="goodsArrivalPortCargoDtlEBean.gross_wt" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Unit of Weight " /></td>
							<td>
								<s:fielderror fieldName="goodsArrivalPortCargoDtlEBean.unit_of_wt" />
								<s:textfield name="goodsArrivalPortCargoDtlEBean.unit_of_wt"/>					 
							</td>
						</tr>
					</table>
					<table width="100%">
						<tr>
					 		<td align="right">
					 			<g:MultiEntryButton task="onOkClickForGoodsArrivalPortCargoDtlOnEditPage" buttonId="portOperation.application.goodsArrivalPort.add.cargoDtlTab.ok.arrivedCargoDtl" buttonLabel="OK" gridID="goodsArrivalPortCargoDtl_grid_id" />
							</td>
					 	</tr>					 	
					</table>
					
					<g:Grid tableLabel="Cargo Arrived Goods Details List"
					    fieldNames="site_id,sb_no,sb_date,date_of_recpt_good,nature_of_cargo,no_of_pack,gross_wt,unit_of_wt"
						columnNames="Site Id,SB NO,SB Date,Receipt Date of Goods,Nature of Cargo,Total No.of Packages,Gross Weight,Unit of Weight"
						columnLengths="10,10,20,20,10,10,10,10"
						hyperLinkdField="site_id" primaryKeys="poche06_good_reg_no,poche06_document_number,poche06_amendment_number"
						actionName="GoodsArrivalPortAction.action" task="onGridClickForGoodsArrivalPortCargoDtlOnEditPage" 
						gridID="goodsArrivalPortCargoDtl_grid_id"
				        tableHeightInPx="150"/>					
				</div>
				
			
				<div class="tabbertab" style="height:250px;overflow:auto">
				<H2>Conventional Arrived Goods Details</H2>
					<table>
					<s:hidden name="goodsArrivalPortContainerDtlEBean.poche06_good_cont_no" />
					<s:hidden name="goodsArrivalPortContainerDtlEBean.poche06_document_number" />
					<s:hidden name="goodsArrivalPortContainerDtlEBean.poche06_amendment_number" />
					<s:hidden name="goodsArrivalPortContainerDtlEBean.message_type" />
						<!-- D2R1 Start -->
						<tr>
							<td><g:Fieldlabel text="Site Id" /></td>
							<td width="350">
								<s:fielderror fieldName="goodsArrivalPortContainerDtlEBean.site_id" /> 
								<s:textfield name="goodsArrivalPortContainerDtlEBean.site_id" size="35" maxlength="6"/> 
							</td>
				
							<td><g:Fieldlabel text="SB NO" /></td>
							<td>
								<s:fielderror fieldName="goodsArrivalPortContainerDtlEBean.sb_no" />
								<s:textfield name="goodsArrivalPortContainerDtlEBean.sb_no" size="35" maxlength="7"/>					 
							</td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="SB Date" /></td>
							<td width="350">
								<s:fielderror fieldName="goodsArrivalPortContainerDtlEBean.sb_date_s" /> 
								<s:textfield name="goodsArrivalPortContainerDtlEBean.sb_date_s" readonly="true"
								         cssClass="readOnlyTextBox" />	
								 <input type=button class=calB onclick="g_Calendar.show(event,'goodsArrivalPortContainerDtlEBean.sb_date_s',true,'dd-mm-yyyy')"> 				 
							</td>
				
							<td><g:Fieldlabel text="Container No" /></td>
							<td>
								<s:fielderror fieldName="goodsArrivalPortContainerDtlEBean.container_no" />
								<s:textfield name="goodsArrivalPortContainerDtlEBean.container_no" size="35" maxlength="11"/>					 
							</td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="Container Seal No" /></td>
							<td width="350">
								<s:fielderror fieldName="goodsArrivalPortContainerDtlEBean.container_seal_no" /> 
								<s:textfield name="goodsArrivalPortContainerDtlEBean.container_seal_no" size="35" maxlength="15"/> 
							</td>
				
							
						</tr>
												
					</table>
					<table width="100%">
						<tr>
					 		<td align="right">
					 			<g:MultiEntryButton task="onOkClickForGoodsArrivalPortContainerDtlOnEditPage" buttonId="portOperation.application.goodsArrivalPort.add.contDtlTab.ok.arrivedContDtl" buttonLabel="OK" gridID="goodsArrivalPortContainerDtl_grid_id" />
							</td>
					 	</tr>					 	
					</table>
					
					<g:Grid tableLabel="Container Arrived Goods Details List"
					    fieldNames="site_id,sb_no,sb_date,container_no,container_seal_no"
						columnNames="Site Id,SB NO,SB Date,Container No,Container Seal No"
						columnLengths="10,10,20,20,20"
						hyperLinkdField="site_id" primaryKeys="poche06_good_cont_no,poche06_document_number,poche06_amendment_number"
						actionName="GoodsArrivalPortAction.action" task="onGridClickForGoodsArrivalPortContainerDtlOnEditPage" 
						gridID="goodsArrivalPortContainerDtl_grid_id"
				        tableHeightInPx="150"  />	
						
			</div>
				
			</div>
		</div>
		<br>
		<table width=100% >
			<tr>
				<td colspan="4" align="right">
				
				 <s:if test='bean.status_flag == "D"'>
				
				  <g:SubmitButton buttonId="portOperation.application.goodsArrivalPort.edit.save" buttonLabel="Save"/>
				  </s:if>
				 	
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
		<table width="100%">
				 <tr>
					<td align="right">	          
						<g:QuickLink text="Back to Goods Arrival At Port Show Page" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		<jsp:include page="/jsp/common/footer.jsp"  />

</body>
</html>
<script>
function afterDateTimePicker(fld)
{
	if(fld == "goodsArrivalPortCargoDtlEBean.sb_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['goodsArrivalPortCargoDtlEBean.sb_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Shipping Bill Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['goodsArrivalPortCargoDtlEBean.sb_date_s'].value = '';
		}	
	}
	if(fld == "goodsArrivalPortCargoDtlEBean.date_of_recpt_good_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['goodsArrivalPortCargoDtlEBean.date_of_recpt_good_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Date of Recepit must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['goodsArrivalPortCargoDtlEBean.date_of_recpt_good_s'].value = '';
		}	
	}
	if(fld == "goodsArrivalPortContainerDtlEBean.sb_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['goodsArrivalPortContainerDtlEBean.sb_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Shipping Bill Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['goodsArrivalPortContainerDtlEBean.sb_date_s'].value = '';
		}	
	}
	
}


</script>