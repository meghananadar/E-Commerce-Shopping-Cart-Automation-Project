// cart.js

function renderCart() {
    const cartContainer = document.getElementById('cart-items');
    const summaryTotal = document.getElementById('cart-total');
    if (!cartContainer || !summaryTotal) return;

    const cart = JSON.parse(localStorage.getItem('cart')) || [];
    cartContainer.innerHTML = '';
    
    if (cart.length === 0) {
        cartContainer.innerHTML = '<p class="text-center" style="padding: 2rem;">Your cart is empty.</p>';
        summaryTotal.textContent = '$0.00';
        document.getElementById('checkout-btn').style.display = 'none';
        return;
    }

    document.getElementById('checkout-btn').style.display = 'block';

    let total = 0;
    cart.forEach((item, index) => {
        total += item.price * item.quantity;
        const div = document.createElement('div');
        div.className = 'cart-item';
        div.innerHTML = `
            <img src="${item.image}" alt="${item.name}">
            <div class="cart-item-info">
                <h4>${item.name}</h4>
                <p style="color: var(--primary-color); font-weight: bold;">$${item.price.toFixed(2)}</p>
            </div>
            <div class="cart-item-actions">
                <button class="qty-btn" onclick="updateQty(${index}, -1)">-</button>
                <span>${item.quantity}</span>
                <button class="qty-btn" onclick="updateQty(${index}, 1)">+</button>
                <button class="btn btn-danger" onclick="removeItem(${index})" style="padding: 0.5rem 1rem; margin-left: 1rem;">Remove</button>
            </div>
        `;
        cartContainer.appendChild(div);
    });

    summaryTotal.textContent = `$${total.toFixed(2)}`;
    // Also save total for checkout
    localStorage.setItem('cartTotal', total.toFixed(2));
}

function updateQty(index, change) {
    let cart = JSON.parse(localStorage.getItem('cart')) || [];
    if (cart[index]) {
        cart[index].quantity += change;
        if (cart[index].quantity <= 0) {
            cart.splice(index, 1);
        }
        localStorage.setItem('cart', JSON.stringify(cart));
        renderCart();
        updateCartCount(); // from products.js
    }
}

function removeItem(index) {
    let cart = JSON.parse(localStorage.getItem('cart')) || [];
    cart.splice(index, 1);
    localStorage.setItem('cart', JSON.stringify(cart));
    renderCart();
    updateCartCount();
}

document.addEventListener('DOMContentLoaded', () => {
    // If not logged in, redirect
    if (localStorage.getItem('isLoggedIn') !== 'true') {
        window.location.href = 'login.html';
    }

    const userDisplay = document.getElementById('user-display');
    if (userDisplay) {
        userDisplay.textContent = `Hello, ${localStorage.getItem('username')}`;
    }

    renderCart();
    if(typeof updateCartCount === 'function') {
        updateCartCount();
    }
});
