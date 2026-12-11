let students = [];
let page = 0;
let totalPages = 1;
const $ = id => document.getElementById(id);

async function api(url, options = {}) {
    const response = await fetch(url, {
        ...options,
        headers: { "Content-Type": "application/json", ...(options.headers || {}) }
    });
    if (!response.ok) {
        let message = "Request failed";
        try { const body = await response.json(); message = body.message || body.error || message; } catch {}
        throw new Error(message);
    }
    if (response.status === 204) return null;
    return response.json();
}

function notify(message) {
    $("toast").textContent = message;
    $("toast").classList.add("show");
    setTimeout(() => $("toast").classList.remove("show"), 2500);
}

async function loadLookups() {
    const [departments, courses] = await Promise.all([
        api("/api/departments"), api("/api/courses")
    ]);
    $("totalDepartments").textContent = departments.length;
    $("totalCourses").textContent = courses.length;
    $("deptFilter").innerHTML = '<option value="">All departments</option>' +
        departments.map(d => `<option value="${d.code}">${d.name}</option>`).join("");
    $("department").innerHTML = departments.map(d =>
        `<option value="${d.id}">${d.name} (${d.code})</option>`).join("");
    $("courses").innerHTML = courses.map(c =>
        `<option value="${c.id}">${c.title}</option>`).join("");
}

async function loadStudents() {
    try {
        const dept = $("deptFilter").value;
        const params = new URLSearchParams({page, size:10});
        if (dept) params.set("dept", dept);
        const result = await api("/students?" + params);
        students = result.content || [];
        totalPages = Math.max(1, result.totalPages || 1);
        $("totalStudents").textContent = result.totalElements ?? students.length;
        $("recordCount").textContent = `${result.totalElements ?? students.length} records`;
        $("pageLabel").textContent = `${page + 1} / ${totalPages}`;
        $("prev").disabled = page <= 0;
        $("next").disabled = page >= totalPages - 1;
        renderStudents();
    } catch (error) {
        $("studentRows").innerHTML = `<tr><td colspan="6" class="empty">${error.message}</td></tr>`;
        notify(error.message);
    }
}

function renderStudents() {
    const query = $("search").value.toLowerCase();
    const filtered = students.filter(s =>
        [s.name, s.email, s.department, ...(s.courses || [])]
            .join(" ").toLowerCase().includes(query)
    );
    $("studentRows").innerHTML = filtered.length ? filtered.map(s => `
        <tr>
            <td><span class="student-avatar">${escapeHtml(s.name.charAt(0).toUpperCase())}</span>${escapeHtml(s.name)}</td>
            <td>${escapeHtml(s.email)}</td>
            <td>${s.age ?? "—"}</td>
            <td>${escapeHtml(s.department || "—")}</td>
            <td>${(s.courses || []).map(escapeHtml).join(", ") || "—"}</td>
            <td><button class="action-btn" onclick="editStudent(${s.id})">Edit</button><button class="action-btn delete-btn" onclick="deleteStudent(${s.id})">Delete</button></td>
        </tr>`).join("") :
        '<tr><td colspan="6" class="empty">No matching student records.</td></tr>';
}

function escapeHtml(value) {
    return String(value ?? "").replace(/[&<>"']/g, c =>
        ({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c]));
}

function changePage(delta) {
    page = Math.max(0, Math.min(totalPages - 1, page + delta));
    loadStudents();
}

function openModal(student = null) {
    $("studentForm").reset();
    $("studentId").value = student?.id || "";
    $("modalTitle").textContent = student ? "Edit Student" : "Add Student";
    if (student) {
        $("name").value = student.name;
        $("email").value = student.email;
        $("age").value = student.age ?? "";
        $("department").value = student.departmentId;
        const courseNames = student.courses || [];
        [...$("courses").options].forEach(o => o.selected = courseNames.includes(o.text));
    }
    $("modal").classList.add("show");
}

function closeModal() { $("modal").classList.remove("show"); }

async function editStudent(id) {
    try { openModal(await api("/students/" + id)); }
    catch (error) { notify(error.message); }
}

async function deleteStudent(id) {
    if (!confirm("Delete this student record?")) return;
    try {
        await api("/students/" + id, {method:"DELETE"});
        notify("Student deleted.");
        if (students.length === 1 && page > 0) page--;
        await loadStudents();
    } catch (error) { notify(error.message); }
}

$("studentForm").addEventListener("submit", async event => {
    event.preventDefault();
    const id = $("studentId").value;
    const payload = {
        name: $("name").value.trim(),
        email: $("email").value.trim(),
        age: $("age").value ? Number($("age").value) : null,
        departmentId: Number($("department").value),
        courseIds: [...$("courses").selectedOptions].map(o => Number(o.value))
    };
    try {
        await api(id ? "/students/" + id : "/students", {
            method: id ? "PUT" : "POST",
            body: JSON.stringify(payload)
        });
        closeModal();
        notify(id ? "Student updated." : "Student added.");
        page = 0;
        await loadStudents();
    } catch (error) { notify(error.message); }
});

async function init() {
    try {
        await loadLookups();
        await loadStudents();
    } catch (error) { notify(error.message); }
}
init();
