
/* =====================================================
   CRUMB & CO. BAKERY
   JavaScript Functionality
   ===================================================== */


/* 1. IMAGE SLIDER */

// Select the slider elements
const slides = document.querySelector(".slides");
const sliderImages = document.querySelectorAll(".slides img");
const previousButton = document.querySelector(".slider-btn.prev");
const nextButton = document.querySelector(".slider-btn.next");
const dotsContainer = document.querySelector(".dots");

// Images used by the bakery website
const bakeryImages = {
    cake: "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=1000",
    croissant: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=1000",
    cupcake: "https://images.unsplash.com/photo-1486427944299-d1955d23e34d?w=1000",
    bread: "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=1000",
    cookies: "https://images.unsplash.com/photo-1499636136210-6f4ee915583e?w=1000",
    doughnut: "https://images.unsplash.com/photo-1551024506-0bccd828d307?w=1000"
};

// Add image sources to all bakery images
document.querySelectorAll("img[data-art]").forEach(function(image) {

    const imageName = image.dataset.art;

    if (bakeryImages[imageName]) {
        image.src = bakeryImages[imageName];
    }

});

// Keep track of the current slide
let currentSlide = 0;

// Create slide indicator buttons
sliderImages.forEach(function(image, index) {

    const dot = document.createElement("button");

    dot.type = "button";
    dot.className = "slider-dot";
    dot.setAttribute("aria-label", "Go to slide " + (index + 1));

    dot.addEventListener("click", function() {
        showSlide(index);
    });

    dotsContainer.appendChild(dot);

});

// Function for displaying a slide
function showSlide(index) {

    if (sliderImages.length === 0) return;

    currentSlide = (index + sliderImages.length) % sliderImages.length;

    slides.style.transform =
        "translateX(-" + currentSlide * 100 + "%)";

    // Update the active dot
    const dots = dotsContainer.querySelectorAll(".slider-dot");

    dots.forEach(function(dot, dotIndex) {
        dot.classList.toggle("active", dotIndex === currentSlide);
    });

}

// Previous slide
if (previousButton) {

    previousButton.addEventListener("click", function() {
        showSlide(currentSlide - 1);
    });

}

// Next slide
if (nextButton) {

    nextButton.addEventListener("click", function() {
        showSlide(currentSlide + 1);
    });

}

// Display the first slide
showSlide(0);


/* 2. PRODUCT FILTERING */

// Select all filter buttons
const filterButtons = document.querySelectorAll(".filter");

// Select all product cards
const productCards = document.querySelectorAll(".gallery .card");

// Add an event to every filter button
filterButtons.forEach(function(button) {

    button.addEventListener("click", function() {

        // Get the selected category
        const selectedCategory = button.dataset.filter;

        // Check each product
        productCards.forEach(function(card) {

            const productCategory = card.dataset.cat;

            if (
                selectedCategory === "all" ||
                productCategory === selectedCategory
            ) {
                card.style.display = "block";
            } else {
                card.style.display = "none";
            }

        });

        // Update the active button
        filterButtons.forEach(function(filter) {
            filter.classList.remove("active");
        });

        button.classList.add("active");

    });

});


/* 3. CAKE PRICE CALCULATOR */

// Get the cake form elements
const orderForm = document.getElementById("order-form");

if (orderForm) {

    const sizeInput = document.getElementById("size");
    const flavourInput = document.getElementById("flavour");
    const layersInput = document.getElementById("layers");

    const summaryList = document.getElementById("summary-list");
    const totalDisplay = document.getElementById("total");

    // Format prices in Kenyan shillings
    function formatPrice(amount) {
        return "KSh " + amount.toLocaleString("en-KE");
    }

    // Calculate the cake price
    function calculateCakePrice() {

        const sizePrice = Number(sizeInput.value) || 0;
        const flavourPrice = Number(flavourInput.value) || 0;
        const numberOfLayers = Number(layersInput.value) || 1;

        // Each additional layer costs KSh 800
        const layerPrice = (numberOfLayers - 1) * 800;

        const totalPrice = sizePrice + flavourPrice + layerPrice;

        return {
            sizePrice,
            flavourPrice,
            layerPrice,
            numberOfLayers,
            totalPrice
        };

    }

    // Update the cake summary
    function updateCakeSummary() {

        const prices = calculateCakePrice();

        const sizeName =
            sizeInput.options[sizeInput.selectedIndex].text;

        const flavourName =
            flavourInput.options[flavourInput.selectedIndex].text;

        // Clear the previous summary
        summaryList.innerHTML = "";

        const items = [
            "Size: " + sizeName,
            "Flavour: " + flavourName,
            "Layers: " + prices.numberOfLayers
        ];

        items.forEach(function(item) {

            const listItem = document.createElement("li");

            listItem.textContent = item;

            summaryList.appendChild(listItem);

        });

        // Display the total price
        totalDisplay.textContent = formatPrice(prices.totalPrice);

    }

    // Update price when a customer changes their selection
    sizeInput.addEventListener("change", updateCakeSummary);

    flavourInput.addEventListener("change", updateCakeSummary);

    layersInput.addEventListener("change", updateCakeSummary);

    // Show the initial summary
    updateCakeSummary();


    /* 4. ORDER FORM VALIDATION */

    // Set the earliest pickup date to today
    const dateInput = document.getElementById("date");

    function getLocalDate() {

        const today = new Date();

        const year = today.getFullYear();
        const month = String(today.getMonth() + 1).padStart(2, "0");
        const day = String(today.getDate()).padStart(2, "0");

        return year + "-" + month + "-" + day;

    }

    dateInput.min = getLocalDate();


    // Function for displaying error messages
    function showError(input, message) {

        const field = input.closest(".field");
        const error = field.querySelector(".error");

        error.textContent = message;

    }

    // Clear error messages
    function clearErrors(form) {

        form.querySelectorAll(".error").forEach(function(error) {
            error.textContent = "";
        });

    }


    // Check the order form when submitted
    orderForm.addEventListener("submit", function(event) {

        event.preventDefault();

        clearErrors(orderForm);

        let valid = true;

        const name = document.getElementById("name");
        const email = document.getElementById("email");
        const phone = document.getElementById("phone");

        // Check cake size
        if (sizeInput.value === "") {

            showError(sizeInput, "Please select a cake size.");
            valid = false;

        }

        // Check flavour
        if (flavourInput.value === "") {

            showError(flavourInput, "Please select a flavour.");
            valid = false;

        }

        // Check name
        if (name.value.trim() === "") {

            showError(name, "Please enter your full name.");
            valid = false;

        }

        // Check email
        if (email.value.trim() === "") {

            showError(email, "Please enter your email.");
            valid = false;

        } else if (!email.validity.valid) {

            showError(email, "Please enter a valid email address.");
            valid = false;

        }

        // Check phone
        if (phone.value.trim() === "") {

            showError(phone, "Please enter your phone number.");
            valid = false;

        }

        // Check pickup date
        if (dateInput.value === "") {

            showError(dateInput, "Please select a pickup date.");
            valid = false;

        } else if (dateInput.value < getLocalDate()) {

            showError(dateInput, "Pickup date cannot be in the past.");
            valid = false;

        }

        // Stop submission if information is missing
        if (!valid) {
            return;
        }

        // Calculate the final price
        const prices = calculateCakePrice();

        // Get customer details
        const customerName = name.value.trim();

        const successMessage =
            orderForm.querySelector(".success");

        // Display order confirmation
        successMessage.textContent =
            "Thank you, " + customerName +
            "! Your cake order has been recorded in this demo. " +
            "Estimated total: " + formatPrice(prices.totalPrice) +
            ". Pickup date: " + dateInput.value + ".";

        successMessage.hidden = false;

        // Reset the form
        orderForm.reset();

        clearErrors(orderForm);

        updateCakeSummary();

    });

}


/* 5. CONTACT FORM VALIDATION */

const contactForm = document.getElementById("contact-form");

if (contactForm) {

    contactForm.addEventListener("submit", function(event) {

        event.preventDefault();

        // Remove previous errors
        contactForm.querySelectorAll(".error").forEach(function(error) {
            error.textContent = "";
        });

        let valid = true;

        const contactName = document.getElementById("c-name");
        const contactEmail = document.getElementById("c-email");
        const contactMessage = document.getElementById("c-msg");

        function contactError(input, message) {

            const field = input.closest(".field");

            field.querySelector(".error").textContent = message;

        }

        // Validate name
        if (contactName.value.trim() === "") {

            contactError(contactName, "Please enter your name.");
            valid = false;

        }

        // Validate email
        if (contactEmail.value.trim() === "") {

            contactError(contactEmail, "Please enter your email.");
            valid = false;

        } else if (!contactEmail.validity.valid) {

            contactError(contactEmail, "Please enter a valid email.");
            valid = false;

        }

        // Validate message
        if (contactMessage.value.trim() === "") {

            contactError(contactMessage, "Please enter a message.");
            valid = false;

        } else if (contactMessage.value.trim().length < 10) {

            contactError(contactMessage, "Message must contain at least 10 characters.");
            valid = false;

        }

        if (!valid) {
            return;
        }

        // Display success message
        const successMessage =
            contactForm.querySelector(".success");

        successMessage.textContent =
            "Thank you, " + contactName.value.trim() +
            "! Your message has been recorded in this demo.";

        successMessage.hidden = false;

        // Clear the form
        contactForm.reset();

    });

}


/* 6. FOOTER YEAR */

// Automatically update the copyright year
const yearElement = document.querySelector(".year");

if (yearElement) {

    yearElement.textContent = new Date().getFullYear();

}
