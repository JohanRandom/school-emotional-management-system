-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: bienestar_escolar
-- ------------------------------------------------------
-- Server version	9.3.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `detalle_registro`
--

DROP TABLE IF EXISTS `detalle_registro`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_registro` (
  `codigodetalle` int NOT NULL AUTO_INCREMENT,
  `idregistro` int DEFAULT NULL,
  `fecha` date DEFAULT NULL,
  `hora` time DEFAULT NULL,
  `criterio_alerta` varchar(100) DEFAULT NULL,
  `codorient` int DEFAULT NULL,
  `persona_realiza` varchar(100) DEFAULT NULL,
  `observaciones` text,
  PRIMARY KEY (`codigodetalle`),
  KEY `idregistro` (`idregistro`),
  KEY `codorient` (`codorient`),
  CONSTRAINT `detalle_registro_ibfk_1` FOREIGN KEY (`idregistro`) REFERENCES `registro_estudiante` (`idregistro`),
  CONSTRAINT `detalle_registro_ibfk_2` FOREIGN KEY (`codorient`) REFERENCES `orientaciones_clinicas` (`codorient`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalle_registro`
--

LOCK TABLES `detalle_registro` WRITE;
/*!40000 ALTER TABLE `detalle_registro` DISABLE KEYS */;
INSERT INTO `detalle_registro` VALUES (1,1,'2026-03-30','10:00:00','Ansiedad',1,'Psicologo Maria','Seguimiento recomendado'),(2,2,'2021-03-30','11:15:00','Ansiedad alta',7,'Psicologo Maria','Se recomienda seguimiento semanal'),(3,1,'2026-04-02','09:20:00','Problemas de conducta',1,'Psicologo Juan','Se recomienda intervención familiar'),(4,1,'2026-04-01','09:00:00','Ansiedad moderada',1,'Psicóloga Maria','Seguimiento semanal recomendado'),(5,1,'2026-04-05','10:30:00','Ansiedad persistente',3,'Psicóloga Maria','Se programó nueva evaluación'),(6,2,'2026-04-02','08:45:00','Conducta agresiva',6,'Psicólogo Juan','Se citó acudiente'),(7,2,'2026-04-08','11:15:00','Mejoría leve',3,'Psicólogo Juan','Continuar observación'),(8,3,'2026-04-03','09:20:00','Dificultad de concentración',4,'Psicóloga Laura','Recomendación pedagógica'),(9,4,'2026-04-04','10:10:00','Tristeza constante',1,'Psicóloga Maria','Inicio terapia individual'),(10,5,'2026-04-06','08:30:00','Estrés académico alto',4,'Psicólogo Juan','Reducir carga escolar'),(11,6,'2026-04-07','09:50:00','Problemas familiares',2,'Psicóloga Laura','Terapia familiar sugerida'),(12,7,'2026-04-09','10:40:00','Ansiedad social',1,'Psicóloga Maria','Sesiones de apoyo emocional'),(13,10,'2026-03-08','12:00:00','Ansiedad leve detectada',11,'Psicologo Santiago','Practicar ejercicios de respiración y relajación diaria');
/*!40000 ALTER TABLE `detalle_registro` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `diagnostico`
--

DROP TABLE IF EXISTS `diagnostico`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `diagnostico` (
  `codigod` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `estado` tinyint DEFAULT '1',
  PRIMARY KEY (`codigod`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `diagnostico`
--

LOCK TABLES `diagnostico` WRITE;
/*!40000 ALTER TABLE `diagnostico` DISABLE KEYS */;
INSERT INTO `diagnostico` VALUES (1,'Ansiedad',1),(2,'Depresion',1),(3,'Aislamiento social',1),(4,'Problemas familiares',1),(5,'Indiferencia emocional',1),(6,'Ansiedad',1),(7,'Depresión leve',1),(8,'Estrés académico',1),(9,'Problemas familiares',1),(10,'Bullying',1),(11,'Ansiedad Escolar',0),(12,'Cansancio emocional leve',1);
/*!40000 ALTER TABLE `diagnostico` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orientaciones_clinicas`
--

DROP TABLE IF EXISTS `orientaciones_clinicas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orientaciones_clinicas` (
  `codorient` int NOT NULL AUTO_INCREMENT,
  `nombreori` varchar(100) DEFAULT NULL,
  `estado` tinyint DEFAULT '1',
  PRIMARY KEY (`codorient`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orientaciones_clinicas`
--

LOCK TABLES `orientaciones_clinicas` WRITE;
/*!40000 ALTER TABLE `orientaciones_clinicas` DISABLE KEYS */;
INSERT INTO `orientaciones_clinicas` VALUES (1,'Terapia individual',1),(2,'Terapia grupal',1),(3,'Cita con padres',1),(4,'Seguimiento semanal',1),(5,'Remision a especialista',0),(6,'Seguimiento psicológico',1),(7,'Cita con padres',1),(8,'Remisión externa',1),(9,'Terapia grupal',0),(10,'Sesión psicológica',1),(11,'Practicar tecnicas de respiración',1);
/*!40000 ALTER TABLE `orientaciones_clinicas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `perfil`
--

DROP TABLE IF EXISTS `perfil`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `perfil` (
  `idperfil` int NOT NULL AUTO_INCREMENT,
  `descripc` varchar(50) NOT NULL,
  `estado` tinyint DEFAULT '1',
  PRIMARY KEY (`idperfil`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `perfil`
--

LOCK TABLES `perfil` WRITE;
/*!40000 ALTER TABLE `perfil` DISABLE KEYS */;
INSERT INTO `perfil` VALUES (1,'Administrador',1),(2,'Psicologo',1),(3,'Docente',1);
/*!40000 ALTER TABLE `perfil` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `persona`
--

DROP TABLE IF EXISTS `persona`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `persona` (
  `idpersona` int NOT NULL AUTO_INCREMENT,
  `nom1` varchar(50) NOT NULL,
  `nom2` varchar(50) DEFAULT NULL,
  `apell1` varchar(50) NOT NULL,
  `apell2` varchar(50) DEFAULT NULL,
  `direccion` varchar(100) DEFAULT NULL,
  `tele` varchar(20) DEFAULT NULL,
  `movil` varchar(20) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `fecha_nac` date DEFAULT NULL,
  `estado` tinyint DEFAULT '1',
  `codigotp` int DEFAULT NULL,
  PRIMARY KEY (`idpersona`),
  KEY `codigotp` (`codigotp`),
  CONSTRAINT `persona_ibfk_1` FOREIGN KEY (`codigotp`) REFERENCES `tipopersona` (`codigotp`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `persona`
--

LOCK TABLES `persona` WRITE;
/*!40000 ALTER TABLE `persona` DISABLE KEYS */;
INSERT INTO `persona` VALUES (1,'Admin',NULL,'Sistema',NULL,NULL,NULL,NULL,'admin@colegio.com',NULL,1,2),(2,'Laura',NULL,'Martinez',NULL,NULL,NULL,NULL,'laura@colegio.com',NULL,1,2),(3,'Juliana','','Rojas','','','','','andres@colegio.com','2015-05-02',0,2),(4,'Carlos',NULL,'Ramirez',NULL,NULL,NULL,NULL,'carlos@colegio.com',NULL,1,1),(5,'Marta',NULL,'Gomez',NULL,NULL,NULL,NULL,'marta@colegio.com',NULL,1,1),(6,'Santiago','','Ramos','','','','3101234567','santiago.ramos@colegio.edu','1990-05-12',1,NULL);
/*!40000 ALTER TABLE `persona` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `registro_estudiante`
--

DROP TABLE IF EXISTS `registro_estudiante`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `registro_estudiante` (
  `idregistro` int NOT NULL AUTO_INCREMENT,
  `identificacion_estudiante` varchar(20) DEFAULT NULL,
  `fecha_nac_persona` date DEFAULT NULL,
  `codigod` int DEFAULT NULL,
  `observaciones` text,
  `idusuario` int DEFAULT NULL,
  `estado` tinyint DEFAULT '1',
  PRIMARY KEY (`idregistro`),
  KEY `codigod` (`codigod`),
  KEY `idusuario` (`idusuario`),
  CONSTRAINT `registro_estudiante_ibfk_1` FOREIGN KEY (`codigod`) REFERENCES `diagnostico` (`codigod`),
  CONSTRAINT `registro_estudiante_ibfk_2` FOREIGN KEY (`idusuario`) REFERENCES `usuario` (`idusuario`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `registro_estudiante`
--

LOCK TABLES `registro_estudiante` WRITE;
/*!40000 ALTER TABLE `registro_estudiante` DISABLE KEYS */;
INSERT INTO `registro_estudiante` VALUES (1,'1023456789','2010-05-12',1,'Cambios de conducta en clase',NULL,1),(2,'1034567890','2011-05-12',3,'Bajo rendimiento académico',NULL,1),(3,'1034567890','2012-05-12',2,'Estudiante con ansiedad moderada',NULL,1),(4,'1045678901','2011-09-22',5,'Problemas de conducta en clase',NULL,1),(5,'1056789012','2013-01-18',1,'Dificultades de atención',NULL,1),(6,'1067890123','2012-11-03',3,'Signos de depresión leve',NULL,1),(7,'1078901234','2011-07-29',6,'Estrés por carga académica',NULL,1),(8,'1089012345','2013-03-15',7,'Conflictos familiares frecuentes',NULL,1),(9,'1090123456','2012-12-20',2,'Ansiedad social detectada',NULL,1),(10,'1090123456','2012-12-20',8,'Estudiante presenta episodios de cansancio emocional',NULL,1);
/*!40000 ALTER TABLE `registro_estudiante` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tipopersona`
--

DROP TABLE IF EXISTS `tipopersona`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tipopersona` (
  `codigotp` int NOT NULL AUTO_INCREMENT,
  `nombretp` varchar(50) NOT NULL,
  `descripciontp` text,
  `estado` tinyint DEFAULT '1',
  PRIMARY KEY (`codigotp`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tipopersona`
--

LOCK TABLES `tipopersona` WRITE;
/*!40000 ALTER TABLE `tipopersona` DISABLE KEYS */;
INSERT INTO `tipopersona` VALUES (1,'Estudiante Primaria','Estudiante del colegio. Curso sexto',1),(2,'Psicologo','Profesional encargado del seguimiento emocional',1),(3,'Docente','Docente que puede reportar estudiantes',1),(4,'Orientador Escolar','Profesional encargado del acompañamiento emocional',1),(5,'Orientador escolar','Profesional',0);
/*!40000 ALTER TABLE `tipopersona` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `idusuario` int NOT NULL AUTO_INCREMENT,
  `nombreu` varchar(50) DEFAULT NULL,
  `contrasena` varchar(100) DEFAULT NULL,
  `idperfil` int DEFAULT NULL,
  `idpersona` int DEFAULT NULL,
  `estado` tinyint DEFAULT '1',
  PRIMARY KEY (`idusuario`),
  KEY `idperfil` (`idperfil`),
  KEY `idpersona` (`idpersona`),
  CONSTRAINT `usuario_ibfk_1` FOREIGN KEY (`idperfil`) REFERENCES `perfil` (`idperfil`),
  CONSTRAINT `usuario_ibfk_2` FOREIGN KEY (`idpersona`) REFERENCES `persona` (`idpersona`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'admin','1234',1,1,1),(2,'psicologo1','1234',2,2,1),(3,'psicologo2','1234',2,3,1),(4,'docente1','1234',3,4,1),(5,'docente2','1234',3,5,1),(10,'sangi','1234',2,6,1);
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-03-10 15:44:16
