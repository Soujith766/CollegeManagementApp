import { useState } from "react"
import Profile from "./profile";
import ManageMarks from "./managemarks";
import ManageAttendence from "./manageAttendence";
import FacultyNotice from "./notice";
import { Upload } from "lucide-react";
import UploadAssignment from "./uploadAssignments";
import { LogOut, User } from "lucide-react";
import icon from '../Asserts/images/OU.jpeg'
import PredictPerformance from "./PredictPerform";
import axios from "axios";
const FacultyDashboard = () => {

    const [activeSection, setActiveSection] = useState("");
    const [logout, setLogout] = useState(false)
    const [user, setUser] = useState(false);
    const token = localStorage.getItem("token");

    const handleLogout = async () => {
        try {
            const loggedOut = await axios.post("http://localhost:8484/auth/logout", {}, {
                headers: {
                    Authorization: `Bearer ${token}`
                }
            }
            )
            console.log("Logout", loggedOut);
            localStorage.removeItem("token");
            alert("Logged out sucessfully")
            window.location.href = "/"
        } catch (error) {
            console.log("Error in loggout..")
        }
    }

    const render = () => {

        switch (activeSection) {
            case "profile":
                return <Profile />
            case "manageMarks":
                return <ManageMarks />
            case "manageAttendence":
                return <ManageAttendence />
            case "notice":
                return <FacultyNotice />
            case "assignment":
                return <UploadAssignment />
            case "performance":
                return <PredictPerformance />
            default: return <h1 className="text-xl p-3">Welcome! choose an option from the side bar</h1>
        }

    }

    return (
        <div className="flex h-screen">

            <div className="w-64 bg-gray-700 text-white p-5 " >
                <h1 className="text-2xl  font-semibold mb-2">Faculty
                    Menu
                </h1>
                <button className={`hover:bg-gray-500 px-4 py-2 rounded block ${activeSection === "manageMarks" ? "bg-gray-600" : ""}`}
                    onClick={() => setActiveSection("manageMarks")}>Manage Marks</button>
                <button className={`hover:bg-gray-500 px-4 py-2 rounded block ${activeSection === "manageAttendence" ? "bg-gray-600" : ""}`}
                    onClick={() => setActiveSection("manageAttendence")}>Manage Attendence</button>
                <button className={`hover:bg-gray-500 px-4 py-2 rounded block ${activeSection === "notice" ? "bg-gray-600" : "'"}`} onClick={() => setActiveSection("notice")}>Notice</button>

            </div>
            <div className="flex-1 ">
                {/* <img src={icon} className="fixed top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 z-[-1] opacity-20 w-[600px] " /> */}
                <div className="bg-blue-500 text-white flex justify-between p-5">
                    <h1 className="text-3xl  text-white">Welcome to Faculty</h1>
                    <div className="flex gap-3">
                        <User size={30} className="cursor-pointer"
                            onMouseOver={() => setUser(true)}
                            onMouseLeave={() => setUser(false)}
                        />

                        {user && (
                            <span className="text-xs px-1 py-1 text-white absolute bg-gray-700 top-14 rounded right-14 ">
                                Profile
                            </span>
                        )}
                        <LogOut size={30} className="cursor-pointer"
                            onMouseOver={() => setLogout(true)}
                            onMouseLeave={() => setLogout(false)}
                            onClick={handleLogout} />
                        {
                            logout && (
                                <span className="fixed text-white text-xs top-14 px-1 py-1 right-2 bg-gray-700 rounded">
                                    Logout
                                </span>
                            )
                        }
                    </div>
                </div>
                {render()}
            </div>
        </div>
    )

}
export default FacultyDashboard;