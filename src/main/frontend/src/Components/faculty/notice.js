import axios from "axios";
import React, { useState } from "react";

const FacultyNotice = () => {
    const [notice, setNotice] = useState({
        notice_type: "",
        notice_title: "",
        message: ""
    });
    const token = localStorage.getItem("token");
    const [allNotices, setAllNotices] = useState([]);

    const handleChange = (e) => {
        setNotice((prev) => ({ ...prev, [e.target.name]: e.target.value }));
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        if (!notice.notice_type || !notice.notice_title || !notice.message) {
            alert("Please fill all fields!");
            return;
        }
        try {
            const response = await axios.post("http://localhost:8484/notice", notice, {
                headers: {
                    Authorization: `Bearer ${token}`
                }
            })
            console.log("Notices:", response);
            alert("Notices posted sucessfully..");
        } catch {
            console.log("Error in posting notices..");
        }


        // reset
        setNotice({ notice_type: "", notice_title: "", message: "" });
    };

    return (
        <div className="min-h-screen flex justify-center items-center bg-gray-100">
            <div className="bg-white p-6 rounded-lg shadow-md w-96">

                <h2 className="text-xl font-bold mb-4 text-blue-600">Faculty Notice</h2>

                <form onSubmit={handleSubmit}>

                    {/* Notice Type */}
                    <label className="font-semibold">Notice Type</label>
                    <select
                        name="notice_type"
                        value={notice.notice_type}
                        onChange={handleChange}
                        className="w-full border p-2 rounded mb-3"
                    >
                        <option value="">Select Notice Type</option>
                        <option value="Academic">Academic Notice</option>
                        <option value="Administrative">Administrative Notice</option>
                    </select>

                    {/* Title */}
                    <label className="font-semibold">Notice Title</label>
                    <input
                        type="text"
                        name="notice_title"
                        value={notice.notice_title}
                        onChange={handleChange}
                        placeholder="Enter notice title"
                        className="w-full border p-2 rounded mb-3"
                    />

                    {/* Message */}
                    <label className="font-semibold">Message</label>
                    <textarea
                        name="message"
                        value={notice.message}
                        onChange={handleChange}
                        placeholder="Enter notice message"
                        className="w-full border p-2 rounded mb-3"
                        rows="3"
                    ></textarea>

                    <button
                        type="submit"
                        className="bg-green-600 text-white w-full p-2 rounded font-bold"
                    >
                        Post Notice
                    </button>

                </form>

                {/* Show Posted Notices */}


            </div>
        </div>
    );
};

export default FacultyNotice;
