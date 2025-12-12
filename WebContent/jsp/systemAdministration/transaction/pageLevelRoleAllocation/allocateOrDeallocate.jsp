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
		<s:form action="PageLevelRoleAllocationAction"  method="POST">
		
			<s:hidden name="task" value="showAccessKeys" />
			<s:hidden name="pk" value="" />		
			
			<table>								
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Role" isRequired="true" /></td>
					<td width="500px">
						<s:fielderror fieldName="bean.role_id" /> 
						<s:textfield name="bean.roleDesc" size="35" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.role_id" />
						
						<g:Lookup 
							lookupID="lookup_role"
							fieldNames="role_desc,role_id"
							columnNames="Role"
							textFieldNames="bean.roleDesc,bean.role_id,bean.moduleDesc,bean.moduleID,bean.subModuleDesc,bean.subModuleId,bean.pageName,bean.pageId"
							actionName="PageLevelRoleAllocationAction.action" task="lookupRole" 
							lookupTitle="User"
							height="200"
							width="500"											     
						/>	
					</td>
				
					<td><g:Fieldlabel text="Module" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.moduleID" /> 
						<s:textfield name="bean.moduleDesc" size="35" readonly="true" cssClass="readOnlyTextBox" />
						
						<s:hidden name="bean.moduleID" />
						
						<g:Lookup 
							lookupID="lookup_module"
							fieldNames="english,module_id"
							columnNames="Module"
							textFieldNames="bean.moduleDesc,bean.moduleID,bean.subModuleDesc,bean.subModuleId,bean.pageName,bean.pageId"
							actionName="PageLevelRoleAllocationAction.action" task="lookupModule" 
							lookupTitle="Module"
							paramFieldNames="Role"
							paramLists="bean.role_id"
							height="200"
							width="270"											     
						/>	
					</td>
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Sub Module" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.subModuleId" /> 
						<s:textfield name="bean.subModuleDesc" size="35" readonly="true" cssClass="readOnlyTextBox" />
						
						<s:hidden name="bean.subModuleId" />
						
						<g:Lookup 
							lookupID="lookup_subModule"
							fieldNames="english,pageid"
							columnNames="Module"
							textFieldNames="bean.subModuleDesc,bean.subModuleId,bean.pageName,bean.pageId"
							actionName="PageLevelRoleAllocationAction.action" task="lookupSubModule" 
							lookupTitle="Sub Module"
							
							paramFieldNames="Role,Module"
							paramLists="bean.role_id,bean.moduleID"
							
							height="200"
							width="270"											     
						/>	
					</td>
					
					<td><g:Fieldlabel text="Page" isRequired="true" /></td>
					<td colspan="4">
						<s:fielderror fieldName="bean.pageId" /> 
						<s:textfield name="bean.pageName" size="35" readonly="true" cssClass="readOnlyTextBox" />
						
						<s:hidden name="bean.pageId" />
						<s:hidden name="parentPageDesc" />
						<s:hidden name="pageName" />
												 
						<g:Lookup 
							lookupID="lookup_page"
							fieldNames="english,pageid"
							columnNames="Page"
							textFieldNames="bean.pageName,bean.pageId"
							actionName="PageLevelRoleAllocationAction.action" task="lookupPage" 
							lookupTitle="Page"
							
                            paramFieldNames="Role,Module,Sub Module"
							paramLists="bean.role_id,bean.moduleID,bean.subModuleId"
													
							height="200"
							width="350"											     
						/>	
					</td>
				</tr>
			</table>
			<g:PopupMessage height="110" width="50" top="70" left="140"/> 
		<br>
		<br>
		
		<g:Grid tableLabel="Page Level Role Allocation:"
		    fieldNames="access_key_desc,grantAccessChkBox"
			columnNames="Access Key,Grant"
			columnLengths="52,5"
			hyperLinkdField="" primaryKeys="access_key,roleID,module_id,paramPageID,subModuleId,roleDesc,moduleDesc,pageDesc,subModuleDesc,srlNo"
			actionName="PageLevelRoleAllocationAction.action" task=""
			
			tableHeightInPx="300"
		 />
		 <table align=center>
				<tr >
					<td>
						<input type=button value="Check All" onclick='checkAll(true)'> <input type=button value="Uncheck All" onclick='checkAll(false)'> <input type=button value="Invert Selection" onclick='checkAll()'>
					</td>
					<td>
						<g:SubmitButton buttonId="systemAdministration.transaction.pageLevelRoleAllocation.allocateOrDeallocate.save" buttonLabel="Save"/>
					</td>
				</tr>		
		</table>
		
		<input type=hidden name=rights value=''/>
		<input type=hidden name=onlookup value='N'/>
		
		</s:form>
			
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	<script>

		/* This function invokes after closing the LOV(s). */
		function afterLookup(lookupID)
		{    
			document.forms[0].elements['onlookup'].value='Y';
			
			var roleId = document.forms[0].elements['bean.role_id'].value;
			var moduleId = document.forms[0].elements['bean.moduleID'].value;
			var subModuleId = document.forms[0].elements['bean.subModuleId'].value;
			var pageId = document.forms[0].elements['bean.pageId'].value;
			
			
			if(pageId != '' && lookupID=="lookup_page")
				document.forms[0].submit();
			else if(moduleId != '' && lookupID=="lookup_module")
				document.forms[0].submit();			
			else if(roleId != '' && lookupID=="lookup_role")
				document.forms[0].submit();
			else if(subModuleId != '' && lookupID=="lookup_subModule")
				document.forms[0].submit();	
		}
		/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
		function afterLookupCancel(lookupID){
			document.forms[0].elements['onlookup'].value='Y';
			document.forms[0].submit();
		}	
		
		
		function checkAll(chk){
			try{
			var elems = document.forms[0].elements['access_right'];
			if(chk==null)for(var i=0;i<elems.length;i++)elems[i].checked=!elems[i].checked;
			else for(var i=0;i<elems.length;i++)elems[i].checked=chk;
			save();
			}
			catch(e){}
		}
		
		function save(){
			document.forms[0].elements['onlookup'].value='N';
			var elems = document.forms[0].elements['access_right'];
			var str = "";
			for(var i=0;i<elems.length;i++){
				if(i>0)str+=",";
				str+=elems[i].value+":"+(elems[i].checked?"Y":"N");
			}
			document.forms[0].elements['rights'].value=str;
		}
		
		$(document).ready(function(){
			$('[name="access_right"]', '#PageLevelRoleAllocationAction').click(function() {
				save();
			});
		});
		
	</script>
</html>