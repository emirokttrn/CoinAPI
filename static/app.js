const API_BASE = 'http://localhost:8080/CRIPTO/API/V1';

// Navigation
document.querySelectorAll('.nav-item').forEach(item => {
    item.addEventListener('click', () => {
        document.querySelectorAll('.nav-item').forEach(i => i.classList.remove('active'));
        document.querySelectorAll('.page').forEach(p => p.classList.remove('active'));
        item.classList.add('active');
        document.getElementById(item.dataset.page).classList.add('active');
        loadPage(item.dataset.page);
    });
});

function loadPage(page) {
    if (page === 'portfolio') loadPortfolio();
    if (page === 'coins') loadCoins();
    if (page === 'market') loadMarket();
    if (page === 'users') loadUsers();
}

// ==================== MARKET ====================
async function loadMarket() {
    const tbody = document.querySelector('#market-table tbody');
    tbody.innerHTML = '<tr><td colspan="5">Yükleniyor...</td></tr>';
    try {
        const res = await fetch(`${API_BASE}/coins/market`);
        const coins = await res.json();
        tbody.innerHTML = '';
        coins.forEach(coin => {
            const change = coin.price_change_percentage_24h;
            const changeColor = change >= 0 ? '#16a34a' : '#dc2626';
            const changeText = change != null ? change.toFixed(2) + '%' : 'N/A';
            tbody.innerHTML += `
                <tr>
                    <td>${coin.market_cap_rank}</td>
                    <td><img src="${coin.image}" width="24" style="vertical-align:middle;margin-right:8px">${coin.name} <span class="symbol">${coin.symbol.toUpperCase()}</span></td>
                    <td>$${coin.current_price.toLocaleString()}</td>
                    <td style="color:${changeColor};font-weight:600">${changeText}</td>
                    <td>$${coin.market_cap.toLocaleString()}</td>
                </tr>`;
        });
    } catch (e) {
        tbody.innerHTML = '<tr><td colspan="5">Veri yüklenemedi</td></tr>';
    }
}

// ==================== COINS ====================
async function loadCoins() {
    const container = document.getElementById('coins-container');
    container.innerHTML = 'Yükleniyor...';
    try {
        const res = await fetch(`${API_BASE}/coins`);
        const coins = await res.json();
        container.innerHTML = '';
        coins.forEach(coin => {
            container.innerHTML += `
                <div class="card">
                    <div class="card-header">
                        <h3>${coin.name}</h3>
                        <span class="badge">${coin.symbol.toUpperCase()}</span>
                    </div>
                    <p class="gecko-id">CoinGecko ID: ${coin.coinGeckoId}</p>
                    <button class="btn-danger" onclick="deleteCoin(${coin.id})">Sil</button>
                </div>`;
        });
    } catch (e) {
        container.innerHTML = 'Veri yüklenemedi';
    }
}

async function addCoin() {
    const symbol = document.getElementById('coin-symbol').value;
    const name = document.getElementById('coin-name').value;
    const coinGeckoId = document.getElementById('coin-gecko-id').value;
    try {
        await fetch(`${API_BASE}/coins`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ symbol, name, coinGeckoId })
        });
        closeModal('coin-modal');
        loadCoins();
    } catch (e) {
        alert('Coin eklenemedi');
    }
}

async function deleteCoin(id) {
    if (!confirm('Silmek istediğinize emin misiniz?')) return;
    await fetch(`${API_BASE}/coins/${id}`, { method: 'DELETE' });
    loadCoins();
}

// ==================== USERS ====================
async function loadUsers() {
    const container = document.getElementById('users-container');
    container.innerHTML = 'Yükleniyor...';
    try {
        const res = await fetch(`${API_BASE}/users`);
        const users = await res.json();
        container.innerHTML = '';
        users.forEach(user => {
            container.innerHTML += `
                <div class="card">
                    <div class="card-header">
                        <h3>${user.name}</h3>
                    </div>
                    <p>${user.email}</p>
                    <button class="btn-danger" onclick="deleteUser(${user.id})">Sil</button>
                </div>`;
        });
    } catch (e) {
        container.innerHTML = 'Veri yüklenemedi';
    }
}

async function addUser() {
    const name = document.getElementById('user-name').value;
    const email = document.getElementById('user-email').value;
    const password = document.getElementById('user-password').value;
    try {
        const res = await fetch(`${API_BASE}/users`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ name, email, password })
        });
        if (!res.ok) {
            const err = await res.json();
            alert(JSON.stringify(err));
            return;
        }
        closeModal('user-modal');
        loadUsers();
    } catch (e) {
        alert('Kullanıcı eklenemedi');
    }
}

async function deleteUser(id) {
    if (!confirm('Silmek istediğinize emin misiniz?')) return;
    await fetch(`${API_BASE}/users/${id}`, { method: 'DELETE' });
    loadUsers();
}

// ==================== PORTFOLIO ====================
async function loadPortfolio() {
    const container = document.getElementById('portfolio-container');
    container.innerHTML = 'Yükleniyor...';
    try {
        const res = await fetch(`${API_BASE}/portfolio`);
        const portfolios = await res.json();
        container.innerHTML = '';
        for (const p of portfolios) {
            let currentPrice = null;
            let profitLoss = null;
            let profitLossColor = '#333';
            try {
                const priceRes = await fetch(`${API_BASE}/coins/price/${p.coin.coinGeckoId}`);
                const priceData = await priceRes.json();
                currentPrice = priceData.price;
                const currentValue = currentPrice * p.amount;
                const buyValue = p.averageBuyPrice * p.amount;
                profitLoss = currentValue - buyValue;
                profitLossColor = profitLoss >= 0 ? '#16a34a' : '#dc2626';
            } catch (e) {}

            container.innerHTML += `
                <div class="card">
                    <div class="card-header">
                        <h3>${p.coin.name}</h3>
                        <span class="badge">${p.coin.symbol.toUpperCase()}</span>
                    </div>
                    <p>Kullanıcı: ${p.user.name}</p>
                    <p>Miktar: ${p.amount}</p>
                    <p>Ort. Alış: $${p.averageBuyPrice}</p>
                    ${currentPrice ? `<p>Anlık Fiyat: $${currentPrice.toLocaleString()}</p>` : ''}
                    ${profitLoss != null ? `<p style="color:${profitLossColor};font-weight:600">Kar/Zarar: $${profitLoss.toFixed(2)}</p>` : ''}
                    <button class="btn-danger" onclick="deletePortfolio(${p.id})">Sil</button>
                </div>`;
        }
    } catch (e) {
        container.innerHTML = 'Veri yüklenemedi';
    }
}

async function addPortfolio() {
    const userId = document.getElementById('portfolio-user-id').value;
    const coinId = document.getElementById('portfolio-coin-id').value;
    const amount = document.getElementById('portfolio-amount').value;
    const averageBuyPrice = document.getElementById('portfolio-avg-price').value;
    try {
        await fetch(`${API_BASE}/portfolio`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ userId: parseInt(userId), coinId: parseInt(coinId), amount: parseFloat(amount), averageBuyPrice: parseFloat(averageBuyPrice) })
        });
        closeModal('portfolio-modal');
        loadPortfolio();
    } catch (e) {
        alert('Portföy eklenemedi');
    }
}

async function deletePortfolio(id) {
    if (!confirm('Silmek istediğinize emin misiniz?')) return;
    await fetch(`${API_BASE}/portfolio/${id}`, { method: 'DELETE' });
    loadPortfolio();
}

// ==================== MODAL ====================
function openModal(id) {
    document.getElementById(id).style.display = 'flex';
}

function closeModal(id) {
    document.getElementById(id).style.display = 'none';
}

// İlk yükleme
loadPage('market');