import { useEffect, useState } from "react";
import axios from "axios";
const ManageAttendence = () => {

    const token = localStorage.getItem("token");

    const [course, setCourse] = useState([]);
    const [students, setStudents] = useState([]);
    const [courseId, setCourseId] = useState("")
    const [attendence, setAttendence] = useState({
        status: "",
        date: "",
        student: ""
    })

    useEffect(
        () => {

            const handleCourse = async () => {
                try {
                    const courseRespose = await axios.get("http://localhost:8484/course/courseDtos", {
                        headers: {
                            Authorization: `Bearer ${token}`,
                        }
                    })
                    console.log("Course Response", courseRespose);
                    setCourse(courseRespose.data);
                } catch (error) {
                    console.log("Error in getting courses..");
                }
            }; handleCourse();
        }, []
    );

    const handleAttendence = (e) => {
        setAttendence((prev) => ({ ...prev, [e.target.name]: e.target.value }))
    }

    const handleStudent = async (e) => {
        const value = e.target.value;
        setCourseId(value);
        try {
            const studentResult = await axios.get(`http://localhost:8484/student/students/${value}`, {
                headers: {
                    Authorization: `Bearer ${token}`,
                }
            })
            console.log(" All Students ", studentResult);
            setStudents(studentResult.data);
        } catch (error) {
            console.log("Error in getting student details...")
        }

    }

    const handleSubmit = async (e) => {
        e.preventDefault();

        const attendenceDetails = {
            status: attendence.status,
            date: attendence.date,
            student: { id: attendence.student }
        }

        try {
            const response = await axios.post("http://localhost:8484/attendence/addAttendence", attendenceDetails, {
                headers: {
                    Authorization: `Bearer ${token}`,
                }
            })
            console.log("Attendence :", response);
            alert("Attendence added successfully...");


        } catch (error) {
            console.log("Error in adding attendence");
        }
        finally {

            setAttendence({
                date: "",
                status: "",
                student: ""
            })
            console.log("CourseID:", courseId)
            setStudents([]);

            if (courseId) {
                console.log("Hello", courseId)
                handleStudent({ target: { value: courseId } })
            }
        }

    }

    return (
        <div className="flex justify-center items-center min-h-screen -mt-10">
            <div className="bg-white w-96 rounded-lg p-5 flex flex-col gap-3 ">
                <h2 className="text-xl font-bold text-blue-600">Attendence</h2>
                <div>
                    <label className="mb-1 block text-lg font-semibold">Course</label>
                    <select
                        className="border border-gray-700 w-full p-1.5 rounded "
                        onChange={handleStudent}>
                        <option>Select Course</option>
                        {course.map((course, i) => (
                            <option key={i} value={course.id}>{course.course_name}</option>
                        ))}
                    </select>
                </div>
                <form onSubmit={handleSubmit} className="flex flex-col gap-3">
                    <div>
                        <label className="mb-1 block text-lg  font-semibold">Student</label>
                        <select
                            name="student"
                            className="border border-gray-700 w-full p-1.5 rounded "
                            onChange={handleAttendence}>
                            <option>Choose Name</option>
                            {students.map((student, i) => (
                                <option key={i} value={student.id}>{student.name}</option>
                            ))}
                        </select>
                    </div>
                    <div>
                        <input
                            type="date"
                            name="date"
                            className="border border-gray-700 w-full p-1.5 rounded "
                            value={attendence.date}
                            onChange={handleAttendence}
                        />

                    </div>

                    <div>
                        <select
                            name="status"
                            value={attendence.status}
                            className="border border-gray-700 w-full rounded p-1.5"
                            onChange={handleAttendence}
                        >
                            <option>Status</option>
                            <option value="Present">Present</option>
                            <option value="Absent">Absent</option>
                        </select>

                    </div>
                    <button type="submit" className="bg-green-500 text-white p-2 rounded ">Save</button>
                </form>
            </div>
        </div>
    )

}
export default ManageAttendence;   