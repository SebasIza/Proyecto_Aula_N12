CREATE DATABASE  IF NOT EXISTS `cotizacionviajes3` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `cotizacionviajes3`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: cotizacionviajes3
-- ------------------------------------------------------
-- Server version	9.5.0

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
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ '44bfafba-d18d-11f0-b615-1099cc34a084:1-2694';

--
-- Table structure for table `actividades`
--

DROP TABLE IF EXISTS `actividades`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `actividades` (
  `id_actividad` int NOT NULL AUTO_INCREMENT,
  `id_destino` int NOT NULL,
  `nombre_actividad` varchar(150) NOT NULL,
  `tipo_servicio` varchar(50) DEFAULT NULL,
  `proveedor` varchar(100) DEFAULT NULL,
  `precio_unitario` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_actividad`),
  KEY `id_destino` (`id_destino`),
  CONSTRAINT `actividades_ibfk_1` FOREIGN KEY (`id_destino`) REFERENCES `destinos` (`id_destino`)
) ENGINE=InnoDB AUTO_INCREMENT=51 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `actividades`
--

LOCK TABLES `actividades` WRITE;
/*!40000 ALTER TABLE `actividades` DISABLE KEYS */;
INSERT INTO `actividades` VALUES (1,1,'Tour de Snorkel en León Dormido','Tour','Galapagos Tours',95.00),(2,1,'Excursión a Isla Bartolomé','Tour','EcoGalapagos',150.00),(3,1,'Caminata y Avistamiento en Tortuga Bay','Tour','Island Discovery',35.00),(4,1,'Visita Guiada a Estación Científica Charles Darwin','Tour','Galapagos Nature',25.00),(5,1,'Tour en Kayak por Las Grietas y Playa de los Alemanes','Tour','Adventure Galapagos',50.00),(6,2,'Tour Guiado a Chichén Itzá y Cenote Maya','Tour','Xcaret Experiences',85.00),(7,2,'Paseo en Catamarán a Isla Mujeres con Snorkel','Tour','Cancún Sailing',65.00),(8,2,'Entrada Todo Incluido al Parque Xcaret','Tour','Grupo Xcaret',130.00),(9,2,'Aventura en Tirolesas y Cuatrimotos en Selva Maya','Tour','Extreme Adventures',75.00),(10,2,'Excursión a las Ruinas de Tulum y Cenote Dos Ojos','Tour','Maya Tours',70.00),(11,3,'Tour en Barco a Islas del Rosario','Tour','Rosario Day Tours',55.00),(12,3,'Chiva Rumbera y Tour Nocturno','Tour','Caribe Express',25.00),(13,3,'Recorrido Histórico Guiado por la Ciudad Amurallada','Tour','Cartagena Culture',20.00),(14,3,'Paseo en Atardecer por la Bahía de Cartagena','Tour','Caribe Cruceros',40.00),(15,3,'Excursión al Volcán del Totumo y Baño de Lodo','Tour','Totumo Eco Tours',35.00),(16,4,'Ruta de las Cascadas y Canyoning','Tour','Baños Adventure',35.00),(17,4,'Paseo en Chiva Turística y Casa del Árbol','Tour','Baños Travel',15.00),(18,4,'Rafting en el Río Pastaza Nivel III-IV','Tour','Extreme Baños',30.00),(19,4,'Vuelo en Canopy y Puente Tibetano','Tour','Pailón Adventure',25.00),(20,4,'Tour Nocturno al Mirador Bellavista y Columpio','Tour','Mirador Tours',12.00),(21,5,'Tour Guiado Ciudad y Sacsayhuamán','Tour','Inca Tours',40.00),(22,5,'Excursión Full Day a Machu Picchu','Tour','PeruRail & Tours',220.00),(23,5,'Tour al Valle Sagrado de los Incas y Pisac','Tour','Andean Routes',50.00),(24,5,'Caminata a la Montaña de 7 Colores (Vinicunca)','Tour','Inca Adventure',45.00),(25,5,'Trekking y Visita a la Laguna Humantay','Tour','Andes Expeditions',40.00),(26,6,'Excursión en Catamarán a Isla Saona','Tour','Caribbean Sun',85.00),(27,6,'Tour en Buggies y Cueva Hoyo Azul','Tour','Punta Cana Adventures',60.00),(28,6,'Encuentro y Nado con Delfines','Tour','Dolphin Discovery',110.00),(29,6,'Paseo en Parasailing sobre el Mar Caribe','Tour','Ocean Water Sports',55.00),(30,6,'Safari Cultural e Histórico en Higüey','Tour','Dominican Safari',50.00),(31,7,'Cena Show de Tango Tradicional','Tour','La Ventana Tango',90.00),(32,7,'Tour Tigre y Navegación por el Delta','Tour','Delta Cruises',45.00),(33,7,'City Tour por Caminito, San Telmo y Recoleta','Tour','BA City Tours',25.00),(34,7,'Visita Guiada al Teatro Colón','Tour','Cultura BA',20.00),(35,7,'Fiesta Gaucha en Estancia con Almuerzo Tradicional','Tour','Gaucho Day',75.00),(36,8,'Tour en Lancha por el Acuario y Johnny Cay','Tour','Sea Adventures',35.00),(37,8,'Alquiler de Carrito de Golf por Día Completo','Tour','San Andrés Rent',50.00),(38,8,'Paseo en Barco de Fondo de Cristal y Mantarrayas','Tour','Caribe Sub',30.00),(39,8,'Vuelta a la Isla (Hoyo Soplador y Cueva Morgan)','Tour','Island Tours',25.00),(40,8,'Bautizo de Buceo y Snorkel Guiado','Tour','San Andrés Dive',70.00),(41,9,'Tour Cristo Redentor y Pan de Azúcar','Tour','Carioca Tours',95.00),(42,9,'Paseo en Barco por la Bahía de Guanabara','Tour','Rio Boat Tours',40.00),(43,9,'Visita Guiada al Estadio Maracaná y Museo','Tour','Samba Tours',35.00),(44,9,'Tour Cultural Favela Rocinha con Guía Local','Tour','Favela Experience',30.00),(45,9,'Caminata y Atardecer en Pedra do Telégrafo','Tour','Rio Hiking',45.00),(46,10,'Entrada 1 Día Parque Temático Magic Kingdom','Tour','Magic Kingdom / Universal',165.00),(47,10,'Entrada 1 Día Universal Studios Florida','Tour','Universal Studios',150.00),(48,10,'Pase de Compras y Shuttle a Outlets','Tour','Orlando Express',25.00),(49,10,'Entrada Full Day a SeaWorld Orlando','Tour','SeaWorld Parks',110.00),(50,10,'Tour en Hidrodeslizador por los Everglades','Tour','Boggy Creek Airboats',40.00);
/*!40000 ALTER TABLE `actividades` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `auditoria_destinos`
--

DROP TABLE IF EXISTS `auditoria_destinos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `auditoria_destinos` (
  `id_audit` int NOT NULL AUTO_INCREMENT,
  `id_destino` int DEFAULT NULL,
  `nombre_anterior` varchar(100) DEFAULT NULL,
  `nombre_nuevo` varchar(100) DEFAULT NULL,
  `pais_anterior` varchar(100) DEFAULT NULL,
  `pais_nuevo` varchar(100) DEFAULT NULL,
  `estado_anterior` varchar(20) DEFAULT NULL,
  `estado_nuevo` varchar(20) DEFAULT NULL,
  `fecha_cambio` datetime DEFAULT NULL,
  PRIMARY KEY (`id_audit`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `auditoria_destinos`
--

LOCK TABLES `auditoria_destinos` WRITE;
/*!40000 ALTER TABLE `auditoria_destinos` DISABLE KEYS */;
INSERT INTO `auditoria_destinos` VALUES (1,11,'PruebaTest01','PruebaTest01','PruebaTest','PruebaTest','Activo','Inactivo','2026-08-30 16:54:36'),(2,11,'PruebaTest01','PruebaTest','PruebaTest','Test01','Inactivo','Inactivo','2026-08-30 16:55:20'),(3,12,'adada','adada','adad','adad','Activo','Inactivo','2026-08-31 09:52:16'),(4,13,'KajasistanDestino','KajasistanDestino01','Kajasistan','Kajasistan','Activo','Activo','2026-08-31 09:52:23'),(5,12,'adada','Cancun','adad','Mexico','Inactivo','Inactivo','2026-08-31 10:03:20');
/*!40000 ALTER TABLE `auditoria_destinos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `clientes`
--

DROP TABLE IF EXISTS `clientes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `clientes` (
  `id_cliente` int NOT NULL AUTO_INCREMENT,
  `id_persona` int NOT NULL,
  PRIMARY KEY (`id_cliente`),
  UNIQUE KEY `id_persona` (`id_persona`),
  CONSTRAINT `clientes_ibfk_1` FOREIGN KEY (`id_persona`) REFERENCES `personas` (`id_persona`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `clientes`
--

LOCK TABLES `clientes` WRITE;
/*!40000 ALTER TABLE `clientes` DISABLE KEYS */;
INSERT INTO `clientes` VALUES (1,1),(2,2),(3,3),(4,7),(5,8),(6,9),(7,10),(8,11),(9,12),(10,13);
/*!40000 ALTER TABLE `clientes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cotizaciones`
--

DROP TABLE IF EXISTS `cotizaciones`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cotizaciones` (
  `id_cotizacion` int NOT NULL AUTO_INCREMENT,
  `id_cliente` int NOT NULL,
  `id_usuario` int NOT NULL,
  `id_destino` int NOT NULL,
  `id_paquete` int NOT NULL,
  `fecha` date NOT NULL,
  `fecha_salida` date DEFAULT (curdate()),
  `fecha_regreso` date DEFAULT (curdate()),
  `dias` int NOT NULL,
  `subtotal` decimal(10,2) NOT NULL,
  `ganancia` decimal(10,2) NOT NULL,
  `iva` decimal(10,2) NOT NULL,
  `total_final` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_cotizacion`),
  KEY `id_cliente` (`id_cliente`),
  KEY `id_usuario` (`id_usuario`),
  KEY `id_destino` (`id_destino`),
  KEY `id_paquete` (`id_paquete`),
  CONSTRAINT `cotizaciones_ibfk_1` FOREIGN KEY (`id_cliente`) REFERENCES `clientes` (`id_cliente`),
  CONSTRAINT `cotizaciones_ibfk_2` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`),
  CONSTRAINT `cotizaciones_ibfk_3` FOREIGN KEY (`id_destino`) REFERENCES `destinos` (`id_destino`),
  CONSTRAINT `cotizaciones_ibfk_4` FOREIGN KEY (`id_paquete`) REFERENCES `paquetes` (`id_paquete`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cotizaciones`
--

LOCK TABLES `cotizaciones` WRITE;
/*!40000 ALTER TABLE `cotizaciones` DISABLE KEYS */;
INSERT INTO `cotizaciones` VALUES (1,2,1,2,1,'2026-08-29',NULL,NULL,2,600.00,60.00,99.00,759.00),(2,1,1,8,1,'2026-08-29','2026-08-29','2026-09-02',4,675.00,67.50,111.38,853.88),(3,3,1,4,1,'2026-08-29','2026-08-29','2026-08-31',2,60.00,15.00,11.25,86.25),(6,8,1,4,1,'2026-08-30','2026-08-31','2026-09-02',2,250.00,62.50,46.88,359.38),(7,6,1,7,1,'2026-08-30','2026-08-31','2026-09-05',5,2295.00,573.75,0.00,2868.75),(8,8,1,10,1,'2026-08-30','2026-09-03','2026-09-07',4,1510.00,151.00,249.15,1910.15),(9,1,1,4,1,'2026-08-31','2026-09-02','2026-09-03',1,22.50,5.63,4.22,32.34),(10,9,1,5,1,'2026-08-31','2026-09-07','2026-09-12',5,1470.00,367.50,275.63,2113.13),(11,3,1,5,1,'2026-08-31','2026-09-01','2026-09-03',2,520.00,52.00,85.80,657.80),(12,1,1,5,1,'2026-09-01','2026-09-02','2026-09-04',2,270.00,67.50,50.63,388.13);
/*!40000 ALTER TABLE `cotizaciones` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `destinos`
--

DROP TABLE IF EXISTS `destinos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `destinos` (
  `id_destino` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `pais` varchar(100) NOT NULL,
  `estado` varchar(20) DEFAULT 'Activo',
  PRIMARY KEY (`id_destino`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `destinos`
--

LOCK TABLES `destinos` WRITE;
/*!40000 ALTER TABLE `destinos` DISABLE KEYS */;
INSERT INTO `destinos` VALUES (1,'Galápagos','Ecuador','Activo'),(2,'Cancún','México','Activo'),(3,'Cartagena','Colombia','Inactivo'),(4,'Baños de Agua Santa','Ecuador','Activo'),(5,'Machu Picchu','Perú','Activo'),(6,'Punta Cana','República Dominicana','Activo'),(7,'Buenos Aires','Argentina','Activo'),(8,'San Andrés','Colombia','Activo'),(9,'Río de Janeiro','Brasil','Activo'),(10,'Orlando','EE.UU.','Activo'),(11,'PruebaTest','Test01','Inactivo'),(12,'Cancun','Mexico','Inactivo'),(13,'KajasistanDestino01','Kajasistan','Activo');
/*!40000 ALTER TABLE `destinos` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_auditar_destinos` AFTER UPDATE ON `destinos` FOR EACH ROW BEGIN
    INSERT INTO auditoria_destinos (id_destino, nombre_anterior, nombre_nuevo, 
        pais_anterior, pais_nuevo, estado_anterior, estado_nuevo, fecha_cambio
    )
    VALUES (OLD.id_destino, OLD.nombre, NEW.nombre, OLD.pais, NEW.pais, 
        OLD.estado, NEW.estado, NOW()
    );
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `detalles_cotizacion`
--

DROP TABLE IF EXISTS `detalles_cotizacion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalles_cotizacion` (
  `id_detalle` int NOT NULL AUTO_INCREMENT,
  `id_cotizacion` int NOT NULL,
  `id_actividad` int NOT NULL,
  `dia` int NOT NULL,
  `cantidad_personas` int NOT NULL,
  `precio_unitario` decimal(10,2) NOT NULL,
  `subtotal_fila` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_detalle`),
  KEY `id_cotizacion` (`id_cotizacion`),
  KEY `id_actividad` (`id_actividad`),
  CONSTRAINT `detalles_cotizacion_ibfk_1` FOREIGN KEY (`id_cotizacion`) REFERENCES `cotizaciones` (`id_cotizacion`) ON DELETE CASCADE,
  CONSTRAINT `detalles_cotizacion_ibfk_2` FOREIGN KEY (`id_actividad`) REFERENCES `actividades` (`id_actividad`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalles_cotizacion`
--

LOCK TABLES `detalles_cotizacion` WRITE;
/*!40000 ALTER TABLE `detalles_cotizacion` DISABLE KEYS */;
INSERT INTO `detalles_cotizacion` VALUES (1,1,6,1,1,420.00,420.00),(2,1,6,2,1,180.00,180.00),(3,2,32,1,1,290.00,290.00),(4,2,32,2,1,130.00,130.00),(5,2,32,3,3,35.00,105.00),(6,2,32,4,3,50.00,150.00),(7,3,16,1,1,45.00,45.00),(8,3,16,2,1,15.00,15.00),(9,6,14,1,2,90.00,180.00),(10,6,15,2,2,35.00,70.00),(11,7,25,1,3,510.00,1530.00),(12,7,26,2,3,75.00,225.00),(13,7,27,3,3,90.00,270.00),(14,7,28,4,3,45.00,135.00),(15,7,28,5,3,45.00,135.00),(16,8,46,1,2,225.00,450.00),(17,8,48,2,2,140.00,280.00),(18,8,49,3,2,165.00,330.00),(19,8,47,4,2,225.00,450.00),(20,9,17,1,1,22.50,22.50),(21,10,21,1,2,175.00,350.00),(22,10,23,2,2,80.00,160.00),(23,10,24,3,2,40.00,80.00),(24,10,25,4,2,220.00,440.00),(25,10,25,5,2,220.00,440.00),(26,11,21,1,2,40.00,80.00),(27,11,22,2,2,220.00,440.00),(28,12,22,1,1,220.00,220.00),(29,12,23,2,1,50.00,50.00);
/*!40000 ALTER TABLE `detalles_cotizacion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `paquetes`
--

DROP TABLE IF EXISTS `paquetes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `paquetes` (
  `id_paquete` int NOT NULL AUTO_INCREMENT,
  `nombre_paq` varchar(100) NOT NULL,
  `tipo_paquete` varchar(50) NOT NULL,
  `porcentaje_extra` decimal(5,2) NOT NULL,
  PRIMARY KEY (`id_paquete`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `paquetes`
--

LOCK TABLES `paquetes` WRITE;
/*!40000 ALTER TABLE `paquetes` DISABLE KEYS */;
INSERT INTO `paquetes` VALUES (1,'Paquete Económico','Económico',10.00),(2,'Paquete Todo Incluido','Todo Incluido',25.00);
/*!40000 ALTER TABLE `paquetes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `personas`
--

DROP TABLE IF EXISTS `personas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `personas` (
  `id_persona` int NOT NULL AUTO_INCREMENT,
  `cedula` varchar(15) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `direccion` varchar(200) DEFAULT NULL,
  `estado` varchar(20) DEFAULT 'Activo',
  PRIMARY KEY (`id_persona`),
  UNIQUE KEY `cedula` (`cedula`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `personas`
--

LOCK TABLES `personas` WRITE;
/*!40000 ALTER TABLE `personas` DISABLE KEYS */;
INSERT INTO `personas` VALUES (1,'1002003001','Carlos Andrade','carlos.andrade@email.com','0991234567','Av. Amazonas N24-12, Quito','Activo'),(2,'1002003002','María Benítez','maria.benitez@email.com','0997654321','Calle Bolívar 45, Ibarra','Activo'),(3,'1002003003','Juan Delgado','juan.delgado@email.com','0981122334','Av. España 101, Cuenca','Activo'),(4,'1002003004','Administrador Principal','admin@viajes.com','0990000001','Oficina Central','Activo'),(5,'1002003005','Sebastián Agente','sebastian@viajes.com','0990000002','Oficina Central','Activo'),(6,'1002003006','Ana Torres Agente','ana.torres@viajes.com','0990000003','Oficina Norte','Activo'),(7,'1004827943','Sebas','sebas@gmail.com','0987654321','Av. Bolivar','Inactivo'),(8,'1004567894','test02','tes02@gmail.com','09999999','Av. test02','Inactivo'),(9,'111122222','test03','tes03@gmail.com','08888888','direcciontest','Activo'),(10,'1002003000','Luis','luis@gmail.com','0987654123','av. benavides','Activo'),(11,'1710034065','asdads','fasadas','asdsadasd','asdas','Inactivo'),(12,'1003297791','Gaby Valladares','gvalladares@gmail.com','0992037736','Ibarra','Activo'),(13,'1313456780','Luisa','luisa@gmail.com','0987654324','luisa 123','Activo');
/*!40000 ALTER TABLE `personas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `id_persona` int NOT NULL,
  `usuario` varchar(50) NOT NULL,
  `contraseña` varchar(255) NOT NULL,
  `rol` varchar(50) NOT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `id_persona` (`id_persona`),
  UNIQUE KEY `usuario` (`usuario`),
  CONSTRAINT `usuarios_ibfk_1` FOREIGN KEY (`id_persona`) REFERENCES `personas` (`id_persona`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */;
INSERT INTO `usuarios` VALUES (1,4,'admin','admin123','Administrador'),(2,5,'agente','agente123','Agente de Viajes'),(3,6,'atorres','hash_agente_456','Agente de Viajes');
/*!40000 ALTER TABLE `usuarios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Temporary view structure for view `v_destinos_activos`
--

DROP TABLE IF EXISTS `v_destinos_activos`;
/*!50001 DROP VIEW IF EXISTS `v_destinos_activos`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `v_destinos_activos` AS SELECT 
 1 AS `id_destino`,
 1 AS `nombre`,
 1 AS `pais`,
 1 AS `estado`*/;
SET character_set_client = @saved_cs_client;

--
-- Dumping events for database 'cotizacionviajes3'
--

--
-- Dumping routines for database 'cotizacionviajes3'
--
/*!50003 DROP PROCEDURE IF EXISTS `sp_cambiar_estado_cliente` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_cambiar_estado_cliente`(
    IN p_id_persona INT,
    IN p_estado VARCHAR(20)
)
BEGIN
    UPDATE personas 
    SET estado = p_estado
    WHERE id_persona = p_id_persona;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_cambiar_estado_destino` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_cambiar_estado_destino`(
    IN p_id_destino INT,
    IN p_estado VARCHAR(20)
)
BEGIN
    UPDATE destinos 
    SET estado = p_estado
    WHERE id_destino = p_id_destino;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_consultar_actividades_por_destino` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_consultar_actividades_por_destino`(
    IN p_id_destino INT
)
BEGIN
    SELECT 
        id_actividad,
        nombre_actividad,
        proveedor,
        precio_unitario
    FROM actividades
    WHERE id_destino = p_id_destino;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_consultar_clientes` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_consultar_clientes`()
BEGIN
    SELECT p.id_persona, p.nombre, p.correo, p.telefono, p.cedula, p.direccion, p.estado
    FROM clientes c
    INNER JOIN personas p ON c.id_persona = p.id_persona;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_consultar_clientes_activos` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_consultar_clientes_activos`()
BEGIN
    SELECT c.id_cliente, p.cedula, p.nombre, p.correo, p.telefono, p.direccion, p.estado
    FROM clientes c
    INNER JOIN personas p ON c.id_persona = p.id_persona
    WHERE p.estado = 'Activo';
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_consultar_destinos` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_consultar_destinos`()
BEGIN
    SELECT id_destino, nombre, pais, estado 
    FROM destinos;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_consultar_destinos_activos` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_consultar_destinos_activos`()
BEGIN
    SELECT id_destino, nombre, pais, estado 
    FROM destinos 
    WHERE estado = 'Activo';
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_insertar_clientes` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_insertar_clientes`(
    IN p_cedula VARCHAR(15),
    IN p_nombre VARCHAR(100),
    IN p_correo VARCHAR(100),
    IN p_telefono VARCHAR(20),
    IN p_direccion VARCHAR(200),
    OUT p_id INT
)
BEGIN
    INSERT INTO personas (cedula, nombre, correo, telefono, direccion, estado)
    VALUES (p_cedula, p_nombre, p_correo, p_telefono, p_direccion, 'Activo');

    INSERT INTO clientes (id_persona) VALUES (LAST_INSERT_ID());
    SET p_id = LAST_INSERT_ID();
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_insertar_cotizacion` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_insertar_cotizacion`(
    IN p_id_cliente INT, IN p_id_usuario INT, IN p_id_destino INT, IN p_id_paquete INT,
    IN p_fecha DATE, IN p_fecha_salida DATE, IN p_fecha_regreso DATE, IN p_dias INT,
    IN p_subtotal DOUBLE, IN p_extra DOUBLE, IN p_iva DOUBLE, IN p_total DOUBLE,
    OUT p_id_cotizacion INT
)
BEGIN
    INSERT INTO cotizaciones (
        id_cliente, id_usuario, id_destino, id_paquete, 
        fecha, fecha_salida, fecha_regreso, dias, 
        subtotal, ganancia, iva, total_final
    ) VALUES (
        p_id_cliente, p_id_usuario, p_id_destino, p_id_paquete, 
        p_fecha, p_fecha_salida, p_fecha_regreso, p_dias, 
        p_subtotal, p_extra, p_iva, p_total
    );

    SET p_id_cotizacion = LAST_INSERT_ID();
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_insertar_destinos` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_insertar_destinos`(
    IN p_nombre VARCHAR(100),
    IN p_pais VARCHAR(100),
    OUT p_id_destino int
)
BEGIN
    INSERT INTO destinos (nombre, pais, estado)
    VALUES (p_nombre, p_pais, 'Activo');
    SET p_id_destino = LAST_INSERT_ID();
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_insertar_detalle_cotizacion` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_insertar_detalle_cotizacion`(
    IN p_id_cotizacion INT,
    IN p_id_actividad INT,
    IN p_dia INT,
    IN p_cantidad_personas INT,
    IN p_precio_unitario DOUBLE,
    IN p_subtotal_fila DOUBLE
)
BEGIN
    INSERT INTO detalles_cotizacion (
        id_cotizacion, id_actividad, dia, cantidad_personas, precio_unitario, subtotal_fila
    ) VALUES (
        p_id_cotizacion, p_id_actividad, p_dia, p_cantidad_personas, p_precio_unitario, p_subtotal_fila
    );
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_modificar_cliente` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_modificar_cliente`(
    IN p_id_persona INT,
    IN p_nombre VARCHAR(100),
    IN p_correo VARCHAR(100),
    IN p_telefono VARCHAR(20),
    IN p_cedula VARCHAR(15),
    IN p_direccion VARCHAR(200)
)
BEGIN
    UPDATE personas 
    SET nombre = p_nombre,
        correo = p_correo,
        telefono = p_telefono,
        cedula = p_cedula,
        direccion = p_direccion
    WHERE id_persona = p_id_persona;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_modificar_destino` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_modificar_destino`(
    IN p_id_destino INT,
    IN p_nombre VARCHAR(100),
    IN p_pais VARCHAR(100)
)
BEGIN
    UPDATE destinos 
    SET nombre = p_nombre,
        pais = p_pais
    WHERE id_destino = p_id_destino;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_modificar_destinos` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_modificar_destinos`(
    IN p_id_destino INT,
    IN p_nombre VARCHAR(100),
    IN p_pais VARCHAR(100)
)
BEGIN
    UPDATE destinos 
    SET nombre = p_nombre,
        pais = p_pais
    WHERE id_destino = p_id_destino;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_reporte_cotizaciones` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_reporte_cotizaciones`(
    IN p_fecha_inicio VARCHAR(10),
    IN p_fecha_fin VARCHAR(10),
    IN p_id_cliente INT,
    IN p_id_destino INT
)
BEGIN
    SELECT 
        p.nombre AS cliente_nombre,
        p.cedula,
        d.nombre AS destino_nombre,
        c.total_final AS monto_total
    FROM cotizaciones c
    INNER JOIN clientes cl ON c.id_cliente = cl.id_cliente
    INNER JOIN personas p ON cl.id_persona = p.id_persona
    INNER JOIN destinos d ON c.id_destino = d.id_destino
    WHERE (p_id_cliente = 0 OR c.id_cliente = p_id_cliente)
      AND (p_id_destino = 0 OR c.id_destino = p_id_destino)
      AND (p_fecha_inicio = '' OR p_fecha_inicio IS NULL OR c.fecha >= STR_TO_DATE(p_fecha_inicio, '%Y-%m-%d'))
      AND (p_fecha_fin = '' OR p_fecha_fin IS NULL OR c.fecha <= STR_TO_DATE(p_fecha_fin, '%Y-%m-%d'));
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_validar_usuario` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_validar_usuario`(
    IN p_usuario VARCHAR(50),
    IN p_contrasena VARCHAR(255)
)
BEGIN
    SELECT 
        id_usuario, 
        usuario, 
        rol
    FROM usuarios
    WHERE usuario = p_usuario 
      AND contraseña = p_contrasena;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Final view structure for view `v_destinos_activos`
--

/*!50001 DROP VIEW IF EXISTS `v_destinos_activos`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `v_destinos_activos` AS select `destinos`.`id_destino` AS `id_destino`,`destinos`.`nombre` AS `nombre`,`destinos`.`pais` AS `pais`,`destinos`.`estado` AS `estado` from `destinos` where (`destinos`.`estado` = 'Activo') */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-09-01 18:07:55
