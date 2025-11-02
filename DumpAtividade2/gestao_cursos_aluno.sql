-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: gestao_cursos
-- ------------------------------------------------------
-- Server version	8.0.42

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
-- Table structure for table `aluno`
--

DROP TABLE IF EXISTS `aluno`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `aluno` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) NOT NULL,
  `cpf` varchar(11) NOT NULL,
  `email` varchar(100) NOT NULL,
  `data_nascimento` date NOT NULL,
  `ativo` tinyint(1) NOT NULL DEFAULT '1',
  `idCurso` int NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `cpf` (`cpf`),
  KEY `idCurso` (`idCurso`),
  CONSTRAINT `aluno_ibfk_1` FOREIGN KEY (`idCurso`) REFERENCES `curso` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=73 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `aluno`
--

LOCK TABLES `aluno` WRITE;
/*!40000 ALTER TABLE `aluno` DISABLE KEYS */;
INSERT INTO `aluno` VALUES (33,'Pereira','23456789011','maria@example.com','1999-02-02',0,8),(34,'Pedro','34567890123','pedro@example.com','1998-03-03',1,11),(52,'Carlos Mendes','33344455566','carlos.mendes@example.com','1995-07-15',1,9),(53,'Daniela Costa','44455566677','daniela.costa@example.com','2001-11-08',1,8),(54,'Eduardo Lima','55566677788','eduardo.lima@example.com','1999-01-30',0,8),(55,'Fernanda Rocha','66677788899','fernanda.rocha@example.com','2002-04-19',0,9),(56,'Gustavo Neves','77788899900','gustavo.neves@example.com','1997-09-12',1,9),(57,'Helena Martins','88899900012','helena.martins@example.com','1996-02-27',1,9),(58,'Igor Almeida','99900011122','igor.almeida@example.com','2000-12-05',1,10),(59,'Gustavo Santos','11111111112','juliana.torres@example.com','1998-06-18',1,11),(60,'Kleber Souza','12312312312','kleber.souza@example.com','1995-08-01',0,10),(61,'Larissa Gomes','32132132132','larissa.gomes@example.com','2001-03-25',1,10),(62,'Marcos Aurélio','45645645645','marcos.aurelio@example.com','1994-10-10',1,11),(63,'Nathalia Ferreira','65465465465','nathalia.ferreira@example.com','1999-07-07',1,11),(64,'Otávio Nunes','78978978978','otavio.nunes@example.com','2003-02-14',0,11),(65,'Gustavo','00000000000','santosmoreiragustavo@gmail.com','2006-02-04',0,11),(66,'Gustavinho','12345654321','sant@gmail.com','2005-02-04',1,11),(67,'Pereira','23423432343','a@g.com','2004-02-02',1,8),(68,'aaa','23425643533','a@a.com','2004-02-23',1,8),(69,'aaa','12312313443','a@a.com','2002-02-02',1,8),(70,'afsdfgd','12345678900','a@a.com','2005-02-02',1,8),(71,'gua','12345678901','gu@gu.com','2002-02-02',0,8),(72,'guasdfds','43142376860','santosmo@gmail.com','2002-02-02',1,8);
/*!40000 ALTER TABLE `aluno` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-06-18 17:14:52
