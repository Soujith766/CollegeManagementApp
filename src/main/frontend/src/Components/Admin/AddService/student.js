// AddStudent.js
import { useState } from "react";

const AddStudent = () => {
    const [student, setStudent] = useState({
        name: "",
        standard: "",
        address: "",
    });

    const handleChange = (e) => {
        const { name, value } = e.target;
        setStudent((prev) => ({ ...prev, [name]: value }));
    };

    const handleSubmit = (e) => {
        e.preventDefault();
        console.log("Student Data:", student);
        // TODO: send student to backend API
    };

    return (
        <div className="max-w-lg mx-auto bg-white shadow-md rounded-2xl p-6">
            <h2 className="text-2xl font-bold text-center mb-6 text-blue-600">
                ➕ Add New Student
            </h2>

            <form onSubmit={handleSubmit} className="space-y-4">
                {/* Name */}
                <div>
                    <label className="block text-gray-700 font-medium mb-1">
                        Student Name
                    </label>
                    <input
                        type="text"
                        name="name"
                        value={student.name}
                        onChange={handleChange}
                        placeholder="Enter student name"
                        className="w-full border border-gray-300 rounded-lg p-2 focus:ring-2 focus:ring-blue-400 outline-none"
                        required
                    />
                </div>

                {/* Standard */}
                <div>
                    <label className="block text-gray-700 font-medium mb-1">
                        Standard / Class
                    </label>
                    <select
                        name="standard"
                        value={student.standard}
                        onChange={handleChange}
                        className="w-full border border-gray-300 rounded-lg p-2 focus:ring-2 focus:ring-blue-400 outline-none"
                        required
                    >
                        <option value="">Select standard</option>
                        <option value="1st">1st Standard</option>
                        <option value="2nd">2nd Standard</option>
                        <option value="3rd">3rd Standard</option>
                        <option value="4th">4th Standard</option>
                        <option value="5th">5th Standard</option>
                        <option value="6th">6th Standard</option>
                        <option value="7th">7th Standard</option>
                        <option value="8th">8th Standard</option>
                        <option value="9th">9th Standard</option>
                        <option value="10th">10th Standard</option>
                        <option value="Inter">Intermediate</option>
                    </select>
                </div>

                {/* Address */}
                <div>
                    <label className="block text-gray-700 font-medium mb-1">
                        Address
                    </label>
                    <textarea
                        name="address"
                        value={student.address}
                        onChange={handleChange}
                        placeholder="Enter address"
                        rows="3"
                        className="w-full border border-gray-300 rounded-lg p-2 focus:ring-2 focus:ring-blue-400 outline-none "
                        required
                    />
                </div>

                {/* Submit Button */}
                <button
                    type="submit"
                    className="w-full bg-blue-500 hover:bg-blue-600 text-white font-semibold py-2 rounded-lg transition duration-200"
                >
                    Save Student
                </button>
            </form>
        </div>
    );
};

export default AddStudent;
