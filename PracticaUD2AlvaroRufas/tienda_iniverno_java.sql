CREATE DATABASE if not exists tienda_invierno_java;
--
USE tienda_invierno_java;
--
CREATE TABLE IF NOT EXISTS marcas (
idmarca int auto_increment primary key,
nombre varchar(50) not null,
pais varchar(50),
anofundacion int,
web varchar(500),
contacto varchar(100));
--
CREATE TABLE IF NOT EXISTS clientes (
idcliente int auto_increment primary key,
nombre varchar(50) not null,
apellidos varchar(150) not null,
dni varchar(15) not null UNIQUE,
fechanacimiento date,
nivel varchar(30));
--
CREATE TABLE IF NOT EXISTS articulos (
idarticulo int auto_increment primary key,
nombre varchar(50) not null,
codigo varchar(40) not null UNIQUE,
idmarca int not null,
categoria varchar(30),
idcliente int not null,
precio float not null,
fechaalta date);
--
alter table articulos
add foreign key (idmarca) references marcas(idmarca),
add foreign key (idcliente) references clientes(idcliente);
--
create function existeCodigoArticulo(f_codigo varchar(40))
returns bit
begin
	declare i int;
	set i=0;
	while (i<(select max(idarticulo) from articulos)) do
	if ((select codigo from articulos 
		 where idarticulo=(i+1)) like f_codigo) 
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end; 
--
create function existeNombreMarca(f_nombre varchar(50))
returns bit
begin
	declare i int;
	set i=0;
	while (i<(select max(idmarca) from marcas)) do
	if ((select nombre from marcas 
	     where idmarca = (i+1)) like f_nombre) 
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end; 
--
create function existeDniCliente(f_dni varchar(15))
returns bit
begin
	declare i int;
	set i=0;
	while (i<(select max(idcliente) from clientes)) do
	if ((select dni from clientes
		where idcliente = (i+1)) like f_dni)
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end;