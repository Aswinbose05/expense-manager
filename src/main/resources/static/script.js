const API_URL = "http://localhost:8080/expenses";

// Load Expenses
async function loadExpenses() {

    const response = await fetch(API_URL);

    const expenses = await response.json();

    const table = document.getElementById("expenseTable");

    table.innerHTML = "";

    expenses.forEach(expense => {

        table.innerHTML += `
            <tr>
                <td>${expense.title}</td>
                <td>${expense.amount}</td>
                <td>${expense.category}</td>
                <td>${expense.date}</td>
                <td>${expense.description}</td>

                <td>
                    <button onclick="deleteExpense(${expense.id})">
                        Delete
                    </button>
                </td>
            </tr>
        `;
    });
}

// Add Expense
async function addExpense() {

    const expense = {

        title: document.getElementById("title").value,
        amount: document.getElementById("amount").value,
        category: document.getElementById("category").value,
        date: document.getElementById("date").value,
        description: document.getElementById("description").value
    };

    await fetch(API_URL, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(expense)
    });

    loadExpenses();
}

// Delete Expense
async function deleteExpense(id) {

    await fetch(`${API_URL}/${id}`, {
        method: "DELETE"
    });

    loadExpenses();
}

loadExpenses();