import axios from "axios";
import React from "react";
import { useState } from "react";
import Title from "../../Reuseable/Title";
import { toast } from 'sonner';
import { useNavigate } from "react-router-dom";
const AddStudent = ({ onStudentAdded }) => {

    const navigate = useNavigate();
    const token = localStorage.getItem("token")
    const [student, setStudent] = useState({

        name: "",
        standard: "",
        emailAddres: "",
        password: "",
        role: "",
        course: "",
        dept_id: ""

    })

    const handleStudent = (e) => {
        setStudent((prev) => ({ ...prev, [e.target.name]: e.target.value }))
    }



    const students = {
        name: student.name,
        standard: student.standard,
        course: { id: student.course }
    }

    const handleSubmit = async (e) => {

        e.preventDefault();

        try {
            const user = {
                emailAddres: student.emailAddres,
                password: student.password,
                role: student.role

            }
            const useResult = await axios.post("http://localhost:8484/auth/register", user
                ,
                {
                    headers: {
                        Authorization: `Bearer ${token}`,
                    },
                }
            )
            console.log("User Result:", useResult)
            const studentResult = await axios.post("http://localhost:8484/student/addStudent",
                students, {
                headers: {
                    Authorization: `Bearer ${token}`,
                },
            }
            )

            console.log("Student Result :", studentResult)

            toast(" student is  added successfully...")
            // setStudent({
            //     name: "",
            //     standard: "",
            //     emailAddres: "",
            //     password: "",
            //     role: "",
            //     course: " "
            // })

            // navigate("/adminDashboard");
            setTimeout(() => {
                if (onStudentAdded) { onStudentAdded(); }

            }, 2000);

        } catch (error) {
            console.log("Error ", error)
        }
        finally {
            setStudent({
                name: "",
                standard: "",
                emailAddres: "",
                password: "",
                role: "",
                course:" "
            })
        }

    }


    return (
        <div>
            {/* <h1 className="text-3xl bg-blue-400 text-center p-2 text-white font-bold ">Osmania University,  Hyderabad 500007</h1> */}
            <div className="flex justify-center flex-col items-center min-h-screen gap-6">
                <h1 className="text-3xl font-semibold text-blue-500 mt-6">Fill Students Details</h1>
                <div className="flex  max-w-lg bg-blue-50 shadow-xl p-4 rounded-2xl   ">
                    <form onSubmit={handleSubmit} className="  flex  gap-5 text-mg font-semibold  flex-wrap justify-between  ">

                        <div>
                            <label className="mb-2 block ">Name</label>
                            <input type="text"
                                name="name"
                                value={student.name}
                                required
                                className="w-48 border rounded-xl  border-gray-400 p-2"
                                onChange={handleStudent}
                            />
                        </div>
                        <div>
                            <label className="mb-2 block ">
                                Standard
                            </label>
                            <select type="text"
                                required
                                name="standard"
                                value={student.standard}
                                onChange={handleStudent}
                                className="w-48 border rounded-xl border-gray-400 p-2 text-center"
                            >
                                <option>Select</option>
                                <option value="First year">First Year</option>
                                <option value="Second year">Second Year</option>
                                <option value="Third year">Third Year</option>
                            </select>

                        </div>

                        <div>
                            <label className="block mb-2">Email Address</label>

                            <input type="email"
                                required
                                name="emailAddres"
                                value={student.emailAddres} onChange={handleStudent}
                                className="w-48  border rounded-xl border-gray-400 p-2"
                            />
                        </div>

                        <div>
                            <label className="block mb-2">Password</label>
                            <input type="password"
                                name="password"
                                value={student.password}
                                required
                                onChange={handleStudent}
                                className="w-48 border  rounded-xl border-gray-400 p-2"

                            />
                        </div>

                        <div>
                            <label className="block mb-2">Role</label>
                            <select
                                name="role"
                                value={student.role}
                                onChange={handleStudent}
                                className="w-48 text-center border border-gray-400  rounded-xl p-2"
                                required
                            >
                                <option value="">Select Role</option>
                                <option value="ROLE_STUDENT">Student</option>
                            </select>
                        </div>


                        <div>
                            <label className="block mb-2">Course</label>
                            <select
                                name="course"
                                value={student.course}
                                onChange={handleStudent}
                                className="w-48 border border-gray-400 p-2 rounded-xl"
                            >


                                <option value="">Select</option>
                                <option value="1">B.A</option>
                                <option value="2">B.Com</option>
                                <option value="3">B.sc(cs)</option>
                            </select>
                        </div>

                        <button type="submit" className="w-full bg-green-500  p-1 rounded-xl text-lg  text-white font-bold">Save</button>

                    </form>
                </div>
            </div>
        </div>
    )

}
export default AddStudent;

