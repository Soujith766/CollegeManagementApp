import { useState } from "react";
import ShowMarks from "../Student/ShowMarks";
import ShowAttendence from "../Student/ShowAttendence";
import Profile from "../Student/profile";
import Announcements from "../commom/announcements";
import Behaviour from "../Student/behaviour";
import { redirect } from "react-router-dom";
import { LogIn, LogOut, User } from "lucide-react";
import icon from '../Asserts/images/OU.jpeg'

const ParentDashboard = () => {

    const [activeSection, setActiveSection] = useState("");

    const render = () => {

        switch (activeSection) {
            case "marks":
                return <ShowMarks />
            case "attendence":
                return <ShowAttendence />
            case "profile":
                return <Profile />
            case "announcements":
                return <Announcements />
            case "behaviour":
                return <Behaviour />
                default:return <h1 className="text-xl p-3">Choose an option from the side bar</h1>
        }
    }
    return (
        <div className="flex h-screen">
            <div className="w-64 bg-gray-800 p-5 text-white ">
           
           <h1 className="text-3xl mb-4">Parent Page</h1>

           <button className={` block mb-2 hover:bg-gray-700 px-4 py-2 rounded ${activeSection === "profile"?"bg-gray-700":""}`}
           onChange={()=>setActiveSection("profile")}>
            Student Profile 
           </button>

           <button className={` block mb-2 hover:bg-gray-700 px-4 py-2 rounded`}>View Attendence</button>
           <button className={`block mb-2 hover:bg-gray-700 px-4 py-2 rounded`}>View Marks</button>
             
             <button className={`block mb-2 hover:bg-gray-700 px-4 py-2 rounded`}>Announcements</button>
             <button className={`block mb-2 hover:bg-gray-700 px-4 py-2 rounded`}>Behaviour</button>
            </div>
            
            <div className="flex-1">
                <img
                src={icon}
                className="fixed top-1/2 left-1/2 -translate-x-1/2  -translate-y-1/2 z-[-1] w-[600px] opacity-20"/>

                <div className=" bg-blue-500 text-white p-5 flex justify-between  ">
                <h1 className="text-3xl ">Welcome to Parent </h1>
                <div className="flex gap-3">
                                      <User size={30}/> 

                    <LogOut size={30}/>
                    
                </div>
                </div>
                {render()}
            </div>
             
        </div>
    )




}
export default ParentDashboard;