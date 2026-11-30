<?php
// ==========================================================================
// Database Connection Configuration (db_connect.php)
// Requirement 10: Server-Side Scripting & Relational Database Connectivity
// ==========================================================================

// Default local development settings (XAMPP / WAMP / Free Hosting standard)
$host = "localhost";
$user = "root";
$pass = "";
$db_name = "techzone_db";

// Create procedural MySQLi connection
$conn = mysqli_connect($host, $user, $pass, $db_name);

// Check if connection succeeded
if (!$conn) {
    // If database does not exist yet, guide the user gracefully
    die("<div style='font-family: Arial; padding: 25px; background: #fee2e2; border: 1px solid #ef4444; color: #991b1b; max-width: 600px; margin: 50px auto; border-radius: 8px;'>
            <h3 style='margin-top:0;'><img src='../images/icons/warning.svg' alt='Warning' style='vertical-align: text-bottom; width: 22px; height: 22px; margin-right: 6px;'> Database Connection Failed</h3>
            <p>Could not connect to MySQL database <strong>$db_name</strong> on host <strong>$host</strong>.</p>
            <p><em>Error Details:</em> " . mysqli_connect_error() . "</p>
            <hr style='border: 0; border-top: 1px solid #f87171; margin: 15px 0;'>
            <p><strong>Quick Fix for Testing:</strong></p>
            <ol style='padding-left: 20px; line-height: 1.6;'>
                <li>Start Apache and MySQL in your <strong>XAMPP Control Panel</strong>.</li>
                <li>Open <strong>phpMyAdmin</strong> (<a href='http://localhost/phpmyadmin'>http://localhost/phpmyadmin</a>).</li>
                <li>Import the <code>database.sql</code> file included in the project folder.</li>
            </ol>
            <p><a href='../index.html' style='color: #1e3a8a; font-weight: bold;'>← Return to TechZone Home</a></p>
         </div>");
}

// Set UTF-8 character encoding
mysqli_set_charset($conn, "utf8mb4");
?>
