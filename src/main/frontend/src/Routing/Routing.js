
import { BrowserRouter as Router, Route, Routes } from "react-router-dom";
import Login from '../Components/Authentication/login'
import AddStudent from "../Components/Admin/AddService/addStudent";
import AdminDashBoard from "../Components/Admin/dashboard";
import StudentDashboard from "../Components/Student/dashboard.js";
import FacultyDashboard from "../Components/faculty/dashboard.js";
import Unauthorized from "../Components/Authentication/unautorized.js";
import ParentDashboard from "../Components/Parent/dashboard.js";
import FindStudent from "../Components/Student/findstudent.js";
import FindFaculty from "../Components/faculty/findFaculty.js";
import Contact from "../Components/commom/contact.js";

const Routings = () => {

    return (
        <div>

            <Router>
                <Routes>
                    <Route path="/" element={<Login />} />
                    <Route path="/addStudent" element={<AddStudent />} />
                    <Route path="/adminDashboard" element={<AdminDashBoard />} />
                    <Route path="/studentDashboard" element={<StudentDashboard />} />
                    <Route path="/facultyDashboard" element={<FacultyDashboard />} />
                    <Route path="/parenetDashboard" element={<ParentDashboard />} />
                    <Route path="/unauthorized" element={<Unauthorized />} />
                    <Route path="/findStudent" element={<FindStudent />} />
                    <Route path="/findFaculty" element={<FindFaculty />} />
                    <Route path="/contact" element={<Contact />} />
                </Routes>
            </Router>


        </div>

    )

}
export default Routings;
