


CREATE SEQUENCE public.colaborador_producao_colaborador_producao_id_seq;

CREATE SEQUENCE public.colaborador_producao_matricula_seq;

CREATE TABLE public.colaborador_producao (
                colaborador_producao_id INTEGER NOT NULL DEFAULT nextval('public.colaborador_producao_colaborador_producao_id_seq'),
                valor_por_peca NUMERIC NOT NULL,
                matricula INTEGER NOT NULL,
                salarioBase NUMERIC NOT NULL,
                nome VARCHAR(100) NOT NULL,
                quantidade_pecas INTEGER NOT NULL,
                CONSTRAINT colaborador_producao_id_pk PRIMARY KEY (colaborador_producao_id)
);


ALTER SEQUENCE public.colaborador_producao_colaborador_producao_id_seq OWNED BY public.colaborador_producao.colaborador_producao_id;

ALTER SEQUENCE public.colaborador_producao_matricula_seq OWNED BY public.colaborador_producao.matricula;

CREATE SEQUENCE public.colaborador_comissionado_colaborador_comissionado_id_seq;

CREATE SEQUENCE public.colaborador_comissionado_matricula_seq;

CREATE TABLE public.colaborador_comissionado (
                colaborador_comissionado_id INTEGER NOT NULL DEFAULT nextval('public.colaborador_comissionado_colaborador_comissionado_id_seq'),
                percentual_comissao NUMERIC NOT NULL,
                matricula INTEGER NOT NULL,
                salarioBase NUMERIC NOT NULL,
                nome VARCHAR(100) NOT NULL,
                valor_vendas NUMERIC NOT NULL,
                CONSTRAINT colaborador_comissionado_id_pk PRIMARY KEY (colaborador_comissionado_id)
);


ALTER SEQUENCE public.colaborador_comissionado_colaborador_comissionado_id_seq OWNED BY public.colaborador_comissionado.colaborador_comissionado_id;

ALTER SEQUENCE public.colaborador_comissionado_matricula_seq OWNED BY public.colaborador_comissionado.matricula;

CREATE SEQUENCE public.colaborador_colaborador_id_seq;

CREATE TABLE public.colaborador (
                colaborador_id INTEGER NOT NULL DEFAULT nextval('public.colaborador_colaborador_id_seq'),
                matricula INTEGER NOT NULL,
                salarioBase NUMERIC NOT NULL,
                nome VARCHAR(100) NOT NULL,
                CONSTRAINT colaborador_id_pk PRIMARY KEY (colaborador_id)
);


ALTER SEQUENCE public.colaborador_colaborador_id_seq OWNED BY public.colaborador.colaborador_id;

ALTER USER postgres WITH PASSWORD '123';