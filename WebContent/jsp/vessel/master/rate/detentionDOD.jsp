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

<s:form action="RecursiveDetentionAction" method="POST">

	<s:hidden name="task" value="done" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
    <s:hidden name="bean.deten_chrg_cd"  />
	<s:hidden name="detentionDODBean.recur_deten_chrg_cd"  />
	<s:hidden name="bean.deten_chrg_sl"  />
	<s:hidden name="detentionDODBean.recur_sl"  />
	<s:hidden name="bean.del_flag"  />
	<s:hidden name="bean.servicekey" />
	<s:hidden name="bean.closer_flag" />
		
	<div align="center" style="overflow : auto;" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	
	<div class="tabbertab" style="height:360px;overflow: auto;" >
			<H2> Detention</H2>
				<table>
			           <tr>
							<td width="140">
								<g:Fieldlabel text="Detention Detail" isRequired="true" />
							</td>
						
								<td width="260">
								<s:fielderror fieldName="bean.deten_chrg_details" labelposition="left" requiredposition="right" />
								<s:textarea name="bean.deten_chrg_details" cols="25" rows="3" readonly="true" cssClass="readOnlyTextBox" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
								
							</td>
								
							
							
				      </tr>
		       </table>
		         <p>
	<!--  	   <table>		      
				      <tr>
				            <td width="140" >
								<g:Fieldlabel text="Valid From" isRequired="true" />
							</td>
							<td width="260">
								<s:fielderror fieldName="bean.valid_from_s" labelposition="left" requiredposition="right" />
								<s:textfield name="bean.valid_from_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    
							</td>
							<td width="140"  >
								<g:Fieldlabel text="Valid Upto" isRequired="true" />
							</td>
							<td width="210">
								<s:fielderror fieldName="bean.valid_upto_s" labelposition="left" requiredposition="right" />
								<s:textfield name="bean.valid_upto_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							   
								
							</td>
							
				      </tr>
		</table>-->	
		<p>
		<table>	  
			  
				   <tr>
					  	<td width="140">
							<g:Fieldlabel text="Per Qty" isRequired="false" />
							</td>
							<td width="260">
								<s:fielderror fieldName="bean.unit_applicable_per" labelposition="left" requiredposition="right" />
								<s:textfield name="bean.unit_applicable_per" size="10" maxlength="5" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
							</td>
							
							<td width="140">
							<g:Fieldlabel text="UOM" isRequired="false" />
							</td>
							<td width="210">
								<s:fielderror fieldName="bean.uom_desc" labelposition="left" requiredposition="right" />
								<s:textfield name="bean.uom_desc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="bean.uom_cd" />
								
							</td>
							
				 </tr>
				 <tr>			
							<td >
							<g:Fieldlabel text="Part There Of" isRequired="false" />
							</td>
							<td  >
								<s:fielderror fieldName="bean.part_thereof_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="bean.part_thereof_flag"  disabled="true"/> 
							</td>
							<td >
							<g:Fieldlabel text="Qty Applicable Upto" isRequired="false" />
							</td>
							<td >
								<s:fielderror fieldName="bean.unit_applicable_upto" labelposition="left" requiredposition="right" />
								<s:textfield name="bean.unit_applicable_upto" size="10" maxlength="5" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
							</td>
						
				  </tr>
				  </table>
				    <p>
				  <table>
				   <tr>
							  	<td width="140">
									<g:Fieldlabel text="Detention Charge" isRequired="false" />
									</td>
									<td width="240">
										<s:fielderror fieldName="bean.deten_chrg_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.deten_chrg_inr" size="20" maxlength="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
										<g:Fieldlabel text="INR" isRequired="false" />
									</td>
									<td>
									   <g:Fieldlabel text=" " isRequired="false" />
									</td>
									<td>	
									    <s:fielderror fieldName="bean.deten_chrg_usd" labelposition="left" requiredposition="right" />	
										<s:textfield name="bean.deten_chrg_usd" size="20" maxlength="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td> 
					            
				    </tr>     
			</table>
			
			<%
			String pagename = (String) request.getSession().getAttribute("PAGE");
			if(pagename.equals("edit"))
			{
			%>
			<table>
						<tr>
							<td width="140"><g:Fieldlabel text="Active" /></td>
							<td width="260">
							    <s:fielderror fieldName="bean.del_flag" labelposition="left" requiredposition="right" />
								<s:select name="bean.del_flag" label="Active"
									list="detentiondelFlagDesc" listKey="key" listValue="value" headerKey="N" disabled="true"
									
								/>
							</td>
						</tr>
				</table>
		   <% 
			}
			%>
	</div>
	<div class="tabbertab" style="height:350px;overflow: auto;" id="DetentionDOD">
	<H2>Recursive Detention Detail</H2>
	         <table>
			           <tr>
							<td width="140">
								<g:Fieldlabel text="Recursive Detention Detail" isRequired="true" />
							</td>
							<td width="260">
								<s:fielderror fieldName="detentionDODBean.recur_deten_chrg_detl" labelposition="left" requiredposition="right" />
								<s:textarea name="detentionDODBean.recur_deten_chrg_detl" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
								
							</td>
							
				      </tr>
		   </table>
		         <p>
	<!--  	   <table>		      
				      <tr>
				            <td width="140">
								<g:Fieldlabel text="Valid From" isRequired="true" />
							</td>
							<td width="260">
								<s:fielderror fieldName="detentionDODBean.valid_from_s" labelposition="left" requiredposition="right" />
								<s:textfield name="detentionDODBean.valid_from_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    <input type=button class=calB onclick="g_Calendar.show(event,'detentionDODBean.valid_from_s',true,'dd-mm-yyyy')">
							</td>
							<td width="140"  >
								<g:Fieldlabel text="Valid Upto" isRequired="true" />
							</td>
							<td width="210">
								<s:fielderror fieldName="detentionDODBean.valid_upto_s" labelposition="left" requiredposition="right" />
								<s:textfield name="detentionDODBean.valid_upto_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    <input type=button class=calB onclick="g_Calendar.show(event,'detentionDODBean.valid_upto_s',true,'dd-mm-yyyy')">
								
							</td>
							
				      </tr>
		</table>	-->
		<p>
		
		<table>	  
			  
				   <tr>
					  	<td width="140">
							<g:Fieldlabel text="Per Qty" isRequired="false" />
							</td>
							<td width="260">
								<s:fielderror fieldName="detentionDODBean.unit_applicable_per" labelposition="left" requiredposition="right" />
								<s:textfield name="detentionDODBean.unit_applicable_per" size="10" maxlength="5" cssClass="rightToLeft" />
							</td>
							
							<td width="140">
							<g:Fieldlabel text="UOM" isRequired="false" />
							</td>
							<td width="210">
								<s:fielderror fieldName="detentionDODBean.uom_desc" labelposition="left" requiredposition="right" />
								<s:textfield name="detentionDODBean.uom_desc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="detentionDODBean.uom_cd" />
								<g:Lookup fieldNames="uom_desc,uom_cd"
														columnNames="UOM"
														textFieldNames="detentionDODBean.uom_desc,detentionDODBean.uom_cd"
														actionName="RecursiveDetentionAction.action" task="lookupUOMDetentionDOD"
														lookupTitle="UOM" height="200" width="300" 
														lookupID="lookupUOMDetentionDOD" 
														paramFieldNames="Per Qty"
														paramLists="detentionDODBean.unit_applicable_per"
														/> 
							</td>
							
				 </tr>
			</table>
			  <p>
			<table>
	               <tr>
							  	<td width="140">
									<g:Fieldlabel text="Recursive Detention Charge" isRequired="false" />
									</td>
									<td width="240">
										<s:fielderror fieldName="detentionDODBean.recur_deten_chrg_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="detentionDODBean.recur_deten_chrg_inr" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="INR" isRequired="false" />
									</td>
									<td >
									   <g:Fieldlabel text=" " isRequired="false" />
									</td>
									<td >	
									    <s:fielderror fieldName="detentionDODBean.recur_deten_chrg_usd" labelposition="left" requiredposition="right" />	
										<s:textfield name="detentionDODBean.recur_deten_chrg_usd" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td> 
					            
				    </tr>  
	</table>
	
		<%
			String pagenm = (String) request.getSession().getAttribute("PAGE");
			if(pagenm.equals("edit"))
			{
		%>
	<table>
						<tr>
							<td width="140"><g:Fieldlabel text="Active" /></td>
							<td width="260">
								<s:select name="detentionDODBean.del_flag" label="Active"
									list="detentionDODdelFlagDesc" listKey="key" listValue="value" headerKey="N"
								/>
							</td>
						</tr>
				</table>
	<br>
	<table width="100%">
		<tr>
			<td align="right">
 				<g:MultiEntryButton task="okClickForDetentionDOD" 
	 								buttonId="vessel.master.rate.detentionrate.recursivedetention.DOD.ok" 
	 								buttonLabel="OK" 
	 								gridID="RecursiveDetentionRateDetail_grid_id"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Recursive Detention Detail(s):"
	        detailLinkAccessID="vessel.master.rate.detentionrate.recursivedetention.DOD.grid"
			fieldNames="recur_deten_chrg_detl,unit_applicable_per,uom_desc,delFlagDesc"
			columnNames="RecursiveDetention Detail,Per Qty,UOM,Active"
			columnLengths="10,10,10,10,10"
			hyperLinkdField="recur_deten_chrg_detl" 
			primaryKeys="recur_deten_chrg_cd"
			actionName="RecursiveDetentionAction.action" 
			task="onGridClickRecursiveDetentionDOD" 
			tableHeightInPx="190"
			gridID="RecursiveDetentionRateDetail_grid_id"
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			/>
	
	  <%
			}
			else if(pagenm.equals("add"))
			{
	  %>
	       <table width="100%">
		<tr>
			<td align="right">
 				<g:MultiEntryButton task="okClickForDetentionDOD" 
	 								buttonId="vessel.master.rate.detentionrate.recursivedetention.DOD.ok" 
	 								buttonLabel="OK" 
	 								gridID="RecursiveDetentionRateDetail_grid_id"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Recursive Detention Detail(s):"
	        detailLinkAccessID="vessel.master.rate.detentionrate.recursivedetention.DOD.grid"
			fieldNames="recur_deten_chrg_detl,unit_applicable_per,uom_desc"
			columnNames="RecursiveDetention Detail,Per Qty,UOM"
			columnLengths="10,10,10,10"
			hyperLinkdField="recur_deten_chrg_detl" 
			primaryKeys="recur_deten_chrg_cd"
			actionName="RecursiveDetentionAction.action" 
			task="onGridClickRecursiveDetentionDOD" 
			tableHeightInPx="190"
			gridID="RecursiveDetentionRateDetail_grid_id"
			/>
	  
	  <%
			}
	  %>
	</div>

	
	</div></div>
	
	<table width=100% >
	   	<tr align="right">
			<td align=right>
				<g:SubmitButton buttonId="vessel.master.rate.detentionrate.recursivedetention.DOD.done" 
								buttonLabel="Done"/></td>
		</tr>
	</table>
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Rate Show" 
							     task="show" />	          
			</td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
</s:form>
<script>
closerFlagOn();
function trueReadonly()// for make readonly controls on page according to closerflag
{

	   var select = document.getElementsByTagName('select');
	   for(var j=0; j<select.length; j++) 
		    {
		    	
		    	 select[j].disabled=true;
		    }
	
		var input = document.getElementsByTagName('input');
		for(var j=0; j<input.length; j++) {
			if(input[j].type == "text")
				{
				  
				  input[j].readOnly=true;
				  input[j].className = 'readOnlyTextBox';
				 
				}
			else if(input[j].type == "checkbox")
			{
				input[j].disabled=true; 
				
				
			}
			else if(input[j].type == "hidden")
			{
                
				input[j].readOnly=false;
				input[j].className = '';
			}
			
			else if(input[j].type == "button")
			{
				if(input[j].name =="_submitButton")
					{
					 input[j].style.display='inline-block';
					}
				else
				input[j].style.display='none';
			}
		}
	
		var textarea = document.getElementsByTagName('textarea');
		 for(var j=0; j<textarea.length; j++) 
		    {
			
			 textarea[j].readOnly=true;
			 textarea[j].className = 'readOnlyTextBox';
		    }
}
function closerFlagOn()
{
var flag= document.forms[0].elements['bean.closer_flag'].value; 
	
	if(flag=="Y")
		{
		
		trueReadonly();
		document.forms[0].elements['detentionDODBean.recur_deten_chrg_usd'].className = 'rightToLeftReadOnlyTextBox';
        document.forms[0].elements['detentionDODBean.recur_deten_chrg_inr'].className = 'rightToLeftReadOnlyTextBox';
        document.forms[0].elements['detentionDODBean.unit_applicable_per'].className = 'rightToLeftReadOnlyTextBox';
		}
	else
	   afterDODLookUpServiceKey();
}

function afterDODLookUpServiceKey()
{

	var value = document.forms[0].elements['bean.servicekey'].value;
	var id= document.getElementById("DetentionDOD");
  
	if(value=="vs.serviceType.shifting"||value=="vs.serviceType.anchorage" || value=="vs.serviceType.portDues" || value=="vs.serviceType.berthHire" || value=="vs.serviceType.waterSupply")
		{
		  readonly(value,id);

		}
	else
		{
		  nonreadonly(value,id);

		  document.forms[0].elements['detentionDODBean.uom_desc'].readOnly=true;
          document.forms[0].elements['detentionDODBean.uom_desc'].className = 'readOnlyTextBox';
 		   
         /* document.forms[0].elements['detentionDODBean.valid_from_s'].readOnly=true;
          document.forms[0].elements['detentionDODBean.valid_from_s'].className = 'readOnlyTextBox';

          document.forms[0].elements['detentionDODBean.valid_upto_s'].readOnly=true;
          document.forms[0].elements['detentionDODBean.valid_upto_s'].className = 'readOnlyTextBox';*/

          document.forms[0].elements['detentionDODBean.recur_deten_chrg_usd'].className = 'rightToLeft';
          document.forms[0].elements['detentionDODBean.recur_deten_chrg_inr'].className = 'rightToLeft';
          document.forms[0].elements['detentionDODBean.unit_applicable_per'].className = 'rightToLeft';
		}
		
}

function readonly(servicetypekey,id)// for make readonly controls on page according to service lookup
{
	    var select = id.getElementsByTagName('select');
		    for(var j=0; j<select.length; j++) 
		    {
		    	 select[j].value='';
		    }
	    
		var input = id.getElementsByTagName('input');
		for(var j=0; j<input.length; j++) {
			if(input[j].type == "text")
				{
				  input[j].value='';
				  input[j].readOnly=true;
				  input[j].className = 'readOnlyTextBox';
				 
				}
			else if(input[j].type == "checkbox")
			{
				input[j].disabled=true; 
				input[j].checked=false;
				
			}
			else if(input[j].type == "hidden")
			{
                
				input[j].readOnly=false;
				input[j].className = '';
			}
			
			else if(input[j].type == "button")
			{
				input[j].style.display='none';
			}
		}
		
		var textarea = id.getElementsByTagName('textarea');
		 for(var j=0; j<textarea.length; j++) 
		    {
			 textarea[j].value='';
			 textarea[j].readOnly=true;
			 textarea[j].className = 'readOnlyTextBox';
		    }
		
	//	document.forms[0].elements['bean.servicekey'].value=servicetypekey;
		
		
			
}

function nonreadonly(servicetypekey,id)// for make nonreadonly controls on page according to service lookup
{


	   var select = id.getElementsByTagName('select');
		    for(var j=0; j<select.length; j++) 
		    {
		    	 select[j].disabled=false;
		    }
	
		var input = id.getElementsByTagName('input');
		for(var j=0; j<input.length; j++) {
			if(input[j].type == "text")
				{
				  input[j].readOnly=false;
				  input[j].className = '';
				 
				}
			else if(input[j].type == "checkbox")
			{
				input[j].disabled=false; 
								
			}
			else if(input[j].type == "hidden")
			{
                
				input[j].readOnly=false;
				input[j].className ='';
			}
			
			else if(input[j].type == "button")
			{
				input[j].style.display='inline-block';
			}
		}
	
		var textarea = id.getElementsByTagName('textarea');
		 for(var j=0; j<textarea.length; j++) 
		    {
			 textarea[j].readOnly=false;
			 textarea[j].className = '';
		    }

		
}

</script>
 <jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>
