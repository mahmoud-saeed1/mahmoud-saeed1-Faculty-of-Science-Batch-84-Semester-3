// ==========================================================================
// Dedicated Home Page JavaScript (home.js)
// Requirement 6: Dynamic Live Date Display on Home Page
// Requirement 7: Dedicated Per-Page JavaScript Implementation
// ==========================================================================

document.addEventListener("DOMContentLoaded", function () {
    // 1. Dynamic Date Display (Requirement 6)
    var dateElement = document.getElementById("current-date");
    if (dateElement) {
        var today = new Date();
        var options = { weekday: 'long', year: 'numeric', month: 'long', day: 'numeric' };
        var formattedDate = today.toLocaleDateString("en-US", options);
        dateElement.innerHTML = '<img src="images/icons/calendar.svg" alt="Calendar Icon" style="vertical-align: text-bottom; width: 17px; height: 17px; margin-right: 6px;"> Today\'s Date: ' + formattedDate;
    }

    // 2. Interactive Welcome Notification Banner
    var learnMoreBtn = document.getElementById("learn-more-btn");
    if (learnMoreBtn) {
        learnMoreBtn.addEventListener("click", function (e) {
            // Smooth scroll to featured section
            var target = document.getElementById("featured");
            if (target) {
                e.preventDefault();
                target.scrollIntoView({ behavior: "smooth" });
            }
        });
    }

    console.log("TechZone Home JS loaded successfully.");
});
