const BASE_URL = "http://localhost:8080";
const token = localStorage.getItem("token");

if (!token) {
    window.location.href = "index.html";
}

function logout() {
    localStorage.removeItem("token");
    window.location.href = "index.html";
}

async function loadTasks() {

    const response = await fetch(BASE_URL + "/tasks", {
        headers: {
            "Authorization": "Bearer " + token
        }
    });

    if (!response.ok) {
        alert("Session expired. Please login again.");
        localStorage.removeItem("token");
        window.location.href = "index.html";
        return;
    }

    const tasks = await response.json();

    document.getElementById("todo").innerHTML = "";
    document.getElementById("inprogress").innerHTML = "";
    document.getElementById("done").innerHTML = "";

    tasks.forEach(task => {

        const div = document.createElement("div");
        div.className = "task-card";

        const title = document.createElement("strong");
        title.textContent = task.title;

        const desc = document.createElement("p");
        desc.textContent = task.description;

        const status = document.createElement("small");
        status.textContent = "Status: " + task.status;

        const inProgressBtn = document.createElement("button");
        inProgressBtn.textContent = "In Progress";
        inProgressBtn.onclick = () => updateStatus(task.id, "IN_PROGRESS");

        const doneBtn = document.createElement("button");
        doneBtn.textContent = "Done";
        doneBtn.onclick = () => updateStatus(task.id, "DONE");

        const deleteBtn = document.createElement("button");
        deleteBtn.textContent = "Delete";
        deleteBtn.onclick = () => deleteTask(task.id);

        div.appendChild(title);
        div.appendChild(desc);
        div.appendChild(status);
        div.appendChild(document.createElement("br"));
        div.appendChild(inProgressBtn);
        div.appendChild(doneBtn);
        div.appendChild(deleteBtn);

        if (task.status === "TODO") {
            document.getElementById("todo").appendChild(div);
        } 
        else if (task.status === "IN_PROGRESS") {
            document.getElementById("inprogress").appendChild(div);
        } 
        else {
            document.getElementById("done").appendChild(div);
        }
    });
}

async function createTask() {

    const title = document.getElementById("title").value;
    const description = document.getElementById("description").value;
    const departmentId = document.getElementById("departmentId").value;

    if (!title || !description || !departmentId) {
        alert("Please fill in all fields!");
        return;
    }

    const res = await fetch(BASE_URL + "/tasks", {
        method: "POST",
        headers: {
            "Authorization": "Bearer " + token,
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            departmentId: parseInt(departmentId),
            title: title,
            description: description
        })
    });

    if (!res.ok) {
        alert("Failed to create task!");
        return;
    }

    document.getElementById("title").value = "";
    document.getElementById("description").value = "";
    document.getElementById("departmentId").value = "";

    loadTasks();
}

async function updateStatus(id, status) {

    const res = await fetch(BASE_URL + `/tasks/${id}/status?status=${status}`, {
        method: "PUT",
        headers: {
            "Authorization": "Bearer " + token
        }
    });

    if (!res.ok) {
        alert("Failed to update task status!");
        return;
    }

    loadTasks();
}

async function deleteTask(id) {

    const res = await fetch(BASE_URL + `/tasks/${id}`, {
        method: "DELETE",
        headers: {
            "Authorization": "Bearer " + token
        }
    });

    if (!res.ok) {
        alert("Failed to delete task!");
        return;
    }

    loadTasks();
}

loadTasks();

