-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1:3306
-- Tiempo de generación: 11-12-2026 a las 17:36:02
-- Versión del servidor: 9.1.0
-- Versión de PHP: 8.1.31

CREATE DATABASE IF NOT EXISTS servicio_ingrediente;
USE servicio_ingrediente;

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `servicio_ingrediente`
--
-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `ingrediente`
--

DROP TABLE IF EXISTS `ingrediente`;
CREATE TABLE IF NOT EXISTS `ingrediente` (
  `id_ingrediente` bigint NOT NULL AUTO_INCREMENT,
  `nombre_ingrediente` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_ingrediente`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `ingrediente`
--

INSERT INTO `ingrediente` (`id_ingrediente`, `nombre_ingrediente`) VALUES
(4, 'Carne'),
(5, 'Tomate'),
(6, 'Queso'),
(7, 'Papa'),
(8, 'Lechuga');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `ingrediente_lista_platos`
--

DROP TABLE IF EXISTS `ingrediente_lista_platos`;
CREATE TABLE IF NOT EXISTS `ingrediente_lista_platos` (
  `ingrediente_id_ingrediente` bigint NOT NULL,
  `lista_platos` varchar(255) DEFAULT NULL,
  KEY `FKn0pt5udlgujua39v4n4h0dyeh` (`ingrediente_id_ingrediente`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `ingrediente_lista_platos`
--

INSERT INTO `ingrediente_lista_platos` (`ingrediente_id_ingrediente`, `lista_platos`) VALUES
(5, 'Milanesa'),
(5, 'Ensalada mixta'),
(5, 'Hamburguesa'),
(6, 'Milanesa'),
(6, 'Hamburguesa'),
(6, 'Fideos con queso'),
(7, 'Bife con papas'),
(7, 'Milanesa'),
(7, 'Papas fritas'),
(8, 'Ensalada mixta'),
(8, 'Hamburguesa'),
(4, 'Milanesa'),
(4, 'Hamburguesa'),
(4, 'Bife con papas');

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `ingrediente_lista_platos`
--
ALTER TABLE `ingrediente_lista_platos`
  ADD CONSTRAINT `FKn0pt5udlgujua39v4n4h0dyeh` FOREIGN KEY (`ingrediente_id_ingrediente`) REFERENCES `ingrediente` (`id_ingrediente`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
