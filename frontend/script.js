// ==========================================
// 1. SHARED CONFIGURATION & HELPERS
// ==========================================
const SERVER_URL = "http://localhost:8080";

// Dynamically fetch the token from localStorage on every request
function getToken() {
    return localStorage.getItem("token");
}

/**
 * Helper to safely handle fetch responses.
 * Prevents "Unexpected end of JSON input" errors when the server returns an empty body.
 */
function handleResponse(response) {
    if (!response.ok) {
        return response.text().then(text => {
            let errorMessage = "Request failed";
            try {
                const errorData = text ? JSON.parse(text) : {};
                errorMessage = errorData.message || errorMessage;
            } catch (e) {
                errorMessage = text || errorMessage;
            }
            throw new Error(errorMessage);
        });
    }

    // Read response as text first to see if it's empty
    return response.text().then(text => {
        return text ? JSON.parse(text) : null; 
    });
}


// ==========================================
// 2. AUTHENTICATION PAGES (LOGIN / REGISTER)
// ==========================================

function login() {
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    if (!email || !password) {
        alert("Please fill in all fields.");
        return;
    }

    fetch(`${SERVER_URL}/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
    })
    .then(handleResponse)
    .then(data => {
        if (data && data.token) {
            localStorage.setItem("token", data.token);
            window.location.href = "todos.html";
        } else {
            throw new Error("No token received from server.");
        }
    })
    .catch(error => {
        alert("Login Error: " + error.message);
    });
}

function register() {
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    if (!email || !password) {
        alert("Please fill in all fields.");
        return;
    }

    fetch(`${SERVER_URL}/auth/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
    })
    .then(handleResponse)
    .then(() => {
        alert("Registration successful! Please login");
        window.location.href = "login.html";
    })
    .catch(error => {
        alert("Registration Error: " + error.message);
    });
}


// ==========================================
// 3. TODOS PAGE LOGIC
// ==========================================

function createTodoCard(todo) {
    const card = document.createElement("div");
    card.classList.add("todo-card");
    
    // Checkbox for completion status
    const checkbox = document.createElement("input");
    checkbox.type = "checkbox";
    checkbox.checked = todo.isCompleted;
    checkbox.addEventListener("change", function () {
        const updatedTodo = { ...todo, isCompleted: checkbox.checked };
        updateTodoStatus(updatedTodo);
    });
    
    // Todo Title text
    const span = document.createElement("span");
    span.textContent = todo.title;

    if (todo.isCompleted) {
        span.style.textDecoration = "line-through";
        span.style.color = "#aaa";
    }
    
    // Delete Button
    const deleteBtn = document.createElement("button");
    deleteBtn.textContent = "X";
    deleteBtn.onclick = function () {
        deleteTodo(todo.id);
    };

    card.appendChild(checkbox);
    card.appendChild(span);
    card.appendChild(deleteBtn);

    return card;
}

function loadTodos() {
    const token = getToken();
    if (!token) {
        alert("Please login first");
        window.location.href = "login.html";
        return;
    }
    
    fetch(`${SERVER_URL}/all`, {
        method: "GET",
        headers: {
            "Authorization": `Bearer ${token}`
        }
    })
    .then(handleResponse)
    .then(data => {
        const todoList = document.getElementById("todo-list");
        todoList.innerHTML = "";
        
        if (!data || data.length === 0) {
            todoList.innerHTML = "<p>No todos found. Add some!</p>";
            return;
        }
        
        data.forEach(todo => {
            const todoCard = createTodoCard(todo);
            todoList.appendChild(todoCard);
        });
    })
    .catch(error => {
        alert("Error loading todos: " + error.message);
        document.getElementById("todo-list").innerHTML = "<p>No todos found. Add some!</p>";
    });
}

function addTodo() {
    const input = document.getElementById("new-todo");
    const todoText = input.value.trim();
    if (todoText === "") {
        return;
    }

    const token = getToken();
    fetch(`${SERVER_URL}/create`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": `Bearer ${token}`
        },
        body: JSON.stringify({ title: todoText, isCompleted: false })
    })
    .then(handleResponse)
    .then(() => {
        input.value = "";
        loadTodos(); // Refresh the list
    })
    .catch(error => {
        alert("Error adding todo: " + error.message);
    });
}

function updateTodoStatus(todo) {
    const token = getToken();
    fetch(`${SERVER_URL}/update`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json", 
            "Authorization": `Bearer ${token}`
        },
        body: JSON.stringify(todo)
    })
    .then(handleResponse)
    .then(() => {
        loadTodos(); // Refresh to style the updated item properly
    })
    .catch(error => {
        alert("Error updating todo: " + error.message);
    });
}

function deleteTodo(id) {
    const token = getToken();
    fetch(`${SERVER_URL}/did/${id}`, {
        method: "DELETE",
        headers: { 
            "Authorization": `Bearer ${token}` 
        }
    })
    .then(handleResponse)
    .then(() => {
        loadTodos(); // Refresh the list
    })
    .catch(error => {
        alert("Error deleting todo: " + error.message);
    });
}


// ==========================================
// 4. INITIALIZATION
// ==========================================
document.addEventListener("DOMContentLoaded", function () {
    // Only run loadTodos if we are actually on the todos view page
    if (document.getElementById("todo-list")) {
        loadTodos();
    }
});