const money = new Intl.NumberFormat("en-IN", {
    style: "currency",
    currency: "INR"
});

const grams = new Intl.NumberFormat("en-IN", {
    maximumFractionDigits: 2
});

const state = {
    items: []
};

async function api(path) {
    const response = await fetch(path);
    if (!response.ok) {
        throw new Error(`Request failed: ${response.status}`);
    }
    return response.json();
}

async function loadDashboard() {
    const [summary, goldRate, silverRate] = await Promise.all([
        api("/api/items/summary"),
        api("/api/rates/latest/GOLD"),
        api("/api/rates/latest/SILVER")
    ]);

    const gold = summary.find(item => item.metalType === "GOLD");
    const silver = summary.find(item => item.metalType === "SILVER");

    document.getElementById("goldStock").textContent = `${gold?.totalQuantity ?? 0} pcs`;
    document.getElementById("goldWeight").textContent = `${grams.format(gold?.totalNetWeightGrams ?? 0)} g net weight`;
    document.getElementById("silverStock").textContent = `${silver?.totalQuantity ?? 0} pcs`;
    document.getElementById("silverWeight").textContent = `${grams.format(silver?.totalNetWeightGrams ?? 0)} g net weight`;
    document.getElementById("goldRate").textContent = money.format(goldRate.ratePerGram);
    document.getElementById("silverRate").textContent = money.format(silverRate.ratePerGram);
}

async function loadItems() {
    state.items = await api("/api/items?status=AVAILABLE");
    renderItemOptions();
    renderItemsTable();
}

function renderItemOptions() {
    const select = document.getElementById("itemSelect");
    select.innerHTML = state.items
        .map(item => `<option value="${item.id}">${item.sku} - ${item.name}</option>`)
        .join("");
}

function renderItemsTable() {
    const table = document.getElementById("itemsTable");
    table.innerHTML = state.items.map(item => `
        <tr>
            <td>${item.sku}</td>
            <td>${item.name}</td>
            <td><span class="metal ${item.metalType}">${item.metalType}</span></td>
            <td>${item.purity}%</td>
            <td>${grams.format(item.grossWeightGrams)} g</td>
            <td>${item.quantity}</td>
        </tr>
    `).join("");
}

async function calculatePrice(event) {
    event.preventDefault();
    const itemId = document.getElementById("itemSelect").value;
    const quantity = document.getElementById("quantityInput").value;
    const result = document.getElementById("priceResult");

    if (!itemId) {
        result.className = "result empty";
        result.textContent = "No available jewellery item found.";
        return;
    }

    result.className = "result empty";
    result.textContent = "Calculating...";

    try {
        const price = await api(`/api/bills/preview?itemId=${itemId}&quantity=${quantity}`);
        result.className = "result";
        result.innerHTML = `
            <div class="result-row"><span>Item</span><strong>${price.itemName}</strong></div>
            <div class="result-row"><span>Metal</span><strong>${price.metalType}</strong></div>
            <div class="result-row"><span>Net weight</span><strong>${grams.format(price.netWeightGrams)} g</strong></div>
            <div class="result-row"><span>Purity</span><strong>${price.purity}%</strong></div>
            <div class="result-row"><span>Metal amount</span><strong>${money.format(price.metalAmount)}</strong></div>
            <div class="result-row"><span>Making charge</span><strong>${money.format(price.makingCharge)}</strong></div>
            <div class="result-row"><span>Wastage</span><strong>${money.format(price.wastageCharge)}</strong></div>
            <div class="result-row"><span>Stone charge</span><strong>${money.format(price.stoneCharge)}</strong></div>
            <div class="result-row total"><span>Total</span><strong>${money.format(price.lineTotal)}</strong></div>
        `;
    } catch (error) {
        result.className = "result empty";
        result.textContent = "Could not calculate price. Please check item and quantity.";
    }
}

async function refresh() {
    await Promise.all([loadDashboard(), loadItems()]);
}

document.getElementById("priceForm").addEventListener("submit", calculatePrice);
document.getElementById("refreshButton").addEventListener("click", refresh);

refresh().catch(() => {
    document.getElementById("priceResult").textContent = "Could not load inventory data.";
});
