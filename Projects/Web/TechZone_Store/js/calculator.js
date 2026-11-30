// ==========================================================================
// Dedicated Calculator JavaScript (calculator.js)
// Directly based on Lab 6 Exercise 21 & Exercise 22 logic
// ==========================================================================

document.addEventListener("DOMContentLoaded", function () {
    var calculateBtn = document.getElementById("calc-btn");
    var resetBtn = document.getElementById("reset-btn");
    var resultBox = document.getElementById("result-box");

    if (calculateBtn) {
        calculateBtn.addEventListener("click", function () {
            var modelSelect = document.getElementById("model-select");
            var quantityInput = document.getElementById("quantity-input");
            var warrantySelect = document.getElementById("warranty-select");

            var unitPrice = parseFloat(modelSelect.value);
            var quantity = parseInt(quantityInput.value);
            var warrantyFee = parseFloat(warrantySelect.value);

            // Validation (Lab 6 validation style)
            if (isNaN(quantity) || quantity <= 0) {
                alert("Please enter a valid positive quantity!");
                quantityInput.focus();
                return;
            }

            var selectedModelText = modelSelect.options[modelSelect.selectedIndex].text;
            var subtotal = unitPrice * quantity;

            // Discount Rule (Strictly following Lab 6 Exercise 22 Table logic):
            // - If capacity/tier is 80GB/Entry: 10% discount
            // - If capacity/tier is 120GB/Mid: 15% discount
            // - If capacity/tier is 300GB+/Pro: 20% discount
            var discountRate = 0.0;
            if (unitPrice <= 6500) {
                discountRate = 0.10; // 10%
            } else if (unitPrice <= 12500) {
                discountRate = 0.15; // 15%
            } else {
                discountRate = 0.20; // 20%
            }

            var discountAmount = subtotal * discountRate;
            var finalTotal = (subtotal - discountAmount) + (warrantyFee * quantity);

            // Update DOM Results
            document.getElementById("res-item").textContent = selectedModelText;
            document.getElementById("res-qty").textContent = quantity + " units";
            document.getElementById("res-subtotal").textContent = subtotal.toFixed(2) + " EGP";
            document.getElementById("res-discount").textContent = "- " + discountAmount.toFixed(2) + " EGP (" + (discountRate * 100) + "%)";
            document.getElementById("res-warranty").textContent = "+ " + (warrantyFee * quantity).toFixed(2) + " EGP";
            document.getElementById("res-total").textContent = finalTotal.toFixed(2) + " EGP";

            resultBox.style.display = "block";
            resultBox.scrollIntoView({ behavior: "smooth" });
        });
    }

    if (resetBtn) {
        resetBtn.addEventListener("click", function () {
            document.getElementById("calc-form").reset();
            resultBox.style.display = "none";
        });
    }

    console.log("TechZone Calculator JS loaded successfully.");
});
