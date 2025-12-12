CREATE OR REPLACE PACKAGE "CHLP_PIECE_RATE_CALC_PKG"
AS
 /******************************************************************************
 NAME: EPISVOC.chlp_piece_rate_calc_PKG
 PURPOSE:

 REVISIONS:
 Ver Date Author Description
 --------- ---------- --------------- ------------------------------------
 1.0 10/19/2012 1. Created this package.
 ******************************************************************************/

 PROCEDURE chlp_piece_rate_calc_proc (p_levy_code IN VARCHAR2,
 p_piece_rate_amt OUT NUMBER,
 p_tot_piece_rate_amt OUT NUMBER,
 --p_dust_allow_amt OUT NUMBER,
 --p_tot_dust_allow_amt OUT NUMBER,
 --p_crane_allow_amt OUT NUMBER,
 --p_tot_crane_allow_amt OUT NUMBER ,
 p_tot_time_rate_amt OUT NUMBER);

 FUNCTION calculate (p_cal_str VARCHAR2)
 RETURN NUMBER;

 FUNCTION incentive_for_gang (p_datum NUMBER, p_cal_gang_datum NUMBER)
 RETURN NUMBER;
END EPISVOC.chlp_piece_rate_calc_pkg; 
/

