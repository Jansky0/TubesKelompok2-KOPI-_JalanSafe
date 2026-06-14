-- MariaDB dump 10.19  Distrib 10.4.32-MariaDB, for Linux (x86_64)
--
-- Host: localhost    Database: db_jalansafe
-- ------------------------------------------------------
-- Server version	10.4.32-MariaDB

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

CREATE DATABASE IF NOT EXISTS `db_jalansafe`;
USE `db_jalansafe`;

--
-- Table structure for table `warga`
--
DROP TABLE IF EXISTS `warga`;
CREATE TABLE `warga` (
  `nik` varchar(16) NOT NULL,
  `total_poin` int(11) DEFAULT 0,
  PRIMARY KEY (`nik`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

LOCK TABLES `warga` WRITE;
INSERT INTO `warga` VALUES ('3273010203040001',10),('3273010203041234',0),('3273010203208869',0),('3273010203044569',0),('3273010203056955',0);
UNLOCK TABLES;

--
-- Table structure for table `admin`
--
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

LOCK TABLES `admin` WRITE;
INSERT INTO `admin` VALUES (1,'admin','admin');
UNLOCK TABLES;

--
-- Table structure for table `kontraktor`
--
DROP TABLE IF EXISTS `kontraktor`;
CREATE TABLE `kontraktor` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `nama_perusahaan` varchar(100) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

LOCK TABLES `kontraktor` WRITE;
INSERT INTO `kontraktor` VALUES (1,'PT. Jaya Abadi','jaya','jaya123'),(2,'PT. Pembangunan Utama','pembangunan','pem123');
UNLOCK TABLES;

--
-- Table structure for table `laporan`
--
DROP TABLE IF EXISTS `laporan`;
CREATE TABLE `laporan` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `nik` varchar(16) NOT NULL,
  `jalan` varchar(255) NOT NULL,
  `deskripsi` text NOT NULL,
  `status` varchar(50) DEFAULT 'Menunggu Verifikasi',
  `tanggal` timestamp NOT NULL DEFAULT current_timestamp(),
  `id_kontraktor` int(11) DEFAULT NULL,
  `estimasi_hari` int(11) DEFAULT NULL,
  `catatan_kontraktor` text DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `nik` (`nik`),
  KEY `id_kontraktor` (`id_kontraktor`),
  CONSTRAINT `laporan_ibfk_1` FOREIGN KEY (`nik`) REFERENCES `warga` (`nik`) ON DELETE CASCADE,
  CONSTRAINT `fk_laporan_kontraktor` FOREIGN KEY (`id_kontraktor`) REFERENCES `kontraktor` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

LOCK TABLES `laporan` WRITE;
INSERT INTO `laporan` VALUES (1,'3273010203040001','Jl. Raya Pahlawan No. 4','Lubang jalan besar kedalaman 15cm membahayakan pengendara motor.','Menunggu Verifikasi','2026-06-03 16:28:03',NULL,NULL,NULL);
UNLOCK TABLES;

/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;
/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
