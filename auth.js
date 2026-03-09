const BASE_URL = "http://localhost:8080";

async function login() {
    const email    = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;
    const msg      = document.getElementById("msg");

    // Clear previous state
    msg.textContent = '';
    msg.className   = 'msg';

    if (!email || !password) {
        msg.textContent = 'Please enter email and password.';
        msg.className   = 'msg error';
        return;
    }

    // Show loading state
    const btn     = document.getElementById("loginBtn");
    const spinner = document.getElementById("spinner");
    const btnText = document.getElementById("btnText");
    btn.classList.add('loading');
    btnText.style.display = 'none';
    spinner.style.display = 'block';

    try {
        const response = await fetch(BASE_URL + "/auth/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ email, password })
        });

        if (response.ok) {
            const data = await response.json();
            localStorage.setItem("token", data.token);

            msg.textContent = '✓ Login successful! Redirecting…';
            msg.className   = 'msg success';

            setTimeout(() => { window.location.href = "dashboard.html"; }, 1000);

        } else if (response.status === 401) {
            msg.textContent = 'Invalid email or password.';
            msg.className   = 'msg error';
        } else {
            msg.textContent = 'Login failed. Please try again.';
            msg.className   = 'msg error';
        }

    } catch (err) {
        msg.textContent = 'Network error. Is the server running?';
        msg.className   = 'msg error';
    } finally {
        btn.classList.remove('loading');
        btnText.style.display = 'block';
        spinner.style.display = 'none';
    }
}

async function register() {
    const name     = document.getElementById("name").value.trim();
    const email    = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;
    const msg      = document.getElementById("msg");

    // Clear previous state
    msg.textContent = '';
    msg.className   = 'msg';

    if (!name || !email || !password) {
        msg.textContent = 'Please fill in all fields.';
        msg.className   = 'msg error';
        return;
    }

    // Show loading state
    const btn     = document.getElementById("regBtn");
    const spinner = document.getElementById("spinner");
    const btnText = document.getElementById("btnText");
    btn.classList.add('loading');
    btnText.style.display = 'none';
    spinner.style.display = 'block';

    try {
        const response = await fetch(BASE_URL + "/auth/register", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ name, email, password })
        });

        if (response.status === 201) {
            msg.textContent = '✓ Registered! Redirecting to login…';
            msg.className   = 'msg success';
            setTimeout(() => { window.location.href = "index.html"; }, 1200);

        } else if (response.status === 409) {
            msg.textContent = 'Email already registered. Please login.';
            msg.className   = 'msg error';
        } else {
            msg.textContent = 'Registration failed. Please try again.';
            msg.className   = 'msg error';
        }

    } catch (err) {
        msg.textContent = 'Network error. Is the server running?';
        msg.className   = 'msg error';
    } finally {
        btn.classList.remove('loading');
        btnText.style.display = 'block';
        spinner.style.display = 'none';
    }
}