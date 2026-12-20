// Mobile Menu
const menuBtn = document.querySelector(".menu-btn");
const navLinks = document.querySelector(".nav-links");

menuBtn.addEventListener("click", () => {
    navLinks.classList.toggle("show");
});

document.querySelectorAll(".nav-links a").forEach(link => {
    link.addEventListener("click", () => {
        navLinks.classList.remove("show");
    });
});

// Car Filters
const filterButtons = document.querySelectorAll(".filter-btn");
const carCards = document.querySelectorAll(".car-card");

filterButtons.forEach(button => {
    button.addEventListener("click", () => {
        filterButtons.forEach(btn => btn.classList.remove("active"));
        button.classList.add("active");

        const filter = button.dataset.filter;

        carCards.forEach(card => {
            card.style.display =
                filter === "all" || card.dataset.category === filter
                ? "block" : "none";
        });

        document.getElementById("noResults").hidden =
            [...carCards].every(card => card.style.display === "none");
    });
});

// Search Cars
const searchInput = document.getElementById("searchInput");

searchInput.addEventListener("input", () => {
    const value = searchInput.value.toLowerCase();

    carCards.forEach(card => {
        const name = card.dataset.name.toLowerCase();
        const matches = name.includes(value);

        card.style.display = matches ? "block" : "none";
    });

    document.getElementById("noResults").hidden =
        [...carCards].some(card => card.style.display !== "none");
});

// Favorites
document.querySelectorAll(".favorite").forEach(button => {
    button.addEventListener("click", () => {
        button.classList.toggle("active");

        const icon = button.querySelector("i");

        icon.classList.toggle("far");
        icon.classList.toggle("fas");
    });
});

// Car Details
function showDetails(carName) {
    alert("أنت مهتم بسيارة: " + carName + "\nتواصل معنا لمعرفة التفاصيل والحجز.");
}

// Contact Form
document.getElementById("contactForm").addEventListener("submit", function(e) {
    e.preventDefault();

    const name = document.getElementById("name").value;

    alert("شكراً يا " + name + " ❤️\nتم استلام طلبك بنجاح!");

    this.reset();
});