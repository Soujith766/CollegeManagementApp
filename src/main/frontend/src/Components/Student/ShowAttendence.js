import React from "react";

const ShowAttendence = () => {
    const attendanceData = [
        { date: "2025-10-01", subject: "Mathematics", status: "Present" },
        { date: "2025-10-02", subject: "Computer Science", status: "Absent" },
        { date: "2025-10-03", subject: "Physics", status: "Present" },
        { date: "2025-10-04", subject: "English", status: "Present" },
        { date: "2025-10-05", subject: "Database Systems", status: "Absent" },
    ];

    return (
        <div className="p-5">
            <h2 className="text-2xl font-semibold mb-4">Attendance Report</h2>
            <table className="min-w-full bg-white border border-gray-300">
                <thead>
                    <tr className="bg-blue-200 text-left">
                        <th className="py-2 px-4 border">Date</th>
                        <th className="py-2 px-4 border">Subject</th>
                        <th className="py-2 px-4 border">Status</th>
                    </tr>
                </thead>
                <tbody>
                    {attendanceData.map((record, index) => (
                        <tr key={index} className="hover:bg-gray-100">
                            <td className="py-2 px-4 border">{record.date}</td>
                            <td className="py-2 px-4 border">{record.subject}</td>
                            <td
                                className={`py-2 px-4 border font-semibold ${record.status === "Present"
                                        ? "text-green-600"
                                        : "text-red-600"
                                    }`}
                            >
                                {record.status}
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
};

export default ShowAttendence;
