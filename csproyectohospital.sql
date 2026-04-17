-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 17-04-2026 a las 15:48:34
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `csproyectohospital`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cita`
--

CREATE TABLE `cita` (
  `codigo` int(11) NOT NULL,
  `fecha` varchar(50) NOT NULL,
  `hora` varchar(50) NOT NULL,
  `especialidad` varchar(50) NOT NULL,
  `doctor` varchar(50) NOT NULL,
  `estado` varchar(50) NOT NULL,
  `paciente` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `cita`
--

INSERT INTO `cita` (`codigo`, `fecha`, `hora`, `especialidad`, `doctor`, `estado`, `paciente`) VALUES
(1, '2026-04-16', '08:00', 'Pediatria', 'Juan Solano', 'ocupado', 'Diana Herrera'),
(2, '2026-04-10', '09:00', 'Medicina General', 'Juan Solano', 'disponible', ' '),
(3, '2026-05-03', '10:00', 'Medicina general', 'Juan Solano', 'ocupado', 'emma'),
(4, '2026-07-01', '09:00', 'Medicina General', 'Andres', 'disponible', 'Sofía Alvarado'),
(5, '2026-04-10', '09:00', 'Odontologia', 'Diana Valerio', 'Ocupado', 'Carlos Ruiz');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `diagnostico`
--

CREATE TABLE `diagnostico` (
  `id` int(11) NOT NULL,
  `paciente` varchar(50) NOT NULL,
  `fecha` varchar(50) NOT NULL,
  `diagnostico` varchar(50) NOT NULL,
  `estado` varchar(50) NOT NULL,
  `notas` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `diagnostico`
--

INSERT INTO `diagnostico` (`id`, `paciente`, `fecha`, `diagnostico`, `estado`, `notas`) VALUES
(1, 'Jesus', '16-abr-26', 'gripe', 'Activo', 'ewfwefwef');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `examen`
--

CREATE TABLE `examen` (
  `id` int(11) NOT NULL,
  `paciente` varchar(50) NOT NULL,
  `tipoEstudio` varchar(50) NOT NULL,
  `fecha` varchar(50) NOT NULL,
  `ayuno` varchar(50) NOT NULL,
  `indicaciones` varchar(50) NOT NULL,
  `motivo` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `examen`
--

INSERT INTO `examen` (`id`, `paciente`, `tipoEstudio`, `fecha`, `ayuno`, `indicaciones`, `motivo`) VALUES
(1, 'Diana', 'sangre', '16-04-2026', 'Si', 'globulos rojos', 'debilidad');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `medicos`
--

CREATE TABLE `medicos` (
  `codigo` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `especialidad` varchar(50) NOT NULL,
  `cedula` varchar(50) NOT NULL,
  `horario` varchar(50) NOT NULL,
  `estado` varchar(50) NOT NULL,
  `contraseña` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `medicos`
--

INSERT INTO `medicos` (`codigo`, `nombre`, `especialidad`, `cedula`, `horario`, `estado`, `contraseña`) VALUES
(1, 'Diana Valerio', 'Odontologia', '222227', 'Lunes a Viernes 16:00-20:00', 'activo', '255'),
(3, 'Juliaa', 'Dermatología', '45646', 'Lunes a Viernes 16:00-20:00', 'activo', '423'),
(4, 'Juan', 'Cirugia', '45646', 'Lunes a Viernes 16:00-20:00', 'activo', '222'),
(5, 'Andres', 'Ortopedia', '49845', 'Lunes a Viernes 16:00-20:00', 'activo', '362');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pacientes`
--

CREATE TABLE `pacientes` (
  `id` varchar(50) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `pass` varchar(50) NOT NULL,
  `rol` varchar(50) NOT NULL,
  `correo` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `pacientes`
--

INSERT INTO `pacientes` (`id`, `nombre`, `pass`, `rol`, `correo`) VALUES
('1111', 'Diana', '222', 'Paciente', 'diaan@gmail'),
('4543', 'Alex', '222', 'Paciente', 'alex@gmail.com'),
('8888', 'Jose', '333', 'Paciente', 'sadado'),
('9999', 'Adrian', '444', 'Administrativo', 'asfs');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `receta`
--

CREATE TABLE `receta` (
  `id` int(50) NOT NULL,
  `paciente` varchar(50) NOT NULL,
  `fecha` varchar(50) NOT NULL,
  `medicamento` varchar(50) NOT NULL,
  `dosis` varchar(50) NOT NULL,
  `frecuencia` varchar(50) NOT NULL,
  `presentacion` varchar(50) NOT NULL,
  `duracion` varchar(50) NOT NULL,
  `indicaciones` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `receta`
--

INSERT INTO `receta` (`id`, `paciente`, `fecha`, `medicamento`, `dosis`, `frecuencia`, `presentacion`, `duracion`, `indicaciones`) VALUES
(1, 'Diana', '25/03/2024', 'acetaminofen', '10mg', '2 veces al día', 'Tabletas', '7 dias', 'tomar en ayunas');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `cita`
--
ALTER TABLE `cita`
  ADD PRIMARY KEY (`codigo`);

--
-- Indices de la tabla `diagnostico`
--
ALTER TABLE `diagnostico`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `examen`
--
ALTER TABLE `examen`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `medicos`
--
ALTER TABLE `medicos`
  ADD PRIMARY KEY (`codigo`);

--
-- Indices de la tabla `pacientes`
--
ALTER TABLE `pacientes`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `receta`
--
ALTER TABLE `receta`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `cita`
--
ALTER TABLE `cita`
  MODIFY `codigo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `diagnostico`
--
ALTER TABLE `diagnostico`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `examen`
--
ALTER TABLE `examen`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `medicos`
--
ALTER TABLE `medicos`
  MODIFY `codigo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `receta`
--
ALTER TABLE `receta`
  MODIFY `id` int(50) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
