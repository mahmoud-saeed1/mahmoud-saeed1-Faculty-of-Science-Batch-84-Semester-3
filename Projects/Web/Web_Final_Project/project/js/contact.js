// ==========================================================================
// Dedicated Contact Page JavaScript (contact.js)
// Client-side Form Validation & Submission Handling (Lab 3 & Lab 6 Style)
// ==========================================================================

document.addEventListener("DOMContentLoaded", function () {
    var contactForm = document.getElementById("inquiry-form");
    var errorBox = document.getElementById("error-box");

    if (contactForm) {
        contactForm.addEventListener("submit", function (e) {
            var fullName = document.getElementById("full_name").value.trim();
            var email = document.getElementById("email").value.trim();
            var phone = document.getElementById("phone").value.trim();
            var message = document.getElementById("message").value.trim();

            var errors = [];

            // 1. Name validation
            if (fullName.length < 3) {
                errors.push("Full Name must be at least 3 characters long.");
            }

            // 2. Email validation (simple regex)
            var emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            if (!emailPattern.test(email)) {
                errors.push("Please enter a valid email address (e.g., student@example.com).");
            }

            // 3. Phone validation
            if (phone.length < 8 || isNaN(phone)) {
                errors.push("Please enter a valid numeric phone number (at least 8 digits).");
            }

            // 4. Message length
            if (message.length < 10) {
                errors.push("Message details must be at least 10 characters long.");
            }

            // If errors exist, prevent submission and display them
            if (errors.length > 0) {
                e.preventDefault();
                errorBox.innerHTML = "<strong>Please correct the following errors:</strong><br>• " + errors.join("<br>• ");
                errorBox.style.display = "block";
                errorBox.scrollIntoView({ behavior: "smooth" });
                return false;
            }

            // If valid, let the form submit normally via POST to php/submit_contact.php
            errorBox.style.display = "none";
            return true;
        });
    }

    console.log("TechZone Contact JS loaded successfully.");
});
