<?php
// ==========================================================================
// View All Database Inquiries (view_messages.php)
// Requirement 10: Retrieve and Display Data from Relational Database (MySQL)
// ==========================================================================

require_once 'db_connect.php';

// Retrieve all records ordered by newest first
$sql = "SELECT * FROM contact_messages ORDER BY id DESC";
$result = mysqli_query($conn, $sql);
$total_count = $result ? mysqli_num_rows($result) : 0;
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Database Inquiries Viewer | TechZone</title>
    <link rel="stylesheet" href="../css/navbar.css">
    <style>
        .page-title-wrap {
            background-color: #0f172a;
            color: #ffffff;
            padding: 30px 20px;
            text-align: center;
        }
        .db-container {
            max-width: 1100px;
            margin: 40px auto;
            padding: 0 20px;
        }
        .controls-bar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
            flex-wrap: wrap;
            gap: 15px;
        }
        .count-badge {
            background: #dbeafe;
            color: #1e40af;
            padding: 6px 14px;
            border-radius: 20px;
            font-size: 14px;
            font-weight: bold;
        }
        .btn-link {
            background: #2563eb;
            color: #ffffff;
            text-decoration: none;
            padding: 8px 16px;
            border-radius: 6px;
            font-size: 14px;
            font-weight: 600;
        }
        .btn-link:hover { background: #1d4ed8; }
        .data-table-wrap {
            background: #ffffff;
            border: 1px solid #cbd5e1;
            border-radius: 8px;
            overflow-x: auto;
            box-shadow: 0 4px 6px rgba(0,0,0,0.04);
        }
        .data-table {
            width: 100%;
            border-collapse: collapse;
            font-size: 13px;
            text-align: left;
        }
        .data-table th, .data-table td {
            padding: 12px 14px;
            border: 1px solid #e2e8f0;
        }
        .data-table thead th {
            background-color: #1e293b;
            color: #ffffff;
            font-weight: 600;
        }
        .data-table tbody tr:nth-child(even) { background-color: #f8fafc; }
        .data-table tbody tr:hover { background-color: #eff6ff; }
        .msg-cell {
            max-width: 250px;
            white-space: normal;
            word-break: break-word;
        }
        .type-pill {
            display: inline-block;
            padding: 2px 8px;
            border-radius: 4px;
            font-size: 11px;
            font-weight: bold;
            background: #e2e8f0;
            color: #334155;
        }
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

    <div class="page-title-wrap">
        <h1><img src="../images/icons/chart.svg" alt="Chart Icon" style="vertical-align: text-bottom; width: 26px; height: 26px; margin-right: 8px;"> Live MySQL Database Records</h1>
        <p>Demonstrating PHP MySQL Query Execution (Requirement 10)</p>
    </div>

    <main class="db-container">
        <div class="controls-bar">
            <div>
                <span class="count-badge">Total Records: <?php echo $total_count; ?></span>
            </div>
            <div>
                <a href="../pages/contact.html" class="btn-link">+ Submit New Inquiry Form</a>
                <a href="../index.html" class="btn-link" style="background:#0f172a; margin-left: 10px;">Return Home</a>
            </div>
        </div>

        <div class="data-table-wrap">
            <table class="data-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Full Name</th>
                        <th>Student ID</th>
                        <th>Email</th>
                        <th>Phone</th>
                        <th>Hardware Interest</th>
                        <th>Inquiry Type</th>
                        <th>Date & Time</th>
                        <th>Message Content</th>
                    </tr>
                </thead>
                <tbody>
                    <?php if ($total_count > 0): ?>
                        <?php while ($row = mysqli_fetch_assoc($result)): ?>
                            <tr>
                                <td><strong>#<?php echo $row['id']; ?></strong></td>
                                <td><?php echo htmlspecialchars($row['full_name']); ?></td>
                                <td><?php echo htmlspecialchars($row['student_id']); ?></td>
                                <td><a href="mailto:<?php echo htmlspecialchars($row['email']); ?>" style="color:#2563eb;"><?php echo htmlspecialchars($row['email']); ?></a></td>
                                <td><?php echo htmlspecialchars($row['phone']); ?></td>
                                <td><?php echo htmlspecialchars($row['hardware_interest']); ?></td>
                                <td><span class="type-pill"><?php echo htmlspecialchars($row['inquiry_type']); ?></span></td>
                                <td><small style="color:#64748b;"><?php echo htmlspecialchars($row['submission_date']); ?></small></td>
                                <td class="msg-cell"><?php echo htmlspecialchars($row['message']); ?></td>
                            </tr>
                        <?php endwhile; ?>
                    <?php else: ?>
                        <tr>
                            <td colspan="9" style="text-align: center; padding: 30px; color: #64748b;">
                                No inquiries found in the database yet. Submit a message through the <a href="../pages/contact.html">Contact Form</a>.
                            </td>
                        </tr>
                    <?php endif; ?>
                </tbody>
            </table>
        </div>
    </main>

    <footer class="main-footer">
        <p>© 2026 TechZone Computer Systems. Faculty of Science Academic Project.</p>
    </footer>

</body>
</html>
<?php
// Free result set and close connection
mysqli_free_result($result);
mysqli_close($conn);
?>
