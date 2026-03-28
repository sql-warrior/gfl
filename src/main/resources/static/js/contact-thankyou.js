document.addEventListener("DOMContentLoaded", function () {

    const params = new URLSearchParams(window.location.search);
    const name = params.get("name");

    const message = document.getElementById("thankYouMessage");

    if (name && message) {
        message.innerText =
            `Dear ${name}, thank you for contacting us!`;
    }

});