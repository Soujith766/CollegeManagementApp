import { useState } from "react";
//import { useNavigate } from "react-router-dom";
import ShowMarks from "./ShowMarks";
import icon from "../Asserts/images/OU.jpeg";
import ShowAttendence from "./ShowAttendence";
import { User, LogOut } from "lucide-react";
import Assignment from "./assignment";
import Contact from "../commom/contact";
import Notice from "./notice";
const StudentDashboard = () => {

    //const navigate=useNavigate();
    const [showLogout, setShowLogout] = useState(false);
    const [user, setUser] = useState(false);
    const [activeSection, setActiveSection] = useState(" ")

    const render = () => {
        switch (activeSection) {

            case "showAttendence":
                return <ShowAttendence />
            case "showMarks":
                return <ShowMarks />
            case "assignments":
                return <Assignment />
            case "contact":
                return <Contact />
            case "notice":
                return <Notice />
            default: return <h1 className="text-xl font-semibold p-2">Welcome ! choose an option from the side bar</h1>

        }
    }
    return (
        <div className="flex h-screen">
            <div className="w-64 bg-gray-800 text-white p-5">
                <h1 className="text-3xl mb-5 ">Student Menu</h1>
                <button className={`block  mb-3 hover:bg-gray-700 px-4 py-2 text-left rounded  `}
                    onClick={() => setActiveSection("showMarks")}>
                    Marks
                </button>

                <button className={`block mb-3 hover:bg-gray-700 px-4 py-2 text-left rounded ${activeSection === 'showAttendence' ? "bg-gray-700" : ""}`

                } onClick={() => setActiveSection("showAttendence")}
                >
                    Attendence
                </button>

                <button className={`block hover:bg-gray-700 px-4 py-2  mb-3 rounded ${activeSection === 'assignments'}`}
                    onClick={() => setActiveSection("assignments")}>
                    Assignments
                </button>

                <button className={`block hover:bg-gray-700 px-4 py-2 mb-3 rounded ${activeSection === 'notice' ? "bg-gray-700" : ""}`}
                    onClick={() => setActiveSection("notice")}>
                    Notices
                </button>

                <button className={`block hover:bg-gray-700 px-4 py-2 rounded`}
                    onClick={() => setActiveSection("contact")}>
                    Contact
                </button>
            </div>
            <div className="flex-1 relative">
                <div className="flex justify-between bg-blue-500 text-white p-3 ">
                    <h1 className="text-center text-3xl text-white ">Welcome to Student </h1>
                    <img src={icon}
                        alt="college_icon"
                        className="fixed top-1/2 left-1/2  -translate-x-1/2 -translate-y-1/2 opacity-20 w-[600px]   z-[-1] "
                    />
                    <div className="flex gap-3">
                        <User size={30} className="cursor-pointer"
                            onMouseOver={() => setUser(true)}
                            onMouseLeave={() => setUser(false)} />
                        {user && (
                            <span className="text-xm px-1 py-1 text-white absolute bg-gray-700 top-14 rounded right-12 ">
                                Profile
                            </span>
                        )}
                        <LogOut size={30} className="cursor-pointer" onMouseOver={() => setShowLogout(true)}
                            onMouseLeave={() => setShowLogout(false)} />
                        {showLogout && (
                            <span className="absolute right-0 top-10 bg-black text-white text-xs px-1 py-1 rounded shadow">
                                LogOut

                            </span>
                        )}

                    </div>

                </div>
                {render()}
            </div>
        </div>


    )

}
export default StudentDashboard;