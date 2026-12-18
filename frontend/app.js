
const API_URL = "http://localhost:8080/api/requests";

const form = document.getElementById("requestForm");
const requestsDiv = document.getElementById("requests");
const message = document.getElementById("message");
const refreshBtn = document.getElementById("refreshBtn");

form.addEventListener("submit", async (event) => {
    event.preventDefault();

    const request = {
        requesterName: document.getElementById("requesterName").value,
        title: document.getElementById("title").value,
        category: document.getElementById("category").value,
        description: document.getElementById("description").value
    };

    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(request)
        });

        if (!response.ok) {
            throw new Error("Failed to submit request");
        }

        message.textContent = "Request submitted successfully!";
        form.reset();
        loadRequests();

    } catch (error) {
        message.textContent = "Error: " + error.message;
    }
});

async function loadRequests() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to load requests");
        }

        const requests = await response.json();

        requestsDiv.innerHTML = "";

        requests.forEach(request => {
            const card = document.createElement("div");
            card.className = "request-card";

            card.innerHTML = `
                <h3>${request.title}</h3>
                <p><strong>Name:</strong> ${request.requesterName}</p>
                <p><strong>Category:</strong> ${request.category}</p>
                <p>${request.description}</p>
                <p><strong>Status:</strong> ${request.status || "Pending"}</p>
            `;

            requestsDiv.appendChild(card);
        });

    } catch (error) {
        requestsDiv.textContent = "Unable to load requests. Check backend.";
    }
}

refreshBtn.addEventListener("click", loadRequests);

loadRequests();
