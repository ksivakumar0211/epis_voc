CREATE OR REPLACE PACKAGE BODY           "QUEST_SOO_SCHEMA_MGR" wrapped
0
abcd
abcd
abcd
abcd
abcd
abcd
abcd
abcd
abcd
abcd
abcd
abcd
abcd
abcd
abcd
3
b
8106000
1
4
0
3a
2 :e:
1PACKAGE:
1BODY:
1QUEST_SOO_SCHEMA_MGR:
1TYPE:
1CVTYPE:
1REF:
1CURSOR:
1FUNCTION:
1TABLE_EXISTS:
1P_TABLE_NAME:
1VARCHAR2:
1RETURN:
1BOOLEAN:
1L_COUNT:
1INTEGER:
10:
1L_TABLE_EXISTS:
1FALSE:
1COUNT:
1USER_TABLES:
1TABLE_NAME:
1=:
1>:
1TRUE:
1CREATE_SCHEMA_VERSION_TABLE:
1SQLTEXT:
12000:
1CREATE TABLE quest_soo_schema_versions:n               (schema_id varchar2(25+
16) primary key,:n                version  number not null):
1EXECUTE:
1IMMEDIATE:
1GET_VERSION:
1P_SCHEMA_ID:
1NUMBER:
1L_VERSION:
1VERSION_CSR:
1OPEN:
1SELECT version FROM quest_soo_schema_versions :
1||:
1 WHERE schema_id=::b_schema_id :
1USING:
1NOTFOUND:
1-:
11:
1CLOSE:
1SET_VERSION:
1P_VERSION:
1L_CURRENT_VERSION:
1IS NULL:
1INSERT INTO quest_soo_schema_versions :
1(schema_id,version) VALUES(::b_schema_id,::b_version) :
1ELSIF:
1!=:
1UPDATE quest_soo_schema_versions :
1SET version=::b_version WHERE schema_id=::b_schema_id :
1COMMIT:
1INIT:
1QUEST_SOO_SCHEMA_VERSIONS:
1NOT:
0

0
0
119
2
0 a0 1d a0 97 a0 9d :2 a0
c8 77 a0 8d 8f a0 b0 3d
b4 :2 a0 a3 2c 6a a0 1c 51
81 b0 a3 a0 1c a0 81 b0
a0 d2 9f ac :2 a0 b2 ee :2 a0
7e b4 2e ac e5 d0 b2 e9
a0 7e 51 b4 2e :2 a0 d b7
19 3c :2 a0 5a 65 b7 a4 b1
11 68 4f 9a a3 b4 55 6a
a0 51 a5 1c 6e 81 b0 :3 a0
11e 11d b7 a4 b1 11 68 4f
a0 8d 8f a0 b0 3d b4 :2 a0
a3 2c 6a a0 1c 81 b0 a3
a0 1c 81 b0 :2 a0 6e 7e 6e
a0 b4 2e a0 112 11c 11a 11d
:2 a0 e9 d3 :2 a0 f a0 7e 51
b4 2e d b7 19 3c :2 a0 e9
c1 :2 a0 5a 65 b7 a4 b1 11
68 4f 9a 8f a0 b0 3d 8f
a0 b0 3d b4 a3 55 6a a0
1c 81 b0 :3 a0 a5 b d a0
:2 7e 51 b4 2e b4 2e a0 7e
b4 2e 52 10 :2 a0 6e 7e 6e
a0 b4 2e a0 112 a0 112 11e
11a 11d a0 b7 :2 a0 7e b4 2e
:2 a0 6e 7e 6e a0 b4 2e a0
112 a0 112 11e 11a 11d b7 :2 19
3c a0 57 a0 b4 e9 b7 a4
b1 11 68 4f 9a b4 55 6a
a0 6e a5 b 7e b4 2e a0
57 b3 b7 19 3c b7 a4 b1
11 68 4f b1 b7 a4 11 b1
56 4f 17 b5
119
2
0 3 7 8 14 10 2a 1e
22 26 c 31 35 4e 4a 49
56 46 5b 5f 82 67 6b 6f
73 7b 7e 66 a1 8d 91 99
9d 63 89 a8 ac af b0 b4
b8 b9 c0 c4 c8 cb cc d1
d2 d8 dc dd e2 e6 e9 ec
ed f2 f6 fa fe 100 104 107
10b 10f 112 116 118 11c 11e 12a
12e 130 167 145 146 14a 14e 152
155 156 15e 163 144 16e 172 176
17a 17e 141 182 186 188 194 198
19a 19e 1b7 1b3 1b2 1bf 1af 1c4
1c8 1e8 1d0 1d4 1d8 1dc 1e4 1cf
203 1f3 1f7 1ff 1cc 1ef 20a 20e
213 216 21b 21f 220 225 229 22a
22d 22e 232 236 23a 23f 244 248
24c 251 255 258 25b 25c 261 265
267 26b 26e 272 276 27b 27d 281
285 288 28c 28e 292 294 2a0 2a4
2a6 2bf 2bb 2ba 2c7 2d4 2d0 2b7
2dc 2cf 2fd 2e5 2e9 2ed 2f1 2f9
2cc 2e1 304 308 30c 30d 30f 313
317 31a 31d 320 321 326 327 32c
330 333 334 1 339 33e 342 346
34b 34e 353 357 358 35d 361 362
366 367 36b 36c 370 374 376 37a
37e 381 382 387 38b 38f 394 397
39c 3a0 3a1 3a6 3aa 3ab 3af 3b0
3b4 3b5 3b9 3bb 3bf 3c3 3c6 3ca
3cf 3d3 3d4 3d9 3db 3df 3e1 3ed
3f1 3f3 404 405 409 40d 411 416
417 419 41c 41d 422 426 42b 42c
42e 432 435 437 43b 43d 449 44d
44f 451 453 457 463 465 468 46a
473
119
2
0 :2 1 9 e 4 9 13 17
13 :2 4 d 1b 28 :2 1b 1a 7
e 7 :2 4 :2 18 23 18 :2 7 :2 18
23 18 7 :6 e 9 :2 e 1b :3 19
9 :4 7 a 12 14 :2 12 a 1c
a :4 7 f e 7 :6 4 e 7
0 :2 4 11 1b 1a 11 d 11
:2 7 f 19 :2 7 :7 4 d 1a 26
:2 1a 19 7 e 7 :2 4 :3 15 :2 7
:3 15 :2 7 c 1f 1c 1f 40 :2 1f
7 40 :3 7 :2 d :2 7 a 16 :2 a
17 18 :2 17 a :4 7 d :3 7 f
e 7 :6 4 e 1b 27 :2 1b 31
3b :2 31 1a 7 :2 4 :3 1b :2 7 1c
29 :2 1c 7 a 1c 1e 1f :2 1e
:2 1c :4 24 :3 a 12 1f 1c 1f 16
:2 1f 1c 16 29 27 :3 a :2 7 d
22 :3 1f a 12 1f 1c 1f 16
:2 1f 1c 16 27 25 :3 a :9 7 :6 4
e 0 :2 4 e 1c :2 e :6 a :3 7
:a 4 :5 1
119
2
0 :4 1 :6 3 :7 5 :2 6 8 :2 5 :5 8
:6 9 :4 b c :3 d :5 e d :4 b :5 10
:3 12 11 :2 10 :4 15 :2 a :3 5 16 18
1a 0 :2 18 :4 1a 1b :2 1a :5 1f :2 1e
:3 18 20 :7 22 :2 23 25 :2 22 :4 25 :5 26
:3 28 :3 29 :2 28 2a 29 :3 28 2c 2d
:2 2c :3 2f :6 31 30 :2 2f :4 34 :4 36 :2 27
:3 22 37 :a 39 3b :2 39 :4 3b :6 3d :e 3f
:3 41 :2 42 43 :2 41 :4 43 :3 41 44 40
:5 44 :3 46 :2 47 48 :2 46 :4 4
8 :3 46 45
40 :2 3f :5 4b :2 3c :3 39 4c 4e 0
:2 4e :7 51 :3 53 52 :2 51 :2 50 :3 4e 55
:4 5 :5 1
475
4
:3 0 1 :4 0 2
:3 0 6 0 9
114 4 :3 0 3
:6 0 1 :2 0 6
:3 0 7 :7 0 5
9 6 :4 0 8
:3 0 9 :a 0 47
2 :4 0 5 :2 0
3 b :3 0 a
:7 0 f e :3 0
c :3 0 d :3 0
9 89 0 7
11 13 0 47
c 15 :2 0 f
:3 0 17 :7 0 10
:2 0 1b 18 19
45 e :6 0 13
:3 0 d :3 0 1d
:7 0 12 :3 0 21
1e 1f 45 11
:6 0 24 :3 0 13
:2 0 b e :3 0
14 :3 0 d 28
2e 0 2f :3 0
15 :3 0 a :3 0
16 :2 0 11 2c
2d :4 0 31 32
:5 0 25 29 0
14 0 30 :2 0
43 e :3 0 17
:2 0 10 :2 0 18
35 37 :3 0 11
:3 0 18 :3 0 39
3a 0 3c 1b
3d 38 3c 0
3e 1d 0 43
c :3 0 11 :3 0
40 :2 0 41 :2 0
43 26 46 :3 0
46 23 46 45
43 44 :6 0 47
1 0 c 15
46 114 :2 0 19
:a 0 5e 3 :4 0
31 5d 0 2b
0 4b :2 0 5e
49 4c :2 0 b
:3 0 1b :2 0 1f
4e 50 :6 0 1c
:4 0 54 51 52
5c 1a :6 0 1d
:3 0 1e :3 0 1a
:3 0 57 :3 0 58
:2 0 5a :3 0 5d
2f 5d 5c 5a
5b :6 0 5e 1
0 49 4c 5d
114 :2 0 8 :3 0
1f :a 0 9e 4
:4 0 36 :2 0 34
b :3 0 20 :7 0
64 63 :3 0 c
:3 0 21 :3 0 3a
1ef 0 38 66
68 0 9e 61
6a :2 0 21 :3 0
6c :7 0 6f 6d
0 9c 22 :6 0
24 :3 0 5 :3 0
71 :7 0 74 72
0 9c 23 :6 0
23 :3 0 25 :4 0
26 :2 0 27 :4 0
28 :3 0 3c 78
7b :3 0 20 :3 0
7d 76 7c 80
3f 7f :2 0 9a
23 :3 0 22 :4 0
85 :2 0 9a 82
83 :3 0 23 :3 0
29 :3 0 86 87
:3 0 22 :3 0 2a
:2 0 2b :2 0 41
8a 8c :3 0 89
8d 0 8f 43
90 88 8f 0
91 45 0 9a
2c :3 0 23 :4 0
95 :2 0 9a 93
0 c :3 0 22
:3 0 97 :2 0 98
:2 0 9a 50 9d
:3 0 9d 4d 9d
9c 9a 9b :6 0
9e 1 0 61
6a 9d 114 :2 0
2d :a 0 f7 5
:4 0 47 2cc 0
4b b :3 0 20
:7 0 a3 a2 :3 0
5a 2e1 0 57
21 :3 0 2e :7 0
a7 a6 :3 0 2f
:3 0 a9 :2 0 f7
a0 ab :2 0 21
:3 0 ad :7 0 b0
ae 0 f5 2f
:6 0 1f :3 0 20
:3 0 5c b2 b4
b1 b5 0 f3
2f :3 0 16 :2 0
2a :2 0 2b :2 0
5e b9 bb :3 0
62 b8 bd :3 0
2f :3 0 30 :2 0
65 c0 c1 :3 0
be c3 c2 :2 0
1d :3 0 1e :3 0
31 :4 0 26 :2 0
32 :4 0 28 :3 0
67 c8 cb :3 0
20 :3 0 cd 2e
:3 0 cf cc 0
d2 0 6a d1
:2 0 d5 33 :3 0
6d ec 2f :3 0
2e :3 0 34 :2 0
71 d8 d9 :3 0
1d :3 0 1e :3 0
35 :4 0 26 :2 0
36 :4 0 28 :3 0
74 de e1 :3 0
2e :3 0 e3 20
:3 0 e5 e2 0
e8 0 77 e7
:2 0 ea 7a eb
da ea 0 ed
c4 d5 0 ed
7c 0 f3 37
:3 0 f0 f1 :2 0
f2 37 :5 0 ef
:2 0 f3 85 f6
:3 0 f6 83 f6
f5 f3 f4 :6 0
f7 1 0 a0
ab f6 114 :2 0
38 :a 0 10e 6
:5 0 fa :2 0 10e
f9 fb :2 0 9
:3 0 39 :4 0 7f
fd ff 3a :2 0
8a 101 102 :3 0
19 :3 0 104 106
:2 0 107 0 8c
108 103 107 0
109 8e 0 10a
92 10d :3 0 10d
0 10d 10c 10a
10b :6 0 10e 1
0 f9 fb 10d
114 :3 0 113 0
113 :3 0 113 114
111 112 :6 0 115
:2 0 95 0 4
113 117 :2 0 2
115 118 :8 0
9c
4
:3 0 1 d 1
10 1 14 1
1c 1 23 1
27 1 2b 2
2a 2b 1 26
1 36 2 34
36 1 3b 1
3d 1 4f 0
42 2 1a 20
4 33 3e 42
48 1 4a 1
59 1 53 2
59 5f 1 62
1 65 1 69
1 70 2 77
79 1 7e 1
8b 1 8e 1
90 1 a5 0
91 1 a1 2
6e 73 6 81
84 91 94 99
9f 2 a4 a8
1 aa 1 b3
1 ba 1 bc
2 b7 bc 1
bf 2 c7 c9
2 ce d0 1
d3 1 d7 2
d6 d7 2 dd
df 2 e4 e6
1 e9 2 ec
eb 1 fe 0
f2 1 af 4
b6 ed f2 f8
1 100 1 105
1 108 1 109
2 109 10f 6
a 47 5e 9e
f7 10e
1
4
0
117
0
1
14
6
11
0 1 1 1 1 1 0 0
0 0 0 0 0 0 0 0
0 0 0 0
a0 1 5
61 1 4
d 2 0
aa 5 0
f9 1 6
4a 3 0
70 4 0
69 4 0
c 1 2
a1 5 0
62 4 0
1c 2 0
49 1 3
a5 5 0
6 1 0
4 0 1
14 2 0
0
/

