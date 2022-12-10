-- MariaDB dump 10.19  Distrib 10.4.25-MariaDB, for Win64 (AMD64)
--
-- Host: localhost    Database: dbcoa
-- ------------------------------------------------------
-- Server version	10.4.25-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `dbcoa`
--

/*!40000 DROP DATABASE IF EXISTS `dbcoa`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `dbcoa` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `dbcoa`;

--
-- Table structure for table `tbl_supplies`
--

DROP TABLE IF EXISTS `tbl_supplies`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `tbl_supplies` (
  `item_id` int(255) NOT NULL AUTO_INCREMENT,
  `item` varchar(100) NOT NULL,
  `unit` varchar(100) NOT NULL,
  `qty_added` int(255) NOT NULL,
  `qty_consumed` int(255) NOT NULL,
  `qty_remaining` int(255) NOT NULL,
  PRIMARY KEY (`item_id`)
) ENGINE=InnoDB AUTO_INCREMENT=130 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tbl_supplies`
--

LOCK TABLES `tbl_supplies` WRITE;
/*!40000 ALTER TABLE `tbl_supplies` DISABLE KEYS */;
INSERT INTO `tbl_supplies` VALUES (1,'Bond Paper, long, 70 GSM','reams',0,3,38),(2,'Bond Paper, short, 70 GSM','ream',0,0,38),(3,'Bond Paper, A4','ream',0,0,5),(4,'Envelope Brown (Long)','pc',0,0,81),(5,'Envelope Brown (Short)','pc',0,0,30),(6,'Expanding Enveloper w/ garter','pc',0,0,46),(7,'Folder (Long)','pc',0,7,110),(8,'Folder (Short)','pc',0,0,6),(9,'Folder Green, short','pc',0,0,20),(10,'Folder Green, long','pc',0,0,50),(11,'Pressboard Expanding Folder,Long (Orange)','pc',0,0,55),(12,'Pressboard Expanding Folder,Long (Yellow)','pc',0,0,50),(13,'Pressboard Expanding Folder,Long (Green)','pc',0,0,50),(14,'Pressboard Expanding Folder,Long (Blue)','pc',0,0,54),(15,'Record Book 500pp blue(big)','pc',0,0,20),(16,'CD Rewriteable','pc',0,0,44),(17,'Mouse for Computer','pc',0,0,1),(18,'Calculator ACDC 12 digits (black)','pc',0,0,1),(19,'Extension wire(HD 4 socket 10m)','pc',0,0,0),(20,'Sticky Notes','pc',0,0,28),(21,'Sign Pen 5mm blue','pc',0,0,5),(22,'Sign Pen 7mm / 0.5 mm black','pc',0,0,17),(23,'Scotch Tape 1\"','pc',0,0,18),(24,'Ring Binder element 2 inches (flat)','pc',0,0,42),(25,'Ring Binder element 1 inch (flat)','pc',0,0,20),(26,'Ring Binder element 1/2\" round','pc',10,0,40),(27,'Ring Binder element 1/4\" round','pc',10,0,70),(28,'Toner(Photocopy Machine-Gestetner)','pc',0,0,0),(29,'Colored Paper','pack',0,0,5),(30,'Binder Clip 2','box',0,0,26),(31,'Cartridge (TN 1000)','pc',0,0,3),(32,'Ballpen, ordinary (black)','pc',0,0,91),(33,'Permanent Marker (refillable)','pc',0,0,7),(34,'Sticker Paper','pack',0,0,11),(35,'Battery AAA','pair',0,0,19),(36,'Battery AA','pair',0,1,9),(37,'PVC Cover (216 mm*330 mm) /Acetate synsetized film','pc',0,0,154),(38,'Tissue Paper 3 ply','roll',0,1,39),(39,'Chamois','pc',0,0,0),(40,'Shoe Lace','roll',5,0,8),(41,'Straw','roll',3,0,3),(42,'Alcohol (70% isopropyl 500 ml)','bottle',0,0,0),(43,'Alcohol (70% isopropyl 1 gallon)','gallon',0,0,3),(44,'Garbage bag, black, plastic, big','pc',0,0,0),(45,'Garbage bag, black, plastic, small','pc',10,0,10),(46,'Garbage bag, black, plastic, medium','pc',0,0,14),(47,'Empty Sacks (white-large)','pc',20,0,80),(48,'Glass Cleaner','bottle',0,0,9),(49,'Anti-bacterial Hand Soap','bottle',0,0,11),(50,'Laundry Detergent(1320 ml)','pack',0,0,9),(51,'Dishwashing Liquid (250 ml)','bottle',0,1,13),(52,'Toilet Bowl Cleaner','bottle',0,0,11),(53,'Bleaching Liquid','bottle',0,0,5),(54,'Epson 664 Magenta','bottle',0,0,9),(55,'Epson 664 Cyan','bottle',0,0,8),(56,'Epson 664 Yellow','bottle',0,0,9),(57,'Epson 664 Black','bottle',0,0,9),(58,'Epson 003 Cyan','bottle',4,2,5),(59,'Epson 003 Yellow','bottle',4,2,4),(60,'Epson 003 Black','bottle',20,2,38),(61,'Epson 003 Magenta','bottle',4,2,5),(62,'Ink Refill 003 Cyan','bottle',0,0,22),(63,'Ink Refill 003 Yellow','bottle',0,0,38),(64,'Ink Refill 003 Black','bottle',0,0,18),(65,'Ink Refill 003 Magenta','bottle',0,0,8),(66,'Brother BTD60BK #7500 Black','bottle',10,0,18),(67,'Brother BT # 5000 Cyan','bottle',0,0,10),(68,'Brother BT # 5000 Magenta','bottle',0,0,10),(69,'Brother BT # 5000 Yellow','bottle',0,0,10),(70,'Mailing Envelope long','pc',0,0,96),(71,'Record Book 200pp','pc',0,0,16),(72,'Ballpen, red','pc',0,0,56),(73,'Glue(White)','pc',0,0,3),(74,'Glue(Clear)','pc',0,0,4),(75,'Pencil','pc',0,0,46),(76,'Binder Clip 1 inch','box',0,0,22),(77,'Binder Clip 32 mm','box',0,0,5),(78,'Rubber Band(Big)','box',0,0,5),(79,'Fastener','box',0,0,17),(80,'Index Tabs(Purple)','box',0,0,11),(81,'Index Tabs(Green)','box',0,0,12),(82,'Index Tabs(Red)','box',0,0,1),(83,'Index Tabs(Blue)','box',0,0,5),(84,'Index Tabs(Assorted)','pack',0,0,1),(85,'Refill Ink(Black)','bottle',0,0,8),(86,'Staple Wire','box',0,0,7),(87,'Staple Wire,heavy duty 23/20','box',0,0,10),(88,'Stamp Pad','box',0,0,1),(89,'Glue Stick','pc',0,0,25),(90,'Correction Pen','pc',0,0,3),(91,'Highlighter','pc',0,0,9),(92,'Permanent marker(blue)','pc',0,0,0),(93,'Duct Tape(Blue)','roll',0,0,1),(94,'Packaging Tape','roll',5,0,10),(95,'Masking Tape','roll',0,0,10),(96,'Cutter Blade(Big)','dispenser',0,0,3),(97,'Cutter Blade(Small)','dispenser',0,0,5),(98,'Stamp Pad Ink(assorted)','bottle',0,0,11),(99,'Rubber Band(small)','box',0,0,8),(100,'Pin','box',0,0,6),(101,'Scissor','pc',0,0,8),(102,'Paper Clip(Big)','box',0,0,43),(103,'Paper Clip(small)','box',0,0,18),(104,'Typewriter Ribbon','roll',0,0,1),(105,'Ribbon Cartridge','box',0,0,2),(106,'Ink Film','box',0,0,1),(107,'Correction Tape','pc',0,0,15),(108,'Morocco Folder(Blue)','pc',0,0,30),(109,'Green Cardboard(for bundle compiling)','pc',0,0,8),(110,'Yellow Paper','pad',0,0,0),(111,'Insect Spray','pc',0,0,11),(112,'Scotch Brite','pc',0,0,1),(113,'Rug','pc',0,0,9),(114,'Albatros','pc',0,0,0),(115,'Morocco Folder(Green)','pc',0,0,30),(116,'Folder(Green, short)','pc',0,0,30),(117,'Face Mask','box',0,0,0),(118,'Latex Gloves','box',0,0,3),(119,'85 A Cartridge','box',0,0,2),(120,'Photopaper','packs',0,0,1),(121,'Ruler','packs',0,0,4),(122,'Laminating Plastic (thick, 8.5 in x 13 in)','piece',50,3,47),(123,'Paper Plates','pack',10,0,10),(124,'Disposable Spoon and Fork','pack',30,0,30);
/*!40000 ALTER TABLE `tbl_supplies` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tbl_transaction`
--

DROP TABLE IF EXISTS `tbl_transaction`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `tbl_transaction` (
  `row_id` int(11) NOT NULL AUTO_INCREMENT,
  `trans_id` int(255) NOT NULL,
  `item_id` int(255) NOT NULL,
  `item` varchar(100) DEFAULT NULL,
  `unit` varchar(20) NOT NULL,
  `action` varchar(20) NOT NULL,
  `quantity` int(255) NOT NULL,
  `day` int(20) NOT NULL,
  `month` int(11) NOT NULL,
  `year` int(11) NOT NULL,
  `entity` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`row_id`)
) ENGINE=InnoDB AUTO_INCREMENT=219 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tbl_transaction`
--

LOCK TABLES `tbl_transaction` WRITE;
/*!40000 ALTER TABLE `tbl_transaction` DISABLE KEYS */;
INSERT INTO `tbl_transaction` VALUES (184,2,1,'Bond Paper, long, 70 GSM','reams','Consume',2,28,11,2022,''),(185,3,7,'Folder (Long)','pc','Consume',7,29,11,2022,'Mariel'),(186,4,1,'Bond Paper, long, 70 GSM','reams','Consume',1,29,11,2022,''),(192,7,26,'Ring Binder element 1/2\" round','pc','Add',10,1,12,2022,'Bezy L General Merchandise'),(193,7,27,'Ring Binder element 1/4\" round','pc','Add',10,1,12,2022,'Bezy L General Merchandise'),(194,7,40,'Shoe Lace','roll','Add',5,1,12,2022,'Bezy L General Merchandise'),(195,7,41,'Straw','roll','Add',3,1,12,2022,'Bezy L General Merchandise'),(196,7,45,'Garbage bag, black, plastic, small','pc','Add',10,1,12,2022,'Bezy L General Merchandise'),(197,7,47,'Empty Sacks (white-large)','pc','Add',20,1,12,2022,'Bezy L General Merchandise'),(198,7,58,'Epson 003 Cyan','bottle','Add',4,1,12,2022,'Bezy L General Merchandise'),(199,7,59,'Epson 003 Yellow','bottle','Add',4,1,12,2022,'Bezy L General Merchandise'),(200,7,60,'Epson 003 Black','bottle','Add',20,1,12,2022,'Bezy L General Merchandise'),(201,7,61,'Epson 003 Magenta','bottle','Add',4,1,12,2022,'Bezy L General Merchandise'),(202,7,66,'Brother BTD60BK #7500 Black','bottle','Add',10,1,12,2022,'Bezy L General Merchandise'),(203,7,94,'Packaging Tape','roll','Add',5,1,12,2022,'Bezy L General Merchandise'),(208,8,122,'Laminating Plastic (thick, 8.5 in x 13 in)','piece','Add',50,1,12,2022,'Bezy L General Merchandise'),(209,8,123,'Paper Plates','pack','Add',11,1,12,2022,'Bezy L General Merchandise'),(210,8,124,'Disposable Spoon and Fork','pack','Add',30,1,12,2022,'Bezy L General Merchandise'),(211,9,122,'Laminating Plastic (thick, 8.5 in x 13 in)','piece','Consume',3,1,12,2022,'Johnson, Philip'),(212,10,58,'Epson 003 Cyan','bottle','Consume',1,1,12,2022,'Philip'),(213,10,59,'Epson 003 Yellow','bottle','Consume',1,1,12,2022,'Philip'),(214,10,60,'Epson 003 Black','bottle','Consume',1,1,12,2022,'Philip'),(215,10,61,'Epson 003 Magenta','bottle','Consume',1,1,12,2022,'Philip'),(216,11,51,'Dishwashing Liquid (250 ml)','bottle','Consume',1,5,12,2022,'Philip'),(217,12,38,'Tissue Paper 3 ply','roll','Consume',1,5,12,2022,'Philip'),(218,13,36,'Battery AA','pair','Consume',1,6,12,2022,'Ma\'am Carol');
/*!40000 ALTER TABLE `tbl_transaction` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tbl_unit`
--

DROP TABLE IF EXISTS `tbl_unit`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `tbl_unit` (
  `unit` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tbl_unit`
--

LOCK TABLES `tbl_unit` WRITE;
/*!40000 ALTER TABLE `tbl_unit` DISABLE KEYS */;
INSERT INTO `tbl_unit` VALUES ('bottle'),('box'),('cartridge'),('dispenser'),('gallon'),('pack'),('pad'),('piece'),('ream'),('roll'),('lot'),('pair');
/*!40000 ALTER TABLE `tbl_unit` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2022-12-10  4:59:32
