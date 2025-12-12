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
	<s:form action="SideTypeAction"  method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />	
		
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:150px;overflow:auto;">
				<H2>Side Type</H2>
					<table>
						    <!-- PK Filed (Hidden) - Start -->
						    <s:hidden name="bean.side_type_cd" />		
						    <!-- PK Filed (Hidden) - End -->
						 
						  <!-- R2 Start -->  			
							<tr>
								<td><g:Fieldlabel text="Side Type Description" isRequired="true" /></td>
								<td width="350">
									<s:fielderror fieldName="bean.side_type_desc" /> 
									<s:textfield name="bean.side_type_desc" size="40" maxlength="30"/> 
								</td>
					
								
							</tr>
							<!-- R1 End -->
							
							<!-- R2 Start -->
							<tr>
								<td><g:Fieldlabel text="Active" /></td>
								<td>
								    <s:fielderror fieldName="bean.flg_del" /> 
									<s:select name="bean.flg_del" label="Active"
										list="flgDelDesc" listKey="key" listValue="value" headerKey="N"
									/>
								</td>
							</tr>
							<!-- R2 End -->
					</table>
					</div>
			<div class="tabbertab" style="height:320px;overflow:auto;" >
			
			<H2>Side</H2>
			
			<table>
			                <!-- PK Filed (Hidden) - Start -->
						    <s:hidden name="sidebean.side_cd" />		
						    <!-- PK Filed (Hidden) - End -->
			
		         <tr>
																					
						<td><g:Fieldlabel text="Side Description" isRequired="true" /></td>
							<td >
								<s:fielderror fieldName="sidebean.side_desc" /> 
								<s:textfield name="sidebean.side_desc" size="40" maxlength="100"/> 
						</td>
						
						 <td width="160" ><g:Fieldlabel text="Location" /></td>
						<td>
							   <s:fielderror fieldName="sidebean.flg_loc" /> 
							   <s:select name="sidebean.flg_loc" label="Location"
								list="flgLocDesc" listKey="key" listValue="value" headerKey="Y"
							/>
						</td>										
				</tr>
				<tr>
				       
						<td>
							 <g:Fieldlabel text="Active" />
						</td>
						<td>
							
						   <s:select name="sidebean.flg_del" label="Active"
								list="flgDelDesc" listKey="key" listValue="value" headerKey="N" 
							/> <!-- onchange="isSideTypeActive();" -->
						</td>
				</tr>
					
				
	      </table>
				<table width="100%">
							 <tr>
							 	<td align="center">
							 		<g:MultiEntryButton task="onOkClickForSideOnEditPage" buttonId="railwayOperation.master.sideType.detailtab.ok" classStyle ="button_example" buttonLabel="OK" gridID="Side_grid_id" />
								</td>
							 </tr>
							 
				
			</table>
			<g:Grid tableLabel="Side:"
					detailLinkAccessID="railwayOperation.master.sideType.Show.Hyperlink"
			        fieldNames="side_desc,flgLocDesc,flgDelDesc"
					columnNames="Side,Location,Active"
					columnLengths="20,20,20"
					hyperLinkdField="side_desc" 
					primaryKeys="side_cd"
					actionName="SideTypeAction.action" 
					task="onGridClickForSide" 
					tableHeightInPx="200"
					gridID="Side_grid_id"
					tableHeightInPx="160"
					conditionalFormatting="flgDelDesc:SEE,Yes,,Green@SEE,No,,Red"
				
			/>
			
			</div>
		
		</div>
	</div>
	
	<table width="100%">
	    	<tr>
				<td align="center">
					<g:SubmitButton buttonId="railwayOperation.master.sideType.edit.save" classStyle ="button_example" buttonLabel="Save" />
				</td>
			</tr>
		<tr align="right">
			<td align="right">	          
				<g:QuickLink  text="Back to Side Type Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	</s:form>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>