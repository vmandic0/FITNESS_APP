-- MariaDB dump 10.19  Distrib 10.4.28-MariaDB, for osx10.10 (x86_64)
--
-- Host: localhost    Database: SEMINARSKIPS
-- ------------------------------------------------------
-- Server version	10.4.28-MariaDB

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
-- Table structure for table `CiljKorisnika`
--

DROP TABLE IF EXISTS `CiljKorisnika`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `CiljKorisnika` (
  `idCiljKorisnika` int(11) NOT NULL AUTO_INCREMENT,
  `NazivCilja` varchar(50) NOT NULL,
  `OpisCilja` varchar(200) NOT NULL,
  PRIMARY KEY (`idCiljKorisnika`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `CiljKorisnika`
--

LOCK TABLES `CiljKorisnika` WRITE;
/*!40000 ALTER TABLE `CiljKorisnika` DISABLE KEYS */;
INSERT INTO `CiljKorisnika` VALUES (1,'Hipertrofija','Povećanje mišićne mase uz kontrolisani višak kalorija.'),(2,'Gubitak masti','Smanjenje procenta masti uz očuvanje mišićne mase.');
/*!40000 ALTER TABLE `CiljKorisnika` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `DnevneKalorije`
--

DROP TABLE IF EXISTS `DnevneKalorije`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `DnevneKalorije` (
  `idDnevneKalorije` int(11) NOT NULL AUTO_INCREMENT,
  `PreporuceniUnos` int(11) NOT NULL CHECK (`PreporuceniUnos` between 1000 and 5000),
  `Makronutrijenti` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`idDnevneKalorije`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `DnevneKalorije`
--

LOCK TABLES `DnevneKalorije` WRITE;
/*!40000 ALTER TABLE `DnevneKalorije` DISABLE KEYS */;
INSERT INTO `DnevneKalorije` VALUES (1,2500,'P:180g, UH:300g, M:70g'),(2,1800,'P:200g, UH:100g, M:60g');
/*!40000 ALTER TABLE `DnevneKalorije` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER trg_kalorije_bmi
BEFORE INSERT ON DnevneKalorije
FOR EACH ROW
BEGIN
    DECLARE v_bmi INT;
    
    -- Tražimo BMI korisnika preko povezanih tabela (Plan -> PlanTreninga -> PlanIshrane)
    SELECT k.BMI INTO v_bmi
    FROM Korisnik k
    JOIN Plan p ON k.idKorisnika = p.idKorisnika
    JOIN PlanTreninga pt ON p.idPlan = pt.idPlan
    JOIN PlanIshrane pi ON pt.idPlan = pi.idPlan AND pt.idPlanTreninga = pi.idPlanTreninga
    WHERE pi.idDnevneKalorije = NEW.idDnevneKalorije
    LIMIT 1;

    -- Provera opsega na osnovu BMI vrednosti
    IF v_bmi IS NOT NULL THEN
        IF v_bmi < 18.5 AND (NEW.PreporuceniUnos < 2500 OR NEW.PreporuceniUnos > 3500) THEN
            SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Za BMI < 18.5 unos mora biti 2500-3500 kcal.';
        ELSEIF (v_bmi >= 18.5 AND v_bmi < 25) AND (NEW.PreporuceniUnos < 2000 OR NEW.PreporuceniUnos > 3000) THEN
            SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Za normalan BMI unos mora biti 2000-3000 kcal.';
        ELSEIF (v_bmi >= 25 AND v_bmi < 30) AND (NEW.PreporuceniUnos < 1500 OR NEW.PreporuceniUnos > 2500) THEN
            SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Za BMI 25-30 unos mora biti 1500-2500 kcal.';
        ELSEIF v_bmi >= 30 AND (NEW.PreporuceniUnos < 1200 OR NEW.PreporuceniUnos > 2000) THEN
            SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Za BMI >= 30 unos mora biti 1200-2000 kcal.';
        END IF;
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `Korisnik`
--

DROP TABLE IF EXISTS `Korisnik`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `Korisnik` (
  `idKorisnika` int(11) NOT NULL AUTO_INCREMENT,
  `Ime` varchar(50) NOT NULL,
  `Prezime` varchar(50) NOT NULL,
  `Tezina` decimal(5,2) DEFAULT NULL CHECK (`Tezina` > 0 and `Tezina` < 300),
  `Visina` int(11) DEFAULT NULL CHECK (`Visina` > 0 and `Visina` < 250),
  `DatumRodjenja` date DEFAULT NULL,
  `BMI` decimal(5,2) DEFAULT NULL,
  `idCiljKorisnika` int(11) DEFAULT NULL,
  `Email` varchar(50) NOT NULL,
  `Password` varchar(50) NOT NULL,
  PRIMARY KEY (`idKorisnika`),
  KEY `idCiljKorisnika` (`idCiljKorisnika`),
  CONSTRAINT `korisnik_ibfk_1` FOREIGN KEY (`idCiljKorisnika`) REFERENCES `CiljKorisnika` (`idCiljKorisnika`) ON UPDATE CASCADE,
  CONSTRAINT `chk_bmi_opseg` CHECK (`BMI` >= 10.0 and `BMI` <= 60.0)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Korisnik`
--

LOCK TABLES `Korisnik` WRITE;
/*!40000 ALTER TABLE `Korisnik` DISABLE KEYS */;
INSERT INTO `Korisnik` VALUES (1,'Vuk','Mandić',96.50,176,'2004-12-19',31.15,1,'v.mandic04@gmail.com','Vuk1912'),(9,'Milan','Milanovic',120.00,210,'2002-12-12',27.21,1,'milan@milanovic.com','milan123'),(12,'Sima','Simic',75.00,180,'2001-12-12',23.15,1,'sima@simic.net','sima123'),(13,'TesK','TesK',90.00,190,'1989-09-11',24.93,2,'tst@kk.rs','testkk'),(14,'Milos','Milosevic',87.00,176,'1978-07-12',28.09,1,'milos@mm.com','milosmm22');
/*!40000 ALTER TABLE `Korisnik` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER trg_korisnik_ins_date
BEFORE INSERT ON Korisnik
FOR EACH ROW
BEGIN
    IF NEW.DatumRodjenja > DATE_SUB(CURDATE(), INTERVAL 16 YEAR) THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Korisnik mora imati najmanje 16 godina.';
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER tr_izracunaj_bmi_insert
BEFORE INSERT ON Korisnik
FOR EACH ROW
BEGIN
    IF NEW.Tezina > 0 AND NEW.Visina > 0 THEN
        SET NEW.BMI = NEW.Tezina / POW((NEW.Visina / 100), 2);
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER tr_izracunaj_bmi_update
BEFORE UPDATE ON Korisnik
FOR EACH ROW
BEGIN
    IF NEW.Tezina > 0 AND NEW.Visina > 0 THEN
        SET NEW.BMI = NEW.Tezina / POW((NEW.Visina / 100), 2);
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `Napredak`
--

DROP TABLE IF EXISTS `Napredak`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `Napredak` (
  `idTrenera` int(11) NOT NULL,
  `idSpecijalizacijaTrenera` int(11) NOT NULL,
  `DatumSticanja` date NOT NULL,
  `Nivo` varchar(20) NOT NULL CHECK (`Nivo` in ('Osnovni','Srednji','Napredni','Ekspert')),
  PRIMARY KEY (`idTrenera`,`idSpecijalizacijaTrenera`),
  KEY `idSpecijalizacijaTrenera` (`idSpecijalizacijaTrenera`),
  CONSTRAINT `napredak_ibfk_1` FOREIGN KEY (`idTrenera`) REFERENCES `Trener` (`idTrenera`) ON DELETE CASCADE,
  CONSTRAINT `napredak_ibfk_2` FOREIGN KEY (`idSpecijalizacijaTrenera`) REFERENCES `SpecijalizacijaTrenera` (`idSpecijalizacijaTrenera`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Napredak`
--

LOCK TABLES `Napredak` WRITE;
/*!40000 ALTER TABLE `Napredak` DISABLE KEYS */;
INSERT INTO `Napredak` VALUES (1,1,'2022-10-10','Napredni'),(2,2,'2026-02-26','Srednji');
/*!40000 ALTER TABLE `Napredak` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER trg_napredak_ins_date
BEFORE INSERT ON Napredak
FOR EACH ROW
BEGIN
    IF NEW.DatumSticanja > CURDATE() THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Datum sticanja ne moze biti u buducnosti.';
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER trg_nivo_napretka
BEFORE INSERT ON Napredak
FOR EACH ROW
BEGIN
    DECLARE v_naziv_spec VARCHAR(100);
    
    SELECT NazivSpecijalizacije INTO v_naziv_spec 
    FROM SpecijalizacijaTrenera 
    WHERE idSpecijalizacijaTrenera = NEW.idSpecijalizacijaTrenera;

    IF v_naziv_spec IN ('Powerlifting', 'Bodybuilding', 'HIIT') AND NEW.Nivo = 'Ekspert' THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Za odabranu specijalizaciju nije dozvoljen Ekspert nivo.';
    ELSEIF v_naziv_spec = 'Trener za profesionalne sportiste' AND NEW.Nivo = 'Osnovni' THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Za prof. sportiste mora biti bar Srednji nivo.';
    ELSEIF v_naziv_spec IN ('Korektivni trening', 'Instruktor grupnog fitnesa', 'Trener za stariju populaciju') 
          AND NEW.Nivo NOT IN ('Osnovni', 'Srednji') THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Za ovu oblast su dozvoljeni samo Osnovni i Srednji nivoi.';
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `Plan`
--

DROP TABLE IF EXISTS `Plan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `Plan` (
  `idPlan` int(11) NOT NULL AUTO_INCREMENT,
  `DatumPocetka` date NOT NULL,
  `DatumZavrsetka` date NOT NULL,
  `Aktivan` tinyint(1) NOT NULL DEFAULT 1,
  `idTrenera` int(11) NOT NULL,
  `idKorisnika` int(11) NOT NULL,
  PRIMARY KEY (`idPlan`),
  KEY `idTrenera` (`idTrenera`),
  KEY `idKorisnika` (`idKorisnika`),
  CONSTRAINT `plan_ibfk_1` FOREIGN KEY (`idTrenera`) REFERENCES `Trener` (`idTrenera`) ON UPDATE CASCADE,
  CONSTRAINT `plan_ibfk_2` FOREIGN KEY (`idKorisnika`) REFERENCES `Korisnik` (`idKorisnika`) ON UPDATE CASCADE,
  CONSTRAINT `chk_datumi_poredak` CHECK (`DatumZavrsetka` > `DatumPocetka`)
) ENGINE=InnoDB AUTO_INCREMENT=37 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Plan`
--

LOCK TABLES `Plan` WRITE;
/*!40000 ALTER TABLE `Plan` DISABLE KEYS */;
INSERT INTO `Plan` VALUES (32,'2026-12-12','2027-01-10',0,3,1),(34,'2026-12-12','2027-01-20',0,3,9),(35,'2026-05-20','2026-08-31',1,3,1),(36,'2026-06-12','2026-08-30',1,3,14);
/*!40000 ALTER TABLE `Plan` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER trg_plan_ins_date
BEFORE INSERT ON Plan
FOR EACH ROW
BEGIN
    IF NEW.DatumPocetka < CURDATE() THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Datum pocetka ne moze biti u proslosti.';
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER tr_check_aktivan_plan_insert
BEFORE INSERT ON Plan
FOR EACH ROW
BEGIN
    -- Proveravamo kolonu 'Aktivan'
    IF NEW.Aktivan = 1 THEN 
        IF (SELECT COUNT(*) FROM Plan WHERE idKorisnika = NEW.idKorisnika AND Aktivan = 1) > 0 THEN
            SIGNAL SQLSTATE '45000' 
            SET MESSAGE_TEXT = 'Greška: Korisnik već ima jedan aktivan plan!';
        END IF;
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER tr_provera_datuma_plan_insert
BEFORE INSERT ON Plan
FOR EACH ROW
BEGIN
    -- Ako je uneti datum manji od današnjeg (bez vremena)
    IF NEW.DatumPocetka < CURDATE() THEN
        SIGNAL SQLSTATE '45000' 
        SET MESSAGE_TEXT = 'Greška: Datum početka plana ne može biti u prošlosti!';
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER tr_check_aktivan_plan_update
BEFORE UPDATE ON Plan
FOR EACH ROW
BEGIN
    -- Proveravamo ako se menja na 1, a već postoji drugi koji je 1
    IF NEW.Aktivan = 1 AND OLD.Aktivan = 0 THEN
        IF (SELECT COUNT(*) FROM Plan WHERE idKorisnika = NEW.idKorisnika AND Aktivan = 1) > 0 THEN
            SIGNAL SQLSTATE '45000' 
            SET MESSAGE_TEXT = 'Greška: Ne možete aktivirati plan jer već postoji jedan aktivan!';
        END IF;
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,ERROR_FOR_DIVISION_BY_ZERO,NO_AUTO_CREATE_USER,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER tr_provera_datuma_plan_update
BEFORE UPDATE ON Plan
FOR EACH ROW
BEGIN
    -- Dozvoli promenu ako se DatumPocetka uopšte ne menja (menja se nešto drugo)
    -- ILI ako je novi datum koji se unosi danas ili budućnost
    IF NEW.DatumPocetka <> OLD.DatumPocetka AND NEW.DatumPocetka < CURDATE() THEN
        SIGNAL SQLSTATE '45000' 
        SET MESSAGE_TEXT = 'Greška: Ne možete pomeriti početak plana u prošlost!';
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `PlanIshrane`
--

DROP TABLE IF EXISTS `PlanIshrane`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `PlanIshrane` (
  `idPlan` int(11) NOT NULL,
  `idPlanTreninga` int(11) NOT NULL,
  `idPlanIshrane` int(11) NOT NULL AUTO_INCREMENT,
  `Naziv` varchar(50) NOT NULL,
  `ListaDozvoljenihObroka` varchar(500) NOT NULL CHECK (`ListaDozvoljenihObroka` <> ''),
  `idDnevneKalorije` int(11) NOT NULL,
  PRIMARY KEY (`idPlanIshrane`),
  KEY `idDnevneKalorije` (`idDnevneKalorije`),
  CONSTRAINT `planishrane_ibfk_1` FOREIGN KEY (`idPlan`, `idPlanTreninga`) REFERENCES `PlanTreninga` (`idPlan`, `idPlanTreninga`) ON DELETE CASCADE,
  CONSTRAINT `planishrane_ibfk_2` FOREIGN KEY (`idDnevneKalorije`) REFERENCES `DnevneKalorije` (`idDnevneKalorije`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `PlanIshrane`
--

LOCK TABLES `PlanIshrane` WRITE;
/*!40000 ALTER TABLE `PlanIshrane` DISABLE KEYS */;
/*!40000 ALTER TABLE `PlanIshrane` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `PlanTreninga`
--

DROP TABLE IF EXISTS `PlanTreninga`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `PlanTreninga` (
  `idPlan` int(11) NOT NULL,
  `idPlanTreninga` int(11) NOT NULL AUTO_INCREMENT,
  `Naziv` varchar(50) NOT NULL,
  `idSesijaTreninga` int(11) DEFAULT NULL,
  PRIMARY KEY (`idPlanTreninga`),
  KEY `idSesijaTreninga` (`idSesijaTreninga`),
  CONSTRAINT `plantreninga_ibfk_1` FOREIGN KEY (`idPlan`) REFERENCES `Plan` (`idPlan`) ON DELETE CASCADE,
  CONSTRAINT `plantreninga_ibfk_2` FOREIGN KEY (`idSesijaTreninga`) REFERENCES `SesijaTreninga` (`idSesijaTreninga`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `PlanTreninga`
--

LOCK TABLES `PlanTreninga` WRITE;
/*!40000 ALTER TABLE `PlanTreninga` DISABLE KEYS */;
INSERT INTO `PlanTreninga` VALUES (32,1,'Ponedeljak-FBA',1),(32,2,'Sreda-KS',2),(35,3,'Ponedeljak',1),(34,5,'Ponedeljak',1),(34,6,'Trening Sreda',1);
/*!40000 ALTER TABLE `PlanTreninga` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `SesijaTreninga`
--

DROP TABLE IF EXISTS `SesijaTreninga`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `SesijaTreninga` (
  `idSesijaTreninga` int(11) NOT NULL AUTO_INCREMENT,
  `Naziv` varchar(100) NOT NULL,
  `ListaVezbi` varchar(500) NOT NULL CHECK (`ListaVezbi` <> ''),
  PRIMARY KEY (`idSesijaTreninga`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SesijaTreninga`
--

LOCK TABLES `SesijaTreninga` WRITE;
/*!40000 ALTER TABLE `SesijaTreninga` DISABLE KEYS */;
INSERT INTO `SesijaTreninga` VALUES (1,'Full Body A','Čučanj 3x5, Benč pres 3x5, Mrtvo dizanje 1x5'),(2,'Korektivna sesija','Facepulls 3x15, Bird-Dog 3x10, Plank 3x60s');
/*!40000 ALTER TABLE `SesijaTreninga` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `SpecijalizacijaTrenera`
--

DROP TABLE IF EXISTS `SpecijalizacijaTrenera`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `SpecijalizacijaTrenera` (
  `idSpecijalizacijaTrenera` int(11) NOT NULL AUTO_INCREMENT,
  `NazivSpecijalizacije` varchar(100) NOT NULL,
  `Oblast` varchar(50) NOT NULL CHECK (`Oblast` in ('Snaga','Estetika','Kondicija','Sport','Rehabilitacija','Grupni treninzi','Senior Fitness')),
  `idTrenera` int(11) DEFAULT NULL,
  PRIMARY KEY (`idSpecijalizacijaTrenera`),
  UNIQUE KEY `NazivSpecijalizacije` (`NazivSpecijalizacije`),
  KEY `idTrenera` (`idTrenera`),
  CONSTRAINT `specijalizacijatrenera_ibfk_1` FOREIGN KEY (`idTrenera`) REFERENCES `Trener` (`idTrenera`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SpecijalizacijaTrenera`
--

LOCK TABLES `SpecijalizacijaTrenera` WRITE;
/*!40000 ALTER TABLE `SpecijalizacijaTrenera` DISABLE KEYS */;
INSERT INTO `SpecijalizacijaTrenera` VALUES (1,'Powerlifting','Snaga',1),(2,'Korektivni trening','Rehabilitacija',2);
/*!40000 ALTER TABLE `SpecijalizacijaTrenera` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Trener`
--

DROP TABLE IF EXISTS `Trener`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `Trener` (
  `idTrenera` int(11) NOT NULL AUTO_INCREMENT,
  `Ime` varchar(50) NOT NULL,
  `Prezime` varchar(50) NOT NULL,
  `Licenca` varchar(20) NOT NULL,
  `GodineIskustva` int(11) NOT NULL CHECK (`GodineIskustva` >= 0),
  `Email` varchar(50) NOT NULL,
  `Password` varchar(50) NOT NULL,
  PRIMARY KEY (`idTrenera`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Trener`
--

LOCK TABLES `Trener` WRITE;
/*!40000 ALTER TABLE `Trener` DISABLE KEYS */;
INSERT INTO `Trener` VALUES (1,'Marko','Marković','FISAF Gold',8,'marko.markovic@gym.rs','marko_password'),(2,'Jovana','Jović','ERPS Level 4',4,'jovana.jovic@gym.rs','jovana_secure'),(3,'Admin','Admin','ADMINISTRATOR',9999,'admin@gym.rs','admin_gym'),(4,'Test','Test','test',5,'test','test');
/*!40000 ALTER TABLE `Trener` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'SEMINARSKIPS'
--
