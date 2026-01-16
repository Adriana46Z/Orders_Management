-- MySQL dump 10.13  Distrib 8.0.38, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: ordersman
-- ------------------------------------------------------
-- Server version	8.0.39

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
-- Table structure for table `bills`
--

DROP TABLE IF EXISTS `bills`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bills` (
  `id` int NOT NULL AUTO_INCREMENT,
  `order_id` int NOT NULL,
  `client_name` varchar(100) NOT NULL,
  `client_address` varchar(200) NOT NULL,
  `issue_date` datetime NOT NULL,
  `total_amount` decimal(10,2) NOT NULL,
  `items_json` text NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `order_id` (`order_id`),
  CONSTRAINT `bills_ibfk_1` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bills`
--

LOCK TABLES `bills` WRITE;
/*!40000 ALTER TABLE `bills` DISABLE KEYS */;
INSERT INTO `bills` VALUES (1,2,'stefi','silaghy 9','2025-05-11 00:47:34',882.00,'[{\"productId\":2,\"productName\":\"Mouse Wireless Logitech\",\"price\":120.50,\"quantity\":4,\"subtotal\":482.00},{\"productId\":5,\"productName\":\"SSD 1TB Samsung\",\"price\":400.00,\"quantity\":1,\"subtotal\":400.00}]'),(2,3,'amza','maiorescu 7','2025-05-11 00:49:24',9800.00,'[{\"productId\":3,\"productName\":\"Tastatura Mecanica RGB\",\"price\":350.00,\"quantity\":4,\"subtotal\":1400.00},{\"productId\":6,\"productName\":\"Laptop Asus VivoBook\",\"price\":2800.00,\"quantity\":3,\"subtotal\":8400.00}]'),(3,4,'marius','maiorescu 7','2025-05-11 01:11:43',2961.50,'[{\"productId\":2,\"productName\":\"Mouse Wireless Logitech\",\"price\":120.50,\"quantity\":3,\"subtotal\":361.50},{\"productId\":5,\"productName\":\"SSD 1TB Samsung\",\"price\":400.00,\"quantity\":5,\"subtotal\":2000.00},{\"productId\":7,\"productName\":\"Hard disk\",\"price\":300.00,\"quantity\":2,\"subtotal\":600.00}]'),(4,5,'terry','memorandumului 15','2025-05-11 01:26:11',3720.00,'[{\"productId\":3,\"productName\":\"Tastatura Mecanica RGB\",\"price\":350.00,\"quantity\":2,\"subtotal\":700.00},{\"productId\":6,\"productName\":\"Laptop Asus VivoBook\",\"price\":2800.00,\"quantity\":1,\"subtotal\":2800.00},{\"productId\":8,\"productName\":\"Adaptor USB-C\",\"price\":55.00,\"quantity\":4,\"subtotal\":220.00}]'),(5,6,'ovidiu','observatorului 1','2025-05-11 02:26:16',3150.00,'[{\"productId\":3,\"productName\":\"Tastatura Mecanica RGB\",\"price\":350.00,\"quantity\":1,\"subtotal\":350.00},{\"productId\":6,\"productName\":\"Laptop Asus VivoBook\",\"price\":2800.00,\"quantity\":1,\"subtotal\":2800.00}]'),(6,7,'marius','maiorescu 7','2025-05-12 20:30:30',9300.00,'[{\"productId\":1,\"productName\":\"Laptop HP EliteBook\",\"price\":4500.00,\"quantity\":2,\"subtotal\":9000.00},{\"productId\":7,\"productName\":\"Hard disk\",\"price\":300.00,\"quantity\":1,\"subtotal\":300.00}]'),(7,8,'marcel','libertatii 17','2025-05-16 15:05:24',2550.00,'[{\"productId\":3,\"productName\":\"Tastatura Mecanica RGB\",\"price\":350.00,\"quantity\":1,\"subtotal\":350.00},{\"productId\":9,\"productName\":\"Tastatura Qwerty\",\"price\":550.00,\"quantity\":4,\"subtotal\":2200.00}]'),(8,9,'rick ','aviatorilor 78A','2025-05-16 15:51:35',11050.00,'[{\"productId\":1,\"productName\":\"Laptop HP EliteBook\",\"price\":4500.00,\"quantity\":2,\"subtotal\":9000.00},{\"productId\":3,\"productName\":\"Tastatura Mecanica RGB\",\"price\":350.00,\"quantity\":2,\"subtotal\":700.00},{\"productId\":10,\"productName\":\"Boxa portabila\",\"price\":450.00,\"quantity\":3,\"subtotal\":1350.00}]'),(9,10,'perry','nicolae vladutiu','2025-05-16 16:31:34',3982.00,'[{\"productId\":2,\"productName\":\"Mouse Wireless Logitech\",\"price\":120.50,\"quantity\":4,\"subtotal\":482.00},{\"productId\":5,\"productName\":\"SSD 1TB Samsung\",\"price\":400.00,\"quantity\":5,\"subtotal\":2000.00},{\"productId\":7,\"productName\":\"Hard disk\",\"price\":300.00,\"quantity\":5,\"subtotal\":1500.00}]'),(10,11,'petru','zambilei 67','2025-05-16 19:20:55',1600.00,'[{\"productId\":5,\"productName\":\"SSD 1TB Samsung\",\"price\":400.00,\"quantity\":3,\"subtotal\":1200.00},{\"productId\":11,\"productName\":\"Incarcator wireless\",\"price\":400.00,\"quantity\":1,\"subtotal\":400.00}]'),(11,12,'petru','zambilei 67','2025-05-16 19:49:03',1300.00,'[{\"productId\":10,\"productName\":\"Boxa portabila\",\"price\":450.00,\"quantity\":2,\"subtotal\":900.00},{\"productId\":11,\"productName\":\"Incarcator wireless\",\"price\":400.00,\"quantity\":1,\"subtotal\":400.00}]'),(12,13,'paul','laminoristilor 78','2025-05-17 00:10:07',9910.00,'[{\"productId\":8,\"productName\":\"Adaptor USB-C\",\"price\":55.00,\"quantity\":2,\"subtotal\":110.00},{\"productId\":14,\"productName\":\"Iphone 15 Pro Max\",\"price\":6000.00,\"quantity\":1,\"subtotal\":6000.00},{\"productId\":15,\"productName\":\"Ipad Pro \",\"price\":3800.00,\"quantity\":1,\"subtotal\":3800.00}]'),(13,14,'rick ','aviatorilor 78A','2025-05-19 15:13:29',9600.00,'[{\"productId\":6,\"productName\":\"Laptop Asus VivoBook\",\"price\":2800.00,\"quantity\":3,\"subtotal\":8400.00},{\"productId\":11,\"productName\":\"Incarcator wireless\",\"price\":400.00,\"quantity\":3,\"subtotal\":1200.00}]'),(14,15,'paul','laminoristilor 78','2025-05-19 15:19:00',8100.00,'[{\"productId\":5,\"productName\":\"SSD 1TB Samsung\",\"price\":400.00,\"quantity\":3,\"subtotal\":1200.00},{\"productId\":10,\"productName\":\"Boxa portabila\",\"price\":450.00,\"quantity\":2,\"subtotal\":900.00},{\"productId\":14,\"productName\":\"Iphone 15 Pro Max\",\"price\":6000.00,\"quantity\":1,\"subtotal\":6000.00}]'),(15,16,'rick ','aviatorilor 78A','2025-05-19 16:05:44',2150.00,'[{\"productId\":5,\"productName\":\"SSD 1TB Samsung\",\"price\":400.00,\"quantity\":2,\"subtotal\":800.00},{\"productId\":10,\"productName\":\"Boxa portabila\",\"price\":450.00,\"quantity\":3,\"subtotal\":1350.00}]');
/*!40000 ALTER TABLE `bills` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-19 17:47:21
