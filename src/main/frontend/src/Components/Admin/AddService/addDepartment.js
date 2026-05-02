import { useState } from "react";
import Title from "../../Reuseable/Title";
import React from "react";
import axios from "axios";
import { toast } from "sonner";
const AddDepartment = ({onDeptAdded}) => {

    const [dept, setDept] = useState({
        name: "",
        code: "",
        head: "",
        phoneNumber: ""
    })
    const token=localStorage.getItem("token");
    const handleDept = (e) => {

        setDept((prev) => ({ ...prev, [e.target.name]: e.target.value }))

    }

    const hadleSubmit = async (e) => {
        e.preventDefault();
        try {
            const response = await axios.post("http://localhost:8484/admin", dept
                ,{
                    headers:{
                        Authorization: `Bearer ${token}`
                    }
                }
            )
             
            console.log("Dept response:", response);
            toast.success("Department is Added sucessfully...")
            setTimeout(() => {
                if(onDeptAdded) onDeptAdded();
            }, 2000);
        } catch (error) {
            console.log("Error :", error);
        }
        finally {
           setDept({
                name: "",
                code: "",
                head: "",
                phoneNumber: ""
            })
        }



    }

    return (
        <div>
            

            <div className="flex justify-center items-center min-h-[80vh] flex-col gap-6 ">
                <h1 className="text-3xl font-semibold text-blue-600">Fill Department Details</h1>
                <div className="max-w-lg bg-blue-100 p-5 rounded-xl ">

                    <form onSubmit={hadleSubmit} className="flex gap-4 font-semibold  flex-col">

                        <div>
                            <label className="block mb-2">Name</label>
                            <input type="text"
                                name="name"
                                value={dept.name}
                                className="w-64 border border-gray-400 rounded p-2"
                                onChange={handleDept}
                            />
                        </div>

                        <div>
                            <label className="block mb-2">Code</label>
                            <input type="text"
                                name="code"
                                value={dept.code}
                                onChange={handleDept}
                                className="w-64 border border-gray-400 rounded p-2 " />
                        </div>

                        <div>
                            <label className="block mb-2">Head</label>
                            <input type="text"
                                name="head"
                                value={dept.head}
                                onChange={handleDept}
                                className="w-64 border border-gray-400 rounded p-2" />
                        </div>

                        <div>
                            <label className="block mb-2">PhoneNumber</label>
                            <input type="number"
                                name="phoneNumber"
                                value={dept.phoneNumber}
                                onChange={handleDept}
                                className="w-64 border border-gray-400 rounded p-2"
                            />
                        </div>

                        <button type="submit" className="bg-green-500 text-white rounded mt-3">Save</button>

                    </form>

                </div>
            </div>
        </div>
    )


}
export default AddDepartment;
