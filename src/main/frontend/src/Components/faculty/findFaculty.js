import axios from "axios";
import { useState } from "react";
import { toast } from "sonner";

const FindFaculty = () => {

    const token = localStorage.getItem("token")

    const [facultyId, setFacultyId] = useState(null)
    const [faculty, setFaulty] = useState(null)

    const handleSubmit = async (e) => {
        e.preventDefault();

        if (facultyId === null || facultyId === "" ) {
            toast.warning("Please enter a faculty id..!")
            setFaulty(null)
            return;
        }
        try {
            const result = await axios.get(`http://localhost:8484/faculty/${facultyId}`,

                {
                    headers: {
                        Authorization: `Bearer ${token}`
                    }
                }
            )

            console.log("Faculty Results: ", result.data);
            setFaulty(result.data);
            toast.success("Faculty found sucessfully..")

        } catch (error) {

            setFaulty(null)
            console.log("Error in getting faculty", error);
            toast.error("Faculty not found..")
        }
         finally{
         }
    }


    return (
        <div onSubmit={handleSubmit} className="flex flex-col justify-center items-center min-h-[80vh] ">
             <h2 className="text-2xl  text-blue-600 font-semibold mb-6 ">Find a Faculty</h2>
            <form className="bg-blue-100 w-full rounded-xl shadow-md  max-w-md p-6">
                <label className="block mb-2 font-semibold">Enter Faculty ID</label>
                <input type="text" 
                 placeholder="e.g. 101"
                 onChange={(e)=>setFacultyId(e.target.value)}
                 className="w-full border border-gray-400 p-2 rounded-lg "  />
                <button type="submit" className="bg-blue-500 w-full hover:bg-blue-600 text-white mt-4 rounded-lg p-2">Search Faculty</button>
            </form>
            {faculty&&(
                <div className="bg-green-100 mt-8 w-full shadow-md max-w-lg  p-6 ">
                    <h2 className="text-center font-bold text-lg text-green-700 mb-5 rounded  ">Faculty Details</h2>
                     <p><strong>Name: </strong>{faculty.name}</p>            
                     <p><strong>Phone Number: </strong>{faculty.phoneNumber}</p>
                     <p><strong>Address: </strong>{faculty.address}</p>
                     <p><strong>EmailAddress</strong>{faculty.emailAddress}</p>
                     <p><strong>Department: </strong>{faculty.department}</p>
                 </div>
                
            )

            }
        </div>
    )




}
export default FindFaculty;