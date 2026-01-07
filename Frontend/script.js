const api = "http://localhost:8080";
const regName = document.getElementById("regName");
const regEmail = document.getElementById("regEmail");
const regPassword = document.getElementById("regPassword");
const btn = document.getElementById("register");
const loginBtn = document.getElementById("login");

let studentID = localStorage.getItem("studentId");
console.log(studentID);

loginBtn.addEventListener("click",async ()=>{
    const response = await fetch(`${api}/students/login`,{
        method: "POST",
        headers: {
            "Content-Type" : "application/json"
        },
        body: JSON.stringify({
            email: loginEmail.value,
            password: loginPassword.value
        })
    })

    const data = await response.json();
    localStorage.setItem("studentId",data.email);
    console.log(data);
    showCourses();
})

btn.addEventListener('click',async ()=>{
    const response = await fetch(`${api}/students/register`,{
        method: "POST",
        headers: {
            "Content-Type" : "application/json"
        },
        body: JSON.stringify({
            name: regName.value,
            email: regEmail.value,
            password: regPassword.value
        })
    })

    const data = await response.json();
    console.log(data);
});

async function loadCourses() {

    const searchText = document.getElementById("searchBox").value.trim();

    let endpoint;

    // If search box is empty → fetch all courses
    if (searchText === "") {
        endpoint = `${api}/course/allCourses`;
    } 
    // If search box has value → fetch filtered courses
    else {
        endpoint = `${api}/course/${searchText}`;
    }

    const response = await fetch(endpoint, {
        method: "GET",
        headers: {
            "Content-Type": "application/json"
        }
    });

    const courses = await response.json();

    const table = document.getElementById("courseTable");
    table.innerHTML = ""; // clear previous rows

    courses.forEach(course => {
        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${course.name}</td>
            <td>${course.instructor}</td>
            <td>${course.duration}</td>
            <td>${course.status}</td>
            <td>
                <button onclick="enrollment(${course.id})">Enroll</button>
            </td>
        `;

        table.appendChild(row);
    });
}


async function enrollment(courseId) {
    const response = await fetch(`${api}/Enrollement/create`,{
        method: "POST",
        headers: {
            "Content-Type" : "application/json"
        },
        body: JSON.stringify({
            studentEmail: studentID,
            courseId: courseId
        })
    })

    const data = await response.json();
    console.log(data);

    // 👇 ONLY FRONTEND CHANGE
    addEnrollmentToUI(data);
}


if(studentID){
    showCourses();
}



function showCourses() {
    authSection.style.display = "none";
    courseSection.style.display = "block";
    logoutBtn.style.display = "inline";
    loadCourses();
}

function showRegister() {
    registerForm.style.display = "block";
    loginForm.style.display = "none";
}

function showLogin() {
    loginForm.style.display = "block";
    registerForm.style.display = "none";
}

function addEnrollmentToUI(enrollment) {
    const enrolledList = document.getElementById("enrolledList");

    const li = document.createElement("li");
    li.innerText = `Enrollment ID: ${enrollment.id} | Student ID: ${enrollment.Studentid} | Course ID: ${enrollment.Courseid} | Date: ${enrollment.EnrolledDate}`;
    
    enrolledList.appendChild(li);
}


