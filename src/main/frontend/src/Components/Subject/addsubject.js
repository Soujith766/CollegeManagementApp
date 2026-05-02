import axios from "axios"
import { useEffect, useState } from "react"
import { toast } from "sonner";


const AddSubject = () => {

    const token = localStorage.getItem("token");

    const [subject, setSubject] = useState({
        subject: "",
        course: "",
        faculty: ""
    })
    const [faculty, setFaulty] = useState([])
    const [course, setCourse] = useState([])

    const hadnleSubject = (e) => {

        setSubject((prev) => ({ ...prev, [e.target.name]: e.target.value }))

    }

    useEffect(() => {
        const fetchData = async (e) => {
            try {
                const courses = await axios.get(`http://localhost:8484/course`, {
                    headers: {
                        Authorization: `Bearer ${token}`,
                    }
                })
                console.log("Courses:",courses.data)
                setCourse(courses.data);

            } catch (error) {
                console.log("Error in fetching all courses..");
                toast.error("Unable to load courses..");
            }
            try {
                const faculties = await axios.get(`http://localhost:8484/faculty/all/faculties`, {
                    headers: {
                        Authorization: `Bearer ${token}`
                    }
                })
                console.log("Faculties:,",faculties.data);
                setFaulty(faculties.data);
            } catch (error) {
                console.log("error in fetching faculties", error)
                toast.error("Unable to load faculties..")
            }
        }; fetchData();
    }, [])

    const handleSubmit = async (e) => {

        const subjectRequest = {

            subject: subject.subject,
            course: { id: subject.course },
            faculty: { id: subject.faculty }
        }

        try {

            const subjectResponse = await axios.post("http://localhost:8484/subject/addSubject",subjectRequest,
                {
                    headers: {
                        Authorization: `Bearer ${token}`
                    }
                }
            )

            console.log("SubjectResponse :", subjectResponse)
            console.log("Successfully added");
            toast.success("Sucessfully added..!");

        } catch (error) {
            console.log("Error in Adding a subject ", error);
            toast.error("Failed to add a subject..!")
        }

    }



    return (
        <div className="flex justify-center flex-col items-center min-h-[80vh] ">
            <h3 className="mb-8 text-2xl font-semibold text-blue-500"> Fill Subject Details</h3>
            <form className="w-full  p-5 bg-blue-100  rounded-lg font-semibold shadow-lg max-w-sm" onSubmit={handleSubmit}>
                <div className="mb-2">
                    <label className="block mb-2 ">Subject</label>
                    <input type="text"
                        name="subject"
                        placeholder="Subject name"
                        className="p-2 w-full rounded  border border-gray-400"
                        onChange={hadnleSubject}
                    />
                </div>
                <div>
                    <label className="block mb-2">Faculty</label>
                    <select
                        name="faculty"
                        className="w-full border border-gray-400 p-2 text-center rounded"
                        onChange={hadnleSubject}>
                        <option value="">Choose Faculty</option>
                        {faculty.map((faculty, i) =>

                            (<option key={i} value={faculty.id}>{faculty.name}</option>)
                        )
                        }
                    </select>
                </div>

                <div>
                    <label className="block mb-2 mt-2">Course</label>
                    <select
                        name="course"
                        className="w-full border border-gray-400 p-2 text-center"
                      onChange={hadnleSubject}>
                        <option>Choose Course</option>
                        {course.map((course, i) => (
                            <option key={i} value={course.id}>{course.course_name}</option>
                        ))}
                    </select>
                </div>
                <button type="submit" className="bg-green-500 w-full mt-4  p-1 rounded text-white ">Save</button>
            </form>
        </div>
    )

}
export default AddSubject;