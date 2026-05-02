import React, { useState } from "react";

const PredictPerformance = () => {
  const [prediction, setPrediction] = useState(null);
  const [loading, setLoading] = useState(false);

  const handlePredict = () => {
    setLoading(true);

    // Simulate ML model result (you can replace this with real API call)
    setTimeout(() => {
      const mockResult = [
        { studentName: "John Doe", prediction: "Excellent" },
        { studentName: "Priya Sharma", prediction: "Average" },
        { studentName: "Karthik Reddy", prediction: "At Risk" },
        { studentName: "Anjali Patel", prediction: "Good" },
      ];
      setPrediction(mockResult);
      setLoading(false);
    }, 1500);
  };

  return (
    <div className="p-5">
      <h2 className="text-2xl font-semibold mb-4 text-gray-700">
        Student Performance Prediction
      </h2>

      <p className="text-gray-600 mb-3">
        Click the button below to analyze recent marks and attendance data using
        the integrated Machine Learning model.
      </p>

      <button
        onClick={handlePredict}
        className="bg-blue-600 hover:bg-blue-700 text-white px-5 py-2 rounded shadow"
      >
        {loading ? "Predicting..." : "Run Prediction"}
      </button>

      {prediction && (
        <div className="mt-6">
          <h3 className="text-xl font-semibold mb-3 text-gray-800">
            Prediction Results:
          </h3>
          <table className="min-w-full border border-gray-300 bg-white">
            <thead>
              <tr className="bg-blue-100 text-left">
                <th className="py-2 px-4 border">Student Name</th>
                <th className="py-2 px-4 border">Predicted Performance</th>
              </tr>
            </thead>
            <tbody>
              {prediction.map((record, index) => (
                <tr key={index} className="hover:bg-gray-100">
                  <td className="py-2 px-4 border">{record.studentName}</td>
                  <td
                    className={`py-2 px-4 border font-medium ${
                      record.prediction === "At Risk"
                        ? "text-red-600"
                        : record.prediction === "Excellent"
                        ? "text-green-600"
                        : "text-yellow-600"
                    }`}
                  >
                    {record.prediction}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
};

export default PredictPerformance;
