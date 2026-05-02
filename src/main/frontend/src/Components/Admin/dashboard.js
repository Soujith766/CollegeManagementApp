import React, { useState } from "react";
import { LogOut, User } from "lucide-react";
import icon from "../Asserts/images/OU.jpeg";
import AddStudent from "./AddService/addStudent";
import AddParent from "./AddService/addParent";
import AddDepartment from "./AddService/addDepartment";
import AddCourse from './AddService/addCourse'
import AddFaculty from "./AddService/addFaculty";
import FindStudent from "../Student/findstudent";
import FindFaculty from "../faculty/findFaculty";
import AddSubject from "../Subject/addsubject";
import AllStudents from "../Student/allStudents";
import AllFaculty from "../faculty/allfaculty";
import AllSubjects from "../Subject/allSubjects";
import FindSubject from "../Subject/findsubject";

const AdminDashBoard = () => {
  const collegeIcon = icon;

  // State to track which section is active
  const [activeSection, setActiveSection] = useState("");

  const handleStudent = () => {
    setActiveSection("addStudent")
  }
  const resetForm = () => {
    setActiveSection("")
  }

  // Different content for each section
  const renderContent = () => {
    switch (activeSection) {
      case "addParent":
        return <AddParent props={handleStudent} />
      case "addFaculty":
        return <AddFaculty onFacultyAdded={resetForm} />
      case "addDept":
        return <AddDepartment onDeptAdded={resetForm} />
      case "addCourse":
        return <AddCourse onCourseAdded={resetForm} />
      case "addStudent":
        return <AddStudent onStudentAdded={resetForm} />
      case "FindStudent":
        return <FindStudent />
      case "FindFaculty":
        return <FindFaculty />
        case "FindSubject":
        return <FindSubject/>
      case "addSubject":
        return <AddSubject />
      case "allstudents":
        return <AllStudents />
      case "allfaculties":
        return <AllFaculty />
        case "allsubject":
          return <AllSubjects/>
      default:
        return <h2 className="text-xl font-semibold">Welcome! Choose an option from the sidebar.</h2>;
    }
  };

  return (
    <div className="flex h-screen">
      {/* Sidebar */}
      <div className="w-64 bg-gray-800 text-white flex flex-col p-5">
        <h2 className="text-2xl font-bold mb-6">Admin Menu</h2>
        <button
          className={`py-2 px-4 text-left rounded mb-2 hover:bg-gray-700 ${activeSection === "addParent" ? "bg-gray-700" : ""
            }`}
          onClick={() => setActiveSection("addParent")}
        >
          ➕ Add Student
        </button>
        <button
          className={`py-2 px-4 text-left rounded mb-2 hover:bg-gray-700 ${activeSection === "addFaculty" ? "bg-gray-700" : ""
            }`}
          onClick={() => setActiveSection("addFaculty")}
        >
          ➕ Add Faculty
        </button>
        <button
          className={`py-2 px-4 text-left rounded mb-2 hover:bg-gray-700 ${activeSection === "addSubject" ? "bg-gray-700" : ""
            }`}
          onClick={() => setActiveSection("addSubject")}
        >
          ➕ Add Subject
        </button>

        <button
          className={`py-2 px-4 text-left rounded mb-2 hover:bg-gray-700 ${activeSection === "addDept" ? "bg-gray-700" : " "}`}
          onClick={() => setActiveSection("addDept")}
        >
          ➕ Add Dept
        </button>
        <button
          className={`py-2 px-4 text-left rounded mb-2 hover:bg-gray-700 ${activeSection === "addCourse" ? "bg-gray-700" : " "}`}
          onClick={() => setActiveSection("addCourse")}
        >
          ➕ Add Course
        </button>

        <button
          className={`py-2 px-4 text-left rounded mb-2 hover:bg-gray-700 ${activeSection === "FindStudent" ? "bg-gray-700 " : " "}`}

          onClick={() => setActiveSection("FindStudent")}
        >
          🔍 Find Student
        </button>

        <button
          className={`py-2 px-4 text-left rounded mb-2 hover:bg-gray-700 ${activeSection === "FindFaculty" ? "bg-gray-700" : " "}`}
          onClick={() => { setActiveSection("FindFaculty") }}
        >🔍 Find Faculty
        </button>
        <button
          className={`py-2 px-4 text-left rounded mb-2 hover:bg-gray-700 ${activeSection === "FindSubject" ? "bg-gray-700" : " "}`}
          onClick={() => { setActiveSection("FindSubject") }}
        >🔍 Find Subject
        </button>

        <button
          className={`py-2 px-4 text-left rounded mb-2 hover:bg-gray-700 ${activeSection === "FindDept" ? "bg-gray-700" : " "}`}
          onClick={() => { setActiveSection("FindDept") }}
        >
          🔍 Find Department
        </button>

        <button className={`text-left  py-2 px-4 hover:bg-gray-700 mb-2 ${activeSection === "allstudents" ? "bg-gray-700" : ""}`
        }
          onClick={() => setActiveSection("allstudents")}>
          🔍 All Students
        </button>

        <button className={`text-left px-4 py-2 hover:bg-gray-700 mb-2 ${activeSection === "allfaculties" ? "bg-gray-700" : ""}`}
          onClick={() => setActiveSection("allfaculties")}>
          🔍 All Faculties
        </button>
        <button className={`text-left px-4 py-2 hover:bg-gray-700 ${activeSection === "allsubject" ? "bg-gray-700" : ""}`
        } onClick={()=>setActiveSection("allsubject")}>
          🔍 All Subjects
        </button>
      </div>

      {/* Main Content Area */}
      <div className="flex-1 relative">
        {/* Background Icon */}
        <img
          src={collegeIcon}

          alt="college icon"
          className="fixed top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 opacity-20 z-[-1] "
          width="600px"
        />

        {/* Header */}
        <div className="flex justify-between items-center p-4 bg-blue-500 text-white">
          <h1 className="text-2xl font-bold">Welcome to Admin</h1>
          <div className="flex gap-3">
            <User size={30} className="cursor-pointer" />
            <LogOut size={30} className="cursor-pointer" />
          </div>
        </div>

        {/* Dynamic Content */}
        <div className="p-6">{renderContent()}</div>
      </div>
    </div>
  );
};

export default AdminDashBoard;
