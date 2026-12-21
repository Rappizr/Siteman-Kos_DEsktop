--
-- PostgreSQL database dump
--

\restrict NNd0zall2O6DBaFF4s6gfoBmnMnOThS0yyjwzCocurHYoISlKd1KgOHmv3pekGe

-- Dumped from database version 17.10
-- Dumped by pg_dump version 17.12

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Name: public; Type: SCHEMA; Schema: -; Owner: pg_database_owner
--

CREATE SCHEMA public;


ALTER SCHEMA public OWNER TO pg_database_owner;

--
-- Name: SCHEMA public; Type: COMMENT; Schema: -; Owner: pg_database_owner
--

COMMENT ON SCHEMA public IS 'standard public schema';


SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: kamar; Type: TABLE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE TABLE public.kamar (
    id integer NOT NULL,
    nomor_kamar character varying(20) NOT NULL,
    status character varying(20) DEFAULT 'KOSONG'::character varying NOT NULL,
    harga_bulanan double precision NOT NULL
);


ALTER TABLE public.kamar OWNER TO sitemankos_user_desktop;

--
-- Name: kamar_id_seq; Type: SEQUENCE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE SEQUENCE public.kamar_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.kamar_id_seq OWNER TO sitemankos_user_desktop;

--
-- Name: kamar_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: sitemankos_user_desktop
--

ALTER SEQUENCE public.kamar_id_seq OWNED BY public.kamar.id;


--
-- Name: pembayaran_kos; Type: TABLE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE TABLE public.pembayaran_kos (
    id integer NOT NULL,
    nama_penghuni character varying(100) NOT NULL,
    kamar character varying(20) NOT NULL,
    jenis character varying(100) NOT NULL,
    nominal bigint NOT NULL,
    tanggal date NOT NULL,
    status character varying(20) DEFAULT 'PENDING'::character varying NOT NULL,
    alasan_penolakan text
);


ALTER TABLE public.pembayaran_kos OWNER TO sitemankos_user_desktop;

--
-- Name: pembayaran_kos_id_seq; Type: SEQUENCE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE SEQUENCE public.pembayaran_kos_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.pembayaran_kos_id_seq OWNER TO sitemankos_user_desktop;

--
-- Name: pembayaran_kos_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: sitemankos_user_desktop
--

ALTER SEQUENCE public.pembayaran_kos_id_seq OWNED BY public.pembayaran_kos.id;


--
-- Name: pemilik; Type: TABLE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE TABLE public.pemilik (
    id integer NOT NULL,
    nama character varying(100) NOT NULL,
    no_wa character varying(20) NOT NULL,
    email character varying(100) NOT NULL,
    pin character varying(64) NOT NULL,
    nama_bank character varying(50),
    no_rekening character varying(50)
);


ALTER TABLE public.pemilik OWNER TO sitemankos_user_desktop;

--
-- Name: pemilik_id_seq; Type: SEQUENCE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE SEQUENCE public.pemilik_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.pemilik_id_seq OWNER TO sitemankos_user_desktop;

--
-- Name: pemilik_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: sitemankos_user_desktop
--

ALTER SEQUENCE public.pemilik_id_seq OWNED BY public.pemilik.id;


--
-- Name: penghuni; Type: TABLE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE TABLE public.penghuni (
    id integer NOT NULL,
    nama character varying(100) NOT NULL,
    no_wa character varying(20) NOT NULL,
    email character varying(100) NOT NULL,
    pin character varying(64) NOT NULL,
    no_kamar character varying(20)
);


ALTER TABLE public.penghuni OWNER TO sitemankos_user_desktop;

--
-- Name: penghuni_id_seq; Type: SEQUENCE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE SEQUENCE public.penghuni_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.penghuni_id_seq OWNER TO sitemankos_user_desktop;

--
-- Name: penghuni_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: sitemankos_user_desktop
--

ALTER SEQUENCE public.penghuni_id_seq OWNED BY public.penghuni.id;


--
-- Name: peraturan_kos; Type: TABLE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE TABLE public.peraturan_kos (
    id integer NOT NULL,
    nama_peraturan character varying(150) NOT NULL,
    deskripsi text NOT NULL
);


ALTER TABLE public.peraturan_kos OWNER TO sitemankos_user_desktop;

--
-- Name: peraturan_kos_id_seq; Type: SEQUENCE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE SEQUENCE public.peraturan_kos_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.peraturan_kos_id_seq OWNER TO sitemankos_user_desktop;

--
-- Name: peraturan_kos_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: sitemankos_user_desktop
--

ALTER SEQUENCE public.peraturan_kos_id_seq OWNED BY public.peraturan_kos.id;


--
-- Name: riwayat_pembayaran; Type: TABLE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE TABLE public.riwayat_pembayaran (
    id integer NOT NULL,
    id_transaksi character varying(20) NOT NULL,
    penghuni_id integer NOT NULL,
    tanggal date NOT NULL,
    jenis character varying(50) NOT NULL,
    nominal bigint NOT NULL,
    status character varying(20) NOT NULL
);


ALTER TABLE public.riwayat_pembayaran OWNER TO sitemankos_user_desktop;

--
-- Name: riwayat_pembayaran_id_seq; Type: SEQUENCE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE SEQUENCE public.riwayat_pembayaran_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.riwayat_pembayaran_id_seq OWNER TO sitemankos_user_desktop;

--
-- Name: riwayat_pembayaran_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: sitemankos_user_desktop
--

ALTER SEQUENCE public.riwayat_pembayaran_id_seq OWNED BY public.riwayat_pembayaran.id;


--
-- Name: riwayat_sewa; Type: TABLE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE TABLE public.riwayat_sewa (
    id integer NOT NULL,
    nama_penghuni character varying(100) NOT NULL,
    nomor_kamar character varying(20) NOT NULL,
    nominal bigint NOT NULL,
    tanggal date NOT NULL
);


ALTER TABLE public.riwayat_sewa OWNER TO sitemankos_user_desktop;

--
-- Name: riwayat_sewa_id_seq; Type: SEQUENCE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE SEQUENCE public.riwayat_sewa_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.riwayat_sewa_id_seq OWNER TO sitemankos_user_desktop;

--
-- Name: riwayat_sewa_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: sitemankos_user_desktop
--

ALTER SEQUENCE public.riwayat_sewa_id_seq OWNED BY public.riwayat_sewa.id;


--
-- Name: verif_bayar; Type: TABLE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE TABLE public.verif_bayar (
    id integer NOT NULL,
    id_transaksi character varying(20) NOT NULL,
    nama_penghuni character varying(100) NOT NULL,
    nomor_kamar character varying(20) NOT NULL,
    jenis character varying(50) NOT NULL,
    nominal bigint NOT NULL,
    tanggal_bayar date NOT NULL,
    bukti_bayar character varying(255),
    status_verifikasi character varying(20) DEFAULT 'Pending'::character varying
);


ALTER TABLE public.verif_bayar OWNER TO sitemankos_user_desktop;

--
-- Name: verif_bayar_id_seq; Type: SEQUENCE; Schema: public; Owner: sitemankos_user_desktop
--

CREATE SEQUENCE public.verif_bayar_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.verif_bayar_id_seq OWNER TO sitemankos_user_desktop;

--
-- Name: verif_bayar_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: sitemankos_user_desktop
--

ALTER SEQUENCE public.verif_bayar_id_seq OWNED BY public.verif_bayar.id;


--
-- Name: kamar id; Type: DEFAULT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.kamar ALTER COLUMN id SET DEFAULT nextval('public.kamar_id_seq'::regclass);


--
-- Name: pembayaran_kos id; Type: DEFAULT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.pembayaran_kos ALTER COLUMN id SET DEFAULT nextval('public.pembayaran_kos_id_seq'::regclass);


--
-- Name: pemilik id; Type: DEFAULT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.pemilik ALTER COLUMN id SET DEFAULT nextval('public.pemilik_id_seq'::regclass);


--
-- Name: penghuni id; Type: DEFAULT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.penghuni ALTER COLUMN id SET DEFAULT nextval('public.penghuni_id_seq'::regclass);


--
-- Name: peraturan_kos id; Type: DEFAULT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.peraturan_kos ALTER COLUMN id SET DEFAULT nextval('public.peraturan_kos_id_seq'::regclass);


--
-- Name: riwayat_pembayaran id; Type: DEFAULT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.riwayat_pembayaran ALTER COLUMN id SET DEFAULT nextval('public.riwayat_pembayaran_id_seq'::regclass);


--
-- Name: riwayat_sewa id; Type: DEFAULT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.riwayat_sewa ALTER COLUMN id SET DEFAULT nextval('public.riwayat_sewa_id_seq'::regclass);


--
-- Name: verif_bayar id; Type: DEFAULT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.verif_bayar ALTER COLUMN id SET DEFAULT nextval('public.verif_bayar_id_seq'::regclass);


--
-- Data for Name: kamar; Type: TABLE DATA; Schema: public; Owner: sitemankos_user_desktop
--

COPY public.kamar (id, nomor_kamar, status, harga_bulanan) FROM stdin;
1	101	Terisi	800000
5	5	KOSONG	300000
6	6	KOSONG	100000000
4	4	KOSONG	100000
2	2	TERISI	500000
3	3	TERISI	1000000
\.


--
-- Data for Name: pembayaran_kos; Type: TABLE DATA; Schema: public; Owner: sitemankos_user_desktop
--

COPY public.pembayaran_kos (id, nama_penghuni, kamar, jenis, nominal, tanggal, status, alasan_penolakan) FROM stdin;
13	Penghuni 1	101	Sewa Bulanan	800000	2026-12-20	DITERIMA	\N
15	Penghuni 1	101	Sewa Bulanan	800000	2026-12-20	DITERIMA	\N
12	Penghuni 1	101	Sewa Bulanan	800000	2026-12-20	DITERIMA	\N
14	Penghuni 1	101	Sewa Bulanan	800000	2026-12-20	DITERIMA	\N
16	Penghuni 1	101	Sewa Bulanan	800000	2027-01-20	BELUM_BAYAR	\N
17	nau	4	Sewa Bulanan	100000	2026-12-20	DITERIMA	\N
19	sil	5	Sewa Bulanan	300000	2026-12-20	PENDING	\N
18	nau	4	Sewa Bulanan	100000	2026-12-20	PENDING	\N
20	rap	6	Sewa Bulanan	100000000	2026-12-20	DITERIMA	\N
21	rap	6	Sewa Bulanan	100000000	2027-01-20	BELUM_BAYAR	\N
23	rappizr	2	Sewa Bulanan	500000	2026-12-21	DITERIMA	\N
24	rappizr	2	Sewa Bulanan	500000	2027-01-21	BELUM_BAYAR	\N
22	sil	5	Sewa Bulanan	300000	2026-12-20	DITOLAK	uang tidak masuk
\.


--
-- Data for Name: pemilik; Type: TABLE DATA; Schema: public; Owner: sitemankos_user_desktop
--

COPY public.pemilik (id, nama, no_wa, email, pin, nama_bank, no_rekening) FROM stdin;
1	Joko Budi	08883199088	mukhammadraffi5@gmail.com	91b4d142823f7d20c5f08df69122de43f35f057a988d9619f6d3138485c9a203	BCA	12345678
\.


--
-- Data for Name: penghuni; Type: TABLE DATA; Schema: public; Owner: sitemankos_user_desktop
--

COPY public.penghuni (id, nama, no_wa, email, pin, no_kamar) FROM stdin;
1	Penghuni 1	081234567890	penghuni1@sitemankos.test	8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92	101
9	rappizr	08883199088	rap@gmail.com	bcb15f821479b4d5772bd0ca866c00ad5f926e3580720659cc80d39c9d09802a	2
11	Ridwan	08131231231	ridwan@gmail.com	68487dc295052aa79c530e283ce698b8c6bb1b42ff0944252e1910dbecdc5425	3
\.


--
-- Data for Name: peraturan_kos; Type: TABLE DATA; Schema: public; Owner: sitemankos_user_desktop
--

COPY public.peraturan_kos (id, nama_peraturan, deskripsi) FROM stdin;
2	jam malam	gaboleh 22
\.


--
-- Data for Name: riwayat_pembayaran; Type: TABLE DATA; Schema: public; Owner: sitemankos_user_desktop
--

COPY public.riwayat_pembayaran (id, id_transaksi, penghuni_id, tanggal, jenis, nominal, status) FROM stdin;
\.


--
-- Data for Name: riwayat_sewa; Type: TABLE DATA; Schema: public; Owner: sitemankos_user_desktop
--

COPY public.riwayat_sewa (id, nama_penghuni, nomor_kamar, nominal, tanggal) FROM stdin;
\.


--
-- Data for Name: verif_bayar; Type: TABLE DATA; Schema: public; Owner: sitemankos_user_desktop
--

COPY public.verif_bayar (id, id_transaksi, nama_penghuni, nomor_kamar, jenis, nominal, tanggal_bayar, bukti_bayar, status_verifikasi) FROM stdin;
1	TRX-01	Budi Santoso	1	Sewa Kamar	850000	2026-12-01	bukti_budi_des.jpg	Pending
2	TRX-02	Siti Rahma	2	Iuran Wi-Fi	50000	2026-12-03	bukti_siti_wifi.jpg	Lunas
3	TRX-03	Andi Wijaya	3	Sewa Kamar	900000	2026-12-05	bukti_andi_des.jpg	Pending
\.


--
-- Name: kamar_id_seq; Type: SEQUENCE SET; Schema: public; Owner: sitemankos_user_desktop
--

SELECT pg_catalog.setval('public.kamar_id_seq', 6, true);


--
-- Name: pembayaran_kos_id_seq; Type: SEQUENCE SET; Schema: public; Owner: sitemankos_user_desktop
--

SELECT pg_catalog.setval('public.pembayaran_kos_id_seq', 24, true);


--
-- Name: pemilik_id_seq; Type: SEQUENCE SET; Schema: public; Owner: sitemankos_user_desktop
--

SELECT pg_catalog.setval('public.pemilik_id_seq', 1, true);


--
-- Name: penghuni_id_seq; Type: SEQUENCE SET; Schema: public; Owner: sitemankos_user_desktop
--

SELECT pg_catalog.setval('public.penghuni_id_seq', 11, true);


--
-- Name: peraturan_kos_id_seq; Type: SEQUENCE SET; Schema: public; Owner: sitemankos_user_desktop
--

SELECT pg_catalog.setval('public.peraturan_kos_id_seq', 2, true);


--
-- Name: riwayat_pembayaran_id_seq; Type: SEQUENCE SET; Schema: public; Owner: sitemankos_user_desktop
--

SELECT pg_catalog.setval('public.riwayat_pembayaran_id_seq', 4, true);


--
-- Name: riwayat_sewa_id_seq; Type: SEQUENCE SET; Schema: public; Owner: sitemankos_user_desktop
--

SELECT pg_catalog.setval('public.riwayat_sewa_id_seq', 4, true);


--
-- Name: verif_bayar_id_seq; Type: SEQUENCE SET; Schema: public; Owner: sitemankos_user_desktop
--

SELECT pg_catalog.setval('public.verif_bayar_id_seq', 3, true);


--
-- Name: kamar kamar_nomor_kamar_key; Type: CONSTRAINT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.kamar
    ADD CONSTRAINT kamar_nomor_kamar_key UNIQUE (nomor_kamar);


--
-- Name: kamar kamar_pkey; Type: CONSTRAINT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.kamar
    ADD CONSTRAINT kamar_pkey PRIMARY KEY (id);


--
-- Name: pembayaran_kos pembayaran_kos_pkey; Type: CONSTRAINT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.pembayaran_kos
    ADD CONSTRAINT pembayaran_kos_pkey PRIMARY KEY (id);


--
-- Name: pemilik pemilik_pkey; Type: CONSTRAINT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.pemilik
    ADD CONSTRAINT pemilik_pkey PRIMARY KEY (id);


--
-- Name: penghuni penghuni_pkey; Type: CONSTRAINT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.penghuni
    ADD CONSTRAINT penghuni_pkey PRIMARY KEY (id);


--
-- Name: peraturan_kos peraturan_kos_pkey; Type: CONSTRAINT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.peraturan_kos
    ADD CONSTRAINT peraturan_kos_pkey PRIMARY KEY (id);


--
-- Name: riwayat_pembayaran riwayat_pembayaran_pkey; Type: CONSTRAINT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.riwayat_pembayaran
    ADD CONSTRAINT riwayat_pembayaran_pkey PRIMARY KEY (id);


--
-- Name: riwayat_sewa riwayat_sewa_pkey; Type: CONSTRAINT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.riwayat_sewa
    ADD CONSTRAINT riwayat_sewa_pkey PRIMARY KEY (id);


--
-- Name: verif_bayar verif_bayar_id_transaksi_key; Type: CONSTRAINT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.verif_bayar
    ADD CONSTRAINT verif_bayar_id_transaksi_key UNIQUE (id_transaksi);


--
-- Name: verif_bayar verif_bayar_pkey; Type: CONSTRAINT; Schema: public; Owner: sitemankos_user_desktop
--

ALTER TABLE ONLY public.verif_bayar
    ADD CONSTRAINT verif_bayar_pkey PRIMARY KEY (id);


--
-- Name: SCHEMA public; Type: ACL; Schema: -; Owner: pg_database_owner
--

GRANT ALL ON SCHEMA public TO sitemankos_user_desktop;


--
-- Name: DEFAULT PRIVILEGES FOR SEQUENCES; Type: DEFAULT ACL; Schema: public; Owner: pterodactyl
--

ALTER DEFAULT PRIVILEGES FOR ROLE pterodactyl IN SCHEMA public GRANT ALL ON SEQUENCES TO sitemankos_user_desktop;


--
-- Name: DEFAULT PRIVILEGES FOR TABLES; Type: DEFAULT ACL; Schema: public; Owner: pterodactyl
--

ALTER DEFAULT PRIVILEGES FOR ROLE pterodactyl IN SCHEMA public GRANT ALL ON TABLES TO sitemankos_user_desktop;


--
-- PostgreSQL database dump complete
--

\unrestrict NNd0zall2O6DBaFF4s6gfoBmnMnOThS0yyjwzCocurHYoISlKd1KgOHmv3pekGe

