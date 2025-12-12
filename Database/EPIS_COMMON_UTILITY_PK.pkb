CREATE OR REPLACE PACKAGE BODY "EPIS_COMMON_UTILITY_PK" IS

		FUNCTION GENERATE_NO_FUNC
	(
		a_Type	VARCHAR2,
		a_Date	DATE
	) RETURN NUMBER IS

		l_Current_No	NUMBER;
		l_Year		NUMBER;
		l_Month		NUMBER;
		l_Return	NUMBER;
		l_Count		NUMBER := 0;

	BEGIN
		<<GenerateNo>>
		BEGIN

			SELECT	current_no,
				year,
				month
			 INTO	l_Current_No,
				l_Year,
				l_Month
			 FROM	GN_M_VOUCHER_CONTROL
			 WHERE	voucher_type = a_Type
			 AND	TRUNC(a_Date) BETWEEN from_date AND to_date
			 AND	DEL_FLAG = 'N'
			 FOR	UPDATE NOWAIT;

		EXCEPTION

			WHEN NO_DATA_FOUND THEN

				--l_Return := RECORD_OPERATION.DISPLAY_MESSAGE('Error',
				--		'Voucher Control Information not present for Voucher Type:'||a_Type||CHR(10)||
				--		'Press [Ok] to retry');

				l_Count := 0;
				GOTO GenerateNo;

			WHEN OTHERS THEN

				l_Count := l_Count + 1;

				IF l_Count > 3 THEN

					--l_Return := RECORD_OPERATION.DISPLAY_MESSAGE('Warning',
					--	'Could not generate no.['||a_Type||']'||CHR(10)||
					--	'Press [Ok] to retry');

					l_Count := 0;
					GOTO GenerateNo;

				END IF;

				/*dummy block to wait for 1 second */
				DECLARE
					l_Date	DATE := SYSDATE;
				BEGIN

					LOOP

						IF TO_CHAR(l_Date,'SS') <> TO_CHAR(SYSDATE,'SS') THEN
							GOTO GenerateNo;
						END IF;

					END LOOP;

				END;

		END;

		UPDATE	GN_M_VOUCHER_CONTROL
		 SET	current_no = current_no + 1
		 WHERE	voucher_type = a_Type
		 AND	TRUNC(a_Date) BETWEEN from_date AND to_date;

		COMMIT;

		RETURN(TO_NUMBER(l_Year||LTRIM(RTRIM(TO_CHAR(l_Month,'00')))||LTRIM(RTRIM(TO_CHAR(l_Current_No+1,'0000000')))));

	END GENERATE_NO_FUNC;



	PROCEDURE POPULATE_VOUCHER_CONTROL_PR
	(
	a_financial_year NUMBER,
	a_voucher_type VARCHAR2,
	a_voucher_desc varchar2
	) IS

	l_Starting_Day	NUMBER := 1;
	l_First_Day	NUMBER;
	l_Last_Day	NUMBER;
	l_First_Month	NUMBER;
	l_Last_Month	NUMBER;
	l_First_Year	NUMBER;
	l_Last_Year	NUMBER;
	l_count NUMBER:=1;
	BEGIN



				FOR i IN 4 .. 12
		LOOP

			IF l_Starting_Day = 1 THEN

				l_First_Day := l_Starting_Day;
				l_Last_Day := TO_CHAR(LAST_DAY(TO_DATE('01-'||i||'-'||a_financial_year,'DD-MM-RRRR')),'DD');

				l_First_Month := i;
				l_Last_Month := i;

				l_First_Year := a_financial_year;
				l_Last_Year := a_financial_year;

			ELSE

				l_First_Day := l_Starting_Day + 1;
				l_Last_Day := l_Starting_Day;


				IF i = 4 THEN

					l_First_Day := 1;
					l_Last_Day := l_Starting_Day;

					l_First_Month := 4;
					l_Last_Month := 4;

					l_First_Year := a_financial_year;
					l_Last_Year := l_First_Year;

				ELSE

					l_First_Month := i-1;
					l_Last_Month := i;

					l_First_Year := a_financial_year;
					l_Last_Year := l_First_Year;

				END IF;

			END IF;
 /* DBMS_OUTPUT.PUT_LINE(
			 a_financial_year||'**'||
				a_voucher_type||'**'||
				l_count||'**'||
				a_voucher_desc||'**'||
				TO_DATE(l_First_Day||'-'||l_First_Month||'-'||l_First_Year,'DD-MM-RRRR')||'**'||
				 TO_DATE(l_Last_Day||'-'||l_Last_Month||'-'||l_Last_Year,'DD-MM-RRRR')||'**'||
				 l_First_Year||'**'||
				 i||'**'||
				 0||'**'||
				 'N');*/
				INSERT INTO GN_M_VOUCHER_CONTROL (
				FINANCIAL_YEAR,
				VOUCHER_TYPE,
				SERIAL_NO,
				DESCRIPTION,
				FROM_DATE,
				TO_DATE,
				YEAR,
				MONTH,
				CURRENT_NO,
				DEL_FLAG,
				CREATED_BY,
				CREATED_ON)
				VALUES
				(
				a_financial_year,
				a_voucher_type,
				l_count,
				a_voucher_desc,
				TO_DATE(l_First_Day||'-'||l_First_Month||'-'||l_First_Year,'DD-MM-RRRR'),
				 TO_DATE(l_Last_Day||'-'||l_Last_Month||'-'||l_Last_Year,'DD-MM-RRRR'),
				 l_First_Year,
				 i,
				 0,
				 'N',
				 'U1',
				 SYSDATE
				) ;

				l_count:=l_count+1;

		END LOOP;



			FOR i IN 1 .. 3
		LOOP

		--DBMS_OUTPUT.PUT_LINE('2ND LOOP');

			IF l_Starting_Day = 1 THEN

				l_First_Day := l_Starting_Day;
				l_Last_Day := TO_CHAR(LAST_DAY(TO_DATE('01-'||i||'-'||(a_financial_year+1),'DD-MM-RRRR')),'DD');

				l_First_Month := i;
				l_Last_Month := i;

				l_First_Year := a_financial_year+1;
				l_Last_Year := a_financial_year+1;

			ELSE

				l_First_Day := l_Starting_Day + 1;
				IF i = 3 THEN
					l_Last_Day := 31;
				ELSE
					l_Last_Day := l_Starting_Day;
				END IF;


				IF i = 1 THEN

					l_First_Month := 12;
					l_Last_Month := 1;

					l_First_Year := a_financial_year;
					l_Last_Year := l_First_Year + 1;

				ELSE

					l_First_Month := i-1;
					l_Last_Month := i;

					l_First_Year := a_financial_year+1;
					l_Last_Year := l_First_Year;

				END IF;

			END IF;
			/*DBMS_OUTPUT.PUT_LINE(
			 a_financial_year||'**'||
				a_voucher_type||'**'||
				l_count||'**'||
				a_voucher_desc||'**'||
				TO_DATE(l_First_Day||'-'||l_First_Month||'-'||l_First_Year,'DD-MM-RRRR')||'**'||
				 TO_DATE(l_Last_Day||'-'||l_Last_Month||'-'||l_Last_Year,'DD-MM-RRRR')||'**'||
				 l_Last_Year||'**'||
				 i||'**'||
				 0||'**'||
				 'N');*/

			INSERT INTO GN_M_VOUCHER_CONTROL (
				FINANCIAL_YEAR,
				VOUCHER_TYPE,
				SERIAL_NO,
				DESCRIPTION,
				FROM_DATE,
				TO_DATE,
				YEAR,
				MONTH,
				CURRENT_NO,
				DEL_FLAG,
				CREATED_BY,
				CREATED_ON)
				VALUES
				(
				a_financial_year,
				a_voucher_type,
				l_count,
				a_voucher_desc,
				TO_DATE(l_First_Day||'-'||l_First_Month||'-'||l_First_Year,'DD-MM-RRRR'),
				TO_DATE(l_Last_Day||'-'||l_Last_Month||'-'||l_Last_Year,'DD-MM-RRRR'),
				l_Last_Year,
				i,
				0,
				'N',
				'U1',
				SYSDATE
				) ;
				l_count:=l_count+1;
			END LOOP;
 COMMIT;
	END POPULATE_VOUCHER_CONTROL_PR;

	FUNCTION FormatVoucherNo_FUNC
	(
		a_Voucher_Type		VARCHAR2,
		a_Voucher_No		NUMBER,
		a_Voucher_Serial_No	NUMBER DEFAULT NULL,
		a_Voucher_Seq_No	NUMBER DEFAULT NULL
	) RETURN VARCHAR2 IS
		l_Return	VARCHAR2(100);
	BEGIN

		l_Return := a_Voucher_Type;
		l_Return := l_Return ||'/'||SUBSTR(a_Voucher_No,1,4);
		l_Return := l_Return ||'/'||SUBSTR(a_Voucher_No,5,2);
		l_Return := l_Return ||'/'||SUBSTR(a_Voucher_No,7);

		IF a_Voucher_Serial_No IS NOT NULL THEN
			l_Return := l_Return ||'/'||a_Voucher_Serial_No;
		END IF;

		IF a_Voucher_Seq_No IS NOT NULL THEN
			l_Return := l_Return ||'/'||a_Voucher_Seq_No;
		END IF;

		RETURN(l_Return);

	END FormatVoucherNo_FUNC;
END EPISVOC.EPIS_COMMON_UTILITY_PK;
/

