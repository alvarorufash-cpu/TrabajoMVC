CREATE DATABASE IF NOT EXISTS tienda_invierno;
--
USE tienda_invierno;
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
delimiter ||
create function existeCodigoArticulo(f_codigo varchar(40))
returns bit
READS SQL DATA
begin
	if exists (select 1 from articulos where codigo like f_codigo)
	then return 1;
	end if;
	return 0;
end; ||
delimiter ;
--
delimiter ||
create function existeNombreMarca(f_nombre varchar(50))
returns bit
READS SQL DATA
begin
	if exists (select 1 from marcas where nombre like f_nombre)
	then return 1;
	end if;
	return 0;
end; ||
delimiter ;
--
delimiter ||
create function existeDniCliente(f_dni varchar(15))
returns bit
READS SQL DATA
begin
	if exists (select 1 from clientes where dni like f_dni)
	then return 1;
	end if;
	return 0;
end; ||
delimiter ;