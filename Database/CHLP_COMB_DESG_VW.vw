CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_COMB_DESG_VW
(SL_NO, VALUE)
AS 
SELECT row_number() over(order by sl_no) sl_no,value FROM TABLE(chlp_combination_fn('SM,WM,TC',',')) ORDER BY 1
/



