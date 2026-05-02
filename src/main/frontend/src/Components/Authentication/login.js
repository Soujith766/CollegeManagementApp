import React from "react";
import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { useDispatch } from "react-redux";
import { auth } from '../../Redux/Api/Api'
import Title from "../Reuseable/Title";
import { jwtDecode } from "jwt-decode";
import Unauthorized from "./unautorized"; // ✅ correct
import axios from "axios";

import './login.css';
import { Eye, EyeOff, LogIn, Moon, Sun, } from "lucide-react";
import { toast } from "sonner";

const Login = () => {

    const navigate = useNavigate();
    const dispatch = useDispatch();
    let token = null;

    const [user, setUser] = useState(
        {
            emailAddres: "",
            password: ""
        }

    );

    const handleAdmin = () => {

        try {
            setTimeout(() => {
                navigate("/adminDashboard");
            }, 1000);
        } catch (error) {

        }
    }
    const [showPassword, setShowPassword] = useState(false);
    //const [dark, setDark] = useState(false);

    const handleSubmit = (e) => {
        e.preventDefault();

        let credentials = {
            emailAddres: user.emailAddres,
            password: user.password
        }

        dispatch(auth(credentials)).then((result) => {
            console.log("Jwt :", result.payload.status);
            if (result.payload.status === 401) {

                setUser({ emailAddres: "", password: "" })
                console.log("hello...")
                navigate("/unauthorized")
            }
            else {
                setUser({ emailAddres: "", password: "" })
                token = result.payload.data;

                const decodedTokenRole = jwtDecode(token).role;
                console.log("Role :", decodedTokenRole);
                localStorage.setItem("token", token);

                switch (decodedTokenRole) {

                    case "ROLE_ADMIN": return navigate("/adminDashboard");
                    case "ROLE_STUDENT": return navigate("/studentDashboard")
                    case "ROLE_FACULTY": return navigate("/facultyDashboard")
                    case "ROLE_PARENT": return navigate("/parenetDashboard")
                    default:
                        return navigate("/unauthorized")

                }


            }
        })

    }


    return (
        <div>
            <Title />
            <div className="flex justify-center items-center min-h-screen flex-col gap-5 ">
                <LogIn size={50} />
                <h1 className="text-2xl font-semibold  italic mb-3">Sign into your account</h1>
                <form onSubmit={handleSubmit}>
                    <div className="flex flex-col gap-2 text-lg font-semibold">
                        <div className="mb-4">
                            <label className="block mb-2" >Email</label>
                            <div className="mb-3
                        ">
                                <input

                                    id="email"
                                    type="text"
                                    name="emailAddres"
                                    value={user.emailAddres}
                                    placeholder="Enter your email "
                                    required
                                    onChange={(e) => { setUser((prev) => ({ ...prev, [e.target.name]: e.target.value })) }}
                                    className=" w-80  border border-gray-400 rounded-xl p-2 "
                                />
                            </div>
                        </div>

                        <div>
                            <label className=" block mb-2 ">password</label>
                            <div className="relative " >
                                <input
                                    id="password"
                                    type={showPassword ? "text" : "password"}
                                    name="password"
                                    value={user.password}
                                    required
                                    onChange={(e) => { setUser((prev) => ({ ...prev, [e.target.name]: e.target.value })) }}
                                    className="w-80   border border-gray-400  p-2 rounded-xl"

                                />
                                <div >
                                    <button className="absolute right-0 top-1/2 transform -translate-x-1/2 -translate-y-1/2"
                                        type="button"
                                        id="eye"
                                        onClick={(e) => setShowPassword(!showPassword)}
                                    >
                                        {showPassword ? <Eye size={20} /> : <EyeOff size={20} />}
                                    </button>
                                </div>
                            </div>


                        </div>


                    </div>
                    <button className=" flex justify-center bg-green-400 mt-6 flex w-full text-center p-1 text-white rounded-xl"
                        id="submit"
                        type="submit">Sign in</button>

                </form>
                <div>
                    <label className="italic block text-pink-800 mb-2 font-semibold text-center ">Not an account holder?</label>
                    <label className="text-orange-600 text-xl">Visit Administration
                        Department</label>
                </div>
                <button onClick={handleAdmin}>Click</button>
            </div>
        </div>
    )

}
export default Login;


