document.getElementById('register-btn').addEventListener('click', function() {
    const user = document.getElementById('reg-username').value;
    const email = document.getElementById('reg-email').value;
    const pass = document.getElementById('reg-password').value;
    const confirmPass = document.getElementById('reg-confirm-password').value;
    
    let isValid = true;

    if (!user) {
        document.getElementById('reg-username-error').style.display = 'block';
        isValid = false;
    } else {
        document.getElementById('reg-username-error').style.display = 'none';
    }

    if (!email || !email.includes('@')) {
        document.getElementById('reg-email-error').style.display = 'block';
        isValid = false;
    } else {
        document.getElementById('reg-email-error').style.display = 'none';
    }

    if (!pass) {
        document.getElementById('reg-password-error').style.display = 'block';
        isValid = false;
    } else {
        document.getElementById('reg-password-error').style.display = 'none';
    }

    if (pass !== confirmPass || !confirmPass) {
        document.getElementById('reg-confirm-password-error').style.display = 'block';
        isValid = false;
    } else {
        document.getElementById('reg-confirm-password-error').style.display = 'none';
    }

    if (isValid) {
        // Save user to localStorage
        let users = JSON.parse(localStorage.getItem('users')) || [];
        // Check if username exists
        if(users.some(u => u.username === user)) {
            const err = document.getElementById('form-error');
            err.innerText = "Username already exists.";
            err.style.display = 'block';
            return;
        }

        users.push({ username: user, email: email, password: pass });
        localStorage.setItem('users', JSON.stringify(users));
        
        alert('Registration successful! Please login.');
        window.location.href = 'login.html';
    }
});
