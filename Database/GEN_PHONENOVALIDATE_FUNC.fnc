CREATE OR REPLACE FUNCTION           "GEN_PHONENOVALIDATE_FUNC" (phone_no VARCHAR2) RETURN NUMBER IS

  t_valid NUMBER(1);
  t_totallen NUMBER(2);
  t_counter NUMBER(2):=0;
  t_atpos NUMBER(2):= 1;
  i NUMBER(2) := 1;
  t_pointpos NUMBER(2):= 1;


  mail_ch VARCHAR2(1);

BEGIN
	--This procedure returns 0 if invalid mail ID else 1.

  t_totallen := LENGTH(phone_no);
  t_counter := t_totallen;
  i := 1;
  t_valid := 1;

-------------------------------------------------------------------------------------

    IF LENGTH(ltrim(rtrim(phone_no))) = 0 THEN
        t_valid := 0;
    ELSE
---------------------------------------------------------------------------------------
	--This is to check special characters are present or not in the phone_no ID
	t_counter := t_totallen;

	WHILE t_counter > 0
	   LOOP
		mail_ch := substr(phone_no,i,1);
		i := i+1;
		t_counter := t_counter -1;

		IF mail_ch IN ('!','#','$','%','^','&','*','@','_','.','','"',
				     '|','{','}','[',']',':','>','<','?','/','\','=') THEN
        --Removed from the list '(', ')', '-',' ','+'
		--Added in the list '@', '_', '.'
	    		t_valid := 0;
	    		EXIT;
		END IF;

	  END LOOP;
	---------------------------------------------------------------------------------------

  	END IF;

  RETURN t_valid;

END;
/

