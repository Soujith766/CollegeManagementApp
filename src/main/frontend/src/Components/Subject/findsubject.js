import axios from "axios";
import { useState } from "react"
import { toast } from "sonner";


const FindSubject = () => {

    const [subjectId, setSubjectId] = useState(null)
    const [subject, setSubject] = useState(null);
    const token = localStorage.getItem("token");

    const handleSubmit = async (e) => {
        e.preventDefault();
        if (subjectId === null || subjectId === "") {
            toast.warning("Please enter subject id..")
            setSubject(null);
            return;
        }
        try {
            const response = await axios.get(`http://localhost:8484/subject/${subjectId}`,
                {
                    headers: {
                        Authorization: `Bearer ${token}`
                    }
                }
            )
            console.log("Subject", response.data);
            setSubject(response.data);
        } catch (error) {
            alert("Subject not found with given id..")
            console.log("Error in fetching a subject..!", error);
        }


    }
    return (
        <div className=" flex-col flex justify-center items-center min-h-[80vh]">
            <h2 className="text-2xl mb-4 text-blue-600">Find a Subject</h2>
            <form onSubmit={handleSubmit} className="bg-blue-100 w-full max-w-md rounded-xl p-6 shadow-md">
                <label className="block mb-2">Enter Subject ID</label>
                <input type="number"
                    className="border border-gray-400 w-full p-2 rounded-lg mb-4 "
                    onChange={(e) => setSubjectId(e.target.value)}
                />
                <button type="submit" className="w-full bg-blue-500 rounded-lg p-2 text-white font-semibold">Search Subject</button>
            </form>
            {subject && (
                <div className="w-full max-w-lg bg-green-100 rounded-md mt-8 p-4">
                    <p><strong>Subject:</strong>{subject.subject}</p>
                    <p><strong>Course:</strong>{subject.course.course_name}</p>
                    <p><strong>Faculty:</strong>{subject.faculty.name}</p>
                </div>
            )

            }
        </div>
    )

}
export default FindSubject;