// Chapter 10: Enable the hamburger menu.
const menuButton = document.querySelector(".menu-icon");
const menuLinks = document.getElementById("menu-links");

function hamburger() {
    const isOpen = menuLinks.classList.toggle("menu-open");
    menuButton.setAttribute("aria-expanded", isOpen);
}

menuButton.addEventListener("click", hamburger);
document.querySelector(".portfolio-nav").classList.add("menu-ready");
