create extension pgcrypto;

create table funcionario(
	id_fun serial primary key,
	nome_fun varchar(50),
	cpf_fun varchar(14) unique,
	login_fun varchar(30) unique,
	senha_fun varchar(100),
	tipo_fun varchar(13)
)

create table clube(
    id_clu serial primary key,
    nome_clu varchar(100),
    cnpj_clu varchar(18),
    tel_clu varchar(50),
    data_cad_clu date
)

create table jogador(
    id_jog serial primary key,
    nome_jog varchar(50),
    desc_jog varchar(100),
    cod_jog varchar(50),
    num_camisa_jog integer,
    id_clu integer,
    CONSTRAINT clube_fk FOREIGN KEY (id_clu) REFERENCES clube (id_clu)
)

create table funcionario_clubes (
	id_fun integer,
	id_clu integer,
    tipo_entrada varchar(50),
	data_inicio date,
	CONSTRAINT clube_fk FOREIGN KEY (id_clu) REFERENCES clube (id_clu),
	CONSTRAINT funcionario_fk FOREIGN KEY (id_fun) REFERENCES funcionario (id_fun)
)
