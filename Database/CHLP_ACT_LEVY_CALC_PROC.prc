CREATE OR REPLACE PROCEDURE "CHLP_ACT_LEVY_CALC_PROC" (
 p_levy_code IN VARCHAR2,
 p_qty IN NUMBER,
 p_sp_op IN CHAR,
 p_activity_zone IN VARCHAR2,
 p_value IN VARCHAR2,
 p_type_of_ind IN CHAR DEFAULT NULL,
 p_neture_of_cargo IN VARCHAR2 DEFAULT NULL,
 p_tot_end_amt OUT NUMBER,
 p_rate_amt_levy OUT NUMBER,
 p_tot_rate_amt_levy OUT NUMBER,
 p_rate_gl_levy OUT VARCHAR2,
 p_pension_amt OUT NUMBER,
 p_tot_pension_amt OUT NUMBER,
 p_pension_gl OUT VARCHAR2,
 p_time_rate_amt OUT NUMBER,
 p_tot_time_rate_amt OUT NUMBER,
 p_time_rate_gl OUT VARCHAR2,
 p_piece_rate_amt OUT NUMBER,
 p_tot_piece_rate_amt OUT NUMBER,
 p_piece_rate_gl OUT VARCHAR2
 --p_dust_allow_amt OUT NUMBER,
 -- p_tot_dust_allow_amt OUT NUMBER,
 --p_dust_allow_gl OUT VARCHAR2,
 -- p_crane_allow_amt OUT NUMBER,
 -- p_tot_crane_allow_amt OUT NUMBER,
 -- p_crane_allow_gl OUT VARCHAR2
)
IS
 l_rate_amt NUMBER;
 l_pension_amt NUMBER;
 l_time_rate NUMBER;
 l_cal_result NUMBER;
 
 
 l_cal_result1 NUMBER;
 
 l_only_service_tax NUMBER;
 l_edu_cess_st NUMBER;
 l_higher_edu_cess_st NUMBER; 
 
 l_only_st_amt_levy NUMBER;
 l_edu_cess_levy NUMBER;
 l_hedu_cess_levy NUMBER; 
 
 l_only_st_amt_pension NUMBER;
 l_edu_cess_pension NUMBER;
 l_hedu_cess_pension NUMBER; 
 
 l_only_st_piece_rate_amt NUMBER;
 l_edu_cess_piece_rate_amt NUMBER;
 l_hedu_cess_piece_rate_amt NUMBER;
 
 l_only_st_time_rate_amt NUMBER;
 l_edu_cess_time_rate_amt NUMBER;
 l_hedu_cess_time_rate_amt NUMBER; 
 
 
BEGIN

 BEGIN
 SELECT pval INTO l_only_service_tax
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'eq.ass.onlyservicetax';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_only_service_tax := 0;
 END;
 BEGIN
 SELECT pval INTO l_edu_cess_st
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'eq.ass.edu_cess_on_st';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_edu_cess_st := 0;
 END;
 BEGIN
 SELECT pval INTO l_higher_edu_cess_st
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'eq.ass.higher_edu_cess_on_st';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_higher_edu_cess_st := 0;
 END;
 
 IF p_sp_op = 'N' THEN
 IF p_type_of_ind = 'N' THEN
 SELECT rate_amt_stv, pension_amt_stv, time_rate_stv
 INTO l_rate_amt, l_pension_amt, l_time_rate
 FROM chlp_m_adv_levy_chg
 WHERE cargo_cd = p_value
 AND op_flag = p_sp_op
 AND NVL (neture_of_cargo, 'N') = NVL (p_neture_of_cargo, 'N');
 ELSE
 SELECT rate_amt_shr, pension_amt_shr, time_rate_shr
 INTO l_rate_amt, l_pension_amt, l_time_rate
 FROM chlp_m_adv_levy_chg
 WHERE cargo_cd = p_value
 AND op_flag = p_sp_op
 AND NVL (neture_of_cargo, 'N') = NVL (p_neture_of_cargo, 'N');
 END IF;

 IF p_type_of_ind = 'N' THEN
 SELECT func_get_gl_code ('STEVEDORE,LEVY')
 INTO p_rate_gl_levy
 FROM DUAL;

 SELECT func_get_gl_code ('STEVEDORE,PENSION FUND LEVY')
 INTO p_pension_gl
 FROM DUAL;

 SELECT func_get_gl_code ('STEVEDORE,TIME RATE WAGES')
 INTO p_time_rate_gl
 FROM DUAL;

 SELECT func_get_gl_code ('STEVEDORE,PIECE RATE WAGES')
 INTO p_piece_rate_gl
 FROM DUAL;

 /*SELECT func_get_gl_code ('STEVEDORE,DUST ALLOWANCE')
 INTO p_dust_allow_gl
 FROM DUAL;

 SELECT func_get_gl_code ('STEVEDORE,CRANE ALLOWANCE')
 INTO p_crane_allow_gl
 FROM DUAL;*/
 ELSE
 SELECT func_get_gl_code ('SHORE,LEVY')
 INTO p_rate_gl_levy
 FROM DUAL;

 SELECT func_get_gl_code ('SHORE,PENSION FUND LEVY')
 INTO p_pension_gl
 FROM DUAL;

 SELECT func_get_gl_code ('SHORE,TIME RATE WAGES')
 INTO p_time_rate_gl
 FROM DUAL;

 SELECT func_get_gl_code ('SHORE,PIECE RATE WAGES')
 INTO p_piece_rate_gl
 FROM DUAL;

 /*SELECT func_get_gl_code ('SHORE,DUST ALLOWANCE')
 INTO p_dust_allow_gl
 FROM DUAL;

 SELECT func_get_gl_code ('SHORE,CRANE ALLOWANCE')
 INTO p_crane_allow_gl
 FROM DUAL;*/
 END IF;

 p_rate_amt_levy := l_rate_amt;
 p_tot_rate_amt_levy := ROUND (p_qty * l_rate_amt, 0);
 p_pension_amt := l_pension_amt;
 p_tot_pension_amt := ROUND (p_qty * l_pension_amt, 0);
 
 
 chlp_piece_rate_calc_pkg.chlp_piece_rate_calc_proc (p_levy_code,
 p_piece_rate_amt,
 p_tot_piece_rate_amt,
 -- p_dust_allow_amt,
 -- p_tot_dust_allow_amt,
 --p_crane_allow_amt,
 -- p_tot_crane_allow_amt,
 p_tot_time_rate_amt
 );
 p_time_rate_amt := p_tot_time_rate_amt;
 -- p_tot_time_rate_amt := ROUND (p_qty * l_time_rate, 0);
 
 
 l_only_st_amt_levy := ROUND(p_tot_rate_amt_levy * (l_only_service_tax/100)); 
 l_edu_cess_levy := ROUND(l_only_st_amt_levy * (l_edu_cess_st/100)); 
 l_hedu_cess_levy := ROUND(l_only_st_amt_levy * (l_higher_edu_cess_st/100)); 
 
 l_only_st_amt_pension := ROUND(p_tot_pension_amt * (l_only_service_tax/100)); 
 l_edu_cess_pension := ROUND(l_only_st_amt_pension * (l_edu_cess_st/100)); 
 l_hedu_cess_pension := ROUND(l_only_st_amt_pension * (l_higher_edu_cess_st/100)); 
 
 l_only_st_time_rate_amt := ROUND(p_tot_time_rate_amt * (l_only_service_tax/100)); 
 l_edu_cess_time_rate_amt := ROUND(l_only_st_time_rate_amt * (l_edu_cess_st/100)); 
 l_hedu_cess_time_rate_amt := ROUND(l_only_st_time_rate_amt * (l_higher_edu_cess_st/100)); 
 
 l_only_st_piece_rate_amt := ROUND(p_tot_piece_rate_amt * (l_only_service_tax/100)); 
 l_edu_cess_piece_rate_amt := ROUND(l_only_st_piece_rate_amt * (l_edu_cess_st/100)); 
 l_hedu_cess_piece_rate_amt := ROUND(l_only_st_piece_rate_amt * (l_higher_edu_cess_st/100)); 
 
 l_cal_result1 := p_tot_rate_amt_levy + l_only_st_amt_levy + l_edu_cess_levy + l_hedu_cess_levy +
 p_tot_pension_amt + l_only_st_amt_pension + l_edu_cess_pension + l_hedu_cess_pension +
 p_tot_time_rate_amt + l_only_st_time_rate_amt + l_edu_cess_time_rate_amt + l_hedu_cess_time_rate_amt +
 p_tot_piece_rate_amt + l_only_st_piece_rate_amt + l_edu_cess_piece_rate_amt + l_hedu_cess_piece_rate_amt;
 
 
 /*l_cal_result :=
 ( ROUND (p_qty * l_rate_amt, 0)
 + ROUND (p_qty * l_pension_amt, 0)
 + ROUND (p_tot_time_rate_amt, 0)
 + ROUND (p_tot_piece_rate_amt, 0)
 );
 l_cal_result :=
 l_cal_result + ROUND ((l_cal_result * (12.36 / 100)), 0);*/
 
 
 /* l_cal_result := l_cal_result - ROUND ((l_cal_result * (2 / 100)), 0); TDS Deduction is not applicable to VOCPT */ 
 ELSE
 SELECT rate_amt_shr, pension_amt_shr
 INTO l_rate_amt, l_pension_amt
 FROM chlp_m_adv_levy_chg
 WHERE activity_zone_flag = p_activity_zone AND op_flag = p_sp_op;
 --and nvl(neture_of_cargo,'N')=nvl(p_neture_of_cargo,'N');

 SELECT time_rate_shr
 INTO l_time_rate
 FROM chlp_m_adv_levy_chg
 WHERE cargo_cd = p_value
 AND NVL (neture_of_cargo, 'N') =
 NVL (p_neture_of_cargo, neture_of_cargo)
 AND cargo_cd IS NOT NULL;

 SELECT func_get_gl_code ('CNF,LEVY')
 INTO p_rate_gl_levy
 FROM DUAL;

 SELECT func_get_gl_code ('CNF,PENSION FUND LEVY')
 INTO p_pension_gl
 FROM DUAL;

 SELECT func_get_gl_code ('CNF,TIME RATE WAGES')
 INTO p_time_rate_gl
 FROM DUAL;

 SELECT func_get_gl_code ('CNF,PIECE RATE WAGES')
 INTO p_piece_rate_gl
 FROM DUAL;

 /*SELECT func_get_gl_code ('CNF,DUST ALLOWANCE')
 INTO p_dust_allow_gl
 FROM DUAL;

 SELECT func_get_gl_code ('CNF,CRANE ALLOWANCE')
 INTO p_crane_allow_gl
 FROM DUAL;*/

 p_rate_amt_levy := l_rate_amt;
 p_tot_rate_amt_levy := ROUND (p_qty * l_rate_amt, 0);
 p_pension_amt := l_pension_amt;
 p_tot_pension_amt := ROUND (p_qty * l_pension_amt, 0);
 --p_time_rate_amt := l_time_rate;
 
 chlp_piece_rate_calc_pkg.chlp_piece_rate_calc_proc (p_levy_code,
 p_piece_rate_amt,
 p_tot_piece_rate_amt,
 --p_dust_allow_amt,
 -- p_tot_dust_allow_amt,
 -- p_crane_allow_amt,
 -- p_tot_crane_allow_amt,
 p_tot_time_rate_amt
 );
 p_time_rate_amt := p_tot_time_rate_amt; 
 --p_tot_time_rate_amt := ROUND (p_qty * l_time_rate, 0);
 /*l_cal_result :=
 ( ROUND (p_qty * l_rate_amt, 0)
 + ROUND (p_qty * l_pension_amt, 0)
 + ROUND (p_tot_time_rate_amt, 0)
 + ROUND (p_tot_piece_rate_amt, 0)
 );
 l_cal_result :=
 l_cal_result + ROUND ((l_cal_result * (12.36 / 100)), 0);*/
 
 l_only_st_amt_levy := ROUND(p_tot_rate_amt_levy * (l_only_service_tax/100)); 
 l_edu_cess_levy := ROUND(l_only_st_amt_levy * (l_edu_cess_st/100)); 
 l_hedu_cess_levy := ROUND(l_only_st_amt_levy * (l_higher_edu_cess_st/100)); 
 
 l_only_st_amt_pension := ROUND(p_tot_pension_amt * (l_only_service_tax/100)); 
 l_edu_cess_pension := ROUND(l_only_st_amt_pension * (l_edu_cess_st/100)); 
 l_hedu_cess_pension := ROUND(l_only_st_amt_pension * (l_higher_edu_cess_st/100)); 
 
 l_only_st_time_rate_amt := ROUND(p_tot_time_rate_amt * (l_only_service_tax/100)); 
 l_edu_cess_time_rate_amt := ROUND(l_only_st_time_rate_amt * (l_edu_cess_st/100)); 
 l_hedu_cess_time_rate_amt := ROUND(l_only_st_time_rate_amt * (l_higher_edu_cess_st/100)); 
 
 l_only_st_piece_rate_amt := ROUND(p_tot_piece_rate_amt * (l_only_service_tax/100)); 
 l_edu_cess_piece_rate_amt := ROUND(l_only_st_piece_rate_amt * (l_edu_cess_st/100)); 
 l_hedu_cess_piece_rate_amt := ROUND(l_only_st_piece_rate_amt * (l_higher_edu_cess_st/100)); 
 
 l_cal_result1 := p_tot_rate_amt_levy + l_only_st_amt_levy + l_edu_cess_levy + l_hedu_cess_levy +
 p_tot_pension_amt + l_only_st_amt_pension + l_edu_cess_pension + l_hedu_cess_pension +
 p_tot_time_rate_amt + l_only_st_time_rate_amt + l_edu_cess_time_rate_amt + l_hedu_cess_time_rate_amt +
 p_tot_piece_rate_amt + l_only_st_piece_rate_amt + l_edu_cess_piece_rate_amt + l_hedu_cess_piece_rate_amt;
 
 /* l_cal_result := l_cal_result - ROUND ((l_cal_result * (2 / 100)), 0); TDS Deduction is not applicable to VOCPT*/ 
 END IF;


 p_tot_end_amt := l_cal_result1;
END EPISVOC.chlp_act_levy_calc_proc; 
/

