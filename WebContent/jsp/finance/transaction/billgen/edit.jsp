<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Bill Generation</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />

<style>
.acSpanHdr
{
    border:1px solid black;display: inline-block;margin-right:2px;background:gray;color:white;padding-bottom:3px
}
.acSpanDtl
{
    border:1px solid;display: inline-block;margin-right:2px;
}
.ui-autocomplete{overflow-y: auto;overflow-x: hidden;max-height: 250px;height: 250px;}
</style>   
   <s:form id="BillGenActionForm" action="BillGenAction" enctype="multipart/form-data" method="POST">
    <s:hidden name="task" value="editSave" />
    
    <div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%">
     <table width="100%">
         <tr>
           <td width="150"><g:Fieldlabel text="Charges Type to Process"
                        isRequired="true" />
                </td>
                <td width="250"><s:select name="bean.charges_type"
                        label="Charges Type" list="serviceListDesc" listKey="key"
                        listValue="value" headerKey="P" onchange="clearAllDetailFields();clearHeaderFields();" /></td>
         </tr>
     
        <tr>
            <td ><g:Fieldlabel text="Agent" /></td>
            <td>
               <s:hidden name="bean.selected_endorsement_no" />
               <s:hidden name="bean.agent_code" />
               <s:fielderror fieldName="bean.agent_customer_name" /> 
               <s:textfield name="bean.agent_customer_name" size="40"  /> 
               <s:textfield name="bean.agent_category" size="5"  readonly="true" cssClass="readOnlyTextBox"/>
               
               <g:Lookup lookupID="lookUpAgent"
                            fieldNames="party_cd,agent_nm,agent_category"
                            columnNames="Agent Code,Agent Name,Category"
                            textFieldNames="bean.agent_code,bean.agent_customer_name,bean.agent_category"
                            actionName="BillGenAction.action" task="lookUpAgent"
                            lookupTitle="Agent" 
                            height="300" 
                            width="500" />
             </td>
             </tr>
             <tr>
             <td  width="150"><g:Fieldlabel text="Vessel Number" /></td>
             <td  width="300">
                <s:fielderror fieldName="bean.vessel_no" /> 
                <s:textfield name="bean.vessel_no" size="15"  /> 
                <g:Lookup lookupID="lookUpVessel"
                            fieldNames="vessel_no,vessel_name"
                            columnNames="Vessel Number,Vessel Name"
                            textFieldNames="bean.vessel_no,bean.vessel_name"
                            actionName="BillGenAction.action" task="lookUpVessel"
                            lookupTitle="Vessel" 
                            height="300" 
                            width="500" />
            </td>
            
            <td  width="100"><g:Fieldlabel text="Vessel Name" /></td>
            <td  width="200">
                <s:fielderror fieldName="bean.vessel_name" /> 
                <s:textfield name="bean.vessel_name" size="30"  readonly="true" cssClass="readOnlyTextBox"/> 
             
            </td>
        </tr>
       
        <tr>
                   <s:hidden name="bean.transaction_no" />
                   <s:hidden name="bean.bill_no" />
                   <s:hidden name="bean.end_no" />
                   <s:hidden name="bean.service_amt" />
                   <s:hidden name="bean.dl_amt" />
                   <s:hidden name="bean.crane_amt" />
                   <s:hidden name="bean.st_amt" />
                   <s:hidden name="bean.edu_cess" />
                   <s:hidden name="bean.h_edu_cess" />
                   <s:hidden name="bean.tot_st_amt" />
                   <s:hidden name="bean.tds" />
                   <s:hidden name="bean.tot_service_amt" />
                   <s:hidden name="bean.foreign_coastal_flag" />
                   <s:hidden name="bean.cancel_flag" />
                   <s:hidden name="bean.cancel_date_s" />
                   <s:hidden name="bean.canceled_by" />
                   <s:hidden name="bean.cancel_remarks" />
                   <s:hidden name="bean.crane_flag" />
                   <s:hidden name="bean.berth_code" />
                   <s:hidden name="bean.d_from_s" />
                   <s:hidden name="bean.d_to_s" />
                   <s:hidden name="bean.no_of_shift" />
                   <s:hidden name="bean.addition_flg" />
                   <s:hidden name="bean.dr_levy" />
                   <s:hidden name="bean.mvt_no" />
                   <s:hidden name="bean.tot_units" />
                   <s:hidden name="bean.craft_code" />
                   <s:hidden name="bean.sl_no" />
                   <s:hidden name="bean.icd_yn" />
        </tr>
     </table>
    </div>
    <table width="99%">
      <tr>
      <td align="right">
            <input type=button class="button_example" value="Retrieve Endorsements" onclick="callAjax(this);">
     </td>
     <td align="left">
            <input type=button class="button_example" value="Process Bill" onclick="selectedCheckBoxValueX()">
     </td>
     </tr> 
    </table>
    
    <div id="endorseTable" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:200px; width:99%;background-color:#CFD7ED;">
    <h2>Endorsement Details</h2>
    </div>
    <br><br>
    <div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%">
    <table  width="90%">
      <tr>
         <td><s:hidden name="transaction_no" /> </td>
         <td><s:hidden name="endorsement_no" /> </td>
         <td><s:hidden name="gl_code" /> </td>
         <td><s:hidden name="selected_endorsement_no" /> </td>
      </tr>
      <tr>
         <td><g:Fieldlabel text="Assessed Amount"/></td>
         <td><s:textfield name="assess_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
         <td><g:Fieldlabel text="Actual Amount"/></td>
         <td><s:textfield name="endorsement_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
           <td><g:Fieldlabel text="Refund Amount"/></td>
         <td><s:textfield name="ref_refund_amt" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
      </tr>
       <tr>
         <td>
             <%-- <g:Fieldlabel id="assST" text="Assessed ST Amount"/> --%>
            <g:Fieldlabel id="asssgst" text="Assessed SGST Amount"/>
         </td>
         <td><s:textfield name="assess_st_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
         <td>
             <%-- <g:Fieldlabel id="actST" text="Actual ST Amount"/> --%>
            <g:Fieldlabel id="actsgst" text="Actual SGST Amount"/>
         </td>
         <td><s:textfield name="endorsement_st_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
          <td>
              <%-- <g:Fieldlabel id="refST" text="Refund ST Amount"/> --%>
            <g:Fieldlabel id="refsgst" text="Refund SGST Amount"/>
          </td>
         <td><s:textfield name="ref_refund_st" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
      </tr>
       <tr>
         <td>
             <%-- <g:Fieldlabel id="asseducess" text="Assessed Education Cess" /> --%>
            <g:Fieldlabel id="asscgst" text="Assessed CGST Amount" />
         </td>
         <td><s:textfield name="assess_ec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
         <td>
             <%-- <g:Fieldlabel id="acteducess" text="Actual Education Cess" /> --%>
            <g:Fieldlabel id="actcgst" text="Actual CGST Amount" />
         </td>
         <td><s:textfield name="endorsement_ec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
         <td>
             <%-- <g:Fieldlabel id="refeducess" text="Refund Education Cess" /> --%>
            <g:Fieldlabel id="refcgst" text="Refund CGST Amount" />
         </td>
         <td><s:textfield name="ref_refund_edu_cess" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
      </tr>
      <%--  <tr>
         <td><g:Fieldlabel id="assheducess" text="Assessed Higher education Cess "/></td>
         <td><s:textfield id="assheduamt" name="assess_hec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
         <td><g:Fieldlabel id="actheducess" text="Actual Higher education Cess"/></td>
         <td><s:textfield id="actheduamt" name="endorsement_hec_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
         <td><g:Fieldlabel id="refheducess" text="Refund Higher education Cess"/></td>
         <td><s:textfield id="refheduamt" name="ref_refund_h_edu_cess" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
      </tr> --%>
      <s:hidden name="assess_hec_amount" />
      <s:hidden name="endorsement_hec_amount" />
      <s:hidden name="ref_refund_h_edu_cess" />
       <tr>
         <td><g:Fieldlabel text="Assessed TDS amount "/></td>
         <td><s:textfield name="assess_tds_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
         <td><g:Fieldlabel text="Actual TDS amount"/></td>
         <td><s:textfield name="endorsement_tds_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
         <td><g:Fieldlabel text="Refund TDS amount"/></td>
         <td><s:textfield name="ref_refund_tds" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
      </tr>
       <tr>
         <td><g:Fieldlabel text="Assessed Total amount "/></td>
         <td><s:textfield name="assess_total_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
         <td><g:Fieldlabel text="Actual Total amount"/></td>
         <td><s:textfield name="endorsement_total_amount" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
         
         <td><g:Fieldlabel text="Refund Total amount"/></td>
         <td><s:textfield name="ref_refund_tot_amt" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> </td>
      </tr>
    </table>
    </div>
   <!--  <table width=99%>
            <tr>
                <td align="center">
                    <input type=button class="button_example" value="Process Bill" onclick="selectedCheckBoxValue()">
                </td>
            </tr>
        </table>  
    -->
   </s:form>
   <jsp:include page="/jsp/common/footer.jsp"  />
</body>
 <script type="text/javascript" language="javascript">
 $(document).ready(function(){$('#show_tbl_1356507827522').fixedHeaderTable({ altClass: 'odd',footer: true });});
 var ary ;   
 function  callAjax(param){

     var agentId = document.getElementsByName('bean.agent_code')[0].value; 
     var vesselNo = document.getElementsByName('bean.vessel_no')[0].value;
     var charges_type = document.getElementsByName('bean.charges_type')[0].value;

     if(charges_type =='' || charges_type=='P'){ alert("Please select Charges Type to Process"); return;}
     
     
      var sendData = { task: "ajaxCall", agent_code: agentId,vessel_no: vesselNo,charges_type:charges_type};            
      $.post("BillGenAction.action", sendData,
                function(data) {
                    ary = jQuery.parseJSON(data);
                    var html = "<input type=hidden name='endorse' value=''>" +
                    "<table  width='100%' id='show_tbl' class='fancyTable' cellpadding='0' cellspacing='0'><thead><tr>"+
                //    "<th class='tableheader'>&nbsp;</th>"+
                    "<th class='tableheader'>Endorsement/Ref No.</th>"+
                    "<th class='tableheader'>Vessel No.</th>"+
                    "<th class='tableheader'>Vessel Name</th>"+
                    "<th class='tableheader'>Agent Code</th>"+
                    "<th class='tableheader'>Agent Name</th>"+
                    "<th class='tableheader'>Billing Amount</th>"+
                    "<th class='tableheader'>Refund Amount</th>"+
                    "<th class='tableheader'>Status</th>"+
                    "<th class='tableheader'>Allotment Order No</th>"+
                    "</tr></thead><tbody>";
                    for(var i=0;i<ary.length;i++){
                        html += "<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className=''\" >"+
                    //    "<td class='tabledataTD'><input type=checkbox name='endorse' value='"+ary[i][1]+"|"+ary[i][4]+"|"+ary[i][15]+"'></td>"+
                    //    "<td class='tabledataTD'><input type=checkbox name='endorse' value='"+ary[i][0]+"'></td>"+
                        "<td class='tabledataTD'><a href=\"javascript:showDetail('"+ary[i][0]+"')\">"+ary[i][0]+"</a></td>"+
                        "<td class='tabledataTD'>"+(ary[i][1]==null?"":ary[i][1])+"</td>"+
                        "<td class='tabledataTD'>"+(ary[i][2]==null?"":ary[i][2])+"</td>"+
                        "<td class='tabledataTD'>"+ary[i][3]+"</td>"+
                        "<td class='tabledataTD'>"+ary[i][4]+"</td>"+
                        "<td class='tabledataTD'  align='right'>"+ary[i][5]+"</td>"+
                        "<td class='tabledataTD'  align='right'>"+ary[i][13]+"</td>"+
                        "<td class='tabledataTD'  align='center'>"+(ary[i][14]=='PAYMENT DONE'?"<font size=1 color=\'green\'>"+ary[i][14]+"</font>":"<font size=1 color=\'red\'>"+ary[i][14]+"</font>")+"</td>"+
                        "<td class='tabledataTD'  align='right'>"+(ary[i][15]==null?"":ary[i][15])+"</td>"+
                        "<td><a href=\"javascript:selectedCheckBoxValue('"+ary[i][0]+"|"+ary[i][1]+"|"+ary[i][3]+"')\">Process Bill</a></td>"+
                        "</tr>";
                        
                    }
                    html += "</tbody></table>";

                    $('#endorseTable').html(html);

                    $('#show_tbl').fixedHeaderTable({ altClass: 'odd',footer: true });
                    
                }
         );
     
     }

     
 
     function showDetail(id){
         var param = id.split("|");
        
         var endNo = param[0];
         var glNo = param[1];
         var sendData = { task: "ajaxCall2", endorsement_no: endNo,gl_code:glNo};            
         $.post("BillGenAction.action", sendData,
                 function(data) {
                     var ary = jQuery.parseJSON(data);

                     document.getElementsByName('assess_amount')[0].value=ary[0][0]+'.00';
                     document.getElementsByName('endorsement_amount')[0].value=ary[0][6]+'.00';
                     document.getElementsByName('ref_refund_amt')[0].value=ary[0][12]+'.00';
                     
                     document.getElementsByName('assess_st_amount')[0].value=ary[0][1]+'.00';
                     document.getElementsByName('endorsement_st_amount')[0].value=ary[0][7]+'.00';
                     document.getElementsByName('ref_refund_st')[0].value=ary[0][13]+'.00';
                     
                     document.getElementsByName('assess_ec_amount')[0].value=ary[0][2]+'.00';
                     document.getElementsByName('endorsement_ec_amount')[0].value=ary[0][8]+'.00';
                     document.getElementsByName('ref_refund_edu_cess')[0].value=ary[0][14]+'.00';
                     
                    // document.getElementsByName('assess_hec_amount')[0].value=ary[0][3]+'.00';
                    // document.getElementsByName('endorsement_hec_amount')[0].value=ary[0][9]+'.00';
                    // document.getElementsByName('ref_refund_h_edu_cess')[0].value=ary[0][15]+'.00';
                     
                     document.getElementsByName('assess_tds_amount')[0].value=ary[0][4]+'.00';
                     document.getElementsByName('endorsement_tds_amount')[0].value=ary[0][10]+'.00';
                     document.getElementsByName('ref_refund_tds')[0].value=ary[0][16]+'.00';
                     
                     document.getElementsByName('assess_total_amount')[0].value=ary[0][5]+'.00';
                     document.getElementsByName('endorsement_total_amount')[0].value=ary[0][11]+'.00';
                     document.getElementsByName('ref_refund_tot_amt')[0].value=ary[0][17]+'.00';

                }
          );
     }

     function selectedCheckBoxValueX(param)
       { 
          var data="" ;
         if(ary==null)
           {
               alert("Please Retrieve Endorsements First !!!");
           }
         else{
                 for(var i=0;i<ary.length;i++)
                     {
                      if(ary[i][14]=='PAYMENT DONE')
                          {
                          data = data +","+ary[i][0];
                          }
                     }
                 data = data.substr(1);
                 
                 if(data==null || data ==""){
                     alert("There is no endorsement whose payment status is PAYMENT DONE !!");
                 }else{
                     document.forms[0].elements['bean.selected_endorsement_no'].value = data;
                     document.getElementById("BillGenActionForm").submit();
                 }
                
              }
       }
     
  
     function selectedCheckBoxValue(param){
        var data = "";
        var passedData = param.split("|");

        data = passedData[0];
        /*    
          var elems = document.forms[0].elements['endorse'];
          for(var i=0;i<elems.length;i++){
            if(elems[i].type=='checkbox' && elems[i].checked==true){
                data = data + "," + elems[i].value;
            }
          }
        */
        if(data.length>0)
         {    
        //    data = data.substr(1);
             document.forms[0].elements['bean.selected_endorsement_no'].value = data;
             document.forms[0].elements['bean.vessel_no'].value = passedData[1];
             document.forms[0].elements['bean.agent_code'].value = passedData[2];
             
             var param = data.split(",");
                if(param.length>1) 
                      {
                        alert("Select only One Endorsement At a Time for Bill Generation ....");
                        }
                else{
                    document.getElementById("BillGenActionForm").submit();
                    }
         }else{
             alert(" Select the Endorsement check box Before Click on Process Bill Link......");
         }
     }
     
     function clearAllDetailFields()
     {
           $('#endorseTable').html('');
             document.getElementsByName('assess_amount')[0].value="";
            document.getElementsByName('endorsement_amount')[0].value="";
            document.getElementsByName('ref_refund_amt')[0].value="";
            document.getElementsByName('assess_st_amount')[0].value="";
            document.getElementsByName('endorsement_st_amount')[0].value="";
            document.getElementsByName('ref_refund_st')[0].value="";
            document.getElementsByName('assess_ec_amount')[0].value="";
            document.getElementsByName('endorsement_ec_amount')[0].value="";
            document.getElementsByName('ref_refund_edu_cess')[0].value="";
           // document.getElementsByName('assess_hec_amount')[0].value="";
            //document.getElementsByName('endorsement_hec_amount')[0].value="";
            //document.getElementsByName('ref_refund_h_edu_cess')[0].value="";
            document.getElementsByName('assess_tds_amount')[0].value="";
            document.getElementsByName('endorsement_tds_amount')[0].value="";
            document.getElementsByName('ref_refund_tds')[0].value="";
            document.getElementsByName('assess_total_amount')[0].value="";
            document.getElementsByName('endorsement_total_amount')[0].value=""; 
            document.getElementsByName('ref_refund_tot_amt')[0].value="";
            return;
     }
     
     function clearHeaderFields()
     {
         document.forms[0].elements['bean.selected_endorsement_no'].value = "";
           document.forms[0].elements['bean.vessel_no'].value = "";
           document.forms[0].elements['bean.vessel_name'].value = "";
           document.forms[0].elements['bean.agent_code'].value = "";
           document.forms[0].elements['bean.agent_customer_name'].value = "";
           document.forms[0].elements['bean.agent_category'].value = "";
           document.forms[0].elements['task'].value = "edit";
           document.getElementById("BillGenActionForm").submit();
     }
   
     $(document).ready(function(){

        setAutoComplete('BillGenAction.action','lookUPVessel','bean.vessel_no,bean.vessel_name',1,'Vessel No,150,Vessel Name,150', null);
        setAutoComplete('BillGenAction.action','lookUPAgent','bean.agent_customer_name,bean.agent_code,bean.agent_category',1,'Agent,300,Agent Code,100,Agent Category,150', null);
        
         $(window).keydown(function(event){
                if(event.keyCode == 13) {
                  event.preventDefault();
                  return false;
                }
              });    
    });
     
  
</script>
</html>