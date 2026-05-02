import axios, { all } from "axios";
import { useEffect } from "react"
import { useState } from "react";
const AllFaculty = () => {

    const [allFaculty, setAllFaculty] = useState([]);
    const token = localStorage.getItem("token");
    useEffect(

        () => {
            const response = async () => {
                try {
                    const response = await axios.get(`http://localhost:8484/faculty/all/faculties`,
                        {
                            headers: {
                                Authorization: `Bearer ${token}`
                            }
                        }
                    )
                    console.log("All faculties:",response.data)
                    setAllFaculty(response.data);

                } catch (error) {
                    console.log("Error in fetching faculties...", error);
                }
            }; response();
        }, []
    )


    return(
        <div>
            <h2 className="mb-5 font-semibold text-2xl">All Faculty Details</h2>
            <table className="border border-gray-500 min-w-full">
                <thead>
                <tr className="bg-blue-500 text-left text-white">
                    <th className="p-2">Id</th>
                    <th>Name</th>
                    <th>Phone Number</th>
                    <th>Address</th>
                </tr>
                </thead>
                
                {allFaculty.map((faculty)=>(
                    <tbody key={faculty.id}>
                    <tr className="border border-gray-300 text-md" >
                         <td className="p-2">{faculty.id}</td>
                         <td>{faculty.name}</td>
                         <td>{faculty.phoneNumber}</td>
                         <td>{faculty.address}</td>
                    </tr>
                   </tbody>
                ))}
            </table>
        </div>
        
    )

}
export default AllFaculty;