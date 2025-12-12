CREATE OR REPLACE PROCEDURE           "VS_PILOTAGE_INCENTIVE_PROC" (p_from_date DATE,p_to_date DATE)
AS
CURSOR C_PILOT IS
SELECT DISTINCT Y.PILOT_CD
FROM VS_PILOTAGE_INCENTIVE_VW Y
WHERE Y.PILOT_BOARD_DT BETWEEN p_from_date AND p_to_date;

CURSOR C_PILOT_INCENTIVE (v_pilot_cd VARCHAR2) IS
SELECT Y.PILOT_CD,TRUNC(Y.PILOT_BOARD_DT) PILOT_BOARD_DT,X.DWT_MT,X.LOA_METER, Y.VESSEL_NO,Y.COLD_MOVE_FLAG
FROM VS_VSINFO_ENDR_VW X,
VS_PILOTAGE_INCENTIVE_VW Y
WHERE X.VESSEL_NO = Y.VESSEL_NO
AND Y.PILOT_BOARD_DT IS NOT NULL
AND Y.PILOT_CD = v_pilot_cd
AND TRUNC(Y.PILOT_BOARD_DT) BETWEEN p_from_date AND p_to_date
ORDER BY Y.PILOT_CD,Y.PILOT_BOARD_DT;

T 	  	 							 NUMBER:=0;
l_cold_move_allowance				 TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_dwt_above_allowance				 TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_dwt_below_allowance				 TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_dwt_val							 TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_length_allowance					 TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_loa_val							 TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_trip_val							 TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
BEGIN

	BEGIN
	 SELECT pval INTO l_cold_move_allowance FROM TC_GN_M_SYSTEMPARAMS
	 WHERE pkey = 'vs.pilotage.cold.move.allowance';
	 EXCEPTION
	 WHEN NO_DATA_FOUND THEN
	  RAISE_APPLICATION_ERROR(-20001,'Cold Move allowance is not available in the System Parameters...');
	END;

	BEGIN
	 SELECT pval INTO l_dwt_above_allowance FROM TC_GN_M_SYSTEMPARAMS
	 WHERE pkey = 'vs.pilotage.dwt.above.allowance';
	 EXCEPTION
	 WHEN NO_DATA_FOUND THEN
	  RAISE_APPLICATION_ERROR(-20001,'DWT above Tonnage allowance is not available in the System Parameters...');
	END;

	BEGIN
	 SELECT pval INTO l_dwt_below_allowance FROM TC_GN_M_SYSTEMPARAMS
	 WHERE pkey = 'vs.pilotage.dwt.below.allowance';
	 EXCEPTION
	 WHEN NO_DATA_FOUND THEN
	  RAISE_APPLICATION_ERROR(-20001,'DWT below Tonnage allowance is not available in the System Parameters...');
	END;

	BEGIN
	 SELECT pval INTO l_dwt_val FROM TC_GN_M_SYSTEMPARAMS
	 WHERE pkey = 'vs.pilotage.dwt.val';
	 EXCEPTION
	 WHEN NO_DATA_FOUND THEN
	  RAISE_APPLICATION_ERROR(-20001,'DWT value is not available in the System Parameters...');
	END;

	BEGIN
	 SELECT pval INTO l_length_allowance FROM TC_GN_M_SYSTEMPARAMS
	 WHERE pkey = 'vs.pilotage.length.allowance';
	 EXCEPTION
	 WHEN NO_DATA_FOUND THEN
	  RAISE_APPLICATION_ERROR(-20001,'Length Allowance is not available in the System Parameters...');
	END;

	BEGIN
	 SELECT pval INTO l_loa_val FROM TC_GN_M_SYSTEMPARAMS
	 WHERE pkey = 'vs.pilotage.loa.val';
	 EXCEPTION
	 WHEN NO_DATA_FOUND THEN
	  RAISE_APPLICATION_ERROR(-20001,'LOA value is not available in the System Parameters...');
	END;

	BEGIN
	 SELECT pval INTO l_trip_val FROM TC_GN_M_SYSTEMPARAMS
	 WHERE pkey = 'vs.pilotage.trip.val';
	 EXCEPTION
	 WHEN NO_DATA_FOUND THEN
	  RAISE_APPLICATION_ERROR(-20001,'Trip value is not available in the System Parameters...');
	END;

FOR I IN C_PILOT
LOOP
   T := 1;
	FOR J IN C_PILOT_INCENTIVE (I.PILOT_CD)
	LOOP
	   IF J.LOA_METER >= l_loa_val THEN
	      INSERT INTO VS_T_PILOTAGE_ALLOWANCE_TRIP VALUES (J.PILOT_CD,T,J.PILOT_BOARD_DT,'Length Allowance',l_length_allowance);
		  IF T > l_trip_val THEN
		     INSERT INTO VS_T_PILOTAGE_ALLOWANCE_TRIP VALUES (J.PILOT_CD,T,J.PILOT_BOARD_DT,'Act Tonnage Allowance',l_length_allowance);
		  ELSE
		     NULL;
		  END IF;
		  IF J.COLD_MOVE_FLAG = 'Y' THEN
		     INSERT INTO VS_T_PILOTAGE_ALLOWANCE_TRIP VALUES (J.PILOT_CD,T,J.PILOT_BOARD_DT,'Cold Move Allowance',l_cold_move_allowance);
		  ELSE
		     NULL;
		  END IF;
	   ELSE
	   	  IF J.DWT_MT >= l_dwt_val THEN
	      	 INSERT INTO VS_T_PILOTAGE_ALLOWANCE_TRIP VALUES (J.PILOT_CD,T,J.PILOT_BOARD_DT,'Tonnage Allowance',l_dwt_above_allowance);
			  IF T > l_trip_val THEN
			     INSERT INTO VS_T_PILOTAGE_ALLOWANCE_TRIP VALUES (J.PILOT_CD,T,J.PILOT_BOARD_DT,'Act Tonnage Allowance',l_dwt_above_allowance);
			  ELSE
			     NULL;
			  END IF;
			  IF J.COLD_MOVE_FLAG = 'Y' THEN
			     INSERT INTO VS_T_PILOTAGE_ALLOWANCE_TRIP VALUES (J.PILOT_CD,T,J.PILOT_BOARD_DT,'Cold Move Allowance',l_cold_move_allowance);
			  ELSE
			     NULL;
			  END IF;
		  ELSE
		  	 INSERT INTO VS_T_PILOTAGE_ALLOWANCE_TRIP VALUES (J.PILOT_CD,T,J.PILOT_BOARD_DT,'Tonnage Allowance',l_dwt_below_allowance);
			  IF T > l_trip_val THEN
			     INSERT INTO VS_T_PILOTAGE_ALLOWANCE_TRIP VALUES (J.PILOT_CD,T,J.PILOT_BOARD_DT,'Act Tonnage Allowance',l_dwt_below_allowance);
			  ELSE
			     NULL;
			  END IF;
			  IF J.COLD_MOVE_FLAG = 'Y' THEN
			     INSERT INTO VS_T_PILOTAGE_ALLOWANCE_TRIP VALUES (J.PILOT_CD,T,J.PILOT_BOARD_DT,'Cold Move Allowance',l_cold_move_allowance);
			  ELSE
			     NULL;
			  END IF;
		  END IF;
	    END IF;
		T := T + 1;
	END LOOP;

END LOOP;
INSERT INTO VS_T_PILOTAGE_ALLOWANCE (PILOT_CD, ALLOWANCE_DATE, ALLOWANCE_TYPE, ALLOWANCE_VALUE)
SELECT PILOT_CD, ALLOWANCE_DATE, ALLOWANCE_TYPE, SUM(ALLOWANCE_VALUE)
FROM VS_T_PILOTAGE_ALLOWANCE_TRIP
GROUP BY PILOT_CD, ALLOWANCE_DATE, ALLOWANCE_TYPE
ORDER BY PILOT_CD, ALLOWANCE_DATE;

DELETE FROM VS_T_PILOTAGE_ALLOWANCE_TRIP;
COMMIT;
END;
/

