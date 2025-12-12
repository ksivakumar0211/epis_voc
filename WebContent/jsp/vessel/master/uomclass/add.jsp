<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
request.getSession().setAttribute("PAGE", "add");
%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="UOMClassAction"  method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
	
		
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:150px;overflow:auto;">
				<H2>UOM Class</H2>
		
		<table>			
			
		  	<tr>
		<!--		<td><g:Fieldlabel text="UOM Class Code" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.uom_class_cd" /> 
					<s:textfield name="bean.uom_class_cd" size="20" maxlength="10"/> 
										
				</td>-->
	
				
													
			<td width="160"><g:Fieldlabel text="UOM Class Description" isRequired="true" /></td>
				<td  >
					<s:fielderror fieldName="bean.uom_class_desc" /> 
					<s:textfield name="bean.uom_class_desc" size="40" maxlength="50"/> 
				</td>										
			</tr>
		    <tr>
		    <td width="160" ><g:Fieldlabel text="PCS UOM Class Code" /></td>
				<td>
					   <s:fielderror fieldName="bean.pcs_uom_class_cd" /> 
					  <s:textfield name="bean.pcs_uom_class_cd" size="20" maxlength="20"/> 
				</td>
				<td width="180"><g:Fieldlabel text="PCS UOM Class Description" /></td>
				<td>
					   <s:fielderror fieldName="bean.pcs_uom_class_desc" /> 
					  <s:textfield name="bean.pcs_uom_class_desc" size="40" maxlength="50"/> 
				
				</td>
		    </tr>
			
			
			
		</table>
		
		</div>
			<div class="tabbertab" style="height:320px;overflow:auto;" >
			
			<H2>UOM</H2>
			
		 <table>			
			
			<tr>
																
	<%-- 		<td><g:Fieldlabel text="UOM Code" isRequired="true" /></td>
				<td >
					<s:fielderror fieldName="uombean.uom_cd" /> 
					<%
					  String readonly= (String)request.getSession().getAttribute("READONLY");
					 
					if(readonly == null)
					{
					%>
					<s:textfield name="uombean.uom_cd" size="20" maxlength="10" /> 
					<%	
					}else
					  if(readonly.equals("readonly"))
					  {
						  
					%>
					<s:textfield name="uombean.uom_cd" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
					<%
					  }
					  else
						  if(readonly.equals("noreadonly"))
					  {
					%>
					<s:textfield name="uombean.uom_cd" size="20" maxlength="10" /> 
					<%
					  }
					 					%>
				</td>	--%>	
				<td width="160" ><g:Fieldlabel text="UOM Description" isRequired="true" /></td>
				<td>
					   <s:fielderror fieldName="uombean.uom_desc" /> 
					   <s:textfield name="uombean.uom_desc" size="40" maxlength="50"/> 
				</td>									
			</tr>
		    <tr>
		    
				<td width="130"><g:Fieldlabel text="PCS UOM Code" /></td>
				<td>
					   <s:fielderror fieldName="uombean.pcs_uom_cd" /> 
					   <s:textfield name="uombean.pcs_uom_cd" size="20" maxlength="20"/> 
				</td>
				 <td width="130"><g:Fieldlabel text="PCS UOM Description" /></td>
						<td>
							   <s:fielderror fieldName="uombean.pcs_uom_desc" /> 
							   <s:textfield name="uombean.pcs_uom_desc" size="40" maxlength="50"/> 
						</td>
		    </tr>
		
						
		</table>
		
		 <table width="100%">
							 <tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForUOMOnAddPage" buttonId="vessel.master.UOMClass.add.UOMTab.ok" buttonLabel="OK" gridID="UOM_grid_id" />
								</td>
							 </tr>
							 
				
			</table>
			<g:Grid tableLabel="UOM:"
					detailLinkAccessID="vessel.master.uom.show.grid.hyperlink"
			        fieldNames="uom_desc,pcs_uom_cd,pcs_uom_desc"
					columnNames="UOM Description,PCS UOM Code,PCS UOM Description"
					columnLengths="10,10,10,20"
					hyperLinkdField="uom_desc" primaryKeys="uom_cd"
					actionName="UOMClassAction.action" 
					task="onGridClickForUOM" 
					tableHeightInPx="200"
					gridID="UOM_grid_id"
					tableHeightInPx="160"
					
					
					
					
			/>
			
			
			
			</div>
		
		</div>
	</div>
		
	
	
	<table width="100%">
	    <tr align="right">
				<td align="right">
					<g:SubmitButton buttonId="vessel.master.uomclass.add.save" buttonLabel="Save" />
				</td>
		</tr>
		<tr align="right">
			<td align="right">	          
				<g:QuickLink  text="Back to UOM Class Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	</s:form>
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>