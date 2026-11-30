<?php
// ==========================================================================
// Process Contact Form Submission (submit_contact.php)
// Requirement 10: Store Form Data into Relational Database (MySQL)
// ==========================================================================

require_once 'db_connect.php';

$success = false;
$error_msg = "";

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    // 1. Retrieve and Sanitize Form Inputs
    $full_name = mysqli_real_escape_string($conn, trim($_POST['full_name'] ?? ''));
    $student_id = mysqli_real_escape_string($conn, trim($_POST['student_id'] ?? 'N/A'));
    $email = mysqli_real_escape_string($conn, trim($_POST['email'] ?? ''));
    $phone = mysqli_real_escape_string($conn, trim($_POST['phone'] ?? ''));
    $hardware_interest = mysqli_real_escape_string($conn, trim($_POST['hardware_interest'] ?? 'General'));
    $inquiry_type = mysqli_real_escape_string($conn, trim($_POST['inquiry_type'] ?? 'General'));
    $message = mysqli_real_escape_string($conn, trim($_POST['message'] ?? ''));

    // 2. Server-side Validation
    if (empty($full_name) || empty($email) || empty($phone) || empty($message)) {
        $error_msg = "All mandatory fields marked with (*) must be completed.";
    } else {
        // 3. Insert into Database
        $sql = "INSERT INTO contact_messages (full_name, student_id, email, phone, hardware_interest, inquiry_type, message) 
                VALUES ('$full_name', '$student_id', '$email', '$phone', '$hardware_interest', '$inquiry_type', '$message')";

        if (mysqli_query($conn, $sql)) {
            $success = true;
            $new_id = mysqli_insert_id($conn);
        } else {
            $error_msg = "Database Error: " . mysqli_error($conn);
        }
    }
} else {
    header("Location: ../pages/contact.html");
    exit();
}
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inquiry Submission Status | TechZone</title>
    <link rel="stylesheet" href="../css/navbar.css">
    <style>
        .status-card {
            max-width: 600px;
            margin: 60px auto;
            background: #ffffff;
            border: 1px solid #cbd5e1;
            border-radius: 10px;
            padding: 35px;
            text-align: center;
            box-shadow: 0 4px 6px rgba(0,0,0,0.05);
        }
        .icon-circle {
            width: 65px;
            height: 65px;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 auto 20px;
            font-size: 30px;
        }
        .icon-success { background: #d1fae5; color: #059669; }
        .icon-error { background: #fee2e2; color: #dc2626; }
        .details-box {
            background: #f8fafc;
            border: 1px solid #e2e8f0;
            border-radius: 6px;
            padding: 15px;
            margin: 20px 0;
            text-align: left;
            font-size: 14px;
            line-height: 1.7;
        }
        .action-links a {
            display: inline-block;
            margin: 5px 10px;
            padding: 10px 18px;
            border-radius: 6px;
            text-decoration: none;
            font-weight: 600;
            font-size: 14px;
        }
        .btn-primary { background: #2563eb; color: #fff; }
        .btn-secondary { background: #0f172a; color: #fff; }
    </style>
</head>
<body>

    <header class="main-header">
        <div class="logo-container">
            <a href="../index.html">
                <img src="../images/logo.svg" alt="TechZone Logo" class="logo-img">
            </a>
        </div>
        <nav>
            <ul class="nav-menu">
                <li class="nav-item"><a href="../index.html">Home</a></li>
                <li class="nav-item"><a href="../pages/about.html">About Us</a></li>
                <li class="nav-item"><a href="../pages/products.html">Products</a></li>
                <li class="nav-item"><a href="../pages/calculator.html">Price Calculator</a></li>
                <li class="nav-item"><a href="../pages/contact.html">Contact Us</a></li>
            </ul>
        </nav>
    </header>

    <main class="container">
        <div class="status-card">
            <?php if ($success): ?>
                <div class="icon-circle icon-success"><img src="../images/icons/check.svg" alt="Success" style="width: 32px; height: 32px;"></div>
                <h2 style="color: #065f46; margin-bottom: 10px;">Inquiry Recorded Successfully!</h2>
                <p style="color: #64748b;">Your message has been stored into the MySQL database with Reference ID <strong>#<?php echo $new_id; ?></strong>.</p>
                
                <div class="details-box">
                    <strong>Recorded Details:</strong><br>
                    • <strong>Name:</strong> <?php echo htmlspecialchars($full_name); ?><br>
                    • <strong>Student ID:</strong> <?php echo htmlspecialchars($student_id); ?><br>
                    • <strong>Email:</strong> <?php echo htmlspecialchars($email); ?><br>
                    • <strong>Category:</strong> <?php echo htmlspecialchars($hardware_interest); ?> (<?php echo htmlspecialchars($inquiry_type); ?>)<br>
                    • <strong>Message:</strong> <?php echo htmlspecialchars($message); ?>
                </div>

                <div class="action-links">
                    <a href="view_messages.php" class="btn-secondary">View All Database Inquiries →</a>
                    <a href="../pages/contact.html" class="btn-primary">Submit Another Message</a>
                </div>

            <?php else: ?>
                <div class="icon-circle icon-error"><img src="../images/icons/cross.svg" alt="Error" style="width: 28px; height: 28px;"></div>
                <h2 style="color: #991b1b; margin-bottom: 10px;">Submission Failed</h2>
                <p style="color: #64748b;"><?php echo htmlspecialchars($error_msg); ?></p>
                
                <div class="action-links" style="margin-top: 25px;">
                    <a href="../pages/contact.html" class="btn-primary">← Go Back to Form</a>
                </div>
            <?php endif; ?>
        </div>
    </main>

    <footer class="main-footer">
        <p>© 2026 TechZone Computer Systems. Faculty of Science Academic Project.</p>
    </footer>

</body>
</html>
