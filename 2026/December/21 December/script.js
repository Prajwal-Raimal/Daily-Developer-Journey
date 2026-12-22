
console.log("Script started");

let objRegBtn = document.querySelector(".register-btn");

objRegBtn.addEventListener("click", register);

function register(event) {

    event.preventDefault();

    console.log("Registration started");

    let fullName = document.getElementById("name").value;
    let age = document.getElementById("age").value;
    let mobile = document.getElementById("mobile").value;
    let email = document.getElementById("email").value;

    if (fullName.trim() === "") {
        alert("Please enter your full name");
        return;
    }

    if (age === "" || Number(age) <= 0) {
        alert("Please enter a valid age");
        return;
    }

    if (!/^[0-9]{10}$/.test(mobile)) {
        alert("Please enter a valid 10-digit mobile number");
        return;
    }

    if (email.trim() === "") {
        alert("Please enter your email");
        return;
    }

    alert("Registration Successful!");

    window.location.href = "login.html";
}
