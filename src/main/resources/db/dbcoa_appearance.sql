-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3307
-- Generation Time: Jan 20, 2023 at 09:48 AM
-- Server version: 10.4.25-MariaDB
-- PHP Version: 7.4.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `dbcoa_appearance`
--

-- --------------------------------------------------------

--
-- Table structure for table `tblappearance`
--

CREATE TABLE `tblappearance` (
  `appearance_id` varchar(36) NOT NULL,
  `date_issued` varchar(50) NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `area` varchar(100) NOT NULL,
  `purpose` varchar(1000) NOT NULL,
  `date` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `tblappearance`
--

INSERT INTO `tblappearance` (`appearance_id`, `date_issued`, `full_name`, `area`, `purpose`, `date`) VALUES
('0732e420-9fbc-48e5-b4d8-5f3b48126d89', 'January 20, 2023', 'John Philip . Apulog', 'Municipality of Baco', 'to submit documents', 'January 20, 2023');

-- --------------------------------------------------------

--
-- Table structure for table `tblarea`
--

CREATE TABLE `tblarea` (
  `area_id` varchar(50) NOT NULL,
  `area` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `tblarea`
--

INSERT INTO `tblarea` (`area_id`, `area`) VALUES
('276a0706-934b-4d4c-8bf6-fb0a4905cd5b', 'Municipality of San Teodoro'),
('8021d896-f4ab-40a2-9cc2-13006e930b38', 'Municipality of Baco'),
('84cf40bd-0a11-4cd9-9742-ed69a7d72343', 'Others');

-- --------------------------------------------------------

--
-- Table structure for table `tblemployee`
--

CREATE TABLE `tblemployee` (
  `full_name` varchar(100) NOT NULL,
  `prefix` varchar(10) DEFAULT NULL,
  `first_name` varchar(100) NOT NULL,
  `mid_initial` varchar(100) DEFAULT NULL,
  `last_name` varchar(100) NOT NULL,
  `suffix` varchar(10) DEFAULT NULL,
  `position` varchar(100) NOT NULL,
  `agency` varchar(100) NOT NULL,
  `area` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `tblemployee`
--

INSERT INTO `tblemployee` (`full_name`, `prefix`, `first_name`, `mid_initial`, `last_name`, `suffix`, `position`, `agency`, `area`) VALUES
('John Philip . Apulog', '', 'John Philip', '', 'Apulog', '', 'Admin Aide II', 'COA', 'Others');

-- --------------------------------------------------------

--
-- Table structure for table `tblleader`
--

CREATE TABLE `tblleader` (
  `leader_id` varchar(36) NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `position` varchar(100) NOT NULL,
  `active` tinyint(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `tblleader`
--

INSERT INTO `tblleader` (`leader_id`, `full_name`, `position`, `active`) VALUES
('58da8e41-6d88-42d3-ab31-97b87e219f8f', 'John Philip Apulog', 'Developer', 1);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `tblappearance`
--
ALTER TABLE `tblappearance`
  ADD PRIMARY KEY (`appearance_id`);

--
-- Indexes for table `tblarea`
--
ALTER TABLE `tblarea`
  ADD PRIMARY KEY (`area_id`);

--
-- Indexes for table `tblemployee`
--
ALTER TABLE `tblemployee`
  ADD PRIMARY KEY (`full_name`);

--
-- Indexes for table `tblleader`
--
ALTER TABLE `tblleader`
  ADD PRIMARY KEY (`leader_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
