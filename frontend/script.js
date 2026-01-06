// Backend base URL (Spark runs on 4567)
const BASE_URL = "http://localhost:4567";

// Show sections
function showSection(id) {
    document.querySelectorAll(".section").forEach(sec => {
        sec.style.display = "none";
    });
    document.getElementById(id).style.display = "block";
}

// ================= CREATE ACCOUNT =================
function createAccount() {
    const accNo = document.getElementById("c-acc").value;
    const name = document.getElementById("c-name").value;

    fetch(BASE_URL + "/create", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            accNo: accNo,
            name: name
        })
    })
    .then(res => res.json())
    .then(msg => {
        document.getElementById("create-result").innerText = msg;
    });
}

// ================= DEPOSIT =================
function deposit() {
    fetch(BASE_URL + "/deposit", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            accNo: document.getElementById("d-acc").value,
            amount: document.getElementById("d-amount").value
        })
    })
    .then(res => res.json())
    .then(msg => {
        document.getElementById("deposit-result").innerText = msg;
    });
}

// ================= WITHDRAW =================
function withdraw() {
    fetch(BASE_URL + "/withdraw", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            accNo: document.getElementById("w-acc").value,
            amount: document.getElementById("w-amount").value
        })
    })
    .then(res => res.json())
    .then(msg => {
        document.getElementById("withdraw-result").innerText = msg;
    });
}

// ================= CHECK BALANCE =================
function viewAccount() {
    const acc = document.getElementById("v-acc").value;

    fetch(BASE_URL + "/balance/" + acc)
        .then(res => res.json())
        .then(balance => {
            document.getElementById("view-result").innerText =
                "Balance: ₹" + balance;
        });
}
function transfer() {
    fetch(BASE_URL + "/transfer", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            fromAcc: document.getElementById("t-from").value,
            toAcc: document.getElementById("t-to").value,
            amount: document.getElementById("t-amount").value
        })
    })
    .then(res => res.json())
    .then(msg => {
        document.getElementById("transfer-result").innerText = msg;
    });
}
function viewAccount() {
    const acc = document.getElementById("v-acc").value;

    fetch(BASE_URL + "/account/" + acc)
        .then(res => res.json())
        .then(data => {
            if (typeof data === "string") {
                document.getElementById("view-result").innerText = data;
            } else {
                document.getElementById("view-result").innerText =
                    "Name: " + data.name + "\nBalance: ₹" + data.balance;
            }
        });
}

