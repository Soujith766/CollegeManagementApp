
import { useState } from "react";
import React from "react";
import Title from "../../Reuseable/Title";
import axios from "axios";
import { toast } from "sonner";

const AddFaculty = ({ onFacultyAdded }) => {

    const token = localStorage.getItem("token")
    console.log("Token ", token)
    const [faculty, setFaculty] = useState({
        name: "",
        phoneNumber: "",
        address: "",
        department: ""
    })

    const [user, setUser] = useState({
        emailAddres: "",
        password: "",
        role: ""
    })

    const [code, setCode] = useState("")
    const handleFaculty = (e) => {
        setFaculty((prev) => ({ ...prev, [e.target.name]: e.target.value }))
    }

    const handleUser = (e) => {
        setUser((prev) => ({ ...prev, [e.target.name]: e.target.value }))
    }

    const handleSubmit = async (e) => {
        e.preventDefault();

        let userData = {
            emailAddres: user.emailAddres,
            password: user.password,
            role: user.role
        }

        let facultyData = {
            name: faculty.name,
            phoneNumber: faculty.phoneNumber,
            address: faculty.address,
            department: { id: faculty.department }
        }


        try {

            const userResponse =await axios.post("http://localhost:8484/auth/register", userData,

                {
                    headers: {
                        Authorization: `Bearer ${token}`
                    }
                }
            )
            console.log("userResponse ", userResponse);

            const facultyResponse = await axios.post("http://localhost:8484/faculty/add/Faculty", facultyData,
                {
                    headers: {
                        Authorization: `Bearer ${token}`
                    }
                }
            )
            console.log("Faculty Response", facultyResponse);
            toast.success("Faculty added Sucessfully")

            setTimeout(() => {
                if (onFacultyAdded) onFacultyAdded();

            }, 2000);

        } catch (error) {
            console.log("error in creating user or faculty ", error);
        }
        finally {
            setFaculty({
                name: "",
                phoneNumber: "",
                address: "",
                department: ""
            });
            setUser({
                emailAddres: "",
                password: "",
                role: ""
            })
        }

    }

    return (
        <div>

            <div className="flex justify-center items-center min-h-[80vh] flex-col gap-6" >
                <h1 className="text-3xl font-semibold text-blue-500">Fill Faculty Details</h1>
                <div className="max-w-lg bg-blue-100 rounded-xl p-6">
                    <form className=" font-semibold flex  flex-wrap gap-4" onSubmit={handleSubmit}>
                        <div className="mb-3">
                            <label className="block  mb-1">Name</label>
                            <input type="text"
                                name="name"
                                value={faculty.name}
                                required
                                onChange={handleFaculty}
                                className="border border-gray-400 rounded w-full h-9 p-2"
                            />
                        </div>

                        <div className="mb-3">
                            <label className="block mb-1">Email address</label>
                            <input type="email"
                                name="emailAddres"
                                value={user.emailAddres}
                                onChange={handleUser}
                                className="border border-gray-400 rounded w-full h-9 p-2" />

                        </div>

                        <div className="mb-3">
                            <label className="block mb-1">Password</label>
                            <input type="password"
                                name="password"
                                value={user.password}
                                onChange={handleUser}
                                className="border border-gray-400 rounded w-full h-9 p-2"
                            />
                        </div>

                        <div className="mb-3 ">
                            <label className="mb-1 block">PhoneNumber</label>
                            <input type="number"
                                name="phoneNumber"
                                value={faculty.phoneNumber}
                                onChange={handleFaculty}
                                className="border border-gray-400 rounded p-2 h-9 w-full" />
                        </div>

                        <div className="flex gap-9  ">

                            <div className="mb-3">

                                <label className="block mb-1">Role</label>
                                <select
                                    name="role"
                                    value={user.role}
                                    onChange={handleUser}
                                    className="p-1  rounded w-48 text-center  "  >
                                    <option value="">Select Role</option>
                                    <option value="ROLE_FACULTY">Faculty</option>
                                </select>
                            </div>
                            <div>
                                <label className="block  mb-1">Department</label>
                                <select name="department"
                                    value={faculty.department}
                                    onChange={handleFaculty}
                                    className="p-1 w-48 "
                                >
                                    <option value="">Select</option>
                                    <option value="1">Science</option>
                                    <option value="2">Arts</option>
                                </select>
                            </div>
                        </div>
                        <div className="basis-full mb-3">
                            <label className="mb-1 block ">Address</label>
                            <textarea
                                name="address"
                                value={faculty.address}
                                onChange={handleFaculty}
                                className="w-full h-24  border border-gray-400 rounded-xl" />
                        </div>
                        <div className="flex justify-center w-full  ">
                            <button className="text-white bg-green-500 w-full" type="submit">Save</button>
                        </div>
                    </form>
                </div>
            </div>

        </div>
    )


}

export default AddFaculty;
