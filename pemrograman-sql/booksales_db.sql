-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: db_booksales
-- ------------------------------------------------------
-- Server version	8.0.46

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

CREATE DATABASE IF NOT EXISTS db_booksales;
USE db_booksales;

--
-- Table structure for table `author`
--

DROP TABLE IF EXISTS `author`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `author` (
  `author_id` varchar(11) NOT NULL,
  `first_name` varchar(20) DEFAULT NULL,
  `last_name` varchar(40) DEFAULT NULL,
  `city` varchar(20) DEFAULT NULL,
  `state` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`author_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `author`
--

LOCK TABLES `author` WRITE;
/*!40000 ALTER TABLE `author` DISABLE KEYS */;
INSERT INTO `author` VALUES ('A001','Andi','Pratama','Malang','Jawa Timur'),('A002','Bunga','Lestari','Jakarta','Jakarta'),('A003','Citra','Permata','Bandung','Jawa Barat'),('A004','Dimas','Saputra','Yogyakarta','DIY Yogyakarta'),('A005','Eka','Wibowo','Surabaya','Jawa Timur'),('A006','Fajar','Nugraha','Malang','Jawa Timur'),('A007','Gita','Anindya','Jakarta','Jakarta'),('A008','Hana','Putri','Semarang','Jawa Tengah'),('A009','Intan','Permata','Malang','Jawa Timur'),('A010','Rehan','Abiyu','Bekasi','Jawa Barat');
/*!40000 ALTER TABLE `author` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `publisher`
--

DROP TABLE IF EXISTS `publisher`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `publisher` (
  `publisher_id` char(4) NOT NULL,
  `publisher_name` varchar(40) DEFAULT NULL,
  `city` varchar(20) DEFAULT NULL,
  `country` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`publisher_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `publisher`
--

LOCK TABLES `publisher` WRITE;
/*!40000 ALTER TABLE `publisher` DISABLE KEYS */;
INSERT INTO `publisher` VALUES ('P001','Nusantara Press','Jakarta','Indonesia'),('P002','Cendekia Media','Bandung','Indonesia'),('P003','Global Knowledge','Singapore','Singapore'),('P004','Literasi Mandiri','Yogyakarta','Indonesia'),('P005','Pustaka Digital','Surabaya','Indonesia'),('P006','Akademika Baru','Malang','Indonesia');
/*!40000 ALTER TABLE `publisher` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sales`
--

DROP TABLE IF EXISTS `sales`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sales` (
  `sale_id` int NOT NULL,
  `store_id` char(4) DEFAULT NULL,
  `order_date` date DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  `title_id` varchar(6) DEFAULT NULL,
  PRIMARY KEY (`sale_id`),
  KEY `store_id` (`store_id`),
  KEY `title_id` (`title_id`),
  CONSTRAINT `sales_ibfk_1` FOREIGN KEY (`store_id`) REFERENCES `stores` (`store_id`),
  CONSTRAINT `sales_ibfk_2` FOREIGN KEY (`title_id`) REFERENCES `titles` (`title_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sales`
--

LOCK TABLES `sales` WRITE;
/*!40000 ALTER TABLE `sales` DISABLE KEYS */;
INSERT INTO `sales` VALUES (1001,'S001','2026-01-05',5,'T001'),(1002,'S001','2026-01-08',3,'T002'),(1003,'S001','2026-01-12',7,'T004'),(1004,'S001','2026-02-02',2,'T011'),(1005,'S001','2026-02-10',4,'T005'),(1006,'S002','2026-01-06',6,'T003'),(1007,'S002','2026-01-15',2,'T004'),(1008,'S002','2026-02-03',5,'T009'),(1009,'S002','2026-02-14',3,'T010'),(1010,'S003','2026-01-09',4,'T002'),(1011,'S003','2026-01-20',8,'T006'),(1012,'S003','2026-02-05',2,'T013'),(1013,'S003','2026-02-18',6,'T008'),(1014,'S004','2026-01-11',3,'T007'),(1015,'S004','2026-01-25',5,'T008'),(1016,'S004','2026-02-07',4,'T015');
/*!40000 ALTER TABLE `sales` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `stores`
--

DROP TABLE IF EXISTS `stores`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `stores` (
  `store_id` char(4) NOT NULL,
  `store_name` varchar(40) DEFAULT NULL,
  `store_address` varchar(40) DEFAULT NULL,
  `city` varchar(20) DEFAULT NULL,
  `state` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`store_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `stores`
--

LOCK TABLES `stores` WRITE;
/*!40000 ALTER TABLE `stores` DISABLE KEYS */;
INSERT INTO `stores` VALUES ('S001','Toko Buku Merdeka','Jl. Merdeka No. 10','Malang','Jawa Timur'),('S002','Pustaka Cerdas','Jl. Asia Afrika No. 5','Bandung','Jawa Barat'),('S003','Buku Kita','Jl. Sudirman No. 20','Jakarta','Jakarta'),('S004','Literasi Corner','Jl. Malioboro No. 8','Yogyakarta','DIY Yogyakarta'),('S005','Toko Buku Pelangi','Jl. Diponegoro No. 12','Semarang','Jawa Tengah');
/*!40000 ALTER TABLE `stores` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `titleauthor`
--

DROP TABLE IF EXISTS `titleauthor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `titleauthor` (
  `author_id` varchar(11) NOT NULL,
  `title_id` varchar(6) NOT NULL,
  PRIMARY KEY (`author_id`,`title_id`),
  KEY `title_id` (`title_id`),
  CONSTRAINT `titleauthor_ibfk_1` FOREIGN KEY (`author_id`) REFERENCES `author` (`author_id`),
  CONSTRAINT `titleauthor_ibfk_2` FOREIGN KEY (`title_id`) REFERENCES `titles` (`title_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `titleauthor`
--

LOCK TABLES `titleauthor` WRITE;
/*!40000 ALTER TABLE `titleauthor` DISABLE KEYS */;
INSERT INTO `titleauthor` VALUES ('A001','T001'),('A006','T001'),('A001','T002'),('A007','T002'),('A002','T003'),('A002','T004'),('A006','T004'),('A003','T005'),('A003','T006'),('A008','T006'),('A004','T007'),('A004','T008'),('A005','T009'),('A005','T010'),('A001','T011'),('A003','T012'),('A007','T013'),('A005','T014'),('A008','T015');
/*!40000 ALTER TABLE `titleauthor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `titles`
--

DROP TABLE IF EXISTS `titles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `titles` (
  `title_id` varchar(6) NOT NULL,
  `title` varchar(80) DEFAULT NULL,
  `type` varchar(12) DEFAULT NULL,
  `price` decimal(10,2) DEFAULT NULL,
  `publisher_id` char(4) DEFAULT NULL,
  PRIMARY KEY (`title_id`),
  KEY `publisher_id` (`publisher_id`),
  CONSTRAINT `titles_ibfk_1` FOREIGN KEY (`publisher_id`) REFERENCES `publisher` (`publisher_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `titles`
--

LOCK TABLES `titles` WRITE;
/*!40000 ALTER TABLE `titles` DISABLE KEYS */;
INSERT INTO `titles` VALUES ('T001','Dasar Pemrograman SQL','technology',85000.00,'P001'),('T002','SQL untuk Analisis Data','technology',120000.00,'P001'),('T003','Pemrograman Web Modern','technology',150000.00,'P002'),('T004','Pengantar Basis Data','technology',95000.00,'P002'),('T005','Statistika Praktis','education',75000.00,'P002'),('T006','Metode Penelitian','education',110000.00,'P002'),('T007','Manajemen Proyek','business',130000.00,'P003'),('T008','Kewirausahaan Digital','business',160000.00,'P003'),('T009','Desain Antarmuka','design',90000.00,'P005'),('T010','Pengalaman Pengguna','design',140000.00,'P005'),('T011','Python untuk Pemula','technology',100000.00,'P001'),('T012','Komunikasi Profesional','education',65000.00,'P001'),('T013','Strategi Bisnis','business',180000.00,'P001'),('T014','Ilustrasi Digital','design',115000.00,'P006'),('T015','Pengantar Ekonomi','education',80000.00,'P004');
/*!40000 ALTER TABLE `titles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'db_booksales'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-10-13 13:57:37
