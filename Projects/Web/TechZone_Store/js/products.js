// ==========================================================================
// Dedicated Products Page JavaScript (products.js)
// Requirement 5 & 7: Dynamic Filtering and Table Interactivity
// ==========================================================================

document.addEventListener("DOMContentLoaded", function () {
    // 1. Dynamic Product Filter by Category
    var filterButtons = document.querySelectorAll(".filter-btn");
    var productCards = document.querySelectorAll(".product-showcase .card");

    if (filterButtons.length > 0) {
        for (var i = 0; i < filterButtons.length; i++) {
            filterButtons[i].addEventListener("click", function () {
                // Update active button state
                for (var j = 0; j < filterButtons.length; j++) {
                    filterButtons[j].classList.remove("active");
                }
                this.classList.add("active");

                var selectedCategory = this.getAttribute("data-category");

                // Filter cards
                for (var k = 0; k < productCards.length; k++) {
                    var cardCategory = productCards[k].getAttribute("data-category");
                    if (selectedCategory === "all" || cardCategory === selectedCategory) {
                        productCards[k].style.display = "block";
                    } else {
                        productCards[k].style.display = "none";
                    }
                }
            });
        }
    }

    // 2. Interactive Table Row Highlight
    var tableRows = document.querySelectorAll(".specs-table tbody tr");
    for (var r = 0; r < tableRows.length; r++) {
        tableRows[r].addEventListener("click", function () {
            // Toggle highlight background
            if (this.style.backgroundColor === "rgb(254, 240, 138)") {
                this.style.backgroundColor = "";
            } else {
                for (var x = 0; x < tableRows.length; x++) {
                    tableRows[x].style.backgroundColor = "";
                }
                this.style.backgroundColor = "#fef08a"; // soft yellow highlight
            }
        });
    }

    console.log("TechZone Products JS loaded successfully.");
});
