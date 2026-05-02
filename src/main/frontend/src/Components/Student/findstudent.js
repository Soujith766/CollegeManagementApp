import React, { useState } from "react";
import axios from "axios";
import { toast } from "sonner";

const FindStudent = () => {
  const [studentId, setStudentId] = useState(null);
  const [student, setStudent] = useState(null);
  const [loading, setLoading] = useState(false);
  
  const token = localStorage.getItem("token");

  const handleSearch = async (e) => {
    e.preventDefault();
    if (studentId===null || studentId === "") {
      toast.warning("Please enter a Student ID");
      setStudent(null)
      return;
    }

    const handleParent=(e)=>{
      

    }

    try {
      setLoading(true);
      const res = await axios.get(`http://localhost:8484/student/${studentId}`, {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      });

      setStudent(res.data);
      console.log("User", res.data);
      toast.success("Student found successfully!");
    } catch (err) {
      console.error(err);
      setStudent(null);
      toast.error("Student not found or an error occurred");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="flex flex-col items-center justify-center min-h-[80vh]">
      <h2 className="text-2xl font-semibold text-blue-600 mb-6"> Find Student</h2>

      <form
        onSubmit={handleSearch}
        className="bg-blue-100 p-6 rounded-xl shadow-md w-full max-w-md"
      >
        <label className="block mb-2 font-semibold">Enter Student ID</label>
        <input
          type="number"
          placeholder="e.g. 101"
          value={studentId}
          onChange={(e) => setStudentId(e.target.value)}
          className="w-full border border-gray-400 rounded-lg p-2 mb-4"
        />

        <button
          type="submit"
          disabled={loading}
          className="w-full bg-blue-500 text-white py-2 rounded-lg hover:bg-blue-600 transition-all"
        >
          {loading ? "Searching..." : "Find Student"}
        </button>
      </form>

      {/* Show Student Details */}
      {student && (
        <div className="bg-green-50 mt-8 p-6 rounded-xl shadow-md w-full max-w-lg">
          <h2 className="text-center font-bold text-lg text-green-700 mb-5 rounded ">
              Student Details
          </h2>
          <p><strong>ID:</strong> {student.id}</p>
          <p><strong>Name:</strong> {student.name}</p>
          <p><strong>Standard:</strong> {student.standard}</p>
          <button><strong>Parent Details: </strong>Click here</button><br/>
          <button><strong>Course Details: </strong>Click here</button>
        </div>
      )}
    </div>
  );
};

export default FindStudent;
