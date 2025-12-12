CREATE OR REPLACE FUNCTION "CHLP_SHIFT_CHANGE_FN" RETURN NUMBER IS
dow_rel_dt NUMBER;
l_curr_sft NUMBER;
dow_curr_dt NUMBER;
nxt_sft NUMBER;
/******************************************************************************
 NAME: EPISVOC.CHLP_SHIFT_CHANGE_FN
   PURPOSE:    

   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        8/10/2012          1.ARNAB  Created this function.

   NOTES:

   Automatically available Auto Replace Keywords:
      Object Name:     CHLP_SHIFT_CHANGE_FN
      Sysdate:         8/10/2012
      Date and Time:   8/10/2012, 5:47:34 PM, and 8/10/2012 5:47:34 PM
      Username:         (set in TOAD Options, Procedure Editor)
      Table Name:       (set in the "New PL/SQL Object" dialog)

******************************************************************************/
BEGIN

IF trunc(sysdate) <= to_date('14-aug-'||TO_CHAR(SYSDATE,'RRRR'),'dd-mon-rrrr') THEN
select TO_NUMBER(to_char(to_date('16-aug-'||(TO_CHAR(SYSDATE,'RRRR')-1),'dd-mon-rrrr'),'D')) INTO dow_rel_dt from dual; 
ELSE
select TO_NUMBER(to_char(to_date('16-aug-'||TO_CHAR(SYSDATE,'RRRR'),'dd-mon-rrrr'),'D')) INTO dow_rel_dt from dual;
END IF;
select value into l_curr_sft from system_parameters where description = 'LAST SHIFT FOR GANG ALLOCATION';
dow_curr_dt := TO_char(sysdate+1,'D');
    if dow_curr_dt = dow_rel_dt then
      case
        when l_curr_sft = 1 then
          nxt_sft := '3';
        when l_curr_sft = 2 then
          nxt_sft := '1';
        when l_curr_sft = 3 then
          nxt_sft := '2';
      end case;
    ELSE
      nxt_sft := l_curr_sft;
    end if;
    return nxt_sft;
  
END CHLP_SHIFT_CHANGE_FN; 
/

