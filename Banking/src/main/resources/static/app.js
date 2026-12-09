const API_URL = "/api/accounts";

// Automatically load accounts table when accounts.html opens
document.addEventListener("DOMContentLoaded", () => {
    if (document.getElementById("accountsTableBody")) {
        loadAllAccounts();
    }
});

// 1. Create Account -> POST /api/accounts
async function createAccount(event) {
    event.preventDefault();
    const name = document.getElementById("createName").value.trim();
    const pin = parseInt(document.getElementById("createPin").value);
    const balance = parseFloat(document.getElementById("createBalance").value);

    try {
        const res = await fetch(API_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ name, pin, balance })
        });
        if (!res.ok) throw new Error("Failed to create account. Ensure PIN is 6 digits.");

        const data = await res.json();
        showAlert(`Account created for <strong>${data.name}</strong>!<br>Your 11-Digit Account Number is: <strong>${data.accountNumber}</strong>`, "success");
        event.target.reset();
    } catch (err) {
        showAlert(err.message, "error");
    }
}

// 2. Check Balance -> GET /api/accounts/{accountNumber}/balance?pin=...
async function checkBalance(event) {
    event.preventDefault();
    const accNum = document.getElementById("balAccNum").value;
    const pin = document.getElementById("balPin").value;
    const resultBox = document.getElementById("balanceResult");

    try {
        const res = await fetch(`${API_URL}/${accNum}/balance?pin=${pin}`);
        if (!res.ok) throw new Error("Invalid Account Number or PIN.");

        const balance = await res.json();
        resultBox.textContent = `Available Balance: ₹${balance.toFixed(2)}`;
        resultBox.classList.remove("hidden");
        hideAlert();
    } catch (err) {
        resultBox.classList.add("hidden");
        showAlert(err.message, "error");
    }
}

// 3. Deposit Money -> PUT /api/accounts/{accountNumber}/deposit?amount=...
async function depositMoney(event) {
    event.preventDefault();
    const accNum = document.getElementById("depAccNum").value;
    const amount = document.getElementById("depAmount").value;

    try {
        const res = await fetch(`${API_URL}/${accNum}/deposit?amount=${amount}`, { method: "PUT" });
        if (!res.ok) throw new Error("Deposit failed. Check Account Number and amount.");

        const data = await res.json();
        showAlert(`Deposited ₹${amount} into <strong>${data.accountNumber}</strong>.<br>New Balance: <strong>₹${data.balance.toFixed(2)}</strong>`, "success");
        event.target.reset();
    } catch (err) {
        showAlert(err.message, "error");
    }
}

// 4. Withdraw Money -> PUT /api/accounts/{accountNumber}/withdraw?pin=...&amount=...
async function withdrawMoney(event) {
    event.preventDefault();
    const accNum = document.getElementById("withAccNum").value;
    const pin = document.getElementById("withPin").value;
    const amount = document.getElementById("withAmount").value;

    try {
        const res = await fetch(`${API_URL}/${accNum}/withdraw?pin=${pin}&amount=${amount}`, { method: "PUT" });
        if (!res.ok) throw new Error("Withdrawal failed. Check PIN, Account Number, or Balance.");

        const data = await res.json();
        showAlert(`Withdrew ₹${amount} from <strong>${data.accountNumber}</strong>.<br>Remaining Balance: <strong>₹${data.balance.toFixed(2)}</strong>`, "success");
        event.target.reset();
    } catch (err) {
        showAlert(err.message, "error");
    }
}

// 5. List All Accounts -> GET /api/accounts
async function loadAllAccounts() {
    const tbody = document.getElementById("accountsTableBody");
    try {
        const res = await fetch(API_URL);
        const accounts = await res.json();

        if (accounts.length === 0) {
            tbody.innerHTML = `<tr><td colspan="4" class="empty-row">No accounts found. Go to Create Account to open one!</td></tr>`;
            return;
        }

        tbody.innerHTML = accounts.map(acc => `
            <tr>
                <td>${acc.id}</td>
                <td><strong>${acc.accountNumber}</strong></td>
                <td>${acc.name}</td>
                <td>₹${acc.balance.toFixed(2)}</td>
            </tr>
        `).join("");
    } catch (err) {
        tbody.innerHTML = `<tr><td colspan="4" class="empty-row">Error loading accounts from server.</td></tr>`;
    }
}

// 6. Delete Account -> DELETE /api/accounts/{accountNumber}?pin=...
async function deleteAccount(event) {
    event.preventDefault();
    const accNum = document.getElementById("delAccNum").value;
    const pin = document.getElementById("delPin").value;

    try {
        const res = await fetch(`${API_URL}/${accNum}?pin=${pin}`, { method: "DELETE" });
        if (!res.ok) throw new Error("Could not delete account. Check Account Number or PIN.");

        showAlert(`Account <strong>${accNum}</strong> deleted successfully.`, "success");
        event.target.reset();
    } catch (err) {
        showAlert(err.message, "error");
    }
}

function showAlert(htmlMsg, type) {
    const box = document.getElementById("alertBox");
    box.innerHTML = htmlMsg;
    box.className = `alert-box ${type}`;
}

function hideAlert() {
    const box = document.getElementById("alertBox");
    if (box) box.className = "alert-box hidden";
}