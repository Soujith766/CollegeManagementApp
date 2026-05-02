import axios from "axios"
import { useState } from "react"
import { useEffect } from "react"
const AllSubjects = () => {

    const [allSubjects, setAllSubjects] = useState([])
    const token = localStorage.getItem("token")

    useEffect(
        () => {
            const fetchData = async () => {
                try {

                    const response = await axios.get(`http://localhost:8484/subject/allSubjects`,
                        {
                            headers: {
                                Authorization: `Bearer ${token}`
                            }
                        }
                    )
                    console.log(response.data);
                    setAllSubjects(response.data);

                } catch (error) {
                    console.log("Error in fetching all subjects..~");
                }
            };fetchData();
        },[]
    )
    return (
        <div>
            <h1 className="text-2xl font-semibold mb-5 ">All Subject Details</h1>
            <table className="min-w-full border border-gray-300">
                <thead>
                    <tr className="bg-blue-500 text-left text-white ">
                        <th className="p-2"> Id</th>
                        <th>Subject</th>
                        <th>Course</th>
                        <th>Faculty</th>
                    </tr>
                </thead>
                <tbody>
                    {allSubjects.map((subject,i)=>(
                        <tr className="border border-gray-300" key={i}>
                         <td className="p-2">{subject.id}</td>
                         <td>{subject.subject}</td>
                         <td>{subject.course.course_name}</td>
                         <td>{subject.faculty.name}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
            
        </div>

    )

}
export default AllSubjects;