document.addEventListener("DOMContentLoaded", function () {

    const params = new URLSearchParams(window.location.search);
    const name = params.get("name");

    const messageElement = document.getElementById("thankYouMessage");

    if (name && messageElement) {
        messageElement.innerText =
            `Dear ${name}, thank you for requesting a quote!`;
    } else {
        // Optional: redirect if accessed directly without name
        // window.location.href = "/";
    }

});