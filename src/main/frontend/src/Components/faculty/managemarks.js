import axios from "axios";
import { use, useState } from "react";


const ManageMarks = () => {

    const token = localStorage.getItem("token");
    const [subject, setSubjects] = useState([]);
    const [student, setStudent] = useState([]);
    const [courseId, setCourseId] = useState("")
    //const [course, setCourse] = useState("")
    const [marks, setMarks] = useState({
        student_id: "",
        subject_id: "",
        marks: ""

    })

    const handleMarks = (e) => {
        setMarks(
            (prev) => ({ ...prev, [e.target.name]: e.target.value })
        )
    }

    const handleCourse = async (e) => {

        const id = e.target.value;
        setCourseId(id);
        try {

            const courseInfo = await axios.get(`http://localhost:8484/subject/subjects/${id}`, {
                headers: {
                    Authorization: `Bearer ${token}`,
                },
            })
            setSubjects(courseInfo.data);
            console.log("Course Info", courseInfo);


            // const studentInfo=await axios.get("http://localhost:8484/")
        } catch {
            console.log("Error in getting subjects..");
        }

        try {
            const studentInfo = await axios.get(`http://localhost:8484/student/students/${e.target.value}`, {
                headers: {
                    Authorization: `Bearer ${token}`,
                },
            })
            setStudent(studentInfo.data);
            console.log("StudentInfo", studentInfo);
        } catch (error) {
            console.log("Error ind getting students.")
        }

    }
    const handleSubmit = async (e) => {

        const marksObject = {
            student: { id: marks.student_id },
            subject: { id: marks.subject_id },
            marks: marks.marks
        }

        e.preventDefault();
        try {
            console.log("Marks Details..", marks);
            const response = await axios.post("http://localhost:8484/marks/addMarks", marksObject,
                {
                    headers: {
                        Authorization: `Bearer ${token}`,
                    },
                }

            )
            console.log("Response ", response);
            alert("Marks added succesfully,,")
        } catch (error) {
            console.log("Error in adding marks..!")
        }
        finally {
            setMarks(
                {
                    student_id: "",
                    subject_id: "",
                    marks: ""
                }
            );
            setStudent([]);
            setSubjects([]);
            if (courseId) {
                handleCourse({ target: { value: courseId } })
            }
        }
    }

    return (
        <div>
            <div className="flex justify-center items-center min-h-[80vh] flex-col ">
                <div className="bg-white p-5 rounded-lg w-96">
                    <div className="mb-3">
                        <h2 className="text-xl font-bold mb-3 text-blue-600 ">Marks</h2>

                        <label className="block mb-1 font-semibold">Course</label>
                        <select
                            onChange={handleCourse}
                            className="w-full p-1.5 rounded-md  border border-gray-400">
                            <option value="">Select Course</option>
                            <option value="1" >B.A</option>
                            <option value="2" >B.com</option>
                            <option value="3" >Bsc</option>
                        </select>
                    </div>
                    <form onSubmit={handleSubmit}>
                        <div className="mb-3">
                            <label className="block mb-1 font-semibold">Student Name</label>
                            <select
                                onChange={handleMarks}
                                name="student_id"
                                className="w-full border border-gray-400 p-1.5 rounded-md">
                                <option>Choose Name</option>
                                {student.map((student, i) => (
                                    <option key={i} value={student.id}>{student.name}</option>
                                ))}
                            </select>
                        </div>
                        <div className="mb-3">
                            <label className="block mb-1 font-semibold">Subject</label>
                            <select
                                onChange={handleMarks}
                                name="subject_id"
                                className="w-full border border-gray-400 p-1.5 rounded-md">
                                <option>Choose Subject</option>
                                {subject.map((subject, i) => (
                                    <option key={i} value={subject.id}>{subject.subject}</option>
                                ))}
                            </select>
                        </div>
                        <div>
                            <input type="number"
                                placeholder="enter marks"
                                name="marks"
                                value={marks.marks}
                                className="w-full border border-gray-400 p-1.5 rounded-md"
                                onChange={handleMarks}
                            />
                        </div>
                        <button type="submit" className="bg-green-400 w-full mt-5 text-white p-1.5 rounded font-bold">Save</button>
                    </form>
                </div>
            </div>
        </div>
    )

}; export default ManageMarks;