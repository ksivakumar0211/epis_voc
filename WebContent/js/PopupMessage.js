var g_widht;
var g_height;
var g_lookupID;
function popupMessageClose()
 {  var newdiv = document.getElementById('popUpDiv_'+g_lookupID);
    newdiv.innerHTML="";
    popupMessage('popUpDiv_'+g_lookupID,null,null,null,null);
    try{afterLookup();}catch(e){}
 }	

function showPopupMessage(v_lookup_title,v_width,v_height,v_lookupID,v_left,v_top)
{
 	
  var vwid=200;	
  var vhth=200;
  if(v_width == "")  vwid=200; else vwid=v_width;
  if(v_height == "") vhth=200; else vhth=v_height;
	  
  g_widht=vwid;
  g_height=vhth;
  g_lookupID=v_lookupID;
	
  popupMessage('popUpDiv_'+g_lookupID,v_width,v_height,v_left,v_top);
  
  if(document.getElementById('lookupfrm')!=null)
  {
    return;
  }
    var newdiv = document.getElementById('popUpDiv_'+g_lookupID);

    var ss="";

    ss=ss+"<table>";
    ss=ss+"<tr><td class=\"tableTitle\" align='right'>";
	ss=ss+"<div border='0' width='100%' height='5px' style='overflow:none' >";// new add
	
	ss=ss+"<span align='right'>";
	ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"popupMessageClose()\" />";
	ss=ss+"</span>";
	ss=ss+"</div>";// new add
	ss=ss+"</td></tr>";
	ss=ss+"<tr><td>";
    
    ss=ss+"<div style='overflow:auto'>";
	ss=ss+"<iframe src=\""+contextPath+"/jsp/common/popupMessage.jsp\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
	ss=ss+"</div>";
	ss=ss+"</td></tr>";
    ss=ss+"</table>";
    
	newdiv.innerHTML = ss;
    document.body.appendChild(newdiv);
  
}

var contextpath='';

//popupMessage div
function toggle_popupMsg(div_id) {
	var el = document.getElementById(div_id);
	if ( el.style.display == 'none' ) {	el.style.display = 'block';}
	else {el.style.display = 'none';}
}
function blanket_size_popupMsg(popUpDivVar) {
	if (typeof window.innerWidth != 'undefined') {
		viewportheight = window.innerHeight;
	} else {
		viewportheight = document.documentElement.clientHeight;
	}
	if ((viewportheight > document.body.parentNode.scrollHeight) && (viewportheight > document.body.parentNode.clientHeight)) {
		blanket_height = viewportheight;
	} else {
		if (document.body.parentNode.clientHeight > document.body.parentNode.scrollHeight) {
			blanket_height = document.body.parentNode.clientHeight;
		} else {
			blanket_height = document.body.parentNode.scrollHeight;
		}
	}
	var blanket = document.getElementById('blanket_'+g_lookupID);
	blanket.style.height = blanket_height + 'px';
	var popUpDiv = document.getElementById(popUpDivVar);
	popUpDiv_height=blanket_height/2-150;//150 is half popupMessage's height
	popUpDiv.style.top = popUpDiv_height + 'px';
}


function window_pos_popupMsg(popUpDivVar,lookupWindowWidth,lookupWindowHeight,v_left,v_top) {

  var left=v_left;
  var top =v_top;
    
    if (typeof window.innerWidth != 'undefined') {
		viewportwidth = window.innerHeight;
	} else {
		viewportwidth = document.documentElement.clientHeight;
	}
	if ((viewportwidth > document.body.parentNode.scrollWidth) && (viewportwidth > document.body.parentNode.clientWidth)) {
		window_width = viewportwidth;
	} else {
		if (document.body.parentNode.clientWidth > document.body.parentNode.scrollWidth) {
			window_width = document.body.parentNode.clientWidth;
		} else {
			window_width = document.body.parentNode.scrollWidth;
		}
	}
	var popUpDiv = document.getElementById(popUpDivVar);
   // alert("qqq"+left);
    
    if(left == null){
    	// alert("qqq is null");
    }else{	
        popUpDiv.style.left = left + 'px';
        popUpDiv.style.top = top + 'px';
        //popUpDiv.style.left = left;
        //popUpDiv.style.top = top;
    }
  
}
function popupMessage(windowname,lookupWindowWidth,lookupWindowHeight,left,top) {
	blanket_size_popupMsg(windowname);
	window_pos_popupMsg(windowname,lookupWindowWidth,lookupWindowHeight,left,top);
	toggle_popupMsg('blanket_'+g_lookupID);
	toggle_popupMsg(windowname);		
}	
// popupMessage div