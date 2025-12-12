package controller.util;

public class HtmlUtil {

	public static String textfieldHTML(String fieldLabel, String fieldName, String fieldSize, String tdLblStyle, String tdStyle){

		if(fieldSize==null)fieldSize="200";
		if(tdStyle==null)tdStyle="";
		if(tdLblStyle==null)tdLblStyle="";
		
		String input = 	"<div style='display:inline' class='errorMessage' id='msg_"+fieldName+"'></div><input name='"+fieldName+"' type='text'";
		input += " style='width:"+fieldSize+"px'";
		input += "/>";
		
		String[] tdStyleAry = tdStyle.split("#"); 
		
		System.out.println();
		
		String html = 
		"<td class='label' style='"+tdLblStyle+"'>"+fieldLabel+"<div style='display:inline' class='mandatoryLabel'  id='man_"+fieldName+"'></div></td>"+
		"<td style='"+tdStyleAry[0]+"'>" + input + (tdStyleAry.length==1?"":tdStyleAry[1]) + "</td>";
		
		return html;
	}
	
	public static String selectfieldHTML(String fieldLabel, String fieldName, String options, String tdLblStyle, String tdStyle){

		if(tdStyle==null)tdStyle="";
		if(tdLblStyle==null)tdLblStyle="";
		
		String input = 	"<div style='display:inline' class='errorMessage' id='msg_"+fieldName+"'></div><select style='margin-left:0px' name='"+fieldName+"'";
		input += ">";
		
		String[] opary = options.split(",");
		String opstr = "";
		for(int i=0;i<opary.length;i+=2){
			opstr += "<option value='"+opary[i]+"'>"+opary[i+1]+"</option>";
		}
		input += opstr + "</select>";
		String html = 
		"<td class='label' style='"+tdLblStyle+"'>"+fieldLabel+"<div style='display:inline' class='mandatoryLabel'  id='man_"+fieldName+"'></div></td>"+
		"<td style='"+tdStyle+"'>" + input + "</td>";
		return html;
	}

	
	public static String textfieldWithLovHTML(String fieldLabel, String fieldName, String fieldSize, String lovString, String tdLblStyle, String tdStyle){

		if(fieldSize==null)fieldSize="200";
		if(tdStyle==null)tdStyle="";
		if(tdLblStyle==null)tdLblStyle="";
		
		String input = 	"<div style='display:inline' class='errorMessage' id='msg_"+fieldName+"'></div><input name='"+fieldName+"' type='text'";
		input += " style='width:"+fieldSize+"px'";
		input += "/>";
		
		String[] lovAry = lovString.split("#"); 
		String lov = "<input type=button id='lovbtn_"+fieldName+"' value='...' onclick=\"loadLookup('"+lovAry[0]+"', '"+lovAry[1]+"', this)\">";
		
		String extra = "";
		if(lovAry.length==3)extra = lovAry[2];
		
		String html = 
		"<td class='label' style='"+tdLblStyle+"'>"+fieldLabel+"<div style='display:inline' class='mandatoryLabel'  id='man_"+fieldName+"'></div></td>"+
		"<td style='"+tdStyle+"'>" + input + extra + lov + "</td>";
		
		return html;
	}

}
