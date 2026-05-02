import axios from "axios";
import { Inbox, LucideAirVent } from "lucide-react";
import { useState } from "react";
import { useNavigate } from 'react-router-dom'
import Title from "../../Reuseable/Title";
import { Eye, EyeOff } from "lucide-react";

const AddParent = ({props}) => {

  const token = localStorage.getItem("token");

  const [loading, setloading] = useState(false)
  const [password, showPassword] = useState(false)
  const navigate = useNavigate();

  const [parent, setParent] = useState({
    parent: "",
    phoneNumber: "",
    address: "",
    emailAddres: "",
    password: "",
    role: "",
    // enabled: false
  })

  const handleParent = (e) => {
    setParent((prev) => ({ ...prev, [e.target.name]: e.target.value }))
  }

  const addParent = async (e) => {
    e.preventDefault();

    try {
      //setloading(true);

      const userData = {

        emailAddres: parent.emailAddres,
        password: parent.password,
        role: parent.role,
        // enabled: parent.enabled

      }
      const userResponse = await axios.post("http://localhost:8484/auth/register", userData
        ,
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      )
      const userId=userResponse.data.id;
      console.log("UserId ",userId);
      console.log("user response" ,userResponse);

      const parentData = {
        parent: parent.parent,
        phoneNumber: parent.phoneNumber,
        address: parent.address
      }
      try{
      await new Promise((resolve)=>setTimeout(resolve, 5000));
      console.log("checking time ");
      const parentResponse = await axios.post("http://localhost:8484/parent", parentData
        ,
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      console.log("Parent Response:", parentResponse);
      if(props){
        props();
      }

    }catch(error){
         
      console.log("Parent creation problem ", error);

      await axios.delete("http://localhost:8484/auth", userId)


    }



    } catch (error) {
      console.log("user creation failed...");
      console.log(error);
    }
    finally {
      setParent({
        parent: "",
        phoneNumber: "",
        address: "",
        emailAddres: "",
        password: "",
        role: "",
      })
      //setloading(false)
    }

  }


  return (
    <div>
      
      <div className=" flex justify-center items-center    flex-col gap-6  ">
        <div>
          <h1 className="text-3xl font-semibold  mt-6 text-blue-500 "> Fill Parent Details </h1>

        </div>
        <div className="  rounded-2xl shadow-xl max-w-lg  flex  ">
          <form onSubmit={addParent} className="bg-blue-100 p-4 font-semibold flex flex-wrap gap-5 justify-between ">

            <div className="text-sm">
              <label className="block mb-2 ">Parent</label>
              <input type="text"
                name="parent"
                value={parent.parent}
                onChange={handleParent}
                className="w-48 border border-gray-400 p-2 rounded "
              />
            </div>

            <div className="text-sm">
              <label className="block mb-2">PhoneNumber</label>
              <input type="number"
                name="phoneNumber"
                value={parent.phoneNumber}
                onChange={handleParent}
                className="w-48 border rounded border-gray-400 p-2"
              />
            </div>

            <div className="text-sm">
              <label className="block mb-2">Email </label>
              <input type="email"
                name="emailAddres"
                value={parent.emailAddres}
                onChange={handleParent}
                className="w-48 border rounded border-gray-400 p-2"

              />
            </div>

            <div className="text-sm relative">
              <label className="block mb-2">password</label>
              <input type={password ? "text" : "password"}
                name="password"
                value={parent.password}
                className="w-full rounded   p-2 border border-gray-400  "
                onChange={handleParent}
              />
              
            </div>
            <div className="text-sm">
              <label className="block mb-2">Role</label>
              <select className="w-48 border border-gray-400 p-2 rounded "
                name="role"
                value={parent.role}
                onChange={handleParent}
                required>

                <option value="">Select Role</option>
                <option value="ROLE_PARENT">Parent</option>

              </select>

            </div>
            <br />
            <div className="text-sm basis-full"  >
              <label>Address</label>
              <textarea
                name="address"
                value={parent.address}
                className="w-full border border-gray-400 h-32 rounded-lg "
                onChange={handleParent}
              />
            </div>

            <button type="submit" className=" w-full bg-green-400 p-2 rounded text-lg text-white ">Save</button>

          </form>

        </div>

      </div>
    </div>
  )

}

export default AddParent;



