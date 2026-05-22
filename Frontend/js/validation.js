// validation.js

document.addEventListener('DOMContentLoaded', () => {
    // Check if we are on the login page
    const loginForm = document.getElementById('login-form');
    if (loginForm) {
        loginForm.addEventListener('submit', (e) => {
            e.preventDefault();
            
            const usernameInput = document.getElementById('username');
            const passwordInput = document.getElementById('password');
            const usernameError = document.getElementById('username-error');
            const passwordError = document.getElementById('password-error');
            const formError = document.getElementById('form-error');

            let isValid = true;

            // Reset errors
            usernameError.style.display = 'none';
            passwordError.style.display = 'none';
            formError.style.display = 'none';

            const username = usernameInput.value.trim();
            const password = passwordInput.value.trim();

            if (!username) {
                usernameError.textContent = "Username is required.";
                usernameError.style.display = 'block';
                isValid = false;
            }

            if (!password) {
                passwordError.textContent = "Password is required.";
                passwordError.style.display = 'block';
                isValid = false;
            }

            if (!isValid) return;

            // Security Testing Scenarios
            // Check for SQL injection or Script Injection patterns manually to show error
            const sqlInjectionPattern = /' OR '1'='1/i;
            const scriptInjectionPattern = /<script.*?>/i;

            if (sqlInjectionPattern.test(username) || scriptInjectionPattern.test(username)) {
                formError.textContent = "Security Error: Invalid characters detected.";
                formError.style.display = 'block';
                return;
            }

            // Valid login check
            let users = JSON.parse(localStorage.getItem('users')) || [];
            const validUser = users.find(u => u.username === username && u.password === password);

            if ((username === 'admin' && password === 'admin123') || validUser) {
                localStorage.setItem('isLoggedIn', 'true');
                localStorage.setItem('username', username);
                window.location.href = 'home.html';
            } else {
                formError.textContent = "Invalid username or password.";
                formError.style.display = 'block';
            }
        });
    }

    // Checkout Form Validation
    const checkoutForm = document.getElementById('checkout-form');
    if (checkoutForm) {
        checkoutForm.addEventListener('submit', (e) => {
            e.preventDefault();
            const address = document.getElementById('address').value.trim();
            const phone = document.getElementById('phone').value.trim();
            const formError = document.getElementById('form-error');

            formError.style.display = 'none';

            if (!address) {
                formError.textContent = "Address cannot be empty.";
                formError.style.display = 'block';
                return;
            }

            // Simple phone validation
            const phoneRegex = /^[0-9]{10}$/;
            if (!phoneRegex.test(phone)) {
                formError.textContent = "Please enter a valid 10-digit phone number.";
                formError.style.display = 'block';
                return;
            }

            // Store address temporarily and move to payment
            localStorage.setItem('shippingAddress', address);
            window.location.href = 'payment.html';
        });
    }

    // Payment Form Validation
    const paymentForm = document.getElementById('payment-form');
    if (paymentForm) {
        paymentForm.addEventListener('submit', (e) => {
            e.preventDefault();
            const cardNumber = document.getElementById('card-number').value.replace(/\s/g, '');
            const formError = document.getElementById('form-error');

            formError.style.display = 'none';

            if (!cardNumber) {
                formError.textContent = "Payment fields cannot be empty.";
                formError.style.display = 'block';
                return;
            }

            // Basic 16-digit validation
            if (!/^[0-9]{16}$/.test(cardNumber)) {
                formError.textContent = "Invalid card number. Must be 16 digits.";
                formError.style.display = 'block';
                return;
            }

            // Clear cart and complete order
            localStorage.removeItem('cart');
            window.location.href = 'orders.html';
        });
    }

    // Logout handling
    const logoutBtn = document.getElementById('logout-btn');
    if (logoutBtn) {
        logoutBtn.addEventListener('click', (e) => {
            e.preventDefault();
            localStorage.removeItem('isLoggedIn');
            localStorage.removeItem('username');
            window.location.href = 'login.html';
        });
    }
});
