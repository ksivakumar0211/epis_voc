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
	<s:form action="SurveyDamageAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		
		<div align="center" ><div align="left" style="width:100%;" id="tabberidx" >
		<div style="height:280px; overflow: auto;">
		
		<!--Header starts-->
		<!-- <H2>License Application</H2> -->
	
		
		<table>			
			<!-- R1 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Damage Date" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.dam_dt_s" /> 
					<s:textfield name="bean.dam_dt_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.dam_dt_s',false,'dd-mm-yyyy')">					
				</td>
			</tr>
			<!-- R2 Start -->
			<tr>					
				<td width="190"><g:Fieldlabel text="IA EA Number" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.ia_ea_no" /> 
					<s:textfield name="bean.ia_ea_no" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<!--<s:hidden name="bean.ia_ea_no"/>	
					<s:hidden name="bean.licenseCategoryActive"/>			-->	
					<g:Lookup 
							  lookupID="lookUpIaEaNo"
					          fieldNames="ia_ea_no,item_no,igm_no,igm_date_s,line_no,sub_line_no,sb_no,sb_date_s,hazardious_cargo,trade_type,cargo_desc,package_cd,cargo_cd"
							  columnNames="IA EA No,Item No,IGM No,IGM Date,Line No,Sub Line No,SB No,SB Date,Hazardious Cargo,Trade Type,Cargo Code,Package Code"
						      textFieldNames="bean.ia_ea_no,bean.item_no,bean.igm_no,bean.igm_date_s,bean.line_no,bean.sub_line_no,bean.sb_no,bean.sb_date_s,bean.hazardious_cargo,bean.trade_type,bean.cargoDesc,bean.package_cd,bean.cargo_cd"
						      actionName="SurveyDamageAction.action" task="lookUpIaEaNo" 
							  lookupTitle="IA EA Number"
						      height="250"
						      width="700"
					/>
				</td>
				
					<td width="190"><g:Fieldlabel text="Item Number"/></td>
					<td width="190">				
						<s:textfield name="bean.item_no" size="15" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>	
			</tr>
			<!-- R3 Start -->
			<tr>					
				<td width="190"><g:Fieldlabel text="IGM NUmber"/></td>
					<td width="190">				
						<s:textfield name="bean.igm_no" size="15" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>
					
				<td width="190"><g:Fieldlabel text="IGM Date"/></td>
					<td width="190">				
						<s:textfield name="bean.igm_date_s" size="20" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>									
			</tr>
			<!-- R4 Start -->
			<tr>	
					<td width="190"><g:Fieldlabel text="Line Number"/></td>
					<td width="190">				
						<s:textfield name="bean.line_no" size="15" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>				
				
					<td width="190"><g:Fieldlabel text="Sub Line Number"/></td>
					<td width="190">				
						<s:textfield name="bean.sub_line_no" size="15" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>
			</tr>
			<!-- R5 Start -->			
			<tr>				
				<td width="190"><g:Fieldlabel text="SB NUmber"/></td>
					<td width="190">				
						<s:textfield name="bean.sb_no" size="15" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>
				
				<td width="190"><g:Fieldlabel text="SB Date"/></td>
					<td width="190">				
						<s:textfield name="bean.sb_date_s" size="20" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>
			</tr>	
			<!-- R6 Start -->
			<tr>
				<td width="190"><g:Fieldlabel text="Hazardious Cargo"/></td>
					<td width="190">				
						<s:textfield name="bean.hazardious_cargo" size="15" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>
					
				<td width="190"><g:Fieldlabel text="Trade Type"/></td>
					<td width="190">				
						<s:textfield name="bean.trade_type" size="15" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>										
			</tr>
			<!-- R7 Start -->
			<tr>
				<td width="190"><g:Fieldlabel text="Cargo"/></td>
					<td width="190">
						<s:hidden name="bean.cargo_cd"/>				
						<s:textfield name="bean.cargoDesc" size="15" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>
				
				<td width="190"><g:Fieldlabel text="Package Code"/></td>
					<td width="190">				
						<s:textfield name="bean.package_cd" size="15" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>							
			</tr>												
			<!-- R8 Start -->
			<tr>	
				<td><g:Fieldlabel text="Damage Quantity" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.quantity_damage" labelposition="left" requiredposition="right" />
					<s:textfield name="bean.quantity_damage" size="15" maxlength="13" cssClass="rightToLeft"/>
				</td>
						
				<td><g:Fieldlabel text="UOM Quantity" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.quantity_uom" labelposition="left" requiredposition="right" />
					<s:textfield name="bean.quantity_uom" size="13" maxlength="5" />
				</td>		
			</tr>
			
			
			
			
			<!-- R9 Start -->
			<tr>	
				<!-- <td width="190"><g:Fieldlabel text="Valid From" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.valid_from_s" /> 
					<s:textfield name="bean.valid_from_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.valid_from_s',false,'dd-mm-yyyy')">
				</td>-->
				
				<td><g:Fieldlabel text="Damage Location" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.dam_loc" labelposition="left" requiredposition="right" />
					<s:textfield name="bean.dam_loc" size="13" maxlength="10" />
				</td>				
			</tr>
			
			
			</table>
			</div></div>
			</div>
			<!--Header ENDs-->
			
			<!--Detail starts-->
			
			<!--Detail ends-->
			<!--  -->
			
			<g:PopupMessage height="100" width="40" top="70" left="140"/>  
			<!-- Save Button -->
			<table width=100% >
				<tr>
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.surveyDamage.add.save" buttonLabel="Save" />
					</td>
				</tr>
				<tr>
					<td align="right">	          
						<g:QuickLink text="Back to Cargo Summery Report For Damage Cargo Show" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		
		<br>
	</s:form>
		<g:Grid tableLabel="Survey Damage added by this user after his/her last login"
	        fieldNames="dam_dt_s,ia_ea_no,item_no,igm_no,igm_date_s,line_no,sub_line_no,sb_no,sb_date_s"
			columnNames="Damage Date,IA EA Number,Item Number,IGM Number,IGM Date,Line Number,Sub Line Number,SB NUmber,SB Date"
			columnLengths="10,10,10,10,10,10,10,10,10"
			hyperLinkdField="dam_dt_s" primaryKeys="dam_surv_id"
			actionName="SurveyDamageAction.action" task="edit" 
			tableHeightInPx="180"	/>		
			
			<!-- conditionalFormatting="statusDesc:SEE,Draft,,Orange@SEE,Submit,,Green"	
			 -->
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

	<script type="text/javascript"  language="javascript">
		/* function concess(){
			var con = document.forms[0].elements['bean.concession_flag'].value;		
			
			if(con == 'N'|| con == 'S'){				
				document.forms[0].elements['bean.concession_pct'].readOnly = true;
				document.forms[0].elements['bean.concession_pct'].className = 'readOnlyTextBox';
				document.forms[0].elements['bean.concession_pct'].value = "";
			}
			else 					//if(pdAcnt == 'E'){
				{									
				document.forms[0].elements['bean.concession_pct'].readOnly = false;				
				document.forms[0].elements['bean.concession_pct'].className = 'rightToLeft';
			}
			
		}
		 */
	</script>
	
	<script type="text/javascript"  language="javascript">
			/* concessionView();
		    function concessionView() {
		    	document.forms[0].elements['bean.concession_pct'].readOnly = true;
				document.forms[0].elements['bean.concession_pct'].className = 'readOnlyTextBox';
				var con = document.forms[0].elements['bean.concession_flag'].value;	
				
				//if()
					//document.forms[0].elements['bean.concession_flag'].value = "S";
				
		    } */
   </script>
	

</html>