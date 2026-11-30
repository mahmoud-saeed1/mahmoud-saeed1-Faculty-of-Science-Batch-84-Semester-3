// ==========================================================================
// Dedicated About Page JavaScript (about.js)
// Requirement 3: Internal Bookmark Navigation Enhancement
// Requirement 7: Dedicated Per-Page JavaScript Implementation
// ==========================================================================

document.addEventListener("DOMContentLoaded", function () {
    // 1. Smooth Scroll Handling for Internal Page Anchors (Requirement 3)
    var anchorLinks = document.querySelectorAll(".anchor-nav a");
    for (var i = 0; i < anchorLinks.length; i++) {
        anchorLinks[i].addEventListener("click", function (event) {
            var targetId = this.getAttribute("href");
            if (targetId.startsWith("#")) {
                var targetSection = document.querySelector(targetId);
                if (targetSection) {
                    event.preventDefault();
                    targetSection.scrollIntoView({ behavior: "smooth" });
                }
            }
        });
    }

    // 2. Interactive Team Member Click Info (Lab 6 Style Dialog)
    var memberCards = document.querySelectorAll(".team-member");
    for (var j = 0; j < memberCards.length; j++) {
        memberCards[j].addEventListener("click", function () {
            var memberName = this.querySelector("h4").textContent;
            var memberRole = this.querySelector("span").textContent;
            alert("TechZone Team Profile:\n\nName: " + memberName + "\nRole: " + memberRole + "\nContact: info@techzone.edu.eg");
        });
    }

    console.log("TechZone About JS loaded successfully.");
});
