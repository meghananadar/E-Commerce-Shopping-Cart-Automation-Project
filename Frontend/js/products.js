// products.js

const mockProducts = [
    {
        id: 1,
        name: "Wireless Noise-Cancelling Headphones",
        price: 299.99,
        category: "Electronics",
        description: "Premium over-ear headphones with active noise cancellation and 30-hour battery life.",
        image: "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500&q=80"
    },
    {
        id: 2,
        name: "Smart Watch Series 8",
        price: 399.00,
        category: "Electronics",
        description: "Advanced health tracking, water resistance, and seamless smartphone integration.",
        image: "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500&q=80"
    },
    {
        id: 3,
        name: "Minimalist Leather Backpack",
        price: 129.50,
        category: "Fashion",
        description: "Stylish and durable leather backpack perfect for daily commute or travel.",
        image: "https://images.unsplash.com/photo-1548036328-c9fa89d128fa?w=500&q=80"
    },
    {
        id: 4,
        name: "Mechanical Gaming Keyboard",
        price: 149.99,
        category: "Electronics",
        description: "RGB backlit mechanical keyboard with tactile switches for precision gaming.",
        image: "https://images.unsplash.com/photo-1595225476474-87563907a212?w=500&q=80"
    },
    {
        id: 5,
        name: "Premium Coffee Beans",
        price: 24.99,
        category: "Groceries",
        description: "Freshly roasted single-origin arabica coffee beans. 1lb bag.",
        image: "https://images.unsplash.com/photo-1559525839-b184a4d698c7?w=500&q=80"
    },
    {
        id: 6,
        name: "Yoga Mat with Alignment Lines",
        price: 45.00,
        category: "Fitness",
        description: "Eco-friendly, non-slip yoga mat featuring alignment lines for perfect posture.",
        image: "https://images.unsplash.com/photo-1592432678016-e910b452f9a2?w=500&q=80"
    }
];

function checkAuth() {
    if (localStorage.getItem('isLoggedIn') !== 'true') {
        window.location.href = 'login.html';
    }
    const userDisplay = document.getElementById('user-display');
    if (userDisplay) {
        userDisplay.textContent = `Hello, ${localStorage.getItem('username')}`;
    }
}

function updateCartCount() {
    const cart = JSON.parse(localStorage.getItem('cart')) || [];
    const count = cart.reduce((total, item) => total + item.quantity, 0);
    const cartCountEl = document.getElementById('cart-count');
    if (cartCountEl) {
        cartCountEl.textContent = count;
        cartCountEl.style.display = count > 0 ? 'inline-block' : 'none';
    }
}

function addToCart(productId) {
    const product = mockProducts.find(p => p.id === productId);
    if (!product) return;

    let cart = JSON.parse(localStorage.getItem('cart')) || [];
    const existingItem = cart.find(item => item.id === productId);

    if (existingItem) {
        existingItem.quantity += 1;
    } else {
        cart.push({ ...product, quantity: 1 });
    }

    localStorage.setItem('cart', JSON.stringify(cart));
    updateCartCount();
    
    // Optional feedback
    // alert(`${product.name} added to cart!`);
}

function addToWishlist(productId) {
    const product = mockProducts.find(p => p.id === productId);
    if (!product) return;

    let wishlist = JSON.parse(localStorage.getItem('wishlist')) || [];
    if (!wishlist.find(item => item.id === productId)) {
        wishlist.push(product);
        localStorage.setItem('wishlist', JSON.stringify(wishlist));
        alert(`${product.name} added to wishlist!`);
    } else {
        alert(`${product.name} is already in your wishlist.`);
    }
}

function renderProducts(productsToRender) {
    const container = document.getElementById('product-list');
    if (!container) return;

    container.innerHTML = '';
    
    if (productsToRender.length === 0) {
        container.innerHTML = '<div style="grid-column: 1/-1; text-align: center; padding: 3rem; background: var(--card-bg); border-radius: var(--radius);"><h3 style="margin-bottom: 1rem;">No products found</h3><p>Try adjusting your search or filters.</p></div>';
        return;
    }

    productsToRender.forEach(product => {
        const card = document.createElement('div');
        card.className = 'product-card';
        card.innerHTML = `
            <img src="${product.image}" alt="${product.name}" class="product-img">
            <div class="product-info">
                <h3 class="product-title">${product.name}</h3>
                <p class="product-price">$${product.price.toFixed(2)}</p>
                <p class="product-desc">${product.description}</p>
                <div style="display:flex; gap:10px; margin-top:10px;">
                    <button class="btn btn-primary" style="flex:1;" onclick="addToCart(${product.id})" id="add-to-cart-${product.id}">Add to Cart</button>
                    <button class="btn" style="flex:1; background-color:#ff4757; color:white;" onclick="addToWishlist(${product.id})" id="add-to-wishlist-${product.id}">Wishlist</button>
                </div>
            </div>
        `;
        container.appendChild(card);
    });
}

document.addEventListener('DOMContentLoaded', () => {
    checkAuth();
    updateCartCount();

    const isProductsPage = document.getElementById('product-list');
    if (isProductsPage) {
        renderProducts(mockProducts);

        // Search & Filter logic
        const searchInput = document.getElementById('search-input');
        const categoryFilter = document.getElementById('category-filter');
        const searchBtn = document.getElementById('search-btn');

        if (searchBtn && searchInput) {
            const executeSearch = () => {
                const query = searchInput.value.toLowerCase().trim();
                const category = categoryFilter ? categoryFilter.value : 'all';
                
                let filtered = mockProducts;
                
                if (category !== 'all') {
                    filtered = filtered.filter(p => p.category.toLowerCase() === category.toLowerCase());
                }
                
                if (query) {
                    filtered = filtered.filter(p => p.name.toLowerCase().includes(query) || p.description.toLowerCase().includes(query));
                }
                
                renderProducts(filtered);
            };

            searchBtn.addEventListener('click', executeSearch);

            if (categoryFilter) {
                categoryFilter.addEventListener('change', executeSearch);
            }

            // Allow enter key search
            searchInput.addEventListener('keyup', (e) => {
                if (e.key === 'Enter') {
                    executeSearch();
                }
            });
        }
    }
});
