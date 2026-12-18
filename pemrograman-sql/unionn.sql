CREATE DATABASE  IF NOT EXISTS `newschema` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `newschema`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: newschema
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

--
-- Table structure for table `authors`
--

DROP TABLE IF EXISTS `authors`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `authors` (
  `au_id` varchar(11) NOT NULL,
  `au_lname` varchar(40) NOT NULL,
  `au_fname` varchar(20) NOT NULL,
  `phone` char(12) DEFAULT NULL,
  `address` varchar(40) DEFAULT NULL,
  `city` varchar(20) DEFAULT NULL,
  `state` char(2) DEFAULT NULL,
  `zip` char(5) DEFAULT NULL,
  `contract` int DEFAULT NULL,
  PRIMARY KEY (`au_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `authors`
--

LOCK TABLES `authors` WRITE;
/*!40000 ALTER TABLE `authors` DISABLE KEYS */;
INSERT INTO `authors` VALUES ('A014','Martin','James','555-1014','14 Main St','Chicago','IL','60604',1),('AU001','Smith','John','555-1001','1 Main St','New York','NY','10001',1),('AU002','Harper','Peter','555-1002','2 Oak St','New York','NY','10002',1),('AU003','Lee','Irene','555-1003','3 Pine St','Boston','MA','02108',1),('AU004','Syahr','Ali','555-1004','4 Lake St','Chicago','IL','60601',1),('AU005','Lockhart','Joshua','555-1005','5 Elm St','Boston','MA','02109',1),('AU006','Star','Patrick','555-1006','6 King St','Seattle','WA','98101',1),('AU007','Brown','Kevin','555-1007','7 Queen St','Seattle','WA','98102',1),('AU008','West','Mary','555-1008','8 Park St','Los Angeles','CA','90001',1),('AU009','Lawson','Emma','555-1009','9 Hill St','Dallas','TX','75001',1),('AU010','Raven','Yola','555-1010','10 River St','Dallas','TX','75002',1),('AU011','Keller','Haland','555-1011','11 Cedar St','Chicago','IL','60602',1),('AU012','Miller','Sarah','555-1012','12 Rose St','Miami','FL','33101',1),('AU013','Doe','Diana','555-1013','13 Sun St','Austin','TX','73301',1);
/*!40000 ALTER TABLE `authors` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `publishers`
--

DROP TABLE IF EXISTS `publishers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `publishers` (
  `pub_id` char(4) NOT NULL,
  `pub_name` varchar(40) NOT NULL,
  `city` varchar(20) DEFAULT NULL,
  `state` char(2) DEFAULT NULL,
  `country` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`pub_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `publishers`
--

LOCK TABLES `publishers` WRITE;
/*!40000 ALTER TABLE `publishers` DISABLE KEYS */;
INSERT INTO `publishers` VALUES ('PB01','TechBooks','New York','NY','USA'),('PB02','Global Press','Boston','MA','USA'),('PB03','Academic House','Chicago','IL','USA'),('PB04','Digital World','Seattle','WA','USA'),('PB05','Knowledge Hub','Los Angeles','CA','USA'),('PB06','Nusantara Media','Jakarta',NULL,'Indonesia');
/*!40000 ALTER TABLE `publishers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sales`
--

DROP TABLE IF EXISTS `sales`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sales` (
  `stor_id` char(4) NOT NULL,
  `ord_num` varchar(20) NOT NULL,
  `ord_date` timestamp NULL DEFAULT NULL,
  `qty` int DEFAULT NULL,
  `payterms` varchar(12) DEFAULT NULL,
  `title_id` varchar(6) DEFAULT NULL,
  PRIMARY KEY (`ord_num`),
  KEY `fk_sales_stores` (`stor_id`),
  KEY `fk_sales_titles` (`title_id`),
  CONSTRAINT `fk_sales_stores` FOREIGN KEY (`stor_id`) REFERENCES `stores` (`stor_id`),
  CONSTRAINT `fk_sales_titles` FOREIGN KEY (`title_id`) REFERENCES `titles` (`title_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sales`
--

LOCK TABLES `sales` WRITE;
/*!40000 ALTER TABLE `sales` DISABLE KEYS */;
INSERT INTO `sales` VALUES ('S001','ORD001','2025-01-10 02:00:00',20,'Net 30','TTL001'),('S002','ORD002','2025-01-12 03:00:00',15,'Net 30','TTL002'),('S003','ORD003','2025-01-15 04:00:00',25,'Net 60','TTL003'),('S004','ORD004','2025-01-20 05:00:00',10,'Net 30','TTL004'),('S001','ORD005','2025-02-01 02:30:00',30,'Net 30','TTL005'),('S002','ORD006','2025-02-05 03:30:00',18,'Net 60','TTL006'),('S003','ORD007','2025-02-10 06:00:00',22,'Net 30','TTL007'),('S004','ORD008','2025-02-15 07:00:00',12,'Net 30','TTL008');
/*!40000 ALTER TABLE `sales` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `stores`
--

DROP TABLE IF EXISTS `stores`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `stores` (
  `stor_id` char(4) NOT NULL,
  `stor_name` varchar(40) DEFAULT NULL,
  `stor_address` varchar(40) DEFAULT NULL,
  `city` varchar(20) DEFAULT NULL,
  `state` char(2) DEFAULT NULL,
  `zip` char(5) DEFAULT NULL,
  PRIMARY KEY (`stor_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `stores`
--

LOCK TABLES `stores` WRITE;
/*!40000 ALTER TABLE `stores` DISABLE KEYS */;
INSERT INTO `stores` VALUES ('S001','Central Book Store','10 Main Road','New York','NY','10003'),('S002','Boston Book Center','20 Oak Road','Boston','MA','02110'),('S003','Chicago Books','30 Lake Road','Chicago','IL','60603'),('S004','Seattle Reads','40 Pine Road','Seattle','WA','98103');
/*!40000 ALTER TABLE `stores` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `titleauthor`
--

DROP TABLE IF EXISTS `titleauthor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `titleauthor` (
  `au_id` varchar(11) NOT NULL,
  `title_id` varchar(6) NOT NULL,
  `au_ord` int DEFAULT NULL,
  `royaltyper` int DEFAULT NULL,
  PRIMARY KEY (`au_id`,`title_id`),
  KEY `fk_titleauthor_titles` (`title_id`),
  CONSTRAINT `fk_titleauthor_authors` FOREIGN KEY (`au_id`) REFERENCES `authors` (`au_id`),
  CONSTRAINT `fk_titleauthor_titles` FOREIGN KEY (`title_id`) REFERENCES `titles` (`title_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `titleauthor`
--

LOCK TABLES `titleauthor` WRITE;
/*!40000 ALTER TABLE `titleauthor` DISABLE KEYS */;
INSERT INTO `titleauthor` VALUES ('AU001','TTL001',1,60),('AU001','TTL003',1,55),('AU001','TTL006',1,65),('AU002','TTL002',1,50),('AU002','TTL005',1,45),('AU002','TTL007',1,55),('AU003','TTL003',1,60),('AU003','TTL004',1,70),('AU004','TTL005',1,40),('AU004','TTL010',1,55),('AU005','TTL006',1,75),('AU005','TTL011',1,65),('AU006','TTL007',1,55),('AU006','TTL012',1,60),('AU007','TTL008',1,45),('AU007','TTL009',1,50),('AU008','TTL001',1,55),('AU008','TTL005',1,60),('AU009','TTL002',1,65),('AU009','TTL010',1,70),('AU010','TTL003',1,50),('AU010','TTL012',1,55),('AU011','TTL004',1,60),('AU011','TTL006',1,70),('AU012','TTL009',1,55),('AU012','TTL011',1,65);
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
  `title` varchar(80) NOT NULL,
  `type` char(12) DEFAULT NULL,
  `pub_id` char(4) DEFAULT NULL,
  `price` decimal(19,4) DEFAULT NULL,
  `advance` decimal(19,4) DEFAULT NULL,
  `royalty` int DEFAULT NULL,
  `ytd_sales` int DEFAULT NULL,
  `notes` varchar(200) DEFAULT NULL,
  `pubdate` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`title_id`),
  KEY `fk_titles_publishers` (`pub_id`),
  CONSTRAINT `fk_titles_publishers` FOREIGN KEY (`pub_id`) REFERENCES `publishers` (`pub_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `titles`
--

LOCK TABLES `titles` WRITE;
/*!40000 ALTER TABLE `titles` DISABLE KEYS */;
INSERT INTO `titles` VALUES ('TTL001','SQL Mastery','TECH','PB01',79.9900,5000.0000,20,3200,'Advanced SQL','2024-01-15 16:40:00'),('TTL002','Database Design','TECH','PB02',89.9900,6000.0000,25,2800,'Relational design','2024-02-10 03:30:30'),('TTL003','Data Analytics','DATA','PB03',95.0000,7000.0000,30,4100,'Analytics fundamentals','2024-03-05 03:40:55'),('TTL004','Python for Data','DATA','PB04',99.0000,8000.0000,30,3500,'Python analytics','2024-03-20 05:01:00'),('TTL005','Web Systems','TECH','PB01',75.0000,4500.0000,20,2100,'Web systems','2024-04-01 11:03:00'),('TTL006','AI Foundations','TECH','PB05',110.0000,9000.0000,35,5200,'AI basics','2024-04-15 11:05:10'),('TTL007','Cloud Computing','TECH','PB04',105.0000,8500.0000,30,4800,'Cloud','2024-05-01 13:03:04'),('TTL008','Marketing Data','BUS','PB06',65.0000,3000.0000,15,1900,'Marketing analytics','2024-05-10 16:10:19'),('TTL009','Mystery SQL','TECH','PB02',70.0000,4000.0000,20,1600,'Mystery','2024-06-01 11:02:19'),('TTL010','Systems Analysis','TECH','PB03',88.0000,6500.0000,25,3000,'Analysis','2024-06-15 02:59:59'),('TTL011','Advanced Python','DATA','PB05',102.0000,7500.0000,30,2700,'Python','2024-07-01 16:48:59'),('TTL012','Data Warehouse','DATA','PB06',120.0000,10000.0000,35,4500,'Warehouse','2024-07-15 04:50:59');
/*!40000 ALTER TABLE `titles` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-10-06 15:07:52
