import axios from "axios";
import { useState } from "react";
import { useEffect } from "react";
const AllStudents = () => {

    const [allStudents, setAllStudents] = useState([]);
    const token = localStorage.getItem("token");

    useEffect(
        () => {
            const fetchData = async () => {
                //e.preventDefault();
                try {
                    const response = await axios.get(`http://localhost:8484/student/allStudents`,
                        {
                            headers: {
                                Authorization: `Bearer ${token}`,
                            },
                        }
                    );
                    console.log(response.data);
                    setAllStudents(response.data);
                } catch (error) {
                    console.log("Error in fetching students ", error);
                }
            }
            fetchData();
        },
        [])

    return (
        <div>
            <h2 className="mb-5 text-2xl font-semibold ">All Student Details</h2>
            <table className="min-w-full border border-gray-300">
                <thead>
                    <tr className="bg-blue-500 text-white text-left ">
                        <th className="p-2">id</th>
                        <th>Name</th>
                        <th>Standard</th>
                    </tr>
                </thead>
                <tbody>
                    {allStudents.map((student, i) => (
                        <tr key={i} className="border border-gray-300">
                            <td className="p-2">{student.id}</td>
                            <td>{student.name}</td>
                            <td>{student.standard}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    )
}


export default AllStudents;